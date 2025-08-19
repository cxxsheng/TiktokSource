package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.detail_page_panel.impl.DetailPagePanelFragmentV2;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hzM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229410hzM {
    public static DetailPagePanelViewModel LIZ(Fragment fragment) {
        if (fragment == null || fragment.getActivity() == null) {
            return null;
        }
        return (DetailPagePanelViewModel) ViewModelProviders.of(fragment).get(DetailPagePanelViewModel.class);
    }

    public static C1229530hzY LIZLLL(C1025120cfr c1025120cfr) {
        if (c1025120cfr == null || c1025120cfr.getActivity() == null) {
            return null;
        }
        return (C1229530hzY) new ViewModelProvider(c1025120cfr, new C1229520hzX()).get(C1229530hzY.class);
    }

    public static DetailPagePanelViewModel LIZIZ(FragmentActivity fragmentActivity) {
        Fragment fragmentFindFragmentByTag;
        FragmentManager supportFragmentManager;
        if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("DetailPagePanelFragment");
        } else {
            fragmentFindFragmentByTag = null;
        }
        if (!(fragmentFindFragmentByTag instanceof DetailPagePanelFragmentV2) || fragmentFindFragmentByTag == null) {
            return null;
        }
        return (DetailPagePanelViewModel) ViewModelProviders.of(fragmentFindFragmentByTag).get(DetailPagePanelViewModel.class);
    }

    public static C554160Lhb LIZJ(Context context) {
        try {
            C857520Xdj c857520Xdj = C857520Xdj.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c857520Xdj.getClass();
            return (C554160Lhb) C857520Xdj.LJ((FragmentActivity) context, null, true).get(C554160Lhb.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.mo.det22", "gdetfevm", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
