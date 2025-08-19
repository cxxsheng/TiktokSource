package androidx.recyclerview.widget;

import X.C2289331EcS;
import X.InterfaceC2289521Ecl;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes46.dex */
public class ChildHelper {
    public final InterfaceC2289521Ecl mCallback;
    public final Bucket mBucket = new Bucket();
    public final List<View> mHiddenViews = new ArrayList();

    public static class Bucket {
        public long mData;
        public Bucket mNext;

        private void ensureNext() {
            if (this.mNext == null) {
                this.mNext = new Bucket();
            }
        }

        public void reset() {
            this.mData = 0L;
            Bucket bucket = this.mNext;
            if (bucket != null) {
                bucket.reset();
            }
        }

        public String toString() {
            if (this.mNext == null) {
                return Long.toBinaryString(this.mData);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mNext.toString());
            sb.append("xx");
            sb.append(Long.toBinaryString(this.mData));
            return StringBuilderCache.release(sb);
        }

        public void clear(int i) {
            if (i >= 64) {
                Bucket bucket = this.mNext;
                if (bucket != null) {
                    bucket.clear(i - 64);
                    return;
                }
                return;
            }
            this.mData &= ~(1 << i);
        }

        public boolean get(int i) {
            if (i >= 64) {
                ensureNext();
                return this.mNext.get(i - 64);
            }
            if ((this.mData & (1 << i)) != 0) {
                return true;
            }
            return false;
        }

        public void set(int i) {
            if (i >= 64) {
                ensureNext();
                this.mNext.set(i - 64);
            } else {
                this.mData |= 1 << i;
            }
        }

        public int countOnesBefore(int i) {
            Bucket bucket = this.mNext;
            if (bucket == null) {
                if (i >= 64) {
                    return Long.bitCount(this.mData);
                }
                return Long.bitCount(this.mData & ((1 << i) - 1));
            }
            if (i < 64) {
                return Long.bitCount(this.mData & ((1 << i) - 1));
            }
            return bucket.countOnesBefore(i - 64) + Long.bitCount(this.mData);
        }

        public boolean remove(int i) {
            boolean z;
            if (i >= 64) {
                ensureNext();
                return this.mNext.remove(i - 64);
            }
            long j = 1 << i;
            long j2 = this.mData;
            if ((j2 & j) != 0) {
                z = true;
            } else {
                z = false;
            }
            long j3 = j2 & (~j);
            this.mData = j3;
            long j4 = j - 1;
            this.mData = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
            Bucket bucket = this.mNext;
            if (bucket != null) {
                if (bucket.get(0)) {
                    set(63);
                }
                this.mNext.remove(0);
            }
            return z;
        }

        public void insert(int i, boolean z) {
            boolean z2;
            if (i >= 64) {
                ensureNext();
                this.mNext.insert(i - 64, z);
                return;
            }
            long j = this.mData;
            if ((Long.MIN_VALUE & j) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            long j2 = (1 << i) - 1;
            this.mData = ((j & (~j2)) << 1) | (j & j2);
            if (z) {
                set(i);
            } else {
                clear(i);
            }
            if (!z2 && this.mNext == null) {
                return;
            }
            ensureNext();
            this.mNext.insert(0, z2);
        }
    }

    public int getChildCount() {
        return ((C2289331EcS) this.mCallback).LIZ() - this.mHiddenViews.size();
    }

    public int getUnfilteredChildCount() {
        return ((C2289331EcS) this.mCallback).LIZ();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mBucket.toString());
        sb.append(", hidden list:");
        sb.append(this.mHiddenViews.size());
        return StringBuilderCache.release(sb);
    }

    public void removeAllViewsUnfiltered() {
        this.mBucket.reset();
        int size = this.mHiddenViews.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            InterfaceC2289521Ecl interfaceC2289521Ecl = this.mCallback;
            View view = this.mHiddenViews.get(size);
            C2289331EcS c2289331EcS = (C2289331EcS) interfaceC2289521Ecl;
            c2289331EcS.getClass();
            RecyclerView.ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                childViewHolderInt.onLeftHiddenState(c2289331EcS.LIZ);
            }
            this.mHiddenViews.remove(size);
        }
        C2289331EcS c2289331EcS2 = (C2289331EcS) this.mCallback;
        int iLIZ = c2289331EcS2.LIZ();
        for (int i = 0; i < iLIZ; i++) {
            View childAt = c2289331EcS2.LIZ.getChildAt(i);
            c2289331EcS2.LIZ.dispatchChildDetached(childAt);
            childAt.clearAnimation();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c2289331EcS2.LIZ);
    }

    public boolean isHidden(View view) {
        return this.mHiddenViews.contains(view);
    }

    public View getChildAt(int i) {
        return ((C2289331EcS) this.mCallback).LIZ.getChildAt(getOffset(i));
    }

    public View getUnfilteredChildAt(int i) {
        return ((C2289331EcS) this.mCallback).LIZ.getChildAt(i);
    }

    public ChildHelper(InterfaceC2289521Ecl interfaceC2289521Ecl) {
        this.mCallback = interfaceC2289521Ecl;
    }

    private void hideViewInternal(View view) {
        this.mHiddenViews.add(view);
        C2289331EcS c2289331EcS = (C2289331EcS) this.mCallback;
        c2289331EcS.getClass();
        RecyclerView.ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            childViewHolderInt.onEnteredHiddenState(c2289331EcS.LIZ);
        }
    }

    private boolean unhideViewInternal(View view) {
        if (this.mHiddenViews.remove(view)) {
            C2289331EcS c2289331EcS = (C2289331EcS) this.mCallback;
            c2289331EcS.getClass();
            RecyclerView.ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                childViewHolderInt.onLeftHiddenState(c2289331EcS.LIZ);
                return true;
            }
            return true;
        }
        return false;
    }

    public int indexOfChild(View view) {
        int iIndexOfChild = ((C2289331EcS) this.mCallback).LIZ.indexOfChild(view);
        if (iIndexOfChild == -1 || this.mBucket.get(iIndexOfChild)) {
            return -1;
        }
        return iIndexOfChild - this.mBucket.countOnesBefore(iIndexOfChild);
    }

    public void removeView(View view) {
        int iIndexOfChild = ((C2289331EcS) this.mCallback).LIZ.indexOfChild(view);
        if (iIndexOfChild < 0) {
            return;
        }
        if (this.mBucket.remove(iIndexOfChild)) {
            unhideViewInternal(view);
        }
        ((C2289331EcS) this.mCallback).LIZIZ(iIndexOfChild);
    }

    private int getOffset(int i) {
        if (i < 0) {
            return -1;
        }
        int iLIZ = ((C2289331EcS) this.mCallback).LIZ();
        int i2 = i;
        while (i2 < iLIZ) {
            int iCountOnesBefore = i - (i2 - this.mBucket.countOnesBefore(i2));
            if (iCountOnesBefore != 0) {
                i2 += iCountOnesBefore;
            } else {
                while (this.mBucket.get(i2)) {
                    i2++;
                }
                return i2;
            }
        }
        return -1;
    }

    public View findHiddenNonRemovedView(int i) {
        int size = this.mHiddenViews.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.mHiddenViews.get(i2);
            this.mCallback.getClass();
            RecyclerView.ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.getLayoutPosition() == i && !childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    public void hide(View view) {
        int iIndexOfChild = ((C2289331EcS) this.mCallback).LIZ.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.mBucket.set(iIndexOfChild);
            hideViewInternal(view);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("view is not a child, cannot hide ");
            sb.append(view);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    public void removeViewAt(int i) {
        int offset = getOffset(i);
        View childAt = ((C2289331EcS) this.mCallback).LIZ.getChildAt(offset);
        if (childAt == null) {
            return;
        }
        if (this.mBucket.remove(offset)) {
            unhideViewInternal(childAt);
        }
        ((C2289331EcS) this.mCallback).LIZIZ(offset);
    }

    public boolean removeViewIfHidden(View view) {
        int iIndexOfChild = ((C2289331EcS) this.mCallback).LIZ.indexOfChild(view);
        if (iIndexOfChild == -1) {
            unhideViewInternal(view);
            return true;
        }
        if (this.mBucket.get(iIndexOfChild)) {
            this.mBucket.remove(iIndexOfChild);
            unhideViewInternal(view);
            ((C2289331EcS) this.mCallback).LIZIZ(iIndexOfChild);
            return true;
        }
        return false;
    }

    public void detachViewFromParent(int i) {
        RecyclerView.ViewHolder childViewHolderInt;
        int offset = getOffset(i);
        this.mBucket.remove(offset);
        C2289331EcS c2289331EcS = (C2289331EcS) this.mCallback;
        View childAt = c2289331EcS.LIZ.getChildAt(offset);
        if (childAt != null && (childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt)) != null) {
            if (childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("called detach on an already detached child ");
                sb.append(childViewHolderInt);
                sb.append(c2289331EcS.LIZ.exceptionLabel());
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            childViewHolderInt.addFlags(256);
        }
        c2289331EcS.LIZ.detachViewFromParent(offset);
    }

    public void unhide(View view) {
        int iIndexOfChild = ((C2289331EcS) this.mCallback).LIZ.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            if (this.mBucket.get(iIndexOfChild)) {
                this.mBucket.clear(iIndexOfChild);
                unhideViewInternal(view);
                return;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("trying to unhide a view that was not hidden");
                sb.append(view);
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("view is not a child, cannot hide ");
        sb2.append(view);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public void addView(View view, boolean z) {
        addView(view, -1, z);
    }

    public void addView(View view, int i, boolean z) {
        int offset;
        if (i < 0) {
            offset = ((C2289331EcS) this.mCallback).LIZ();
        } else {
            offset = getOffset(i);
        }
        this.mBucket.insert(offset, z);
        if (z) {
            hideViewInternal(view);
        }
        C2289331EcS c2289331EcS = (C2289331EcS) this.mCallback;
        c2289331EcS.LIZ.addView(view, offset);
        c2289331EcS.LIZ.dispatchChildAttached(view);
    }

    public void attachViewToParent(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int offset;
        if (i < 0) {
            offset = ((C2289331EcS) this.mCallback).LIZ();
        } else {
            offset = getOffset(i);
        }
        this.mBucket.insert(offset, z);
        if (z) {
            hideViewInternal(view);
        }
        C2289331EcS c2289331EcS = (C2289331EcS) this.mCallback;
        c2289331EcS.getClass();
        RecyclerView.ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (!childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Called attach on a child which is not detached: ");
                sb.append(childViewHolderInt);
                sb.append(c2289331EcS.LIZ.exceptionLabel());
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            childViewHolderInt.clearTmpDetachFlag();
        }
        c2289331EcS.LIZ.attachViewToParent(view, offset, layoutParams);
    }
}
