package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560550Lru {
    public static MediaChooseViewModel2 LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (MediaChooseViewModel2) ViewModelProviders.of(fragment).get(MediaChooseViewModel2.class);
    }

    public static MediaChooseViewModel2 LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (MediaChooseViewModel2) ViewModelProviders.of(activity).get(MediaChooseViewModel2.class);
    }
}
