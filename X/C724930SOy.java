package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724930SOy {
    @JvmStatic
    public static ViewModelProvider LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewModelStoreOwner viewModelStoreOwner = C0XD9.e;
        if (viewModelStoreOwner == null) {
            viewModelStoreOwner = activity;
        }
        Lazy lazy = SCreationConfig.LIZ;
        if (((Boolean) SCreationConfig.LJJIJIIJI.getValue()).booleanValue() && Intrinsics.areEqual(activity.getClass().getSimpleName(), "VEVideoPublishEditActivity")) {
            viewModelStoreOwner = activity;
        }
        return new ViewModelProvider(viewModelStoreOwner, new C0XD9(activity));
    }

    public static ViewModelProvider LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            ViewModelStoreOwner viewModelStoreOwner = C0XD9.e;
            if (viewModelStoreOwner == null) {
                viewModelStoreOwner = activity;
            }
            Lazy lazy = SCreationConfig.LIZ;
            if (((Boolean) SCreationConfig.LJJIJIIJI.getValue()).booleanValue() && Intrinsics.areEqual(activity.getClass().getSimpleName(), "VEVideoPublishEditActivity")) {
                viewModelStoreOwner = activity;
            }
            return new ViewModelProvider(viewModelStoreOwner, new C0XD9(activity));
        }
        throw new NullPointerException("non null activity is allowed");
    }
}
