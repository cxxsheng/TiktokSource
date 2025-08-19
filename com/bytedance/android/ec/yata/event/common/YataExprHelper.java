package com.bytedance.android.ec.yata.event.common;

import X.C02GR;
import X.C2406171J1g;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.expr.IExprFunctionAbility;
import com.bytedance.android.ec.yata.common.expr.YataExprResult;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class YataExprHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static C2406171J1g LIZIZ(IYaTaInstance iYaTaInstance, List list, Map map) {
        Boolean boolLIZIZ;
        IExprFunctionAbility iExprFunctionAbilityLIZLLL = iYaTaInstance.LJIIJJI().LIZLLL();
        String message = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                YataExprResult yataExprResultEvaluate = iExprFunctionAbilityLIZLLL.evaluate((String) it.next(), map);
                if (yataExprResultEvaluate.LIZ) {
                    YaTaLog yaTaLog = YaTaLog.INSTANCE;
                    ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(yataExprResultEvaluate, 98);
                    Throwable th = yataExprResultEvaluate.LJ;
                    yaTaLog.getClass();
                    YaTaLog.LIZLLL("checkMatchNode", aLambdaS838S0100000_7, th);
                    Throwable th2 = yataExprResultEvaluate.LJ;
                    if (th2 != null) {
                        message = th2.getMessage();
                    }
                    return new C2406171J1g(true, message, false);
                }
                Object obj = yataExprResultEvaluate.LIZJ;
                if (obj != null) {
                    boolLIZIZ = C02GR.LIZIZ(obj);
                } else {
                    boolLIZIZ = null;
                }
                if (!Intrinsics.areEqual(boolLIZIZ, Boolean.TRUE)) {
                    return new C2406171J1g(false, null, false);
                }
            }
        }
        return new C2406171J1g(false, null, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[LOOP:0: B:5:0x0011->B:37:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2406171J1g LIZ(com.bytedance.android.ec.yata.common.biz.IYaTaInstance r12, X.C0E62 r13, java.util.List r14, java.util.Map r15) {
        /*
            com.bytedance.android.ec.yata.event.common.AbsYataEventCenter r0 = r12.LJIIJJI()
            com.bytedance.android.ec.yata.common.expr.IExprFunctionAbility r6 = r0.LIZLLL()
            r4 = 0
            r5 = 1
            r3 = 0
            if (r14 == 0) goto Lf7
            java.util.Iterator r11 = r14.iterator()
        L11:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto Lf7
            java.lang.Object r0 = r11.next()
            java.lang.String r0 = (java.lang.String) r0
            com.bytedance.android.ec.yata.common.expr.YataExprResult r9 = r6.evaluate(r0, r15)
            boolean r0 = r9.LIZ
            java.lang.String r8 = "checkFilter"
            if (r0 == 0) goto L96
            com.bytedance.android.ec.yata.common.error.YataErrorManager r6 = r12.LIZLLL()
            X.0E7l r2 = X.C363640E7j.LJI()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            X.0E5d r0 = r13.LJJI()
            if (r0 == 0) goto L94
            java.lang.String r0 = r0.LJIIJ()
        L3d:
            r1.append(r0)
            java.lang.String r0 = "_filter_expr_throwable"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LIZ(r0)
            X.C363340E6f.LIZ(r2, r13)
            r2.LJFF(r9)
            r2.LJIIIZ = r5
            java.lang.String r0 = "表达式执行异常"
            r2.LJIIJ = r0
            r6.LIZIZ(r2)
            com.bytedance.android.ec.yata.common.log.YaTaLog r2 = com.bytedance.android.ec.yata.common.log.YaTaLog.INSTANCE
            kotlin.jvm.internal.ALambdaS838S0100000_7 r1 = new kotlin.jvm.internal.ALambdaS838S0100000_7
            r0 = 96
            r1.<init>(r9, r0)
            java.lang.Throwable r0 = r9.LJ
            r2.getClass()
            com.bytedance.android.ec.yata.common.log.YaTaLog.LIZLLL(r8, r1, r0)
            X.1J1g r2 = new X.1J1g
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "filter表达式异常 errorExpr="
            r1.append(r0)
            java.lang.String r0 = r9.LIZLLL
            r1.append(r0)
            java.lang.String r0 = " errorMsg="
            r1.append(r0)
            java.lang.Throwable r0 = r9.LJ
            if (r0 == 0) goto L89
            java.lang.String r3 = r0.getMessage()
        L89:
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r5, r0, r4)
            return r2
        L94:
            r0 = r3
            goto L3d
        L96:
            java.lang.Object r0 = r9.LIZJ
            if (r0 == 0) goto Lf5
            java.lang.Boolean r7 = X.C02GR.LIZIZ(r0)
            if (r7 != 0) goto Le3
        La0:
            com.bytedance.android.ec.yata.common.error.YataErrorManager r2 = r12.LIZLLL()
            X.0E7l r1 = X.C363640E7j.LJII()
            java.lang.StringBuilder r10 = com.bytedance.memoryx.StringBuilderCache.get()
            X.0E5d r0 = r13.LJJI()
            if (r0 == 0) goto Lf3
            java.lang.String r0 = r0.LJIIJ()
        Lb6:
            r10.append(r0)
            java.lang.String r0 = "_filter_bool_not_matched"
            r10.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r10)
            r1.LIZ(r0)
            X.C363340E6f.LIZ(r1, r13)
            r1.LJFF(r9)
            r1.LJIIIZ = r5
            java.lang.String r0 = "表达式执行结果类型不匹配"
            r1.LJIIJ = r0
            r2.LIZIZ(r1)
            com.bytedance.android.ec.yata.common.log.YaTaLog r2 = com.bytedance.android.ec.yata.common.log.YaTaLog.INSTANCE
            kotlin.jvm.internal.ALambdaS838S0100000_7 r1 = new kotlin.jvm.internal.ALambdaS838S0100000_7
            r0 = 97
            r1.<init>(r9, r0)
            r2.getClass()
            com.bytedance.android.ec.yata.common.log.YaTaLog.LIZJ(r8, r1)
        Le3:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L11
            X.1J1g r0 = new X.1J1g
            r0.<init>(r4, r3, r4)
            return r0
        Lf3:
            r0 = r3
            goto Lb6
        Lf5:
            r7 = r3
            goto La0
        Lf7:
            X.1J1g r0 = new X.1J1g
            r0.<init>(r4, r3, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.yata.event.common.YataExprHelper.LIZ(com.bytedance.android.ec.yata.common.biz.IYaTaInstance, X.0E62, java.util.List, java.util.Map):X.1J1g");
    }
}
