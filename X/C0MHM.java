package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.EnsureCameraServiceLoadFlowStep;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STResourceFlowStep;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STStartApiFlowStep;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MHM, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MHM extends C570140MHp {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MHM(C0MHB flowContext, C0MHI c0mhi) {
        super(flowContext);
        Intrinsics.checkNotNullParameter(flowContext, "flowContext");
        LJ(new EnsureCameraServiceLoadFlowStep());
        LJ(new STResourceFlowStep(new C570210MHw(1, false, 2)));
        LJ(new C570170MHs(new C0MHR(Intrinsics.areEqual(c0mhi.LIZ(), ProfileManager.VERSION), "发起合照", "建群并发起合照", Intrinsics.areEqual(c0mhi.LIZIZ(), Boolean.TRUE))));
        LJ(new C570070MHi());
        LJ(new C0MHT());
        LJ(new STStartApiFlowStep(true));
        LJ(new C0MHS(new C0MHQ(4, "share_start")));
        LJ(new C0MHF());
        LJ(new AbstractC570130MHo() { // from class: X.0MHk
            @Override // X.AbstractC570130MHo
            public final FlowModuleTag LIZ() {
                return FlowModuleTag.TASK_DONE_UPLOAD;
            }

            @Override // X.AbstractC570130MHo
            public final void LIZIZ(C0MHC flowContext2, Object obj) {
                C0MHB c0mhb;
                Intrinsics.checkNotNullParameter(flowContext2, "flowContext");
                if ((flowContext2 instanceof C0MHB) && (c0mhb = (C0MHB) flowContext2) != null) {
                    C570190MHu c570190MHu = c0mhb.LJIILL;
                    if (c570190MHu == null) {
                        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(FlowModuleTag.TASK_DONE_UPLOAD.getValue());
                        sb.append(", doActionWithToken, no taskInfo");
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        InterfaceC570160MHr interfaceC570160MHr = this.LIZ;
                        if (interfaceC570160MHr != null) {
                            interfaceC570160MHr.LIZ(this, null);
                            return;
                        }
                        return;
                    }
                    PlatformAbility.LIZIZ.getUg().LJII(c570190MHu.LIZIZ(), c570190MHu.LIZ(), c570190MHu.LIZJ(), new InterfaceC1120380f9V() { // from class: X.0MHm
                        @Override // X.InterfaceC1120380f9V
                        public final void LIZ(Integer num, List list, boolean z) {
                        }

                        @Override // X.InterfaceC1120380f9V
                        public final void LIZIZ(boolean z, Integer num, String str) {
                            IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
                            StringBuilder sb2 = StringBuilderCache.get();
                            getClass();
                            sb2.append(FlowModuleTag.TASK_DONE_UPLOAD.getValue());
                            sb2.append(", doActionWithToken, success = ");
                            sb2.append(z);
                            sb2.append(", shareFailCode = ");
                            sb2.append(num);
                            sb2.append(", message = ");
                            sb2.append(str);
                            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                            C570090MHk c570090MHk = this.LIZ;
                            InterfaceC570160MHr interfaceC570160MHr2 = c570090MHk.LIZ;
                            if (interfaceC570160MHr2 != null) {
                                interfaceC570160MHr2.LIZ(c570090MHk, null);
                            }
                        }
                    });
                    return;
                }
                InterfaceC570160MHr interfaceC570160MHr2 = this.LIZ;
                if (interfaceC570160MHr2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(FlowModuleTag.TASK_DONE_UPLOAD.getValue());
                    sb2.append("no reflowContext");
                    interfaceC570160MHr2.LIZIZ(this, StringBuilderCache.release(sb2));
                }
            }
        });
    }
}
