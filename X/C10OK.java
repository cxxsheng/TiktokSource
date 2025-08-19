package X;

import android.app.Activity;
import android.util.SparseArray;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10OK, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10OK extends C10OI {
    public int b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void notifyDataSetChanged() {
        SparseArray<T> sparseArray = new SparseArray<>();
        int size = this.mLazyItems.size();
        for (int i = 0; i < size; i++) {
            try {
                Fragment fragment = (Fragment) this.mLazyItems.get(this.mLazyItems.keyAt(i));
                if (fragment != null) {
                    sparseArray.put(getItemPosition(fragment), fragment);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.use92", "nodsecha1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        this.mLazyItems = sparseArray;
        super.notifyDataSetChanged();
    }

    public final Fragment getItem(int i) {
        AbstractC2262411Da8 abstractC2262411Da8;
        boolean z;
        ActivityResultCaller activityResultCallerLJIIJ = this.a.LJIIJ(i);
        if (!(activityResultCallerLJIIJ instanceof Fragment) || activityResultCallerLJIIJ == null) {
            activityResultCallerLJIIJ = new Fragment();
        }
        if ((activityResultCallerLJIIJ instanceof AbstractC2262411Da8) && (abstractC2262411Da8 = (AbstractC2262411Da8) activityResultCallerLJIIJ) != null) {
            if (this.b == i) {
                z = true;
            } else {
                z = false;
            }
            abstractC2262411Da8.HV(z);
        }
        AbstractC19287710Rc abstractC19287710RcLJIIJ = this.a.LJIIJ(i);
        if (!(abstractC19287710RcLJIIJ instanceof Fragment) || abstractC19287710RcLJIIJ == null) {
            return new Fragment();
        }
        return abstractC19287710RcLJIIJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10OK(FragmentManager fm, final ProfileTabManager profileTabManager) {
        super(fm, profileTabManager);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.1157
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentResumed(FragmentManager fm2, Fragment f) {
                Intrinsics.checkNotNullParameter(fm2, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentResumed(fm2, f);
                if (f instanceof AbstractC19287710Rc) {
                    int iLJIIIIZZ = profileTabManager.LJIIIIZZ();
                    if (C221100mU.LIZ > 0 && ArraysKt___ArraysKt.contains(new int[]{3, 20}, iLJIIIIZZ)) {
                        String str = AnonymousClass1156.LIZ;
                        if (str != null) {
                            RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId(str);
                        }
                        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("994424834", (Map<String, ? extends Object>) null, (Activity) null, (Map<String, ? extends Object>) null);
                        AnonymousClass1156.LIZ = "994424834";
                    }
                }
            }
        };
        setShouldRemoveFragment(true);
        this.mFragmentManager.registerFragmentLifecycleCallbacks(fragmentLifecycleCallbacks, false);
    }
}
