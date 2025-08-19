package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.scrollcontroller.SearchScrollViewController;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z44, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z44 {
    @JvmStatic
    public static SearchScrollViewController LIZ(FragmentActivity activity, String viewModelKey) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(activity);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchScrollViewController-");
        sb.append(viewModelKey);
        return (SearchScrollViewController) viewModelProviderOf.get(StringBuilderCache.release(sb), SearchScrollViewController.class);
    }
}
