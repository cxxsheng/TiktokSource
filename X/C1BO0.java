package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BO0, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BO0 extends AbstractC2208801BQd {
    public final String LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BO0(String tabId) {
        super("home_page_refresh");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZIZ = tabId;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // X.AbstractC2208801BQd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(android.content.Context r6) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.experiment.BottomTabHomeTabRefreshOptExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0XXf r0 = (X.C854480XXf) r0
            int r0 = r0.LIZIZ()
            r4 = 0
            r3 = 1
            if (r0 != r3) goto L78
            r0 = 1
        L16:
            r2 = 0
            if (r0 != 0) goto L23
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.tab.ab.HpBottomBarRefreshGestureExp.LIZ
            java.lang.String r0 = r5.LIZIZ
            boolean r0 = com.ss.android.ugc.aweme.homepage.tab.ab.HpBottomBarRefreshGestureExp.LIZIZ(r0)
            if (r0 == 0) goto L3c
        L23:
            java.lang.String r0 = "press_button_icon"
            X.C0XXV.LIZ = r0
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r1 == 0) goto L33
            java.lang.String r0 = r5.LIZIZ
            android.view.View r2 = r1.getTabView(r0)
        L33:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.homepage.ui.view.MainTab
            if (r0 == 0) goto L3c
            if (r2 == 0) goto L3c
            r2.performClick()
        L3c:
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r1 == 0) goto L4d
            java.lang.String r0 = r5.LIZIZ
            android.view.View r0 = r1.getTabView(r0)
            if (r0 == 0) goto L4d
            r0.performHapticFeedback(r4)
        L4d:
            android.app.Activity r1 = X.C0WV8.LIZ(r6)
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L77
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto L77
            X.0M0g r0 = X.AbstractC21647719h2.w
            r0.getClass()
            X.19h2 r2 = X.C565630M0g.LIZ(r1)
            com.google.common.collect.HashBiMap<java.lang.String, java.lang.String> r0 = X.C2208711BPu.LIZ
            java.lang.String r0 = r5.LIZIZ
            java.lang.String r1 = X.C2208711BPu.LIZJ(r0)
            r2.getClass()
            java.lang.String r0 = "bottomTabName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<java.lang.String> r0 = r2.f
            r0.setValue(r1)
        L77:
            return r3
        L78:
            r0 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BO0.LIZIZ(android.content.Context):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001f  */
    @Override // X.AbstractC2208801BQd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(android.content.Context r8) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.experiment.BottomTabHomeTabRefreshOptExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0XXf r0 = (X.C854480XXf) r0
            int r0 = r0.LIZ()
            r5 = 1
            r6 = 0
            if (r0 == r5) goto L1f
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.tab.ab.HpBottomBarRefreshGestureExp.LIZ
            java.lang.String r0 = r7.LIZIZ
            boolean r0 = com.ss.android.ugc.aweme.homepage.tab.ab.HpBottomBarRefreshGestureExp.LIZIZ(r0)
            if (r0 == 0) goto L82
        L1f:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.tab.ab.HpBottomBarRefreshGestureExp.LIZ
            java.lang.String r0 = r7.LIZIZ
            boolean r0 = com.ss.android.ugc.aweme.homepage.tab.ab.HpBottomBarRefreshGestureExp.LIZIZ(r0)
            r1 = 0
            if (r0 == 0) goto L69
            java.lang.String r0 = r7.LIZIZ
            java.lang.String r2 = "homepage_home"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto L83
            java.lang.String r0 = r0.currentShowTab()
        L3e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L69
            X.1BO1 r0 = com.ss.android.ugc.aweme.homepage.tab.ab.HpBottomBarRefreshGestureExp.LIZ()
            if (r0 == 0) goto L69
            int r0 = r0.LIZ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r4 = r0.intValue()
            com.bytedance.keva.Keva r3 = X.C2208331BOi.LIZ
            java.lang.String r2 = "double_click_refresh_tip_show_count"
            int r0 = r3.getInt(r2, r6)
            if (r0 >= r4) goto L69
            int r0 = r3.getInt(r2, r6)
            int r0 = r0 + 1
            r3.storeInt(r2, r0)
        L69:
            java.lang.String r0 = "double_click_icon"
            X.C0XXV.LIZ = r0
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r2 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r2 == 0) goto L79
            java.lang.String r0 = r7.LIZIZ
            android.view.View r1 = r2.getTabView(r0)
        L79:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.homepage.ui.view.MainTab
            if (r0 == 0) goto L82
            if (r1 == 0) goto L82
            r1.performClick()
        L82:
            return r5
        L83:
            r0 = r1
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BO0.LIZ(android.content.Context):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.CharSequence] */
    @Override // X.AbstractC2208801BQd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(android.content.Context r9) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.tab.ab.HpBottomBarRefreshGestureExp.LIZ
            java.lang.String r0 = r8.LIZIZ
            boolean r0 = com.ss.android.ugc.aweme.homepage.tab.ab.HpBottomBarRefreshGestureExp.LIZIZ(r0)
            r7 = 1
            r6 = 0
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto L8f
            java.lang.String r1 = r0.currentShowTab()
        L1b:
            java.lang.String r0 = "homepage_home"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L91
            X.1BO1 r0 = com.ss.android.ugc.aweme.homepage.tab.ab.HpBottomBarRefreshGestureExp.LIZ()
            if (r0 == 0) goto L8e
            int r0 = r0.LIZ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r3 = r0.intValue()
            com.bytedance.keva.Keva r2 = X.C2208331BOi.LIZ
            java.lang.String r1 = "double_click_refresh_tip_show_count"
            r0 = 0
            int r0 = r2.getInt(r1, r0)
            if (r0 >= r3) goto L8e
            java.lang.String r5 = r8.LIZIZ
            X.1BO1 r0 = com.ss.android.ugc.aweme.homepage.tab.ab.HpBottomBarRefreshGestureExp.LIZ()
            if (r0 == 0) goto L4c
            X.0344 r6 = r0.LIZJ()
        L4c:
            X.1BO1 r0 = com.ss.android.ugc.aweme.homepage.tab.ab.HpBottomBarRefreshGestureExp.LIZ()
            java.lang.String r4 = ""
            if (r0 == 0) goto L5a
            java.lang.String r3 = r0.LIZIZ()
            if (r3 != 0) goto L5b
        L5a:
            r3 = r4
        L5b:
            if (r6 == 0) goto L8e
            X.0b2h r1 = new X.0b2h
            r1.<init>(r5)
            X.14LC r0 = new X.14LC
            r0.<init>()
            java.lang.CharSequence r0 = X.C1016790cSQ.LIZ(r9, r6, r1, r0)
            if (r0 == 0) goto L6e
            r4 = r0
        L6e:
            int r0 = r4.length()
            if (r0 <= 0) goto L8e
            X.0cb7 r2 = new X.0cb7
            java.lang.String r1 = r4.toString()
            r0 = 5
            r2.<init>(r5, r1, r0)
            r2.LIZIZ = r3
            X.1D5G r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getMPFHomeTabBubbleAbility()
            if (r1 == 0) goto L8e
            X.14HT r0 = new X.14HT
            r0.<init>()
            r1.Cb0(r2, r0)
        L8e:
            return r7
        L8f:
            r1 = r6
            goto L1b
        L91:
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r1 == 0) goto Lb4
            java.lang.String r0 = r8.LIZIZ
            android.view.View r2 = r1.getTabView(r0)
        L9d:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.homepage.ui.view.MainTab
            if (r0 == 0) goto L8e
            if (r2 == 0) goto L8e
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            r0 = 2131398404(0x7f0a8f04, float:1.8417604E38)
            r2.setTag(r0, r1)
            r2.performClick()
            r2.setTag(r0, r6)
            return r7
        Lb4:
            r2 = r6
            goto L9d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BO0.LIZJ(android.content.Context):boolean");
    }
}
