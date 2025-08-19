package X;

/* renamed from: X.0nQY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438470nQY {
    /* JADX WARN: Removed duplicated region for block: B:41:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1438460nQX LIZ(com.google.gson.JsonObject r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "jsonObject"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "keep"
            com.google.gson.JsonElement r0 = r7.get(r0)
            if (r0 == 0) goto Le0
            com.google.gson.JsonArray r0 = r0.getAsJsonArray()
            if (r0 == 0) goto Le0
            kotlin.sequences.Sequence r1 = kotlin.collections.CollectionsKt.asSequence(r0)
            if (r1 == 0) goto Le0
            r0 = 1
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r0 = kotlin.jvm.internal.AFLambdaS381S0000000_23.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r0 = (kotlin.jvm.internal.AFLambdaS381S0000000_23) r0
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.map(r1, r0)
            if (r0 == 0) goto Le0
            java.util.Set r3 = kotlin.sequences.SequencesKt.toSet(r0)
            if (r3 == 0) goto Le0
        L31:
            java.lang.String r0 = "children"
            com.google.gson.JsonElement r0 = r7.get(r0)
            if (r0 == 0) goto Lda
            com.google.gson.JsonObject r4 = r0.getAsJsonObject()
            if (r4 == 0) goto Lda
            java.util.Set r1 = r4.keySet()
            java.lang.String r0 = "this@shallowToMap.keySet()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            kotlin.sequences.Sequence r2 = kotlin.collections.CollectionsKt.asSequence(r1)
            kotlin.jvm.internal.ALambdaS914S0100000_30 r1 = new kotlin.jvm.internal.ALambdaS914S0100000_30
            r0 = 2
            r1.<init>(r4, r0)
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.map(r2, r1)
            java.util.Map r2 = kotlin.collections.MapsKt.toMap(r0)
            if (r2 == 0) goto Lda
        L5c:
            r0 = 4
            X.0nQZ[] r5 = new X.AbstractC1438480nQZ[r0]
            java.lang.String r0 = "length"
            com.google.gson.JsonElement r0 = r7.get(r0)
            r4 = 0
            if (r0 == 0) goto Ld8
            int r0 = r0.getAsInt()
            X.0nQc r1 = new X.0nQc
            r1.<init>(r0)
        L71:
            r0 = 0
            r5[r0] = r1
            java.lang.String r0 = "config"
            com.google.gson.JsonElement r0 = r7.get(r0)
            if (r0 == 0) goto Ld6
            java.lang.String r0 = r0.getAsString()
            if (r0 == 0) goto Ld6
            X.0nQd r1 = new X.0nQd
            r1.<init>(r0)
        L87:
            r0 = 1
            r5[r0] = r1
            java.lang.String r0 = "map_keys"
            com.google.gson.JsonElement r0 = r7.get(r0)
            if (r0 == 0) goto Ld4
            com.google.gson.JsonObject r6 = r0.getAsJsonObject()
            if (r6 == 0) goto Ld4
            X.0nQa r1 = new X.0nQa
            java.lang.String r0 = "__map_key"
            X.0nQX r0 = LIZ(r6, r0)
            r1.<init>(r0)
        La3:
            r0 = 2
            r5[r0] = r1
            java.lang.String r0 = "map_values"
            com.google.gson.JsonElement r0 = r7.get(r0)
            if (r0 == 0) goto Lbf
            com.google.gson.JsonObject r1 = r0.getAsJsonObject()
            if (r1 == 0) goto Lbf
            X.0nQb r4 = new X.0nQb
            java.lang.String r0 = "__map_value"
            X.0nQX r0 = LIZ(r1, r0)
            r4.<init>(r0)
        Lbf:
            r0 = 3
            r5[r0] = r4
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.sequenceOf(r5)
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.filterNotNull(r0)
            java.util.Set r1 = kotlin.sequences.SequencesKt.toSet(r0)
            X.0nQX r0 = new X.0nQX
            r0.<init>(r8, r3, r2, r1)
            return r0
        Ld4:
            r1 = r4
            goto La3
        Ld6:
            r1 = r4
            goto L87
        Ld8:
            r1 = r4
            goto L71
        Lda:
            java.util.Map r2 = kotlin.collections.MapsKt.emptyMap()
            goto L5c
        Le0:
            java.util.Set r3 = kotlin.collections.SetsKt__SetsKt.emptySet()
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1438470nQY.LIZ(com.google.gson.JsonObject, java.lang.String):X.0nQX");
    }
}
