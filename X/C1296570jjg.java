package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jjg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1296570jjg {
    @JvmStatic
    public static boolean LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.findFragmentByTag("DetailVideoEnterTransitionFragment") != null) {
            return true;
        }
        return false;
    }
}
