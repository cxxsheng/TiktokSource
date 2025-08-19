package X;

import com.bytedance.lighten.core.executor.ExecutorSupplierConfig;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoExecutorOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoExecutorPriorityOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoThreadPoolConfigOpt;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoThreadSetPriorityOpt;
import kotlin.Lazy;

/* renamed from: X.1IV6, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IV6 {
    public static ExecutorSupplierConfig LIZ() {
        C1IV7 c1iv7 = new C1IV7(Runtime.getRuntime().availableProcessors());
        c1iv7.LIZ = true;
        if (((Boolean) ABFrescoThreadSetPriorityOpt.LIZ.getValue()).booleanValue()) {
            c1iv7.LJIIJJI = true;
        }
        Lazy lazy = ABFrescoExecutorPriorityOpt.LIZ;
        if (((Number) lazy.getValue()).intValue() != 0) {
            c1iv7.LJII = new ExecutorSupplierConfig.ExecutorTransformer() { // from class: X.14uh
                /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
                @Override // com.bytedance.lighten.core.executor.ExecutorSupplierConfig.ExecutorTransformer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.util.concurrent.Executor LIZ(java.util.concurrent.Executor r8, com.bytedance.lighten.core.executor.ExecutorSupplierConfig.ExecutorTransformer.ExecutorType r9) {
                    /*
                        r7 = this;
                        java.lang.String r0 = "executor"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        java.lang.String r0 = "type"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        boolean r0 = r8 instanceof java.util.concurrent.ThreadPoolExecutor
                        if (r0 == 0) goto L4e
                        com.ss.android.ugc.bytex.pthread.base.convergence.executor.ThreadPoolService r6 = com.ss.android.ugc.bytex.pthread.base.convergence.executor.ThreadPoolService.INSTANCE
                        java.util.concurrent.ThreadPoolExecutor r8 = (java.util.concurrent.ThreadPoolExecutor) r8
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.image.experiment.ABFrescoExecutorPriorityOpt.LIZ
                        int[] r1 = X.C20458514ui.LIZ
                        int r0 = r9.ordinal()
                        r1 = r1[r0]
                        r5 = 3
                        r4 = 4
                        r3 = 1
                        if (r1 == r3) goto L5e
                        r0 = 2
                        if (r1 == r0) goto L59
                        if (r1 == r5) goto L54
                        if (r1 != r4) goto L52
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
                    L2c:
                        if (r0 == 0) goto L52
                        int r2 = r0.intValue()
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.image.experiment.ABFrescoExecutorPriorityOpt.LIZ
                        java.lang.Object r0 = r0.getValue()
                        java.lang.Number r0 = (java.lang.Number) r0
                        int r1 = r0.intValue()
                        int r0 = r2 * 4
                        int r1 = r1 >> r0
                        r0 = r1 & 15
                        if (r0 == r3) goto L4b
                        if (r0 == r5) goto L4f
                        if (r0 != r4) goto L52
                        r3 = 16
                    L4b:
                        r6.transformExecutor(r8, r3)
                    L4e:
                        return r8
                    L4f:
                        r3 = 11
                        goto L4b
                    L52:
                        r3 = 6
                        goto L4b
                    L54:
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                        goto L2c
                    L59:
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                        goto L2c
                    L5e:
                        r0 = 0
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                        goto L2c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20458414uh.LIZ(java.util.concurrent.Executor, com.bytedance.lighten.core.executor.ExecutorSupplierConfig$ExecutorTransformer$ExecutorType):java.util.concurrent.Executor");
                }
            };
        }
        Lazy lazy2 = ABFrescoExecutorOpt.LIZ;
        if (((Number) lazy2.getValue()).intValue() == 1) {
            c1iv7.LIZIZ = false;
            c1iv7.LJ = -2;
        } else if (((Number) lazy2.getValue()).intValue() == 2) {
            c1iv7.LIZIZ = true;
            c1iv7.LJ = -2;
        } else if (ABFrescoThreadPoolConfigOpt.LIZ().LIZLLL()) {
            c1iv7.LIZIZ = false;
            c1iv7.LIZLLL = ABFrescoThreadPoolConfigOpt.LIZ().LJ();
            c1iv7.LJ = ABFrescoThreadPoolConfigOpt.LIZ().LIZIZ();
            c1iv7.LJFF = ABFrescoThreadPoolConfigOpt.LIZ().LIZ();
            c1iv7.LJI = ABFrescoThreadPoolConfigOpt.LIZ().LJI();
            c1iv7.LJIIIIZZ = ABFrescoThreadPoolConfigOpt.LIZ().LJFF();
            c1iv7.LJIIIZ = ABFrescoThreadPoolConfigOpt.LIZ().LIZJ();
            c1iv7.LJIIJ = ABFrescoThreadPoolConfigOpt.LIZ().LJII();
        } else if (((Number) lazy.getValue()).intValue() == 0) {
            return null;
        }
        return new ExecutorSupplierConfig(c1iv7);
    }
}
