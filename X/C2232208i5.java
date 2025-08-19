package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.commerce.base.view.ViewKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08i5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2232208i5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List list, boolean z) {
        List<View> children;
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (!arrayList.isEmpty()) {
                    View view = (View) CollectionsKt__MutableCollectionsKt.removeFirst(arrayList);
                    if (view instanceof C10726041h) {
                        view.setEnabled(z);
                    }
                    if ((view instanceof ViewGroup) && (children = ViewKt.getChildren(view)) != null && !children.isEmpty()) {
                        arrayList.addAll(ViewKt.getChildren(view));
                    }
                }
            }
        }
    }
}
