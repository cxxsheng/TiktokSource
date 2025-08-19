package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.search.ui.SearchContainerConfigProvider;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YnG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888910YnG {
    public static SearchContainerConfigProvider LIZ(View view) {
        FragmentActivity fragmentActivity;
        Activity activity = ViewUtils.getActivity(view);
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            fragmentActivity = null;
        }
        return LIZIZ(fragmentActivity);
    }

    @JvmStatic
    public static SearchContainerConfigProvider LIZIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            new SearchContainerConfigProvider();
        }
        Intrinsics.checkNotNull(fragmentActivity);
        return (SearchContainerConfigProvider) ViewModelProviders.of(fragmentActivity).get("search_mix_feed_view_config_provider", SearchContainerConfigProvider.class);
    }
}
