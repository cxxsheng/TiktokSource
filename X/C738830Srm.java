package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Srm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738830Srm {
    public static final ViewModelProvider LIZ(FragmentActivity activity, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C0R63.LIZ(view, activity, null);
    }

    public static final ViewModelProvider LIZIZ(FragmentActivity activity, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C0R63.LIZIZ(fragment, activity, null);
    }

    public static final ViewModelProvider LIZJ(FragmentActivity activity, Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C0R63.LIZLLL(scene, activity, null);
    }
}
