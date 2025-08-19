package X;

/* renamed from: X.0s94, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619830s94 {
    /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1619840s95 LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0s95 r2 = new X.0s95
            r2.<init>()
            X.0s94 r0 = com.bytedance.android.livesdk.dynamicstrategy.api.entity.DefaultResult__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.dynamicstrategy.api.entity.DefaultResult__ProtoDecoder.meta_result_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.LIZ = r0
        L23:
            X.17zR r1 = com.bytedance.android.livesdk.dynamicstrategy.api.entity.DefaultResult__ProtoDecoder.meta_default_int64
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L37
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LIZIZ = r0
        L37:
            X.17zR r1 = com.bytedance.android.livesdk.dynamicstrategy.api.entity.DefaultResult__ProtoDecoder.meta_default_float64
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Double r0 = (java.lang.Double) r0
            double r0 = r0.doubleValue()
            r2.LIZJ = r0
        L4b:
            X.17zR r1 = com.bytedance.android.livesdk.dynamicstrategy.api.entity.DefaultResult__ProtoDecoder.meta_default_string
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LIZLLL = r0
        L5b:
            X.17zR r1 = com.bytedance.android.livesdk.dynamicstrategy.api.entity.DefaultResult__ProtoDecoder.meta_default_bool
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6f
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.LJ = r0
        L6f:
            X.17zR r1 = com.bytedance.android.livesdk.dynamicstrategy.api.entity.DefaultResult__ProtoDecoder.meta_default_map
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Le8
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L7d:
            r2.LJFF = r0
        L7f:
            X.17zR r1 = com.bytedance.android.livesdk.dynamicstrategy.api.entity.DefaultResult__ProtoDecoder.meta_int64_array_val
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lde
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L8d:
            r2.LJI = r0
        L8f:
            X.17zR r1 = com.bytedance.android.livesdk.dynamicstrategy.api.entity.DefaultResult__ProtoDecoder.meta_string_array_val
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ld4
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L9d:
            r2.LJII = r0
        L9f:
            X.17zR r1 = com.bytedance.android.livesdk.dynamicstrategy.api.entity.DefaultResult__ProtoDecoder.meta_bool_array_val
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lca
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        Lad:
            r2.LJIIIIZZ = r0
        Laf:
            X.17zR r1 = com.bytedance.android.livesdk.dynamicstrategy.api.entity.DefaultResult__ProtoDecoder.meta_float64_array_val
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc0
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        Lbd:
            r2.LJIIIZ = r0
        Lbf:
            return r2
        Lc0:
            java.util.List<java.lang.Double> r0 = r2.LJIIIZ
            if (r0 != 0) goto Lbf
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto Lbd
        Lca:
            java.util.List<java.lang.Boolean> r0 = r2.LJIIIIZZ
            if (r0 != 0) goto Laf
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto Lad
        Ld4:
            java.util.List<java.lang.String> r0 = r2.LJII
            if (r0 != 0) goto L9f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L9d
        Lde:
            java.util.List<java.lang.Long> r0 = r2.LJI
            if (r0 != 0) goto L8f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L8d
        Le8:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.LJFF
            if (r0 != 0) goto L7f
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L7d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1619830s94.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.0s95");
    }
}
