package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bYD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981940bYD {
    public static C976320bP9 LIZ(FragmentActivity fragmentActivity, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (fragmentActivity != null && fragmentActivity.getApplication() != null) {
            return (C976320bP9) ViewModelProviders.of(fragmentActivity, new C1007090cCm(pageType)).get(C976320bP9.class);
        }
        return null;
    }
}
