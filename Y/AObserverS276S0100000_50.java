package Y;

import X.C1FPK;
import X.C1FQ9;
import X.C2307141FCj;
import X.C2307191FCo;
import X.C2309421FLd;
import X.C836280WkZ;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.bytedance.android.btm.impl.page.lifecycle.layer2.FragmentFilter;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.ss.android.ugc.aweme.specact.pendant.PendantConditionChangeCaller;
import com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class AObserverS276S0100000_50 implements Observer {
    public final int $t;
    public Object l0;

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
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
        }
    }

    public AObserverS276S0100000_50(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$1(AObserverS276S0100000_50 aObserverS276S0100000_50, Object obj) {
        ((Number) obj).intValue();
        ((C2309421FLd) aObserverS276S0100000_50.l0).LIZ("顶tab切换");
    }

    public static final void onChanged$2(AObserverS276S0100000_50 aObserverS276S0100000_50, Object obj) {
        ((Number) obj).intValue();
        ((C2309421FLd) aObserverS276S0100000_50.l0).LIZ("feed页、侧边栏、个人详情页切换");
    }

    public static final void onChanged$6(AObserverS276S0100000_50 aObserverS276S0100000_50, Object obj) {
        C2307191FCo c2307191FCo = (C2307191FCo) aObserverS276S0100000_50.l0;
        C2307141FCj c2307141FCj = (C2307141FCj) obj;
        c2307191FCo.LIZJ = c2307141FCj;
        if (c2307141FCj != null) {
            c2307191FCo.LIZ(c2307141FCj);
        }
    }

    public static final void onChanged$7(AObserverS276S0100000_50 aObserverS276S0100000_50, Object obj) {
        ((C2307191FCo) aObserverS276S0100000_50.l0).LIZLLL = (C2307141FCj) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$3(Y.AObserverS276S0100000_50 r3, java.lang.Object r4) {
        /*
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L34
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.specact.feedtab.FeedTabCampaignFragment r0 = (com.ss.android.ugc.aweme.specact.feedtab.FeedTabCampaignFragment) r0
            int r1 = r4.intValue()
            X.19h2 r0 = r0.f12736O
            if (r0 == 0) goto L34
            int r0 = r0.il1(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L18:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.specact.feedtab.FeedTabCampaignFragment r0 = (com.ss.android.ugc.aweme.specact.feedtab.FeedTabCampaignFragment) r0
            int r1 = r0.XP0()
            if (r2 == 0) goto L33
            int r0 = r2.intValue()
            if (r0 != r1) goto L33
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.specact.feedtab.FeedTabCampaignFragment r0 = (com.ss.android.ugc.aweme.specact.feedtab.FeedTabCampaignFragment) r0
            X.1FNv r0 = r0.L
            if (r0 == 0) goto L33
            r0.onPageSelected()
        L33:
            return
        L34:
            r2 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS276S0100000_50.onChanged$3(Y.AObserverS276S0100000_50, java.lang.Object):void");
    }

    public static final void onChanged$4(AObserverS276S0100000_50 aObserverS276S0100000_50, Object obj) {
        ((Number) obj).intValue();
        CampaignLogger.INSTANCE.d("newpendant", "homepage_hot_container tab change");
        UniversalPendantManager universalPendantManager = (UniversalPendantManager) aObserverS276S0100000_50.l0;
        universalPendantManager.LJI(true, PendantConditionChangeCaller.HOMEPAGE_HOT_CONTAINER_CHANGE);
        if (!universalPendantManager.LJJJJL()) {
            C1FPK c1fpk = universalPendantManager.d;
            if (c1fpk != null) {
                c1fpk.LJIJJLI();
            }
            C1FQ9 c1fq9 = universalPendantManager.f12748t;
            C836280WkZ c836280WkZ = c1fq9.LIZ;
            if (c836280WkZ != null) {
                AnimatorSet animatorSet = c836280WkZ.LJFF;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                Animator animator = c836280WkZ.LJI;
                if (animator != null) {
                    animator.cancel();
                }
                c836280WkZ.LIZJ();
            }
            c1fq9.LIZ = null;
        }
    }

    public static final void onChanged$5(AObserverS276S0100000_50 aObserverS276S0100000_50, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it, "page_profile")) {
            UniversalPendantManager universalPendantManager = (UniversalPendantManager) aObserverS276S0100000_50.l0;
            universalPendantManager.y = false;
            universalPendantManager.LJI(false, PendantConditionChangeCaller.PAGE_SELECTED);
        } else {
            UniversalPendantManager universalPendantManager2 = (UniversalPendantManager) aObserverS276S0100000_50.l0;
            universalPendantManager2.y = true;
            if (!universalPendantManager2.LJJIIZI(PendantConditionChangeCaller.PAGE_SELECTED_ONLY_CHECK)) {
                return;
            }
            ((UniversalPendantManager) aObserverS276S0100000_50.l0).x = true;
        }
    }

    public static final void onChanged$0(AObserverS276S0100000_50 aObserverS276S0100000_50, Object obj) {
        if (obj == null) {
            if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJJI() == 0) {
                ((Fragment) aObserverS276S0100000_50.l0).getViewLifecycleOwnerLiveData().removeObserver(aObserverS276S0100000_50);
            }
        } else {
            if (((Fragment) aObserverS276S0100000_50.l0).getView() == null) {
                return;
            }
            FragmentFilter fragmentFilter = FragmentFilter.LJIILJJIL;
            Fragment fragment = (Fragment) aObserverS276S0100000_50.l0;
            View view = fragment.getView();
            if (view == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(view, "obj.view!!");
            fragmentFilter.getClass();
            FragmentFilter.LJIIJJI(fragment, view);
            if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJJI() != 0) {
                return;
            }
            ((Fragment) aObserverS276S0100000_50.l0).getViewLifecycleOwnerLiveData().removeObserver(aObserverS276S0100000_50);
        }
    }
}
