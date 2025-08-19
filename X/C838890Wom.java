package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wom, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838890Wom {
    public static List LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ArrayList arrayList = new ArrayList();
        if (!(view instanceof ViewGroup)) {
            arrayList.add(view);
            return arrayList;
        }
        List<View> children = DitoUIUtils.INSTANCE.getChildren(view);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(children, 10));
        Iterator<T> it = children.iterator();
        while (it.hasNext()) {
            arrayList2.add(LIZ((View) it.next()));
        }
        arrayList.addAll(CollectionsKt__IterablesKt.flatten(arrayList2));
        return arrayList;
    }
}
