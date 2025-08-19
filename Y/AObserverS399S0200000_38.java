package Y;

import X.AbstractC21647719h2;
import X.C115A;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.service.MySubscriptionService;
import com.ss.android.ugc.aweme.profile.panda.PandaAdBottomContainer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class AObserverS399S0200000_38 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
        }
    }

    public static final void onChanged$2(AObserverS399S0200000_38 aObserverS399S0200000_38, Object obj) {
        if (((PandaAdBottomContainer) aObserverS399S0200000_38.l0).y && ((AbstractC21647719h2) aObserverS399S0200000_38.l1).isCurrentPager("page_profile") && ((AbstractC21647719h2) aObserverS399S0200000_38.l1).kl1("page_profile") - 1 == ((AbstractC21647719h2) aObserverS399S0200000_38.l1).kl1("page_feed")) {
            PandaAdBottomContainer pandaAdBottomContainer = (PandaAdBottomContainer) aObserverS399S0200000_38.l0;
            if (!pandaAdBottomContainer.z) {
                pandaAdBottomContainer.z = true;
            }
        }
    }

    public static final void onChanged$1(AObserverS399S0200000_38 aObserverS399S0200000_38, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C115A c115a = ((MySubscriptionService) aObserverS399S0200000_38.l0).d;
        if (c115a != null && c115a.LIZIZ() == 1 && !Intrinsics.areEqual(it, ((MySubscriptionService) aObserverS399S0200000_38.l0).g) && Intrinsics.areEqual(((MySubscriptionService) aObserverS399S0200000_38.l0).g, "USER")) {
            MySubscriptionService mySubscriptionService = (MySubscriptionService) aObserverS399S0200000_38.l0;
            if (mySubscriptionService.c) {
                mySubscriptionService.LIZLLL((IProfileCardEntryView) aObserverS399S0200000_38.l1, mySubscriptionService.d);
            }
        }
        ((MySubscriptionService) aObserverS399S0200000_38.l0).g = it;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$3(Y.AObserverS399S0200000_38 r5, java.lang.Object r6) {
        /*
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4 = 0
            if (r6 == 0) goto Lb7
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment r0 = (com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment) r0
            int r1 = r6.intValue()
            kotlin.Lazy r0 = r0.w
            java.lang.Object r0 = r0.getValue()
            X.19ej r0 = (X.AbstractC21633419ej) r0
            if (r0 == 0) goto Lb7
            java.lang.String r3 = r0.getPagerNameByIndex(r1)
        L1b:
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto L25
            android.view.View r4 = r0.getContainerView()
        L25:
            if (r3 == 0) goto L72
            int r2 = r3.hashCode()
            r0 = -1814357856(0xffffffff93db18a0, float:-5.5307654E-27)
            java.lang.String r1 = "page_setting"
            if (r2 == r0) goto L8d
            r0 = 185242617(0xb0a93f9, float:2.6689155E-32)
            if (r2 == r0) goto L7d
            r0 = 883457358(0x34a87d4e, float:3.138361E-7)
            if (r2 != r0) goto L72
            java.lang.String r0 = "page_feed"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L72
            r2 = 1
            if (r4 == 0) goto L4a
            r4.setImportantForAccessibility(r2)
        L4a:
            java.lang.Object r0 = r5.l0
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L53
            r0.setImportantForAccessibility(r2)
        L53:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment r0 = (com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment) r0
            java.lang.String r0 = r0.D
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L72
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment r0 = (com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment) r0
            X.10TZ r0 = r0.f
            if (r0 == 0) goto L72
            com.ss.android.ugc.aweme.profile.tab.ProfileTabManager r1 = r0.LJIILJJIL()
            if (r1 == 0) goto L72
            com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener$VisibleChangeType r0 = com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener.VisibleChangeType.PARENT_PAGE_CHANGE
            r1.LJJIIZI(r2, r0)
        L72:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment r0 = (com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment) r0
            if (r3 != 0) goto L7a
            java.lang.String r3 = ""
        L7a:
            r0.D = r3
            return
        L7d:
            java.lang.String r0 = "page_profile"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L72
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.C1289670jYY.LJ = r0
            goto L72
        L8d:
            boolean r0 = r3.equals(r1)
            if (r0 == 0) goto L72
            r1 = 4
            if (r4 == 0) goto L99
            r4.setImportantForAccessibility(r1)
        L99:
            java.lang.Object r0 = r5.l0
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto La2
            r0.setImportantForAccessibility(r1)
        La2:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment r0 = (com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment) r0
            X.10TZ r0 = r0.f
            if (r0 == 0) goto L72
            com.ss.android.ugc.aweme.profile.tab.ProfileTabManager r2 = r0.LJIILJJIL()
            if (r2 == 0) goto L72
            com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener$VisibleChangeType r1 = com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener.VisibleChangeType.PARENT_PAGE_CHANGE
            r0 = 0
            r2.LJJIIZI(r0, r1)
            goto L72
        Lb7:
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS399S0200000_38.onChanged$3(Y.AObserverS399S0200000_38, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0109 A[PHI: r2 r3 r5
      0x0109: PHI (r2v6 java.lang.String) = (r2v10 java.lang.String), (r2v11 java.lang.String) binds: [B:53:0x0107, B:51:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r3v2 java.lang.String) = (r3v5 java.lang.String), (r3v6 java.lang.String) binds: [B:53:0x0107, B:51:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r5v6 android.net.Uri) = (r5v7 android.net.Uri), (r5v8 android.net.Uri) binds: [B:53:0x0107, B:51:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0115 A[PHI: r2 r3 r4
      0x0115: PHI (r2v9 java.lang.String) = (r2v6 java.lang.String), (r2v10 java.lang.String) binds: [B:55:0x0113, B:53:0x0107] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r3v4 java.lang.String) = (r3v2 java.lang.String), (r3v5 java.lang.String) binds: [B:55:0x0113, B:53:0x0107] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r4v5 java.lang.String) = (r4v3 java.lang.String), (r4v0 java.lang.String) binds: [B:55:0x0113, B:53:0x0107] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011f A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$0(Y.AObserverS399S0200000_38 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS399S0200000_38.onChanged$0(Y.AObserverS399S0200000_38, java.lang.Object):void");
    }

    public AObserverS399S0200000_38(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
