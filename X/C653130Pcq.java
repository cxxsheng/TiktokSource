package X;

/* renamed from: X.0Pcq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653130Pcq extends AbstractC653140Pcr {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.InterfaceC653150Pcs<?> r6) {
        /*
            r5 = this;
            java.lang.String r0 = "handler"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.HashSet<X.0Pcs<?>> r0 = r5.LIZJ
            r0.add(r6)
            X.0Pct r0 = X.InterfaceC653150Pcs.LIZ
            r0.getClass()
            r3 = 0
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> L5c
            java.lang.reflect.Type r1 = r0.getGenericSuperclass()     // Catch: java.lang.Exception -> L5c
            boolean r0 = r1 instanceof java.lang.reflect.ParameterizedType     // Catch: java.lang.Exception -> L5c
            if (r0 == 0) goto L5a
            java.lang.reflect.ParameterizedType r1 = (java.lang.reflect.ParameterizedType) r1     // Catch: java.lang.Exception -> L5c
            if (r1 == 0) goto L5a
            java.lang.reflect.Type[] r0 = r1.getActualTypeArguments()     // Catch: java.lang.Exception -> L5c
            if (r0 == 0) goto L5a
            java.lang.Object r2 = kotlin.collections.ArraysKt.firstOrNull(r0)     // Catch: java.lang.Exception -> L5c
            java.lang.reflect.Type r2 = (java.lang.reflect.Type) r2     // Catch: java.lang.Exception -> L5c
        L2c:
            boolean r0 = r2 instanceof java.lang.Class     // Catch: java.lang.Exception -> L5c
            if (r0 == 0) goto L34
            java.lang.Class r2 = (java.lang.Class) r2     // Catch: java.lang.Exception -> L5c
            if (r2 != 0) goto L69
        L34:
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> L5c
            java.lang.reflect.Type[] r0 = r0.getGenericInterfaces()     // Catch: java.lang.Exception -> L5c
            r2 = 0
            r1 = r0[r2]     // Catch: java.lang.Exception -> L5c
            boolean r0 = r1 instanceof java.lang.reflect.ParameterizedType     // Catch: java.lang.Exception -> L5c
            if (r0 == 0) goto L58
            java.lang.reflect.ParameterizedType r1 = (java.lang.reflect.ParameterizedType) r1     // Catch: java.lang.Exception -> L5c
            if (r1 == 0) goto L58
            java.lang.reflect.Type[] r0 = r1.getActualTypeArguments()     // Catch: java.lang.Exception -> L5c
            if (r0 == 0) goto L58
            r2 = r0[r2]     // Catch: java.lang.Exception -> L5c
        L4f:
            boolean r0 = r2 instanceof java.lang.Class     // Catch: java.lang.Exception -> L5c
            if (r0 == 0) goto L80
            java.lang.Class r2 = (java.lang.Class) r2     // Catch: java.lang.Exception -> L5c
            if (r2 == 0) goto L80
            goto L69
        L58:
            r2 = r3
            goto L4f
        L5a:
            r2 = r3
            goto L2c
        L5c:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.sol.con2.act74"
            java.lang.String r2 = "gactty"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto L80
        L69:
            java.util.HashMap<java.lang.Class<? extends X.0Pcp>, java.util.ArrayList<X.0Pcs<? extends X.0Pcp>>> r0 = r5.LIZIZ
            java.lang.Object r1 = r0.get(r2)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            if (r1 != 0) goto L78
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L78:
            r1.add(r6)
            java.util.HashMap<java.lang.Class<? extends X.0Pcp>, java.util.ArrayList<X.0Pcs<? extends X.0Pcp>>> r0 = r5.LIZIZ
            r0.put(r2, r1)
        L80:
            boolean r0 = r6 instanceof com.bytedance.android.live.soloktv.controller.MultiActionHandler
            if (r0 == 0) goto Lb9
            r0 = r6
            com.bytedance.android.live.soloktv.controller.MultiActionHandler r0 = (com.bytedance.android.live.soloktv.controller.MultiActionHandler) r0
            java.util.List r0 = r0.declareAction()
            if (r0 == 0) goto Lb9
            java.util.Iterator r3 = r0.iterator()
        L91:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lb9
            java.lang.Object r2 = r3.next()
            boolean r0 = r2 instanceof java.lang.Class
            if (r0 == 0) goto L91
            if (r2 == 0) goto L91
            java.util.HashMap<java.lang.Class<? extends X.0Pcp>, java.util.ArrayList<X.0Pcs<? extends X.0Pcp>>> r0 = r5.LIZIZ
            java.lang.Object r1 = r0.get(r2)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            if (r1 != 0) goto Lb0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        Lb0:
            r1.add(r6)
            java.util.HashMap<java.lang.Class<? extends X.0Pcp>, java.util.ArrayList<X.0Pcs<? extends X.0Pcp>>> r0 = r5.LIZIZ
            r0.put(r2, r1)
            goto L91
        Lb9:
            boolean r0 = r6 instanceof com.bytedance.android.live.soloktv.controller.AbsSingActionHandler
            if (r0 == 0) goto Lc6
            r0 = r6
            com.bytedance.android.live.soloktv.controller.AbsSingActionHandler r0 = (com.bytedance.android.live.soloktv.controller.AbsSingActionHandler) r0
            r0.setActionController(r5)
            r0.initFuntionView()
        Lc6:
            boolean r0 = r6 instanceof com.bytedance.android.live.soloktv.controller.AbsMultiSingActionHandler
            if (r0 == 0) goto Ld2
            com.bytedance.android.live.soloktv.controller.AbsMultiSingActionHandler r6 = (com.bytedance.android.live.soloktv.controller.AbsMultiSingActionHandler) r6
            r6.setActionController(r5)
            r6.initFuntionView()
        Ld2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C653130Pcq.LIZIZ(X.0Pcs):void");
    }
}
