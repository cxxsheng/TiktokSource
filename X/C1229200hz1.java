package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.detail_page_panel.impl.DetailPagePanelFragmentV2;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hz1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229200hz1 {
    @Deprecated(message = "使用 DetailPagePanelProxy")
    @JvmStatic
    public static boolean LIZ(FragmentActivity activity) {
        DetailPagePanelFragmentV2 detailPagePanelFragmentV2;
        boolean zIsShowing;
        Intrinsics.checkNotNullParameter(activity, "activity");
        DetailPagePanelFragmentV2 detailPagePanelFragmentV22 = null;
        boolean zCV = false;
        if (Intrinsics.areEqual(AppMonitor.INSTANCE.getCurrentActivity(), activity) && !DetailPagePanelFragmentV2.v && DetailPagePanelFragmentV2.x) {
            Fragment fragmentFindFragmentByTag = activity.getSupportFragmentManager().findFragmentByTag("DetailPagePanelFragment");
            if ((fragmentFindFragmentByTag instanceof DetailPagePanelFragmentV2) && (detailPagePanelFragmentV22 = (DetailPagePanelFragmentV2) fragmentFindFragmentByTag) != null) {
                zIsShowing = detailPagePanelFragmentV22.isShowing();
            } else {
                zIsShowing = false;
            }
            DetailPagePanelFragmentV2.v = zIsShowing;
            if (detailPagePanelFragmentV22 != null) {
                zCV = detailPagePanelFragmentV22.CV();
            }
            DetailPagePanelFragmentV2.w = zCV;
        } else if (!DetailPagePanelFragmentV2.v && DetailPagePanelFragmentV2.x) {
            Fragment fragmentFindFragmentByTag2 = activity.getSupportFragmentManager().findFragmentByTag("DetailPagePanelFragment");
            if (!(fragmentFindFragmentByTag2 instanceof DetailPagePanelFragmentV2) || (detailPagePanelFragmentV2 = (DetailPagePanelFragmentV2) fragmentFindFragmentByTag2) == null) {
                return false;
            }
            return detailPagePanelFragmentV2.isShowing();
        }
        return DetailPagePanelFragmentV2.v;
    }
}
