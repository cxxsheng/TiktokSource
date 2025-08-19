package X;

import android.util.LongSparseArray;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PYQ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PYQ {
    public static void LIZ(Function1 cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        if (!C0PYS.LJ) {
            return;
        }
        KtvContext.L1.getClass();
        LongSparseArray<C0PYS> longSparseArray = C0PWP.LJI().G;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            C0PYS c0pysValueAt = longSparseArray.valueAt(i);
            Intrinsics.checkNotNullExpressionValue(c0pysValueAt, "valueAt(...)");
            cb.invoke(c0pysValueAt);
        }
    }
}
