package X;

import Y.ACListenerS41S0100000_3;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

@PlayerViewControl(key = PlayerViewControl.KEY.MatchRoomCount, needDynamicControl = true, type = PlayerViewControl.Type.TOP)
/* renamed from: X.06ck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1689506ck extends LiveRecyclableWidget implements InterfaceC1668106Yi, InterfaceC1605250rlY, Observer<KVData> {
    public Room a;
    public C1605220rlV b;
    public TextView c;
    public View d;

    @Override // X.InterfaceC1605250rlY
    public final void Ei() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f44;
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

    @Override // X.InterfaceC1605250rlY
    public final void p9() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1605220rlV c1605220rlV = this.b;
        if (c1605220rlV != null) {
            c1605220rlV.detachView();
        }
        this.dataCenter.removeObserver("cmd_enable_click_online", this);
    }

    public final boolean Jg() {
        Room room;
        RoomViewStats viewStats;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || (room = DataCenterExtensionsKt.room(dataCenter)) == null || (viewStats = room.getViewStats()) == null || !viewStats.isPCU()) {
            return false;
        }
        return true;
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
        TextView textView = this.c;
        if (textView != null) {
            textView.setImportantForAccessibility(4);
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setImportantForAccessibility(4);
        }
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        return !DataCenterExtensionsKt.isPortrait(dataCenter, true);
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

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        TextView textView;
        this.b = new C1605220rlV();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        DataCenterExtensionsKt.isAnchor(this.dataCenter, false);
        View view = this.contentView;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1ad_res_0x7f0ab1d1);
        } else {
            textView = null;
        }
        this.c = textView;
        View view2 = this.contentView;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1ac_res_0x7f0ab1d0);
        }
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        int i;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        this.a = DataCenterExtensionsKt.room(dataCenter);
        View view = this.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 211));
        }
        C1605220rlV c1605220rlV = this.b;
        if (c1605220rlV != null) {
            c1605220rlV.attachView(this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        RoomViewStats viewStats = DataCenterExtensionsKt.room(dataCenter2).getViewStats();
        int i2 = 0;
        if (viewStats != null) {
            TextView textView = this.c;
            if (textView != null) {
                textView.setText(viewStats.getDisplayMiddle());
            }
            View view2 = this.contentView;
            if (viewStats.isHidden()) {
                i = 4;
            } else {
                i = 0;
            }
            view2.setVisibility(i);
        }
        View view3 = this.d;
        if (view3 != null) {
            if (!Jg()) {
                i2 = 8;
            }
            view3.setVisibility(i2);
        }
        Ig();
        this.dataCenter.observe("cmd_enable_click_online", this);
    }

    @Override // X.InterfaceC1605250rlY
    public final void Vd(int i, String str, String str2, boolean z) {
        int i2;
        Room room;
        RoomViewStats viewStats;
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(str);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (viewStats = room.getViewStats()) != null) {
            viewStats.setDisplayMiddle(str);
            viewStats.setDisplayLong(str2);
            viewStats.setDisplayType(i);
            viewStats.setHidden(z);
        }
        View view = this.contentView;
        int i3 = 0;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        view.setVisibility(i2);
        View view2 = this.d;
        if (view2 != null) {
            if (!Jg()) {
                i3 = 8;
            }
            view2.setVisibility(i3);
        }
        Ig();
    }
}
