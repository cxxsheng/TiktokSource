package X;

import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.EnsureCameraServiceLoadFlowStep;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STJoinApiFlowStep;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STResourceFlowStep;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MHN, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MHN extends C570140MHp {
    public final C319320CWx LIZJ;

    @Override // X.C570140MHp
    public final void LIZJ() {
        Function0<Unit> function0 = this.LIZJ.LIZIZ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.C570140MHp
    public final void LIZLLL() {
        IMLog2.LJIIJ(IMModuleTag.SHOOT_TOGETHER, "STJoinFlows processFlow start", null);
        super.LIZLLL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MHN(C0MHB context, C319320CWx config) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZJ = config;
        LJ(new AbstractC570130MHo() { // from class: X.0MGq
            @Override // X.AbstractC570130MHo
            public final FlowModuleTag LIZ() {
                return FlowModuleTag.CHECK_CONFIG;
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.areEqual(r0.LIZ(), java.lang.Boolean.TRUE) != false) goto L21;
             */
            @Override // X.AbstractC570130MHo
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(X.C0MHC r13, java.lang.Object r14) {
                /*
                    r12 = this;
                    java.lang.String r0 = "flowContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    boolean r0 = r13 instanceof X.C0MHB
                    if (r0 == 0) goto L91
                    X.0MHB r13 = (X.C0MHB) r13
                    if (r13 == 0) goto L91
                    com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupItem r3 = r13.LJFF
                    r2 = 1
                    if (r3 == 0) goto L91
                    boolean r0 = r3.isLoraTemplate()
                    if (r0 != r2) goto L30
                    X.0MGb r0 = com.ss.android.ugc.aweme.im.sdk.chat.setting.ImShootTogetherSetting.LIZIZ()
                    X.0MGZ r0 = r0.LIZJ()
                    if (r0 == 0) goto L2e
                    java.lang.Boolean r1 = r0.LJ()
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L4c
                L2e:
                    if (r3 == 0) goto L91
                L30:
                    boolean r0 = r3.isGanTemplate()
                    if (r0 != r2) goto L91
                    X.0MGb r0 = com.ss.android.ugc.aweme.im.sdk.chat.setting.ImShootTogetherSetting.LIZIZ()
                    X.0MGZ r0 = r0.LIZJ()
                    if (r0 == 0) goto L91
                    java.lang.Boolean r1 = r0.LIZ()
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L91
                L4c:
                    X.0MGb r0 = com.ss.android.ugc.aweme.im.sdk.chat.setting.ImShootTogetherSetting.LIZIZ()
                    X.0MGZ r0 = r0.LIZJ()
                    if (r0 == 0) goto L73
                    java.lang.String r3 = r0.LIZLLL()
                    if (r3 == 0) goto L73
                    com.bytedance.dux.toast.DuxToastV2 r1 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
                    android.app.Activity r2 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()
                    java.lang.String r0 = "getValidTopActivity(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                    r4 = 0
                    r6 = 0
                    r10 = 252(0xfc, float:3.53E-43)
                    r5 = r4
                    r7 = r6
                    r8 = r4
                    r9 = r6
                    r11 = r4
                    com.bytedance.dux.toast.DuxToastV2.makeShowSystemToast$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                L73:
                    X.0MHr r2 = r12.LIZ
                    if (r2 == 0) goto L90
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag r0 = com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag.CHECK_CONFIG
                    java.lang.String r0 = r0.getValue()
                    r1.append(r0)
                    java.lang.String r0 = ", config off"
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.LIZIZ(r12, r0)
                L90:
                    return
                L91:
                    X.0MHr r0 = r12.LIZ
                    if (r0 == 0) goto L98
                    r0.LIZ(r12, r14)
                L98:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C569890MGq.LIZIZ(X.0MHC, java.lang.Object):void");
            }
        });
        LJ(new EnsureCameraServiceLoadFlowStep());
        LJ(new STResourceFlowStep(new C570210MHw(2, config.LIZ, 4)));
        LJ(new C0MHT());
        LJ(new STJoinApiFlowStep());
    }
}
