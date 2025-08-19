package X;

import Y.AObjectS157S0100000_19;
import Y.AObjectS184S0100000_49;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2287341EYf {
    public final VerticalViewPager LIZ;
    public final Fragment LIZIZ;
    public final InterfaceC19895112m2 LIZJ;
    public final DialogShowingManager LIZLLL;
    public final AbstractFeedAdapter LJ;
    public final String LJFF;
    public final C0LOH LJI;
    public boolean LJII;
    public final C782360Ufn LJIIIIZZ;

    public final void LIZ() {
        QPlayVM qPlayVM = (QPlayVM) ViewModelProviders.of(this.LIZIZ).get(QPlayVM.class);
        this.LIZ.LJFF(new ViewPager.SimpleOnPageChangeListener() { // from class: X.1EYg
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                C782360Ufn c782360Ufn;
                if (i != 0) {
                    if (i == 1 && (c782360Ufn = this.a.LJIIIIZZ) != null) {
                        c782360Ufn.b = false;
                        return;
                    }
                    return;
                }
                this.a.LIZ.setDisableScroll(false);
                this.a.LIZ.setCanTouch(true);
            }
        });
        qPlayVM.f10002m.observe(this.LIZIZ, new AObjectS184S0100000_49(this, 12));
        qPlayVM.b.observe(this.LIZIZ, new AObjectS157S0100000_19(this, 46));
    }

    public C2287341EYf(VerticalViewPager viewPager, Fragment fragment, InterfaceC19895112m2 feedVHProvider, DialogShowingManager dialogShowingManager, AbstractFeedAdapter adapter, String mEventType, C0LOH enableChecker) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedVHProvider, "feedVHProvider");
        Intrinsics.checkNotNullParameter(dialogShowingManager, "dialogShowingManager");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        Intrinsics.checkNotNullParameter(enableChecker, "enableChecker");
        this.LIZ = viewPager;
        this.LIZIZ = fragment;
        this.LIZJ = feedVHProvider;
        this.LIZLLL = dialogShowingManager;
        this.LJ = adapter;
        this.LJFF = mEventType;
        this.LJI = enableChecker;
        if (fragment.getActivity() != null) {
            FragmentActivity activity = fragment.getActivity();
            Intrinsics.checkNotNull(activity);
            this.LJIIIIZZ = C782090UfM.LIZ(activity);
        } else {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (!(currentActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) currentActivity) == null) {
                return;
            }
            this.LJIIIIZZ = C782090UfM.LIZ(fragmentActivity);
        }
    }
}
