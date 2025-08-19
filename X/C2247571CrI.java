package X;

import Y.ACListenerS84S0100000_48;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum;
import com.ss.android.ugc.aweme.invite.model.FamiliarInviteReportParam;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CrI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247571CrI extends AbstractC2250891Cwe {
    public static final /* synthetic */ int g = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2247571CrI(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.AbstractC2250891Cwe
    public final void h2(C2250971Cwm c2250971Cwm) {
        DIAweTypeEnum dIAweTypeEnum;
        View view = this.itemView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS84S0100000_48(this, 14));
        }
        InvitePanelConfig invitePanelConfig = this.a;
        if (invitePanelConfig != null) {
            dIAweTypeEnum = invitePanelConfig.LJJIJIL;
        } else {
            dIAweTypeEnum = null;
        }
        if (dIAweTypeEnum != DIAweTypeEnum.DI_GAME_ROOM) {
            FamiliarInviteReportParam familiarInviteReportParam = new FamiliarInviteReportParam(invitePanelConfig);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) familiarInviteReportParam.LIZ());
            eventMapBuilderNewBuilder.appendParam("live_type", familiarInviteReportParam.LJ);
            eventMapBuilderNewBuilder.appendParam("anchor_id", familiarInviteReportParam.LIZJ);
            eventMapBuilderNewBuilder.appendParam("room_id", familiarInviteReportParam.LIZLLL);
            eventMapBuilderNewBuilder.appendParam("function_type", familiarInviteReportParam.LJFF);
            eventMapBuilderNewBuilder.appendParam("action_type", familiarInviteReportParam.LJIIIZ);
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", familiarInviteReportParam.LJII);
            eventMapBuilderNewBuilder.appendParam("enter_method", familiarInviteReportParam.LJIIIIZZ);
            eventMapBuilderNewBuilder.appendParam("request_id", familiarInviteReportParam.LJIIJ);
            eventMapBuilderNewBuilder.appendParam("log_pb", familiarInviteReportParam.LJIIJJI);
            eventMapBuilderNewBuilder.appendParam("video_id", familiarInviteReportParam.LJIIL);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_audience_invite_user_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.invite.util.FamiliarInviteReportHelper", "com.ss.android.ugc.aweme.invite.util.FamiliarInviteReportHelper", "onRecInviteMoreFriendShow", "(Lcom/ss/android/ugc/aweme/invite/model/FamiliarInviteReportParam;)V", "0");
        }
    }
}
