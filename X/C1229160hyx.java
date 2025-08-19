package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.fragment.DetailPagePausePanelFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hyx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229160hyx {
    @JvmStatic
    public static boolean LIZ(FragmentActivity activity) {
        DetailPagePausePanelFragment detailPagePausePanelFragment;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Fragment fragmentFindFragmentByTag = activity.getSupportFragmentManager().findFragmentByTag("DetailPagePausePanelFragment");
        if ((fragmentFindFragmentByTag instanceof DetailPagePausePanelFragment) && (detailPagePausePanelFragment = (DetailPagePausePanelFragment) fragmentFindFragmentByTag) != null) {
            return detailPagePausePanelFragment.isExpanded();
        }
        return false;
    }
}
