package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bY9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981900bY9 {
    @JvmStatic
    public static C978050bRw LIZ(Fragment fragment, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (fragment.getActivity() != null) {
            return (C978050bRw) ViewModelProviders.of(fragment, new C1007090cCm(pageType)).get("nearby_c2_feed_list_vm", C978050bRw.class);
        }
        return null;
    }
}
