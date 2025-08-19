package X;

import androidx.fragment.app.FragmentActivity;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JeI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501150JeI {
    @JvmStatic
    public static C21632719ec LIZ(FragmentActivity activity) {
        C21632719ec c21632719ec;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Map<Integer, WeakReference<C21632719ec>> map = C21632719ec.LIZLLL;
        Reference reference = (Reference) ((LinkedHashMap) map).get(Integer.valueOf(activity.hashCode()));
        if (reference == null || (c21632719ec = (C21632719ec) reference.get()) == null) {
            C21632719ec c21632719ec2 = new C21632719ec(activity);
            map.put(Integer.valueOf(activity.hashCode()), new WeakReference<>(c21632719ec2));
            return c21632719ec2;
        }
        return c21632719ec;
    }
}
