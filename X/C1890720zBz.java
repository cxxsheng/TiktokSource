package X;

import com.facebook.common.internal.Preconditions;
import com.facebook.common.logging.FLog;
import java.util.LinkedList;
import java.util.Queue;

/* renamed from: X.0zBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1890720zBz<V> {
    public final Queue LIZ;
    public final boolean LIZIZ;
    public int LIZJ;
    public final int mItemSize;
    public final int mMaxLength;

    public int getInUseCount() {
        return this.LIZJ;
    }

    public void incrementInUseCount() {
        this.LIZJ++;
    }

    public V get() {
        V vPop = pop();
        if (vPop != null) {
            this.LIZJ++;
        }
        return vPop;
    }

    public V pop() {
        return (V) ((LinkedList) this.LIZ).poll();
    }

    public void decrementInUseCount() {
        boolean z;
        if (this.LIZJ > 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z);
        this.LIZJ--;
    }

    public boolean isMaxLengthExceeded() {
        if (this.LIZJ + ((LinkedList) this.LIZ).size() > this.mMaxLength) {
            return true;
        }
        return false;
    }

    public void LIZ(V v) {
        ((LinkedList) this.LIZ).add(v);
    }

    public void release(V v) {
        Preconditions.checkNotNull(v);
        boolean z = false;
        if (this.LIZIZ) {
            if (this.LIZJ > 0) {
                z = true;
            }
            Preconditions.checkState(z);
            this.LIZJ--;
            LIZ(v);
            return;
        }
        int i = this.LIZJ;
        if (i > 0) {
            this.LIZJ = i - 1;
            LIZ(v);
        } else {
            FLog.e("BUCKET", "Tried to release value %s from an empty bucket!", v);
        }
    }

    public C1890720zBz(int i, int i2, int i3, boolean z) {
        boolean z2;
        boolean z3;
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Preconditions.checkState(z2);
        if (i2 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        Preconditions.checkState(z3);
        Preconditions.checkState(i3 >= 0);
        this.mItemSize = i;
        this.mMaxLength = i2;
        this.LIZ = new LinkedList();
        this.LIZJ = i3;
        this.LIZIZ = z;
    }
}
