package X;

import androidx.fragment.app.Fragment;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V8G, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V8G {
    public static final boolean LIZJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        if (UIUtils.getScreenHeight(fragment.getContext()) <= 1136) {
            return true;
        }
        return false;
    }

    public static final boolean LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        if (UIUtils.getScreenWidth(fragment.getContext()) >= 1080 && UIUtils.getScreenHeight(fragment.getContext()) >= 1920) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        if (UIUtils.getScreenWidth(fragment.getContext()) >= 720 && UIUtils.getScreenHeight(fragment.getContext()) >= 1280) {
            return true;
        }
        return false;
    }
}
