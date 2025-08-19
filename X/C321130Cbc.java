package X;

import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import java.util.ArrayList;

/* renamed from: X.0Cbc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321130Cbc {
    public static void LIZ(DiffUtil.DiffResult diffResult, C321150Cbe c321150Cbe) {
        final ArrayList arrayList = new ArrayList();
        final boolean z = false;
        diffResult.dispatchUpdatesTo(new ListUpdateCallback() { // from class: X.0Cbd
            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onMoved(int i, int i2) {
                throw new UnsupportedOperationException("不支持move");
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onInserted(int i, int i2) {
                arrayList.add(new C318510CTu(1, i, i2, null));
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onRemoved(int i, int i2) {
                arrayList.add(new C318510CTu(2, i, i2, null));
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onChanged(int i, int i2, Object obj) {
                if (z) {
                    arrayList.add(new C318510CTu(3, i, i2, obj));
                }
            }
        });
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C318510CTu c318510CTu = (C318510CTu) arrayList.get(size);
            int i = c318510CTu.LIZ;
            if (i != 1) {
                if (i == 2) {
                    c321150Cbe.onRemoved(c318510CTu.LIZIZ, c318510CTu.LIZJ);
                    int size2 = arrayList.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        C318510CTu c318510CTu2 = (C318510CTu) arrayList.get(i2);
                        if (c318510CTu2 != c318510CTu) {
                            int i3 = c318510CTu.LIZIZ;
                            int i4 = c318510CTu2.LIZIZ;
                            if (i3 < i4) {
                                c318510CTu2.LIZIZ = i4 - c318510CTu.LIZJ;
                            }
                        }
                    }
                }
            } else {
                c321150Cbe.onInserted(c318510CTu.LIZIZ, c318510CTu.LIZJ);
                int size3 = arrayList.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    C318510CTu c318510CTu3 = (C318510CTu) arrayList.get(i5);
                    if (c318510CTu3 != c318510CTu) {
                        int i6 = c318510CTu.LIZIZ;
                        int i7 = c318510CTu3.LIZIZ;
                        if (i6 <= i7) {
                            c318510CTu3.LIZIZ = i7 + c318510CTu.LIZJ;
                        }
                    }
                }
            }
        }
    }
}
