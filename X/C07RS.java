package X;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07RS, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07RS {
    public static void LIZ(C1904207Rd item, C07RT holder, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(holder, "holder");
        item.n = z;
        if (holder.e.isChecked() != z) {
            holder.e.LJ(false, true);
        }
    }

    public static void LIZIZ(C849740XEz adapter, C1904207Rd item, boolean z) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(item, "item");
        List<?> list = adapter.a;
        Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends C1904207Rd>) list, item);
        item.n = z;
        if (iIndexOf >= 0 && iIndexOf < adapter.a.size()) {
            adapter.notifyItemChanged(iIndexOf);
        }
    }
}
