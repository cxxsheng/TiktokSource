package X;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupItem;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.ShootTogetherGetSessionInfoSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.ShootTogetherLaunchDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.ShootTogetherPanelParam;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.context.STAIModelResult;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.EnsureCameraServiceLoadFlowStep;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STResourceFlowStep;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STStartApiFlowStep;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MHL, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MHL extends C570140MHp {
    @Override // X.C570140MHp
    public final void LIZLLL() {
        IMLog2.LJIIJ(IMModuleTag.SHOOT_TOGETHER, "STStartFlows processFlow start", null);
        super.LIZLLL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MHL(C0MHB flowContext) {
        super(flowContext);
        Intrinsics.checkNotNullParameter(flowContext, "flowContext");
        LJ(new AbstractC570130MHo() { // from class: X.0MGo
            @Override // X.AbstractC570130MHo
            public final FlowModuleTag LIZ() {
                return FlowModuleTag.MODEL_LIST_PANEL;
            }

            @Override // X.AbstractC570130MHo
            public final void LIZIZ(C0MHC flowContext2, Object obj) {
                final C0MHB c0mhb;
                FragmentActivity fragmentActivityLIZ;
                String str;
                boolean z;
                String conversationId;
                String conversationId2;
                Intrinsics.checkNotNullParameter(flowContext2, "flowContext");
                String conversationId3 = null;
                if ((flowContext2 instanceof C0MHB) && (c0mhb = (C0MHB) flowContext2) != null) {
                    if (c0mhb.LJFF != null) {
                        InterfaceC570160MHr interfaceC570160MHr = this.LIZ;
                        if (interfaceC570160MHr != null) {
                            interfaceC570160MHr.LIZ(this, null);
                            return;
                        }
                        return;
                    }
                    if (c0mhb != null && (fragmentActivityLIZ = c0mhb.LIZ()) != null) {
                        if (c0mhb != null && (str = c0mhb.LJ) != null) {
                            C558040Lnr c558040Lnr = ShootTogetherLaunchDialog.Companion;
                            ShootTogetherPanelParam shootTogetherPanelParam = new ShootTogetherPanelParam(str, c0mhb.LIZIZ, c0mhb.LIZJ, 0, new InterfaceC558020Lnp() { // from class: X.0MGt
                                @Override // X.InterfaceC558020Lnp
                                public final void LIZ(AIGroupItem aiGroupItem, STAIModelResult sTAIModelResult) {
                                    Intrinsics.checkNotNullParameter(aiGroupItem, "aiGroupItem");
                                    IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                                    StringBuilder sb = StringBuilderCache.get();
                                    getClass();
                                    sb.append(FlowModuleTag.MODEL_LIST_PANEL.getValue());
                                    sb.append(", ShootTogetherLaunchDialog onStartShootTogether, aiGroupItem = ");
                                    sb.append(aiGroupItem);
                                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                    C0MHB c0mhb2 = c0mhb;
                                    c0mhb2.LJFF = aiGroupItem;
                                    c0mhb2.LJII = sTAIModelResult;
                                    C569870MGo c569870MGo = this.LIZ;
                                    InterfaceC570160MHr interfaceC570160MHr2 = c569870MGo.LIZ;
                                    if (interfaceC570160MHr2 != null) {
                                        interfaceC570160MHr2.LIZ(c569870MGo, null);
                                    }
                                }
                            });
                            c558040Lnr.getClass();
                            if (((Boolean) ShootTogetherGetSessionInfoSetting.LIZ.getValue()).booleanValue()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                SessionInfo sessionInfoLJJIZ = C1754270vdu.LIZIZ().LJJIZ(fragmentActivityLIZ, false, true);
                                if (sessionInfoLJJIZ != null) {
                                    conversationId2 = sessionInfoLJJIZ.getConversationId();
                                } else {
                                    conversationId2 = null;
                                }
                                if (!Intrinsics.areEqual(conversationId2, shootTogetherPanelParam.getConvId())) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("convId not match, convId1: ");
                                    if (sessionInfoLJJIZ != null) {
                                        conversationId3 = sessionInfoLJJIZ.getConversationId();
                                    }
                                    sb.append(conversationId3);
                                    sb.append(", convId2: ");
                                    sb.append(shootTogetherPanelParam.getConvId());
                                    IMLog.e("pitaya_shoot_together", StringBuilderCache.release(sb));
                                    return;
                                }
                            } else {
                                C579310Mh4.LIZJ().getClass();
                                SessionInfo sessionInfoLJJIZ2 = C1754270vdu.LIZIZ().LJJIZ(fragmentActivityLIZ, false, false);
                                if (sessionInfoLJJIZ2 != null) {
                                    conversationId = sessionInfoLJJIZ2.getConversationId();
                                } else {
                                    conversationId = null;
                                }
                                if (!Intrinsics.areEqual(conversationId, shootTogetherPanelParam.getConvId())) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("shoot_together convId not match, convId1: ");
                                    C579310Mh4.LIZJ().getClass();
                                    SessionInfo sessionInfoLJJIZ3 = C1754270vdu.LIZIZ().LJJIZ(fragmentActivityLIZ, false, false);
                                    if (sessionInfoLJJIZ3 != null) {
                                        conversationId3 = sessionInfoLJJIZ3.getConversationId();
                                    }
                                    sb2.append(conversationId3);
                                    sb2.append(", convId2: ");
                                    sb2.append(shootTogetherPanelParam.getConvId());
                                    IMLog.e("pitaya_shoot_together", StringBuilderCache.release(sb2));
                                    return;
                                }
                            }
                            try {
                                if (fragmentActivityLIZ.isDestroyed()) {
                                    return;
                                }
                                ShootTogetherLaunchDialog shootTogetherLaunchDialog = new ShootTogetherLaunchDialog();
                                shootTogetherLaunchDialog.setParams(shootTogetherPanelParam);
                                FragmentManager supportFragmentManager = fragmentActivityLIZ.getSupportFragmentManager();
                                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                                C1389640m9n.LIZ(supportFragmentManager, shootTogetherLaunchDialog, "ShootTogetherLaunchDialog");
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.sho19.sho77", "sdi", "java/lang/Exception", ProfileManager.VERSION);
                                C559630LqQ.LJI(e, false, false, 14);
                                return;
                            }
                        }
                        return;
                    }
                }
                InterfaceC570160MHr interfaceC570160MHr2 = this.LIZ;
                if (interfaceC570160MHr2 != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(FlowModuleTag.MODEL_LIST_PANEL.getValue());
                    sb3.append(", no activity");
                    interfaceC570160MHr2.LIZIZ(this, StringBuilderCache.release(sb3));
                }
            }
        });
        LJ(new EnsureCameraServiceLoadFlowStep());
        LJ(new STResourceFlowStep(new C570210MHw(1, false, 6)));
        LJ(new C0MHT());
        LJ(new STStartApiFlowStep(false));
        LJ(new C0MHS(new C0MHQ(4, "start")));
    }
}
