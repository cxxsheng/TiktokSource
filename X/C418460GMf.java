package X;

/* renamed from: X.0GMf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418460GMf {
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b6 A[PHI: r5
      0x00b6: PHI (r5v1 java.lang.Integer) = (r5v0 java.lang.Integer), (r5v3 java.lang.Integer) binds: [B:30:0x00b2, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData LIZ(com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult r18) {
        /*
            r6 = 0
            if (r18 == 0) goto Lb9
            java.lang.String r0 = r18.getPath()
        L7:
            int[] r4 = X.C540660L2f.LIZLLL(r0)
            r1 = 1
            if (r4 == 0) goto Lb1
            r0 = 0
            java.lang.Integer r0 = kotlin.collections.ArraysKt.getOrNull(r4, r0)
            if (r0 == 0) goto Lb1
            int r0 = r0.intValue()
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L21:
            java.lang.Integer r0 = kotlin.collections.ArraysKt.getOrNull(r4, r1)
            if (r0 == 0) goto Lb6
            int r0 = r0.intValue()
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L33:
            if (r18 == 0) goto Lac
            java.lang.Integer r2 = r18.getRotation()
            if (r2 == 0) goto Lac
            int r1 = r2.intValue()
            r0 = 90
            if (r1 == r0) goto L4b
            int r1 = r2.intValue()
            r0 = 270(0x10e, float:3.78E-43)
            if (r1 != r0) goto Lac
        L4b:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r5)
        L4f:
            java.lang.Object r15 = r0.getFirst()
            java.lang.Integer r15 = (java.lang.Integer) r15
            java.lang.Object r1 = r0.getSecond()
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "buildFromCheckResult "
            r2.append(r0)
            r2.append(r4)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "FusionToolsPage"
            X.C417920GKd.LJI(r0, r2)
            if (r18 == 0) goto Lab
            java.lang.String r7 = r18.getPath()
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData$Type r0 = com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData.Type.IMAGE
            java.lang.String r14 = r0.getValue()
            java.lang.String r8 = r18.getContentUri()
            if (r8 != 0) goto L84
            java.lang.String r8 = ""
        L84:
            java.lang.Long r9 = r18.getContentId()
            java.lang.Integer r0 = r18.getFaceCount()
            int r0 = r0.intValue()
            java.lang.Integer r11 = r18.getPetCount()
            java.lang.Integer r12 = r18.getAge()
            java.lang.Integer r13 = r18.getGender()
            com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData r6 = new com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            r17 = 0
            r16 = r1
            r18 = r17
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
        Lab:
            return r6
        Lac:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r5, r3)
            goto L4f
        Lb1:
            r5 = r6
            if (r4 == 0) goto Lb6
            goto L21
        Lb6:
            r3 = r6
            goto L33
        Lb9:
            r0 = r6
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C418460GMf.LIZ(com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult):com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData");
    }
}
