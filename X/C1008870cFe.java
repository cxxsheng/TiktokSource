package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0cFe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008870cFe {
    public static final View LIZ(View host, String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(host, "host");
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "c1342", false, 2, (Object) null)) {
            ViewParent parent = host.getParent();
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                while (viewGroup != null) {
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = viewGroup.getChildAt(i);
                        Intrinsics.checkNotNull(childAt);
                        Intrinsics.checkNotNullParameter(childAt, "<this>");
                        Map<String, Object> mapLJIIIZ = C1008860cFd.LJIIIZ(childAt, null);
                        if (mapLJIIIZ != null) {
                            obj = mapLJIIIZ.get("btm");
                        } else {
                            obj = null;
                        }
                        if (Intrinsics.areEqual(obj, "a2552.b9338.c0.d0")) {
                            return childAt;
                        }
                    }
                    ViewParent parent2 = viewGroup.getParent();
                    if (!(parent2 instanceof ViewGroup)) {
                        break;
                    }
                    viewGroup = (ViewGroup) parent2;
                }
            }
        }
        return host;
    }
}
