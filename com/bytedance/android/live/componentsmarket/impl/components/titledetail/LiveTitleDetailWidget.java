package com.bytedance.android.live.componentsmarket.impl.components.titledetail;

import X.C04YG;
import X.C1503405np;
import X.C1634230sWI;
import X.C1690206cr;
import X.C1692406dD;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1691406d3;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import Y.ATListenerS614S0100000_3;
import android.content.Context;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.GestureDetectorCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.componentsmarket.impl.components.titledetail.LiveTitleDetailWidget;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.media.impl.ParentTouchScrollView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomPlatformComponentsData;
import com.bytedance.android.livesdkapi.depend.model.live.RoomTitle;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class LiveTitleDetailWidget extends LiveWidget implements InterfaceC1691406d3, Observer<KVData> {
    public final GestureDetectorCompat a;
    public ViewGroup b;
    public ViewGroup c;
    public ViewGroup d;
    public ParentTouchScrollView e;
    public TextView f;
    public TextView g;
    public View h;
    public View i;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f14;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1691406d3
    public final ViewGroup LLLZLZ() {
        return this.d;
    }

    @Override // X.InterfaceC1691406d3
    public final ViewGroup LLZZJLIL() {
        return this.b;
    }

    @Override // X.InterfaceC1691406d3
    public final ViewGroup v() {
        return this.c;
    }

    @Override // X.InterfaceC1691406d3
    public final boolean isShowing() {
        View view = this.contentView;
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1691406d3
    public final void s() {
        View view = this.contentView;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public LiveTitleDetailWidget() {
        Context context = this.context;
        final AFLambdaS299S0000000_3 aFLambdaS299S0000000_3 = AFLambdaS299S0000000_3.get$arr$(12);
        this.a = new GestureDetectorCompat(context, new GestureDetector.SimpleOnGestureListener(aFLambdaS299S0000000_3) { // from class: X.068l
            public final Function0<Unit> a;

            {
                this.a = aFLambdaS299S0000000_3;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function0<Unit> function0 = this.a;
                if (function0 != null) {
                    function0.invoke();
                    return true;
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                Function0<Unit> function0 = this.a;
                if (function0 != null) {
                    function0.invoke();
                    return true;
                }
                return true;
            }
        });
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1690206cr.LIZ = null;
        C1690206cr.LIZIZ.clear();
        C1690206cr.LIZJ = null;
        C1690206cr.LJ = null;
        C1690206cr.LJFF = null;
        C1690206cr.LJI = null;
        C1690206cr.LJII = null;
        C1690206cr.LJIIIIZZ = null;
        C1690206cr.LJIIIZ = null;
        C1690206cr.LJIIJ = null;
        C1690206cr.LJIIJJI = null;
        C1690206cr.LJIIL = null;
        C1690206cr.LJIILIIL = null;
        C1690206cr.LJIILJJIL = null;
    }

    @Override // X.InterfaceC1691406d3
    public final void LLJJJJ() {
        if (C1503405np.LIZJ()) {
            this.contentView.setPadding(0, ScreenUtils.LIZJ(), 0, 0);
        }
        this.contentView.setVisibility(0);
        ParentTouchScrollView parentTouchScrollView = this.e;
        if (parentTouchScrollView != null) {
            parentTouchScrollView.scrollTo(0, 0);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_intro_title_click", Room.class, C274780Aj3.class);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_intro_panel_show", Room.class, C274780Aj3.class);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        String title;
        String title2;
        RoomPlatformComponentsData roomPlatformComponentsData;
        RoomTitle roomTitle;
        RoomContext roomContextLIZLLL;
        RoomPlatformComponentsData roomPlatformComponentsData2;
        RoomTitle roomTitle2;
        String introduction;
        String nickName;
        User owner;
        RoomPlatformComponentsData roomPlatformComponentsData3;
        RoomTitle roomTitle3;
        super.onCreate();
        C1690206cr.LIZ = this;
        int i = 8;
        this.contentView.setVisibility(8);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.contentView, new ATListenerS614S0100000_3(this, 1));
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._0sd_res_0x7f0aae5c);
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vx1);
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._31u_res_0x7f0ac2bf);
        ParentTouchScrollView parentTouchScrollView = (ParentTouchScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._452_res_0x7f0ac9b7);
        this.e = parentTouchScrollView;
        if (parentTouchScrollView != null) {
            parentTouchScrollView.setTopFading(0.5f);
        }
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.pfu);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._454_res_0x7f0ac9b9);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._453_res_0x7f0ac9b8);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._45k_res_0x7f0ac9a3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._451_res_0x7f0ac9b6);
        String strReplace$default = null;
        Room room = (Room) this.dataCenter.get("data_room", (String) null);
        if (room != null && (roomPlatformComponentsData3 = room.roomPlatformComponentsData) != null && (roomTitle3 = roomPlatformComponentsData3.getRoomTitle()) != null) {
            title = roomTitle3.getTitle();
        } else {
            title = null;
        }
        if (TextUtils.isEmpty(title)) {
            TextView textView = this.f;
            if (textView != null) {
                if (room != null && (owner = room.getOwner()) != null) {
                    nickName = owner.getNickName();
                } else {
                    nickName = null;
                }
                textView.setText(nickName);
            }
        } else {
            TextView textView2 = this.f;
            if (textView2 != null) {
                if (room != null && (roomPlatformComponentsData = room.roomPlatformComponentsData) != null && (roomTitle = roomPlatformComponentsData.getRoomTitle()) != null) {
                    title2 = roomTitle.getTitle();
                } else {
                    title2 = null;
                }
                textView2.setText(title2);
            }
        }
        if (room != null && (roomPlatformComponentsData2 = room.roomPlatformComponentsData) != null && (roomTitle2 = roomPlatformComponentsData2.getRoomTitle()) != null && (introduction = roomTitle2.getIntroduction()) != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(introduction, "\n", "\n\n", false, 4, (Object) null);
        }
        TextView textView3 = this.g;
        if (textView3 != null) {
            textView3.setText(strReplace$default);
        }
        TextView textView4 = this.g;
        if (textView4 != null) {
            TimonTransmit.android_view_View_post(textView4, new Runnable() { // from class: X.068n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LiveTitleDetailWidget liveTitleDetailWidget = this.a;
                    ParentTouchScrollView parentTouchScrollView2 = liveTitleDetailWidget.e;
                    if (parentTouchScrollView2 != null) {
                        parentTouchScrollView2.setGetContentBottom(new ALambdaS834S0100000_3(liveTitleDetailWidget, 28));
                    }
                }
            });
        }
        View view = this.i;
        if (view != null) {
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
            if (roomContextLIZLLL2 != null && roomContextLIZLLL2.x0()) {
                i = 0;
            }
            view.setVisibility(i);
        }
        if (PadConfigUtils.LIZJ() && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2)) != null) {
            ((InterfaceC918970Zue) roomContextLIZLLL.mm1().onValueChanged().as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 67), 32));
        }
        if (C1692406dD.LIZ.getValue().booleanValue()) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.observe("data_room_title", this);
            }
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null) {
                dataCenter2.observe("data_room_short_title", this);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String str;
        TextView textView;
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            if (key.hashCode() == 956730793 && key.equals("data_room_title")) {
                Object data = kVData.getData();
                if ((data instanceof String) && (str = (String) data) != null && !Intrinsics.areEqual(str, "") && C1692406dD.LIZ.getValue().booleanValue() && (textView = this.f) != null) {
                    textView.setText(str);
                }
            }
        }
    }
}
