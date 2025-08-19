package X;

/* renamed from: X.0frR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147620frR {
    /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C140Z LIZ(android.content.Context r6) {
        /*
            boolean r0 = r6 instanceof androidx.fragment.app.FragmentActivity
            r3 = 0
            if (r0 == 0) goto L5c
            androidx.fragment.app.FragmentActivity r6 = (androidx.fragment.app.FragmentActivity) r6
        L7:
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            if (r0 == 0) goto Lb1
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r5 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r5 == 0) goto L5a
            java.lang.String r1 = r5.currentShowTab()
        L15:
            java.lang.String r0 = "homepage_home"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r4 = "getFragments(...)"
            r2 = 1
            if (r0 == 0) goto L78
            com.ss.android.ugc.aweme.ability.IMFPageAbility$Companion r0 = com.ss.android.ugc.aweme.ability.IMFPageAbility.LLZ
            r0.getClass()
            androidx.fragment.app.Fragment r1 = com.ss.android.ugc.aweme.ability.IMFPageAbility.Companion.LIZ(r6)
            boolean r0 = r1 instanceof X.C140Z
            if (r0 == 0) goto L31
            r3 = r1
        L2e:
            X.140Z r3 = (X.C140Z) r3
            return r3
        L31:
            if (r1 == 0) goto L2e
            boolean r0 = r1.isAdded()
            if (r0 != r2) goto L2e
            androidx.fragment.app.FragmentManager r0 = r1.getChildFragmentManager()
            java.util.List r0 = r0.getFragments()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            java.util.Iterator r2 = r0.iterator()
        L48:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r1 = r2.next()
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            boolean r0 = r1 instanceof X.C140Z
            if (r0 == 0) goto L48
            r3 = r1
            goto L48
        L5a:
            r1 = r3
            goto L15
        L5c:
            boolean r0 = r6 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L76
            android.content.ContextWrapper r6 = (android.content.ContextWrapper) r6
            android.content.Context r0 = r6.getBaseContext()
            boolean r0 = r0 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L76
            android.content.Context r6 = r6.getBaseContext()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
            androidx.fragment.app.FragmentActivity r6 = (androidx.fragment.app.FragmentActivity) r6
            goto L7
        L76:
            r6 = r3
            goto L7
        L78:
            if (r5 == 0) goto L85
            androidx.fragment.app.Fragment r1 = r5.getCurrentFragment()
        L7e:
            boolean r0 = r1 instanceof X.C140Z
            if (r0 == 0) goto L87
            X.140Z r1 = (X.C140Z) r1
            return r1
        L85:
            r1 = r3
            goto L7e
        L87:
            if (r1 == 0) goto Lb1
            boolean r0 = r1.isAdded()
            if (r0 != r2) goto Lb1
            androidx.fragment.app.FragmentManager r0 = r1.getChildFragmentManager()
            java.util.List r0 = r0.getFragments()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            java.util.Iterator r2 = r0.iterator()
        L9e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lb1
            java.lang.Object r1 = r2.next()
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            boolean r0 = r1 instanceof X.C140Z
            if (r0 == 0) goto L9e
            X.140Z r1 = (X.C140Z) r1
            return r1
        Lb1:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1147620frR.LIZ(android.content.Context):X.140Z");
    }
}
