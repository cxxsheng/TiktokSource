package X;

import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.BuildContainerConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.keyword.SearchEditTextViewModel;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z4i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897930Z4i {
    public static final boolean LIZIZ(C0ZHL c0zhl) {
        FragmentActivity activity;
        Fragment fragment;
        Fragment fragment2;
        if (c0zhl != null && (fragment2 = c0zhl.LIZIZ) != null) {
            activity = fragment2.getActivity();
        } else {
            activity = null;
        }
        if (activity == null || c0zhl == null || (fragment = c0zhl.LIZIZ) == null || !fragment.getUserVisibleHint()) {
            return false;
        }
        return true;
    }

    public static final C0ZHR LIZJ(C0ZHL c0zhl) {
        InterfaceC897940Z4j interfaceC897940Z4j;
        C0Z2H c0z2h;
        TabFeedModel tabFeedModel;
        Intrinsics.checkNotNullParameter(c0zhl, "<this>");
        PageConfig pageConfig = c0zhl.LJ;
        if ((pageConfig instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig) != null && (tabFeedModel = c0z2h.LJ) != null) {
            interfaceC897940Z4j = tabFeedModel.buildFragmentConfig;
        } else {
            interfaceC897940Z4j = null;
        }
        if (!(interfaceC897940Z4j instanceof C0ZHR)) {
            return null;
        }
        return (C0ZHR) interfaceC897940Z4j;
    }

    public static final String LIZLLL(C0ZHL c0zhl) {
        BuildContainerConfig buildContainerConfigLIZJ;
        String enterFrom;
        Intrinsics.checkNotNullParameter(c0zhl, "<this>");
        C0ZHR c0zhrLIZJ = LIZJ(c0zhl);
        if (c0zhrLIZJ == null || (buildContainerConfigLIZJ = c0zhrLIZJ.LIZJ()) == null || (enterFrom = buildContainerConfigLIZJ.getEnterFrom()) == null) {
            return LJI(c0zhl);
        }
        return enterFrom;
    }

    public static final String LJFF(C0ZHL c0zhl) {
        InterfaceC1176160gbT interfaceC1176160gbT;
        Intrinsics.checkNotNullParameter(c0zhl, "<this>");
        ActivityResultCaller activityResultCaller = c0zhl.LIZIZ;
        if (!(activityResultCaller instanceof InterfaceC897950Z4k) || (interfaceC1176160gbT = (InterfaceC1176160gbT) activityResultCaller) == null) {
            return null;
        }
        return interfaceC1176160gbT.o2();
    }

    public static final String LJI(C0ZHL c0zhl) {
        C0Z2H c0z2h;
        Intrinsics.checkNotNullParameter(c0zhl, "<this>");
        PageConfig pageConfig = c0zhl.LJ;
        if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null) {
            return null;
        }
        return c0z2h.LJFF;
    }

    public static final SearchData LJII(C0ZHL c0zhl) {
        InterfaceC897950Z4k interfaceC897950Z4k;
        Intrinsics.checkNotNullParameter(c0zhl, "<this>");
        ActivityResultCaller activityResultCaller = c0zhl.LIZIZ;
        if (!(activityResultCaller instanceof InterfaceC897950Z4k) || (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) == null) {
            return null;
        }
        return interfaceC897950Z4k.Ud();
    }

    public static final String LJIIIIZZ(C0ZHL c0zhl) {
        C880420YYz c880420YYzLIZ;
        Intrinsics.checkNotNullParameter(c0zhl, "<this>");
        if (LIZ(c0zhl) || (c880420YYzLIZ = C880410YYy.LIZ(c0zhl.LIZIZ)) == null) {
            return null;
        }
        return c880420YYzLIZ.a;
    }

    public static final SearchResultParam LJIIIZ(C0ZHL c0zhl) {
        InterfaceC897950Z4k interfaceC897950Z4k;
        Intrinsics.checkNotNullParameter(c0zhl, "<this>");
        ActivityResultCaller activityResultCaller = c0zhl.LIZIZ;
        if (!(activityResultCaller instanceof InterfaceC897950Z4k) || (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) == null) {
            return null;
        }
        return interfaceC897950Z4k.UT();
    }

    public static final String LJIIJ(C0ZHL c0zhl) {
        C0Z2H c0z2h;
        Intrinsics.checkNotNullParameter(c0zhl, "<this>");
        PageConfig pageConfig = c0zhl.LJ;
        if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null) {
            return null;
        }
        return c0z2h.LIZLLL;
    }

    public static final boolean LIZ(C0ZHL c0zhl) {
        Intrinsics.checkNotNullParameter(c0zhl, "<this>");
        if (c0zhl.LIZIZ.getActivity() != null && !c0zhl.LIZIZ.isDetached() && !c0zhl.LIZIZ.requireActivity().isFinishing()) {
            return false;
        }
        return true;
    }

    public static final String LJ(C0ZHL c0zhl) {
        String searchKeyword;
        InterfaceC897950Z4k interfaceC897950Z4k;
        Intrinsics.checkNotNullParameter(c0zhl, "<this>");
        ActivityResultCaller activityResultCaller = c0zhl.LIZIZ;
        if ((activityResultCaller instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) != null) {
            searchKeyword = interfaceC897950Z4k.getSearchKeyword();
        } else {
            searchKeyword = null;
        }
        if (AwemeRawAdExtensions.LJIIZILJ(searchKeyword)) {
            return searchKeyword;
        }
        String value = ((SearchEditTextViewModel) ViewModelProviders.of(c0zhl.LIZJ).get(SearchEditTextViewModel.class)).Yk1().getValue();
        if (value == null) {
            return null;
        }
        return value;
    }
}
