package X;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04CQ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04CQ {
    public static final /* synthetic */ int LIZ = 0;

    public static C04CR LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String name = activity.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return new C04CR(name, activity.hashCode());
    }
}
