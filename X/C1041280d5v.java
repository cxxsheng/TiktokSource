package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041280d5v {
    @JvmStatic
    public static CommentColorMode LIZJ() {
        if (TiktokSkinHelper.isNightMode()) {
            return CommentColorMode.MODE_DARK;
        }
        return CommentColorMode.MODE_LIGHT;
    }

    @JvmStatic
    public static CommentColorViewModel LIZ() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            return (CommentColorViewModel) ViewModelProviders.of((FragmentActivity) currentActivity).get("CommentColorViewModel", CommentColorViewModel.class);
        }
        return null;
    }

    @JvmStatic
    public static boolean LIZLLL(CommentColorMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode == CommentColorMode.MODE_DARK) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static boolean LJ(CommentColorMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode == CommentColorMode.MODE_LIGHT) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static boolean LJFF(CommentColorMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode == CommentColorMode.MODE_LIGHT_OR_DARK) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static CommentColorViewModel LIZIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (CommentColorViewModel) ViewModelProviders.of(fragmentActivity).get("CommentColorViewModel", CommentColorViewModel.class);
    }
}
