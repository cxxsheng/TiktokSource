package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RD6, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RD6 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final List<C685330Qng> LIZ(C0RDA toolbarManager) {
        int i;
        Intrinsics.checkNotNullParameter(toolbarManager, "toolbarManager");
        ArrayList arrayList = new ArrayList();
        List<C685330Qng> items = toolbarManager.getItems();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : items) {
            if (((C685330Qng) obj).s) {
                arrayList2.add(obj);
            }
        }
        int iBh = toolbarManager.bh();
        if (arrayList2.size() > iBh) {
            if (toolbarManager.eh() != null) {
                i = 1;
            } else {
                i = 0;
            }
            arrayList.addAll(arrayList2.subList(iBh - i, arrayList2.size()));
        }
        return arrayList;
    }

    @JvmStatic
    public static final List LIZIZ(int i, List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((C685330Qng) obj).s) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.size() > i) {
            arrayList.addAll(arrayList2.subList(0, i));
            return arrayList;
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }
}
