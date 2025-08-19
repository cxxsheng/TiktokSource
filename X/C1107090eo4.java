package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eo4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107090eo4 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final FragmentActivity LIZ() {
        String simpleName;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            Activity topActivity2 = ActivityStack.getTopActivity();
            if (topActivity2 != null) {
                simpleName = topActivity2.getClass().getSimpleName();
            } else {
                simpleName = null;
            }
            if (Intrinsics.areEqual(simpleName, "MainActivity") && (topActivity instanceof FragmentActivity)) {
                return (FragmentActivity) topActivity;
            }
        }
        return null;
    }
}
