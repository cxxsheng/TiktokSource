package X;

import androidx.fragment.app.FragmentActivity;
import java.util.WeakHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dl3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269181Dl3 {
    @JvmStatic
    public static C2269161Dl1 LIZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        WeakHashMap<FragmentActivity, C2269161Dl1> weakHashMap = C2269161Dl1.LJ;
        C2269161Dl1 c2269161Dl1 = weakHashMap.get(fragmentActivity);
        if (c2269161Dl1 == null) {
            C2269161Dl1 c2269161Dl12 = new C2269161Dl1(fragmentActivity);
            weakHashMap.put(fragmentActivity, c2269161Dl12);
            return c2269161Dl12;
        }
        return c2269161Dl1;
    }
}
