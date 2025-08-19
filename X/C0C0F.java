package X;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.revenue.fight.dialog.TeamFightWaitingDialog;
import com.bytedance.android.live.liveinteract.revenue.fight.dynamic.DynamicTeamFightWidget;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C0F, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C0F extends CommonMultiLinkWindowManager {
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void E() {
        ALogger.w("MultiLinkVideoTeamFightWindowManager", "sendPlayViewActionAfterUpdateFullMode");
        LJL();
        LJIJJLI();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJJJLL() {
        C308450BwG c308450BwG;
        C308460BwH c308460BwH;
        TeamFightContext.j.getClass();
        InterfaceC306620BtJ interfaceC306620BtJLIZLLL = C306630BtK.LIZLLL();
        if (interfaceC306620BtJLIZLLL != null && (interfaceC306620BtJLIZLLL instanceof DynamicTeamFightWidget) && (c308450BwG = ((DynamicTeamFightWidget) interfaceC306620BtJLIZLLL).g) != null && (c308460BwH = c308450BwG.LIZLLL) != null) {
            c308460BwH.LIZIZ("detach");
            c308460BwH.n.dispose();
            c308460BwH.h.LIZJ();
        }
    }

    public final void LJL() {
        C308450BwG c308450BwG;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.i4e);
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.i4f);
        Intrinsics.checkNotNull(viewGroup);
        Intrinsics.checkNotNull(viewGroup2);
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null) {
            abstractC665900PxR.getMultiAdapterWrapper();
        }
        C659270Pmk c659270Pmk = this.r;
        Intrinsics.checkNotNull(c659270Pmk);
        C308470BwI c308470BwI = new C308470BwI(viewGroup, viewGroup2, c659270Pmk);
        TeamFightContext.j.getClass();
        InterfaceC306620BtJ interfaceC306620BtJLIZLLL = C306630BtK.LIZLLL();
        if (interfaceC306620BtJLIZLLL != null && (interfaceC306620BtJLIZLLL instanceof DynamicTeamFightWidget)) {
            DynamicTeamFightWidget dynamicTeamFightWidget = (DynamicTeamFightWidget) interfaceC306620BtJLIZLLL;
            C308450BwG c308450BwG2 = dynamicTeamFightWidget.g;
            if (c308450BwG2 != null) {
                c308450BwG2.LIZ(c308470BwI);
            }
            C308360Bw7 c308360Bw7 = dynamicTeamFightWidget.h;
            if (c308360Bw7 != null && (c308450BwG = dynamicTeamFightWidget.g) != null) {
                c308450BwG.LIZIZ(c308360Bw7);
            }
        }
        int i = C308960Bx5.LIZ;
        C306630BtK.LIZIZ();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager
    public final void LJJLIIIJLJLI(int i) {
        TeamFightContext.j.getClass();
        if (C306630BtK.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new TeamFightWaitingDialog(this.a, this.f));
        } else {
            super.LJJLIIIJLJLI(i);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager
    public final void LJJLIIIJL(int i) {
        int userPosition;
        TeamFightContext.j.getClass();
        if (C306630BtK.LJI()) {
            C0CHZ c0chz = this.e;
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJJIIJZLJL = c0chz.LJJIIJZLJL(currentUserIdStr);
            if (iLinkPlayerInfoBridgeLJJIIJZLJL != null) {
                userPosition = iLinkPlayerInfoBridgeLJJIIJZLJL.getUserPosition();
            } else {
                userPosition = -1;
            }
            if (C308510BwM.LIZLLL(userPosition) != C308510BwM.LIZLLL(i)) {
                ToastUtil.centerToast(R.string.__res_0x7f11b0e3);
            }
        }
        super.LJJLIIIJL(i);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJJJL(int i, int i2) {
        TalkRoomLogUtils.LLIIZ(i + 1, i2 + 1, Integer.valueOf(C308510BwM.LIZLLL(i)), Integer.valueOf(C308510BwM.LIZLLL(i2)));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJIJJ(boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initPlayModeViewManager isFromFastMode: ");
        sb.append(z);
        sb.append(" context:");
        TeamFightContext.j.getClass();
        sb.append(C306630BtK.LIZJ());
        ALogger.w("MultiLinkVideoTeamFightWindowManager", StringBuilderCache.release(sb));
        if (C668340Q3h.LJIIL()) {
            super.LJIJJ(z, false);
        }
        if (!z || C306630BtK.LIZJ() != null) {
            LJL();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void v(Pair livePlayerVideoSize, Pair livePlayerLayoutSize, boolean z) {
        Intrinsics.checkNotNullParameter(livePlayerVideoSize, "livePlayerVideoSize");
        Intrinsics.checkNotNullParameter(livePlayerLayoutSize, "livePlayerLayoutSize");
        int i = C308960Bx5.LIZ;
        super.v(livePlayerVideoSize, livePlayerLayoutSize, z);
        C308960Bx5.LIZ(this.b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0C0F(Context context, ConstraintLayout containerView, LinkWindowLayoutConfig layoutConfig, C0CCV c0ccv, C0CHZ dataMergeCenter, DataCenter dataCenter, C0CFM callBack, LifecycleOwner lifecycleOwner, View interactEmojiLayout, GLSurfaceView renderContainer, InterfaceC639450Ovs interfaceC639450Ovs, C0C8C c0c8c) {
        super(context, containerView, layoutConfig, c0ccv, dataMergeCenter, dataCenter, callBack, lifecycleOwner, interactEmojiLayout, renderContainer, interfaceC639450Ovs, c0c8c);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(dataMergeCenter, "dataMergeCenter");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(interactEmojiLayout, "interactEmojiLayout");
        Intrinsics.checkNotNullParameter(renderContainer, "renderContainer");
    }
}
