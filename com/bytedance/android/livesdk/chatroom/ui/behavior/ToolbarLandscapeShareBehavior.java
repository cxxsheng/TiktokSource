package com.bytedance.android.livesdk.chatroom.ui.behavior;

import X.C04YG;
import X.C0XNL;
import X.C1139804Rd;
import X.C1637570sbg;
import X.C1646530sq8;
import X.C1713006gX;
import X.C1770006pj;
import X.C1819606xj;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C945080aal;
import X.InterfaceC1485280oe3;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarLandscapeShareBehavior extends C1819606xj {
    public final Room D;
    public final Lazy E;

    @Override // X.C1819606xj, X.C078W
    public final RedDot q() {
        return C1770006pj.LJIJJ;
    }

    @Override // X.C1819606xj, android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIJ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarLandscapeShareBehavior.class.getName());
            LJIIJ(this, view);
        }
    }

    public static void LJIIJ(ToolbarLandscapeShareBehavior toolbarLandscapeShareBehavior, View view) {
        String simpleName;
        if (toolbarLandscapeShareBehavior.E.getValue() == null && !toolbarLandscapeShareBehavior.f.LLFZ() && !C1646530sq8.LIZ.getValue().LJIILJJIL()) {
            if (C1713006gX.LIZLLL().LJ().isRecording()) {
                ToastUtil.centerToast(R.string.__res_0x7f11ad1e);
            } else {
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                Map<String, String> mapEmptyMap = MapsKt__MapsKt.emptyMap();
                C274780Aj3 c274780Aj3 = new C274780Aj3();
                c274780Aj3.LIZ = "live";
                c274780Aj3.LJFF = "click";
                c274780Aj3.LIZIZ = "live_detail";
                iLiveLoggerLIZLLL.sendLog("livesdk_live_click_share_button", mapEmptyMap, c274780Aj3, Room.class);
                C2359291HGy.LJII = "0";
                MiddlewareLiveLogger.LJ = "0";
                C1139804Rd c1139804Rd = new C1139804Rd(1, "source_for_share_request_landscape");
                c1139804Rd.LJ = 1;
                RxBus.LIZJ().LIZ(c1139804Rd);
            }
        } else {
            super.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarLandscapeShareBehavior.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.beh.ToolbarLandscapeShareBehavior", "com_bytedance_android_livesdk_chatroom_ui_behavior_ToolbarLandscapeShareBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C1819606xj, X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.i = dataCenter;
        this.f = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (this.E.getValue() != null) {
            ToolbarComponentData toolbarComponentData = (ToolbarComponentData) this.E.getValue();
            if (toolbarComponentData != null) {
                view.setBackground(null);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f086a00);
                }
                ImageModel icon = toolbarComponentData.getIcon();
                if (icon != null) {
                    Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(icon);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS885S0100000_1(view, 14), 248), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(243), 248));
                    return;
                }
                return;
            }
            return;
        }
        RoomContext roomContext = this.f;
        if (roomContext == null || !roomContext.LLFZ()) {
            return;
        }
        view.setBackground(null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.__res_0x7f086a00);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarLandscapeShareBehavior(Context context, Room room, FragmentActivity fragmentActivity, InterfaceC1485280oe3 userCenter, DataCenter dataCenter, RoomContext roomContext) {
        super(context, fragmentActivity, userCenter, roomContext, dataCenter);
        Intrinsics.checkNotNullParameter(userCenter, "userCenter");
        this.D = room;
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 207));
    }
}
