package X;

/* renamed from: X.0Apy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279070Apy {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.livelite.feed.LiveFeedDynamic LIZ(java.lang.String r11, java.lang.String r12, com.bytedance.android.livelite.feed.LiveFeedType r13) {
        /*
            java.lang.String r0 = "liveFeedType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            X.0ArX r0 = X.InterfaceC279100Aq1.LIZ
            r0.getClass()
            X.0Apz r3 = X.C280040ArX.LJ
            r3.getClass()
            kotlin.Lazy r0 = com.bytedance.android.livelite.settings.LiveLiteSettings.LIZJ
            java.lang.Object r2 = r0.getValue()
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            java.lang.String r1 = r3.LIZ
            java.lang.String r0 = r3.LIZIZ
            java.lang.String r1 = r2.optString(r1, r0)
            java.lang.String r0 = "optString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.0Arb<com.bytedance.android.livelite.feed.LiveFeedDynamicConfig> r0 = X.C280040ArX.LJFF
            java.lang.Object r4 = r0.LIZ()
            com.bytedance.android.livelite.feed.LiveFeedDynamicConfig r4 = (com.bytedance.android.livelite.feed.LiveFeedDynamicConfig) r4
            int[] r2 = X.C279060Apx.LIZ
            int r0 = r13.ordinal()
            r3 = r2[r0]
            r0 = 1
            r2 = 2
            r13 = 0
            if (r3 == r0) goto Lce
            if (r3 == r2) goto Lc6
            r0 = 3
            if (r3 != r0) goto Le1
            if (r4 == 0) goto Le7
            java.util.List r5 = r4.getDynamicDrawer()
        L44:
            if (r5 == 0) goto Le7
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto Le7
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            r3.append(r11)
            r0 = 45
            r3.append(r0)
            r3.append(r12)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            java.util.Iterator r7 = r5.iterator()
        L63:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Ld6
            java.lang.Object r3 = r7.next()
            com.bytedance.android.livelite.feed.LiveFeedDynamic r3 = (com.bytedance.android.livelite.feed.LiveFeedDynamic) r3
            java.lang.String r8 = r3.getEnterSource()
            if (r8 == 0) goto L63
            boolean r0 = android.text.TextUtils.equals(r8, r4)
            if (r0 != 0) goto L99
            java.lang.String r9 = "*"
            java.lang.String r10 = ""
            r11 = 0
            r12 = 4
            java.lang.String r6 = kotlin.text.StringsKt.replace$default(r8, r9, r10, r11, r12, r13)
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L99
            java.lang.String r5 = "*"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r8, r5, r11, r2, r13)
            if (r0 == 0) goto La6
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r4, r6, r11, r2, r13)
            if (r0 == 0) goto La6
        L99:
            java.lang.String r0 = r3.getLiveFeedUrl()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto Ld6
            com.bytedance.android.livelite.feed.LiveFeedType r0 = com.bytedance.android.livelite.feed.LiveFeedType.OUT_FLOW
            return r3
        La6:
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r8, r5, r11, r2, r13)
            if (r0 == 0) goto Lb3
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r4, r6, r11, r2, r13)
            if (r0 == 0) goto Lb3
            goto L99
        Lb3:
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r8, r5, r11, r2, r13)
            if (r0 == 0) goto L63
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r8, r5, r11, r2, r13)
            if (r0 == 0) goto L63
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r6, r11, r2, r13)
            if (r0 == 0) goto L63
            goto L99
        Lc6:
            if (r4 == 0) goto Le7
            java.util.List r5 = r4.getDynamicInnerFlow()
            goto L44
        Lce:
            if (r4 == 0) goto Le7
            java.util.List r5 = r4.getDynamicOutFlow()
            goto L44
        Ld6:
            com.bytedance.android.livelite.feed.LiveFeedType r0 = com.bytedance.android.livelite.feed.LiveFeedType.OUT_FLOW
            com.bytedance.android.livelite.feed.LiveFeedDynamic r3 = new com.bytedance.android.livelite.feed.LiveFeedDynamic
            java.lang.String r2 = ""
            r0 = 1
            r3.<init>(r2, r1, r0)
            return r3
        Le1:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        Le7:
            com.bytedance.android.livelite.feed.LiveFeedType r0 = com.bytedance.android.livelite.feed.LiveFeedType.OUT_FLOW
            com.bytedance.android.livelite.feed.LiveFeedDynamic r3 = new com.bytedance.android.livelite.feed.LiveFeedDynamic
            java.lang.String r2 = ""
            r0 = 1
            r3.<init>(r2, r1, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C279070Apy.LIZ(java.lang.String, java.lang.String, com.bytedance.android.livelite.feed.LiveFeedType):com.bytedance.android.livelite.feed.LiveFeedDynamic");
    }
}
