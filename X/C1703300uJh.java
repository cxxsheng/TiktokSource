package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703300uJh {
    public static final Map<String, Set<Object>> LIZ = new LinkedHashMap();
    public static final Map<String, Set<Object>> LIZIZ = new LinkedHashMap();

    public static void LIZIZ(String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        LIZ.remove(groupId);
        LIZIZ.remove(groupId);
    }

    public static void LIZ(View view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (str == null) {
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup) || parent == null || (str = Integer.valueOf(parent.hashCode()).toString()) == null) {
                return;
            }
        }
        LIZIZ(str);
    }
}
