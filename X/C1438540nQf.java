package X;

/* renamed from: X.0nQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438540nQf {
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1438550nQg LIZ(com.google.gson.JsonObject r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "jsonObject"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "keep"
            com.google.gson.JsonElement r0 = r7.get(r0)
            if (r0 == 0) goto Le2
            com.google.gson.JsonArray r0 = r0.getAsJsonArray()
            if (r0 == 0) goto Le2
            kotlin.sequences.Sequence r1 = kotlin.collections.CollectionsKt.asSequence(r0)
            if (r1 == 0) goto Le2
            r0 = 11
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r0 = kotlin.jvm.internal.AFLambdaS381S0000000_23.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r0 = (kotlin.jvm.internal.AFLambdaS381S0000000_23) r0
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.map(r1, r0)
            if (r0 == 0) goto Le2
            java.util.Set r3 = kotlin.sequences.SequencesKt.toSet(r0)
            if (r3 == 0) goto Le2
        L32:
            java.lang.String r0 = "children"
            com.google.gson.JsonElement r0 = r7.get(r0)
            if (r0 == 0) goto Ldc
            com.google.gson.JsonObject r4 = r0.getAsJsonObject()
            if (r4 == 0) goto Ldc
            java.util.Set r1 = r4.keySet()
            java.lang.String r0 = "keySet(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            kotlin.sequences.Sequence r2 = kotlin.collections.CollectionsKt.asSequence(r1)
            kotlin.jvm.internal.ALambdaS914S0100000_30 r1 = new kotlin.jvm.internal.ALambdaS914S0100000_30
            r0 = 770(0x302, float:1.079E-42)
            r1.<init>(r4, r0)
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.map(r2, r1)
            java.util.Map r2 = kotlin.collections.MapsKt.toMap(r0)
            if (r2 == 0) goto Ldc
        L5e:
            r0 = 4
            X.0nQh[] r5 = new X.AbstractC1438560nQh[r0]
            java.lang.String r0 = "length"
            com.google.gson.JsonElement r0 = r7.get(r0)
            r4 = 0
            if (r0 == 0) goto Lda
            int r0 = r0.getAsInt()
            X.0nQk r1 = new X.0nQk
            r1.<init>(r0)
        L73:
            r0 = 0
            r5[r0] = r1
            java.lang.String r0 = "config"
            com.google.gson.JsonElement r0 = r7.get(r0)
            if (r0 == 0) goto Ld8
            java.lang.String r0 = r0.getAsString()
            if (r0 == 0) goto Ld8
            X.0nQl r1 = new X.0nQl
            r1.<init>(r0)
        L89:
            r0 = 1
            r5[r0] = r1
            java.lang.String r0 = "map_keys"
            com.google.gson.JsonElement r0 = r7.get(r0)
            if (r0 == 0) goto Ld6
            com.google.gson.JsonObject r6 = r0.getAsJsonObject()
            if (r6 == 0) goto Ld6
            X.0nQi r1 = new X.0nQi
            java.lang.String r0 = "__map_key"
            X.0nQg r0 = LIZ(r6, r0)
            r1.<init>(r0)
        La5:
            r0 = 2
            r5[r0] = r1
            java.lang.String r0 = "map_values"
            com.google.gson.JsonElement r0 = r7.get(r0)
            if (r0 == 0) goto Lc1
            com.google.gson.JsonObject r1 = r0.getAsJsonObject()
            if (r1 == 0) goto Lc1
            X.0nQj r4 = new X.0nQj
            java.lang.String r0 = "__map_value"
            X.0nQg r0 = LIZ(r1, r0)
            r4.<init>(r0)
        Lc1:
            r0 = 3
            r5[r0] = r4
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.sequenceOf(r5)
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.filterNotNull(r0)
            java.util.Set r1 = kotlin.sequences.SequencesKt.toSet(r0)
            X.0nQg r0 = new X.0nQg
            r0.<init>(r8, r3, r2, r1)
            return r0
        Ld6:
            r1 = r4
            goto La5
        Ld8:
            r1 = r4
            goto L89
        Lda:
            r1 = r4
            goto L73
        Ldc:
            java.util.Map r2 = kotlin.collections.MapsKt.emptyMap()
            goto L5e
        Le2:
            java.util.Set r3 = kotlin.collections.SetsKt__SetsKt.emptySet()
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1438540nQf.LIZ(com.google.gson.JsonObject, java.lang.String):X.0nQg");
    }
}
