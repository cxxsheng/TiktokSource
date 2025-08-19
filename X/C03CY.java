package X;

/* renamed from: X.03CY, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03CY {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(int r6, com.ss.android.ugc.aweme.profile.model.User r7) {
        /*
            java.lang.String r0 = "user"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct r0 = r7.getProfileTabInfoStruct()
            r4 = 0
            if (r0 == 0) goto L13
            int r0 = r0.getProfileLandingTab()
            if (r0 == 0) goto L13
            r6 = r0
        L13:
            r3 = 29
            if (r6 == r3) goto L34
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.MyProfileLandingBlockMapSettings.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.experiment.MyProfileTabBlockConfig r0 = (com.ss.android.ugc.aweme.experiment.MyProfileTabBlockConfig) r0
            java.util.Map r1 = r0.getTabBlackList()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r1.get(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L33
            boolean r4 = r0.booleanValue()
        L33:
            return r4
        L34:
            com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct r0 = r7.getProfileTabInfoStruct()
            if (r0 == 0) goto L98
            java.util.List r0 = r0.getProfileTabList()
            if (r0 == 0) goto L98
            java.util.Iterator r2 = r0.iterator()
        L44:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L96
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r0 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r0
            int r0 = r0.getId()
            if (r0 != r3) goto L44
        L57:
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r1 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r1
            if (r1 == 0) goto L98
            java.lang.String r2 = r1.getTabComponentType()
            if (r2 == 0) goto L98
        L61:
            java.lang.String r0 = ","
            java.lang.String[] r3 = new java.lang.String[]{r0}
            r6 = 6
            r7 = 0
            r5 = r4
            java.util.List r0 = kotlin.text.StringsKt.split$default(r2, r3, r4, r5, r6, r7)
            java.util.Iterator r2 = r0.iterator()
        L72:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r1 = r2.next()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.MyProfileLandingBlockMapSettings.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.experiment.MyProfileTabBlockConfig r0 = (com.ss.android.ugc.aweme.experiment.MyProfileTabBlockConfig) r0
            java.util.Map r0 = r0.getServiceTabBlockMap()
            java.lang.Object r1 = r0.get(r1)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L72
            r4 = 1
            return r4
        L96:
            r1 = 0
            goto L57
        L98:
            java.lang.String r2 = ""
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C03CY.LIZ(int, com.ss.android.ugc.aweme.profile.model.User):boolean");
    }
}
