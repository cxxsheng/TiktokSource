package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e02, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076070e02 {
    public static final Map<String, Rect> LIZ;

    static {
        new Rect();
        LIZ = new LinkedHashMap();
    }

    public static Rect LIZ(View view) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        Rect rect = new Rect();
        View rootView = view.getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
        Object obj = null;
        for (ViewParent parent = view.getParent(); parent != null && !Intrinsics.areEqual(parent, rootView); parent = parent.getParent()) {
            if (parent instanceof InterfaceC285530B0y) {
                obj = parent;
            }
        }
        Object obj2 = (InterfaceC285530B0y) obj;
        if (obj2 == null) {
            return rect;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        if ((obj2 instanceof View) && (view2 = (View) obj2) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr2);
            int i = iArr2[0] - iArr[0];
            rect.left = i;
            rect.top = iArr2[1] - iArr[1];
            rect.right = i + view.getWidth();
            rect.bottom = rect.top + view.getHeight();
        }
        return rect;
    }

    public static Rect LIZIZ(Rect expandedBound) {
        Intrinsics.checkNotNullParameter(expandedBound, "expandedBound");
        Rect rect = new Rect(expandedBound);
        Map<String, Rect> map = LIZ;
        if (!map.isEmpty()) {
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                if (Rect.intersects(rect, (Rect) entry.getValue())) {
                    if (rect.top < ((Rect) entry.getValue()).bottom && ((Rect) entry.getValue()).bottom < rect.bottom) {
                        rect.top = ((Rect) entry.getValue()).bottom;
                    } else if (rect.top < ((Rect) entry.getValue()).top && ((Rect) entry.getValue()).top < rect.bottom) {
                        rect.bottom = ((Rect) entry.getValue()).top;
                    }
                }
            }
        }
        return rect;
    }

    public static void LIZJ(String label, Rect rect) {
        Intrinsics.checkNotNullParameter(label, "label");
        if (rect == null) {
            LIZ.remove(label);
        } else {
            LIZ.put(label, rect);
        }
    }
}
