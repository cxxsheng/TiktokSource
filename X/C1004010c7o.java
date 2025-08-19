package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;

/* renamed from: X.0c7o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004010c7o {
    public static int LIZ;
    public static boolean LIZIZ = true;

    public static String LIZ() {
        String title;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (title = topTabAbility.getTitle("homepage_groupon")) == null) {
            String strLJIIZILJ = C1BTA.LIZIZ.LJIIZILJ("homepage_groupon", false);
            if (strLJIIZILJ == null) {
                return "团购";
            }
            return strLJIIZILJ;
        }
        return title;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023 A[PHI: r2
      0x0023: PHI (r2v2 int) = (r2v1 int), (r2v1 int), (r2v5 int), (r2v5 int) binds: [B:18:0x0053, B:20:0x0059, B:9:0x001b, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ() {
        /*
            boolean r0 = X.C1004010c7o.LIZIZ
            java.lang.String r3 = "同城"
            if (r0 == 0) goto La
            r0 = 0
            X.C1004010c7o.LIZIZ = r0
            return r3
        La:
            com.ss.android.ugc.aweme.service.MainPageExperimentService r0 = com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl.LJI()
            boolean r0 = r0.LJ()
            java.lang.String r1 = "homepage_nearby"
            if (r0 == 0) goto L44
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            r2 = 1
            if (r0 == 0) goto L23
            java.lang.String r3 = r0.getTitle(r1)
            if (r3 != 0) goto L25
        L23:
            java.lang.String r3 = ""
        L25:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "scene:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", tabName:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 4
            java.lang.String r0 = "NearbyTabName"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
            return r3
        L44:
            com.ss.android.ugc.aweme.service.MainPageExperimentService r0 = com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl.LJI()
            boolean r0 = r0.LJFF()
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            r2 = 6
            if (r0 == 0) goto L23
            java.lang.String r3 = r0.getTitle(r1)
            if (r3 != 0) goto L25
            goto L23
        L5c:
            r2 = 7
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1004010c7o.LIZIZ():java.lang.String");
    }
}
