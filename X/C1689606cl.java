package X;

import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.live.componentsmarket.impl.components.userlist.RoomCountWidget$initEvent$1;
import com.bytedance.android.live.componentsmarket.impl.components.userlist.RoomCountWidget$initEvent$2;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.RoomPlatformComponentsData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@PlayerViewControl(key = PlayerViewControl.KEY.MatchRoomCount, needDynamicControl = true, type = PlayerViewControl.Type.TOP)
/* renamed from: X.06cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1689606cl extends LiveRecyclableWidget implements InterfaceC1668106Yi, InterfaceC1631406Kf, InterfaceC1605240rlX, Observer<KVData> {
    public Room a;
    public C1605230rlW b;
    public ViewGroup c;
    public TextView d;
    public View e;
    public final CompositeDisposable f = new CompositeDisposable();

    @Override // X.InterfaceC1605240rlX
    public final void Ei() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38f6;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1605240rlX
    public final void p9() {
    }

    public final boolean Jg() {
        Room room;
        RoomPlatformComponentsData roomPlatformComponentsData;
        RoomViewStats roomCount;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || (room = DataCenterExtensionsKt.room(dataCenter)) == null || (roomPlatformComponentsData = room.roomPlatformComponentsData) == null || (roomCount = roomPlatformComponentsData.getRoomCount()) == null || !roomCount.isPCU()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1605230rlW c1605230rlW = this.b;
        if (c1605230rlW != null) {
            c1605230rlW.detachView();
        }
        this.dataCenter.removeObserver("cmd_enable_click_online", this);
        this.f.clear();
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        if (VrUtils.LJIILLIIL(this.dataCenter, false)) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{ClearScreenEvent.class, C1559205wp.class});
        }
        return CollectionsKt__CollectionsJVMKt.listOf(C1559205wp.class);
    }

    public final void Ig() {
        String displayMiddle;
        String displayMiddle2;
        View view = this.contentView;
        if (view != null) {
            String strRelease = "";
            if (Jg()) {
                StringBuilder sb = StringBuilderCache.get();
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                RoomViewStats viewStats = DataCenterExtensionsKt.room(dataCenter).getViewStats();
                if (viewStats != null && (displayMiddle2 = viewStats.getDisplayMiddle()) != null) {
                    strRelease = displayMiddle2;
                }
                sb.append(strRelease);
                sb.append("人在线  按钮");
                strRelease = StringBuilderCache.release(sb);
            } else {
                DataCenter dataCenter2 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                RoomViewStats viewStats2 = DataCenterExtensionsKt.room(dataCenter2).getViewStats();
                if (viewStats2 != null && (displayMiddle = viewStats2.getDisplayMiddle()) != null) {
                    strRelease = displayMiddle;
                }
            }
            LiveAccessibilityHelper.LIZ(view, strRelease);
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setImportantForAccessibility(4);
        }
        View view2 = this.e;
        if (view2 != null) {
            view2.setImportantForAccessibility(4);
        }
    }

    public final void onEvent(C1559205wp c1559205wp) {
        View view = this.contentView;
        if (view != null) {
            view.setTranslationY(c1559205wp.LIZ);
        }
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        return !DataCenterExtensionsKt.isPortrait(dataCenter, true);
    }

    public final void onEvent(C06EV c06ev) {
        int i;
        if (c06ev.LIZ) {
            i = 4;
        } else {
            i = 0;
        }
        View view = this.contentView;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Room room;
        RoomAuthStatus roomAuthStatus;
        int i;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "cmd_enable_click_online") && (room = this.a) != null && (roomAuthStatus = room.getRoomAuthStatus()) != null) {
            if (!Intrinsics.areEqual(kVData.getData(), Boolean.FALSE)) {
                i = 1;
            } else {
                i = 2;
            }
            roomAuthStatus.upRightStatsFloatingLayer = i;
        }
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1559205wp) {
            int i = ((C1559205wp) event).LIZ;
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.setTranslationY(i);
                return;
            }
            return;
        }
        if (!(event instanceof ClearScreenEvent)) {
            return;
        }
        int i2 = 0;
        if (!VrUtils.LJIILLIIL(this.dataCenter, false) || (view = this.contentView) == null) {
            return;
        }
        if (((ClearScreenEvent) event).cleared) {
            i2 = 4;
        }
        view.setVisibility(i2);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ViewGroup viewGroup;
        TextView textView;
        this.b = new C1605230rlW();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        DataCenterExtensionsKt.isAnchor(this.dataCenter, false);
        View view = this.contentView;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0_l_res_0x7f0ab139);
        } else {
            viewGroup = null;
        }
        this.c = viewGroup;
        View view2 = this.contentView;
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1ad_res_0x7f0ab1d1);
        } else {
            textView = null;
        }
        this.d = textView;
        View view3 = this.contentView;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._1ac_res_0x7f0ab1d0);
        }
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Room room;
        RoomPlatformComponentsData roomPlatformComponentsData;
        RoomViewStats roomCount;
        int i;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        this.a = DataCenterExtensionsKt.room(dataCenter);
        C1605230rlW c1605230rlW = this.b;
        int i2 = 0;
        if (c1605230rlW != null) {
            c1605230rlW.c = false;
        }
        View view = this.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 36));
        }
        C1605230rlW c1605230rlW2 = this.b;
        if (c1605230rlW2 != null) {
            c1605230rlW2.attachView(this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (room = DataCenterExtensionsKt.room(dataCenter2)) != null && (roomPlatformComponentsData = room.roomPlatformComponentsData) != null && (roomCount = roomPlatformComponentsData.getRoomCount()) != null) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(roomCount.getDisplayMiddle());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("it.displayMiddle = ");
            sb.append(roomCount.getDisplayMiddle());
            ALogger.d("DJTEST", StringBuilderCache.release(sb));
            View view2 = this.contentView;
            if (roomCount.isHidden()) {
                i = 4;
            } else {
                i = 0;
            }
            view2.setVisibility(i);
        }
        View view3 = this.e;
        if (view3 != null) {
            if (!Jg()) {
                i2 = 8;
            }
            view3.setVisibility(i2);
        }
        Ig();
        this.dataCenter.observe("cmd_enable_click_online", this);
        Kg(C06EV.class, new RoomCountWidget$initEvent$1(this));
        Kg(C1559205wp.class, new RoomCountWidget$initEvent$2(this));
        C1690206cr.LJIIJJI = this.containerView;
    }

    public final <T> void Kg(Class<T> cls, Function1<? super T, Unit> function1) {
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) function1, 33)), this.f);
    }

    @Override // X.InterfaceC1605240rlX
    public final void Vd(int i, String str, String str2, boolean z) {
        int i2;
        View view;
        int i3;
        Room room;
        RoomPlatformComponentsData roomPlatformComponentsData;
        RoomViewStats roomCount;
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(str);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (roomPlatformComponentsData = room.roomPlatformComponentsData) != null && (roomCount = roomPlatformComponentsData.getRoomCount()) != null) {
            roomCount.setDisplayMiddle(str);
            roomCount.setDisplayLong(str2);
            roomCount.setDisplayType(i);
            roomCount.setHidden(z);
        }
        View view2 = this.contentView;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        view2.setVisibility(i2);
        View view3 = this.e;
        if (view3 != null) {
            if (Jg()) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            view3.setVisibility(i3);
        }
        if (VrUtils.LJIIZILJ(this.dataCenter, false) && (view = this.contentView) != null) {
            view.setVisibility(4);
        }
        Ig();
    }
}
