package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Fade;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Np1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609720Np1 {
    public static final /* synthetic */ int LIZ = 0;

    public static Transition LIZIZ(Fade fade, Set set) {
        if (set.isEmpty()) {
            return null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            fade.addTarget(((Number) it.next()).intValue());
        }
        return fade;
    }

    public static void LIZ(List list, ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            arrayList.add(childAt);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view.getId() != -1) {
                ((ArrayList) list).add(Integer.valueOf(view.getId()));
            }
            if (view instanceof ViewGroup) {
                LIZ(list, (ViewGroup) view);
            }
        }
    }
}
