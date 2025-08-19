package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18OW, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18OW {
    public static C18OU LIZIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        int iHashCode = fragment.hashCode();
        String tag = fragment.getTag();
        if (tag == null) {
            tag = "";
        }
        return new C18OU(iHashCode, tag, System.currentTimeMillis(), null);
    }

    public static C18OU LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int iHashCode = activity.hashCode();
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return new C18OU(iHashCode, simpleName, System.currentTimeMillis(), new WeakReference(activity));
    }
}
