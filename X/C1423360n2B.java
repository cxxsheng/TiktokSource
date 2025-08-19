package X;

import com.bytedance.android.annie.api.container.HybridDialog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n2B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423360n2B {
    public static final Map<String, HybridDialog> LIZ = new LinkedHashMap();

    @JvmStatic
    public static final void LIZIZ(HybridDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Object obj = "";
        for (Object obj2 : ((LinkedHashMap) LIZ).keySet()) {
            if (Intrinsics.areEqual(((LinkedHashMap) LIZ).get(obj2), dialog)) {
                obj = obj2;
            }
        }
        LIZ.remove(obj);
    }

    @JvmStatic
    public static final void LIZ(String scheme, HybridDialog dialog) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Map<String, HybridDialog> map = LIZ;
        if (((LinkedHashMap) map).get(scheme) == null) {
            map.put(scheme, dialog);
        } else {
            dialog.dismissAllowingStateLoss();
        }
    }
}
