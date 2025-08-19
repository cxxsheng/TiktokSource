package X;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NNE, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NNE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Rect visibleArea, C0NN9 c0nn9, List result) {
        List<C0NN9> listLJJJJIZL;
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        Intrinsics.checkNotNullParameter(result, "result");
        if (c0nn9 == null) {
            return;
        }
        if (c0nn9 instanceof C0NNC) {
            C0NN9 c0nn92 = ((C0NNC) c0nn9).a;
            if (c0nn92 != null && (listLJJJJIZL = c0nn92.LJJJJIZL(visibleArea)) != null) {
                ((ArrayList) result).addAll(listLJJJJIZL);
                return;
            }
            return;
        }
        if (c0nn9 instanceof C0NND) {
            Iterator<T> it = ((C0NND) c0nn9).a.iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(result, ((C0NN9) it.next()).LJJJJIZL(visibleArea));
            }
            return;
        }
        ((ArrayList) result).addAll(c0nn9.LJJJJIZL(visibleArea));
    }
}
