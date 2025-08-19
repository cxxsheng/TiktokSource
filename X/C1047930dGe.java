package X;

/* renamed from: X.0dGe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047930dGe {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel r14) {
        /*
            java.lang.String r4 = ""
            if (r14 == 0) goto L3f
            java.util.Map<java.lang.String, java.lang.String> r1 = r14.k
            if (r1 == 0) goto L3f
            java.util.ArrayList r5 = new java.util.ArrayList
            int r0 = r1.size()
            r5.<init>(r0)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r1 = r0.iterator()
        L1b:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r1.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            r5.add(r0)
            goto L1b
        L2f:
            java.lang.String r6 = ","
            r7 = 0
            r9 = 0
            r12 = 62
            r8 = r7
            r10 = r7
            r11 = r7
            r13 = r7
            java.lang.String r2 = kotlin.collections.CollectionsKt.joinToString$default(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r2 != 0) goto L40
        L3f:
            r2 = r4
        L40:
            int r0 = r2.length()
            if (r0 == 0) goto L56
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            r0 = 44
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L56:
            if (r14 == 0) goto L79
            java.lang.Integer r3 = r14.l
        L5a:
            com.ss.android.ugc.aweme.cmtmanager.adapter.CommentManagerSortEnum r0 = com.ss.android.ugc.aweme.cmtmanager.adapter.CommentManagerSortEnum.CreateTimeDesc
            int r1 = r0.getValue()
            if (r3 == 0) goto L7b
            int r0 = r3.intValue()
            if (r0 != r1) goto L7b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            java.lang.String r0 = "latest"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L79:
            r3 = 0
            goto L5a
        L7b:
            com.ss.android.ugc.aweme.cmtmanager.adapter.CommentManagerSortEnum r0 = com.ss.android.ugc.aweme.cmtmanager.adapter.CommentManagerSortEnum.CreateTimeAsc
            int r1 = r0.getValue()
            if (r3 == 0) goto L9a
            int r0 = r3.intValue()
            if (r0 != r1) goto L9a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            java.lang.String r0 = "earliest"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L9a:
            com.ss.android.ugc.aweme.cmtmanager.adapter.CommentManagerSortEnum r0 = com.ss.android.ugc.aweme.cmtmanager.adapter.CommentManagerSortEnum.DiggDesc
            int r1 = r0.getValue()
            if (r3 == 0) goto Lb9
            int r0 = r3.intValue()
            if (r0 != r1) goto Lb9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            java.lang.String r0 = "like"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        Lb9:
            com.ss.android.ugc.aweme.cmtmanager.adapter.CommentManagerSortEnum r0 = com.ss.android.ugc.aweme.cmtmanager.adapter.CommentManagerSortEnum.OPINIONDesc
            int r1 = r0.getValue()
            if (r3 == 0) goto Ld8
            int r0 = r3.intValue()
            if (r0 != r1) goto Ld8
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            java.lang.String r0 = "opinion"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        Ld8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1047930dGe.LIZ(com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel):java.lang.String");
    }
}
