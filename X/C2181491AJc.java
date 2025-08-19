package X;

import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import java.util.ArrayList;

/* renamed from: X.1AJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181491AJc {
    public static void LIZ(DiffUtil.DiffResult diffResult, ListUpdateCallback listUpdateCallback) {
        final ArrayList arrayList = new ArrayList();
        final boolean z = true;
        diffResult.dispatchUpdatesTo(new ListUpdateCallback() { // from class: X.1AJe
            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onMoved(int i, int i2) {
                throw new UnsupportedOperationException("不支持move");
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onInserted(int i, int i2) {
                arrayList.add(new C2181501AJd(1, i, i2, null));
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onRemoved(int i, int i2) {
                arrayList.add(new C2181501AJd(2, i, i2, null));
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onChanged(int i, int i2, Object obj) {
                if (z) {
                    arrayList.add(new C2181501AJd(3, i, i2, obj));
                }
            }
        });
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C2181501AJd c2181501AJd = (C2181501AJd) arrayList.get(size);
            int i = c2181501AJd.LIZ;
            int i2 = 0;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        listUpdateCallback.onChanged(c2181501AJd.LIZIZ, c2181501AJd.LIZJ, c2181501AJd.LIZLLL);
                    }
                } else {
                    listUpdateCallback.onRemoved(c2181501AJd.LIZIZ, c2181501AJd.LIZJ);
                    int size2 = arrayList.size();
                    while (i2 < size2) {
                        C2181501AJd c2181501AJd2 = (C2181501AJd) arrayList.get(i2);
                        if (c2181501AJd2 != c2181501AJd) {
                            int i3 = c2181501AJd.LIZIZ;
                            int i4 = c2181501AJd2.LIZIZ;
                            if (i3 < i4) {
                                c2181501AJd2.LIZIZ = i4 - c2181501AJd.LIZJ;
                            }
                            i2++;
                        }
                    }
                }
            } else {
                listUpdateCallback.onInserted(c2181501AJd.LIZIZ, c2181501AJd.LIZJ);
                int size3 = arrayList.size();
                while (i2 < size3) {
                    C2181501AJd c2181501AJd3 = (C2181501AJd) arrayList.get(i2);
                    if (c2181501AJd3 != c2181501AJd) {
                        int i5 = c2181501AJd.LIZIZ;
                        int i6 = c2181501AJd3.LIZIZ;
                        if (i5 <= i6) {
                            c2181501AJd3.LIZIZ = i6 + c2181501AJd.LIZJ;
                        }
                        i2++;
                    }
                }
            }
        }
    }
}
