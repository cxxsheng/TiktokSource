package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.locallife.dito.core.BaseDitoView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cCx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007200cCx {
    public static final List LIZ(BaseDitoView rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        ArrayList arrayList = new ArrayList();
        LIZIZ(arrayList, rootView, 0, CollectionsKt__CollectionsKt.emptyList());
        return arrayList;
    }

    public static final void LIZIZ(List<C969520bEB> list, View view, int i, List<Integer> list2) {
        if (!(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        boolean z = false;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof ViewGroup) {
                LIZIZ(list, childAt, i + 1, CollectionsKt___CollectionsKt.plus((Collection<? extends Integer>) list2, Integer.valueOf(i2)));
                z = true;
            }
        }
        if (!z) {
            int childCount2 = viewGroup.getChildCount();
            int id = viewGroup.getId();
            String name = view.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "view.javaClass.name");
            ((ArrayList) list).add(new C969520bEB(i, name, childCount2, id, list2));
        }
    }
}
