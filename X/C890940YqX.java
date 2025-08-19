package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.utils.scrollcontroller.StaggeredScrollViewController;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C890940YqX {
    @JvmStatic
    public static StaggeredScrollViewController LIZ(FragmentActivity activity, String viewModelKey) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        return (StaggeredScrollViewController) ViewModelProviders.of(activity).get(viewModelKey, StaggeredScrollViewController.class);
    }
}
