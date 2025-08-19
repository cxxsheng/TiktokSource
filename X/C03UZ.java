package X;

/* renamed from: X.03UZ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03UZ {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C8213032q LIZ(androidx.fragment.app.Fragment r6) {
        /*
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r6)
            java.lang.Class<X.032q> r0 = X.C8213032q.class
            androidx.lifecycle.ViewModel r5 = r1.get(r0)
            X.032q r5 = (X.C8213032q) r5
            android.os.Bundle r1 = r6.getArguments()
            r5.getClass()
            if (r1 == 0) goto La2
            java.lang.String r0 = "topic_inflow_bottom_bar_config"
            java.lang.String r1 = r1.getString(r0)
            if (r1 == 0) goto L9f
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 != 0) goto L53
            java.lang.Class<com.ss.android.ugc.aweme.discover.model.global.InflowTopicBottomBarSchemaConfig> r0 = com.ss.android.ugc.aweme.discover.model.global.InflowTopicBottomBarSchemaConfig.class
            java.lang.Object r1 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L32
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L32
            goto L45
        L32:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.top6.f.inf6.TopicInFlowBottomBarConfigViewModel"
            java.lang.String r0 = "incon"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L45:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r0 == 0) goto L4d
            com.bytedance.ies.ugc.aweme.category.utils.LogLevel r0 = com.bytedance.ies.ugc.aweme.category.utils.LogLevel.VERBOSE
        L4d:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L54
        L53:
            r1 = 0
        L54:
            com.ss.android.ugc.aweme.discover.model.global.InflowTopicBottomBarSchemaConfig r1 = (com.ss.android.ugc.aweme.discover.model.global.InflowTopicBottomBarSchemaConfig) r1
            if (r1 == 0) goto L9f
            java.lang.String r0 = r1.LIZIZ()
            if (r0 == 0) goto L9f
            org.json.JSONObject r0 = com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt.LJJIIJZLJL(r0)
            if (r0 == 0) goto L9f
            java.lang.Iterable r0 = com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt.LJII(r0)
            java.util.Map r1 = kotlin.collections.MapsKt.toMap(r0)
            if (r1 == 0) goto L9f
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            int r0 = r1.size()
            int r0 = kotlin.collections.MapsKt.mapCapacity(r0)
            r3.<init>(r0)
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L83:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.put(r1, r0)
            goto L83
        L9f:
            kotlin.collections.MapsKt.emptyMap()
        La2:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C03UZ.LIZ(androidx.fragment.app.Fragment):X.032q");
    }
}
