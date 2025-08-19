package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c8d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004520c8d {
    public final String LIZ;

    public C1004520c8d(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZ = tabId;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r6) {
        /*
            r5 = this;
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            r0.getApplicationContext()
            r2 = 0
            r1 = 1
            if (r6 == 0) goto L20
            int r0 = r6.length()
            if (r0 == 0) goto L20
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r0 = X.C1006140cBF.LJIIIZ()
            if (r0 != 0) goto L16
            r1 = 0
        L16:
            com.ss.android.ugc.aweme.location.SimpleLocationHelper$Companion r0 = com.ss.android.ugc.aweme.location.SimpleLocationHelper.Companion
            boolean r0 = r0.isLocationEnabled()
            if (r0 != 0) goto L77
            if (r1 != 0) goto L77
        L20:
            java.lang.String r6 = "同城"
        L22:
            java.lang.String r0 = r5.LIZ
            java.lang.String r4 = "homepage_nearby"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r3 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r3 == 0) goto L39
            java.lang.String r1 = r5.LIZ
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.updateTitle(r1, r6, r0, r2)
        L39:
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r1 == 0) goto L4a
            java.lang.String r0 = r5.LIZ
            android.view.View r0 = r1.getTabView(r0)
            if (r0 == 0) goto L4a
            r0.setTag(r4)
        L4a:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            X.C1001400c3b.LIZ = r6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setNearByTitle: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "NearbyTabTitle"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r1)
        L64:
            java.lang.Class<com.ss.android.ugc.aweme.main.experiment.IMainPageNewTopStyleHelper> r0 = com.ss.android.ugc.aweme.main.experiment.IMainPageNewTopStyleHelper.class
            java.lang.Object r0 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r0, r2)
            if (r0 == 0) goto L72
            com.ss.android.ugc.aweme.main.experiment.IMainPageNewTopStyleHelper r0 = (com.ss.android.ugc.aweme.main.experiment.IMainPageNewTopStyleHelper) r0
        L6e:
            r0.LIZ()
            return
        L72:
            com.ss.android.ugc.aweme.main.experiment.impl.defaultimpl.MainPageNewTopStyleHelperDefaultImpl r0 = com.ss.android.ugc.aweme.main.experiment.impl.defaultimpl.MainPageNewTopStyleHelperDefaultImpl.LIZJ()
            goto L6e
        L77:
            int r1 = r6.length()
            r0 = 4
            if (r1 >= r0) goto L20
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1004520c8d.LIZ(java.lang.String):void");
    }
}
