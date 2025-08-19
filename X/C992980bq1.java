package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.portrait.DiamondUserPortraitViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bq1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992980bq1 {
    @JvmStatic
    public static DiamondUserPortraitViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (DiamondUserPortraitViewModel) ViewModelProviders.of(activity).get("diamond_user_portrait", DiamondUserPortraitViewModel.class);
    }
}
