package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aweme.category.utils.NavigationBarHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X1l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C846220X1l {
    public static NavigationBarHelper LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (NavigationBarHelper) ViewModelProviders.of(activity).get(NavigationBarHelper.class);
    }
}
