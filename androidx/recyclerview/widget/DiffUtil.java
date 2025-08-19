package androidx.recyclerview.widget;

import X.C1AJ7;
import X.C1AJZ;
import X.C2181471AJa;
import X.C2181481AJb;
import Y.AComparatorS96S0000000_46;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes42.dex */
public class DiffUtil {
    public static final Comparator<C1AJZ> SNAKE_COMPARATOR = new AComparatorS96S0000000_46(0);

    public static abstract class Callback {
        public abstract boolean areContentsTheSame(int i, int i2);

        public abstract boolean areItemsTheSame(int i, int i2);

        public Object getChangePayload(int i, int i2) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    /* loaded from: classes53.dex */
    public static abstract class ItemCallback<T> {
        public abstract boolean areContentsTheSame(T t2, T t3);

        public abstract boolean areItemsTheSame(T t2, T t3);

        public Object getChangePayload(T t2, T t3) {
            return null;
        }
    }

    public static class DiffResult {
        public final Callback mCallback;
        public final boolean mDetectMoves;
        public final int[] mNewItemStatuses;
        public final int mNewListSize;
        public final int[] mOldItemStatuses;
        public final int mOldListSize;
        public final List<C1AJZ> mSnakes;

        public List<C1AJZ> getSnakes() {
            return this.mSnakes;
        }

        private void addRootSnake() {
            C1AJZ c1ajz;
            if (this.mSnakes.isEmpty() || (c1ajz = this.mSnakes.get(0)) == null || c1ajz.LIZ != 0 || c1ajz.LIZIZ != 0) {
                C1AJZ c1ajz2 = new C1AJZ();
                c1ajz2.LIZ = 0;
                c1ajz2.LIZIZ = 0;
                c1ajz2.LIZLLL = false;
                c1ajz2.LIZJ = 0;
                c1ajz2.LJ = false;
                this.mSnakes.add(0, c1ajz2);
            }
        }

        private void findMatchingItems() {
            int i;
            int i2 = this.mOldListSize;
            int i3 = this.mNewListSize;
            for (int size = this.mSnakes.size() - 1; size >= 0; size--) {
                C1AJZ c1ajz = this.mSnakes.get(size);
                int i4 = c1ajz.LIZ;
                int i5 = c1ajz.LIZJ;
                int i6 = i4 + i5;
                int i7 = c1ajz.LIZIZ + i5;
                if (this.mDetectMoves) {
                    while (i2 > i6) {
                        findAddition(i2, i3, size);
                        i2--;
                    }
                    while (i3 > i7) {
                        findRemoval(i2, i3, size);
                        i3--;
                    }
                }
                for (int i8 = 0; i8 < c1ajz.LIZJ; i8++) {
                    int i9 = c1ajz.LIZ + i8;
                    int i10 = c1ajz.LIZIZ + i8;
                    if (this.mCallback.areContentsTheSame(i9, i10)) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    this.mOldItemStatuses[i9] = (i10 << 5) | i;
                    this.mNewItemStatuses[i10] = (i9 << 5) | i;
                }
                i2 = c1ajz.LIZ;
                i3 = c1ajz.LIZIZ;
            }
        }

        public void dispatchUpdatesTo(RecyclerView.Adapter adapter) {
            dispatchUpdatesTo(new AdapterListUpdateCallback(adapter));
        }

        public int convertNewPositionToOld(int i) {
            if (i >= 0 && i < this.mNewListSize) {
                int i2 = this.mNewItemStatuses[i];
                if ((i2 & 31) == 0) {
                    return -1;
                }
                return i2 >> 5;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Index out of bounds - passed position = ");
            sb.append(i);
            sb.append(", new list size = ");
            sb.append(this.mNewListSize);
            throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
        }

        public int convertOldPositionToNew(int i) {
            if (i >= 0 && i < this.mOldListSize) {
                int i2 = this.mOldItemStatuses[i];
                if ((i2 & 31) == 0) {
                    return -1;
                }
                return i2 >> 5;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Index out of bounds - passed position = ");
            sb.append(i);
            sb.append(", old list size = ");
            sb.append(this.mOldListSize);
            throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v3, types: [X.1AJ7, androidx.recyclerview.widget.ListUpdateCallback] */
        /* JADX WARN: Type inference failed for: r10v4, types: [X.1AJ7] */
        /* JADX WARN: Type inference failed for: r10v5, types: [androidx.recyclerview.widget.ListUpdateCallback] */
        /* JADX WARN: Type inference failed for: r10v8 */
        /* JADX WARN: Type inference failed for: r10v9 */
        /* JADX WARN: Type inference failed for: r8v1, types: [androidx.recyclerview.widget.DiffUtil$DiffResult] */
        /* JADX WARN: Type inference failed for: r8v2, types: [androidx.recyclerview.widget.DiffUtil$DiffResult] */
        /* JADX WARN: Type inference failed for: r8v3, types: [androidx.recyclerview.widget.DiffUtil$DiffResult] */
        /* JADX WARN: Type inference failed for: r8v4 */
        /* JADX WARN: Type inference failed for: r8v5 */
        public void dispatchUpdatesTo(final ListUpdateCallback listUpdateCallback) {
            ListUpdateCallback listUpdateCallback2;
            if (listUpdateCallback instanceof C1AJ7) {
                listUpdateCallback2 = (C1AJ7) listUpdateCallback;
            } else {
                listUpdateCallback2 = new ListUpdateCallback(listUpdateCallback) { // from class: X.1AJ7
                    public final ListUpdateCallback a;
                    public int b;
                    public int c = -1;
                    public int d = -1;
                    public Object e;

                    public final void LIZ() {
                        int i = this.b;
                        if (i == 0) {
                            return;
                        }
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    this.a.onChanged(this.c, this.d, this.e);
                                }
                            } else {
                                this.a.onRemoved(this.c, this.d);
                            }
                        } else {
                            this.a.onInserted(this.c, this.d);
                        }
                        this.e = null;
                        this.b = 0;
                    }

                    {
                        this.a = listUpdateCallback;
                    }

                    @Override // androidx.recyclerview.widget.ListUpdateCallback
                    public final void onMoved(int i, int i2) {
                        LIZ();
                        this.a.onMoved(i, i2);
                    }

                    @Override // androidx.recyclerview.widget.ListUpdateCallback
                    public final void onRemoved(int i, int i2) {
                        int i3;
                        if (this.b == 2 && (i3 = this.c) >= i && i3 <= i + i2) {
                            this.d += i2;
                            this.c = i;
                        } else {
                            LIZ();
                            this.c = i;
                            this.d = i2;
                            this.b = 2;
                        }
                    }

                    @Override // androidx.recyclerview.widget.ListUpdateCallback
                    public final void onInserted(int i, int i2) {
                        int i3;
                        if (this.b == 1 && i >= (i3 = this.c)) {
                            int i4 = this.d;
                            if (i <= i3 + i4) {
                                this.d = i4 + i2;
                                this.c = Math.min(i, i3);
                                return;
                            }
                        }
                        LIZ();
                        this.c = i;
                        this.d = i2;
                        this.b = 1;
                    }

                    @Override // androidx.recyclerview.widget.ListUpdateCallback
                    public final void onChanged(int i, int i2, Object obj) {
                        int i3;
                        if (this.b == 3) {
                            int i4 = this.c;
                            int i5 = this.d;
                            if (i <= i4 + i5 && (i3 = i + i2) >= i4 && this.e == obj) {
                                this.c = Math.min(i, i4);
                                this.d = Math.max(i5 + i4, i3) - this.c;
                                return;
                            }
                        }
                        LIZ();
                        this.c = i;
                        this.d = i2;
                        this.e = obj;
                        this.b = 3;
                    }
                };
            }
            ArrayList arrayList = new ArrayList();
            DiffResult diffResult = this;
            int i = diffResult.mOldListSize;
            int i2 = diffResult.mNewListSize;
            int size = diffResult.mSnakes.size() - 1;
            ?? r8 = diffResult;
            ?? r10 = listUpdateCallback2;
            while (size >= 0) {
                C1AJZ c1ajz = r8.mSnakes.get(size);
                int i3 = c1ajz.LIZJ;
                int i4 = c1ajz.LIZ + i3;
                int i5 = c1ajz.LIZIZ + i3;
                if (i4 < i) {
                    r8.dispatchRemovals(arrayList, r10, i4, i - i4, i4);
                }
                if (i5 < i2) {
                    r8 = r8;
                    arrayList = arrayList;
                    r10 = r10;
                    r8.dispatchAdditions(arrayList, r10, i4, i2 - i5, i5);
                }
                for (int i6 = i3 - 1; i6 >= 0; i6--) {
                    int[] iArr = r8.mOldItemStatuses;
                    int i7 = c1ajz.LIZ;
                    if ((iArr[i7 + i6] & 31) == 2) {
                        r10.onChanged(i7 + i6, 1, r8.mCallback.getChangePayload(i7 + i6, c1ajz.LIZIZ + i6));
                    }
                }
                i = c1ajz.LIZ;
                i2 = c1ajz.LIZIZ;
                size--;
                r8 = r8;
                r10 = r10;
            }
            r10.LIZ();
        }

        private void findAddition(int i, int i2, int i3) {
            if (this.mOldItemStatuses[i - 1] != 0) {
                return;
            }
            findMatchingItem(i, i2, i3, false);
        }

        private void findRemoval(int i, int i2, int i3) {
            if (this.mNewItemStatuses[i2 - 1] != 0) {
                return;
            }
            findMatchingItem(i, i2, i3, true);
        }

        public static C2181481AJb removePostponedUpdate(List<C2181481AJb> list, int i, boolean z) {
            int i2;
            int size = list.size() - 1;
            while (size >= 0) {
                C2181481AJb c2181481AJb = list.get(size);
                if (c2181481AJb.LIZ == i && c2181481AJb.LIZJ == z) {
                    list.remove(size);
                    while (size < list.size()) {
                        C2181481AJb c2181481AJb2 = list.get(size);
                        int i3 = c2181481AJb2.LIZIZ;
                        if (z) {
                            i2 = 1;
                        } else {
                            i2 = -1;
                        }
                        c2181481AJb2.LIZIZ = i3 + i2;
                        size++;
                    }
                    return c2181481AJb;
                }
                size--;
            }
            return null;
        }

        private boolean findMatchingItem(int i, int i2, int i3, boolean z) {
            int i4;
            int i5;
            if (z) {
                i2--;
                i5 = i;
                i4 = i2;
            } else {
                i4 = i - 1;
                i5 = i4;
            }
            while (i3 >= 0) {
                C1AJZ c1ajz = this.mSnakes.get(i3);
                int i6 = c1ajz.LIZ;
                int i7 = c1ajz.LIZJ;
                int i8 = i6 + i7;
                int i9 = c1ajz.LIZIZ + i7;
                int i10 = 8;
                if (z) {
                    for (int i11 = i5 - 1; i11 >= i8; i11--) {
                        if (this.mCallback.areItemsTheSame(i11, i4)) {
                            if (!this.mCallback.areContentsTheSame(i11, i4)) {
                                i10 = 4;
                            }
                            this.mNewItemStatuses[i4] = (i11 << 5) | 16;
                            this.mOldItemStatuses[i11] = (i4 << 5) | i10;
                            return true;
                        }
                    }
                } else {
                    for (int i12 = i2 - 1; i12 >= i9; i12--) {
                        if (this.mCallback.areItemsTheSame(i4, i12)) {
                            if (!this.mCallback.areContentsTheSame(i4, i12)) {
                                i10 = 4;
                            }
                            int i13 = i - 1;
                            this.mOldItemStatuses[i13] = (i12 << 5) | 16;
                            this.mNewItemStatuses[i12] = (i13 << 5) | i10;
                            return true;
                        }
                    }
                }
                i5 = c1ajz.LIZ;
                i2 = c1ajz.LIZIZ;
                i3--;
            }
            return false;
        }

        public DiffResult(Callback callback, List<C1AJZ> list, int[] iArr, int[] iArr2, boolean z) {
            this.mSnakes = list;
            this.mOldItemStatuses = iArr;
            this.mNewItemStatuses = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.mCallback = callback;
            this.mOldListSize = callback.getOldListSize();
            this.mNewListSize = callback.getNewListSize();
            this.mDetectMoves = z;
            addRootSnake();
            findMatchingItems();
        }

        private void dispatchAdditions(List<C2181481AJb> list, ListUpdateCallback listUpdateCallback, int i, int i2, int i3) {
            if (!this.mDetectMoves) {
                listUpdateCallback.onInserted(i, i2);
                return;
            }
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                int i5 = i3 + i4;
                int i6 = this.mNewItemStatuses[i5];
                int i7 = i6 & 31;
                if (i7 != 0) {
                    if (i7 != 4 && i7 != 8) {
                        if (i7 == 16) {
                            list.add(new C2181481AJb(i5, i, false));
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unknown flag for pos ");
                            sb.append(i5);
                            sb.append(" ");
                            sb.append(Long.toBinaryString(i7));
                            throw new IllegalStateException(StringBuilderCache.release(sb));
                        }
                    } else {
                        int i8 = i6 >> 5;
                        listUpdateCallback.onMoved(removePostponedUpdate(list, i8, true).LIZIZ, i);
                        if (i7 == 4) {
                            listUpdateCallback.onChanged(i, 1, this.mCallback.getChangePayload(i8, i5));
                        }
                    }
                } else {
                    listUpdateCallback.onInserted(i, 1);
                    Iterator<C2181481AJb> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().LIZIZ++;
                    }
                }
            }
        }

        private void dispatchRemovals(List<C2181481AJb> list, ListUpdateCallback listUpdateCallback, int i, int i2, int i3) {
            if (!this.mDetectMoves) {
                listUpdateCallback.onRemoved(i, i2);
                return;
            }
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                int i5 = i3 + i4;
                int i6 = this.mOldItemStatuses[i5];
                int i7 = i6 & 31;
                if (i7 != 0) {
                    if (i7 != 4 && i7 != 8) {
                        if (i7 == 16) {
                            list.add(new C2181481AJb(i5, i + i4, true));
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unknown flag for pos ");
                            sb.append(i5);
                            sb.append(" ");
                            sb.append(Long.toBinaryString(i7));
                            throw new IllegalStateException(StringBuilderCache.release(sb));
                        }
                    } else {
                        int i8 = i6 >> 5;
                        C2181481AJb c2181481AJbRemovePostponedUpdate = removePostponedUpdate(list, i8, false);
                        listUpdateCallback.onMoved(i + i4, c2181481AJbRemovePostponedUpdate.LIZIZ - 1);
                        if (i7 == 4) {
                            listUpdateCallback.onChanged(c2181481AJbRemovePostponedUpdate.LIZIZ - 1, 1, this.mCallback.getChangePayload(i5, i8));
                        }
                    }
                } else {
                    listUpdateCallback.onRemoved(i + i4, 1);
                    Iterator<C2181481AJb> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().LIZIZ--;
                    }
                }
            }
        }
    }

    public static DiffResult calculateDiff(Callback callback) {
        return calculateDiff(callback, true);
    }

    public static DiffResult calculateDiff(Callback callback, boolean z) {
        C2181471AJa c2181471AJa;
        int oldListSize = callback.getOldListSize();
        int newListSize = callback.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C2181471AJa(oldListSize, newListSize));
        int iAbs = oldListSize + newListSize + Math.abs(oldListSize - newListSize);
        int i = iAbs * 2;
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C2181471AJa c2181471AJa2 = (C2181471AJa) arrayList2.remove(arrayList2.size() - 1);
            C1AJZ c1ajzDiffPartial = diffPartial(callback, c2181471AJa2.LIZ, c2181471AJa2.LIZIZ, c2181471AJa2.LIZJ, c2181471AJa2.LIZLLL, iArr, iArr2, iAbs);
            if (c1ajzDiffPartial != null) {
                if (c1ajzDiffPartial.LIZJ > 0) {
                    arrayList.add(c1ajzDiffPartial);
                }
                c1ajzDiffPartial.LIZ += c2181471AJa2.LIZ;
                c1ajzDiffPartial.LIZIZ += c2181471AJa2.LIZJ;
                if (arrayList3.isEmpty()) {
                    c2181471AJa = new C2181471AJa();
                } else {
                    c2181471AJa = (C2181471AJa) arrayList3.remove(arrayList3.size() - 1);
                }
                c2181471AJa.LIZ = c2181471AJa2.LIZ;
                c2181471AJa.LIZJ = c2181471AJa2.LIZJ;
                if (c1ajzDiffPartial.LJ) {
                    c2181471AJa.LIZIZ = c1ajzDiffPartial.LIZ;
                    c2181471AJa.LIZLLL = c1ajzDiffPartial.LIZIZ;
                } else if (c1ajzDiffPartial.LIZLLL) {
                    c2181471AJa.LIZIZ = c1ajzDiffPartial.LIZ - 1;
                    c2181471AJa.LIZLLL = c1ajzDiffPartial.LIZIZ;
                } else {
                    c2181471AJa.LIZIZ = c1ajzDiffPartial.LIZ;
                    c2181471AJa.LIZLLL = c1ajzDiffPartial.LIZIZ - 1;
                }
                arrayList2.add(c2181471AJa);
                if (c1ajzDiffPartial.LJ) {
                    if (c1ajzDiffPartial.LIZLLL) {
                        int i2 = c1ajzDiffPartial.LIZ;
                        int i3 = c1ajzDiffPartial.LIZJ;
                        c2181471AJa2.LIZ = i2 + i3 + 1;
                        c2181471AJa2.LIZJ = c1ajzDiffPartial.LIZIZ + i3;
                    } else {
                        int i4 = c1ajzDiffPartial.LIZ;
                        int i5 = c1ajzDiffPartial.LIZJ;
                        c2181471AJa2.LIZ = i4 + i5;
                        c2181471AJa2.LIZJ = c1ajzDiffPartial.LIZIZ + i5 + 1;
                    }
                } else {
                    int i6 = c1ajzDiffPartial.LIZ;
                    int i7 = c1ajzDiffPartial.LIZJ;
                    c2181471AJa2.LIZ = i6 + i7;
                    c2181471AJa2.LIZJ = c1ajzDiffPartial.LIZIZ + i7;
                }
                arrayList2.add(c2181471AJa2);
            } else {
                arrayList3.add(c2181471AJa2);
            }
        }
        Collections.sort(arrayList, SNAKE_COMPARATOR);
        return new DiffResult(callback, arrayList, iArr, iArr2, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00df A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ff A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1AJZ diffPartial(androidx.recyclerview.widget.DiffUtil.Callback r17, int r18, int r19, int r20, int r21, int[] r22, int[] r23, int r24) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.diffPartial(androidx.recyclerview.widget.DiffUtil$Callback, int, int, int, int, int[], int[], int):X.1AJZ");
    }
}
