package X;

import android.util.SparseIntArray;
import com.facebook.common.internal.Preconditions;
import com.facebook.imagepipeline.memory.BasePool;

/* renamed from: X.0zAI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1889670zAI extends BasePool<InterfaceC1889120z9P> {
    public final int[] i;

    @Override // com.facebook.imagepipeline.memory.BasePool
    public final int LJIIIIZZ(int i) {
        return i;
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    /* renamed from: LJIJ, reason: merged with bridge method [inline-methods] */
    public abstract InterfaceC1889120z9P LIZ(int i);

    @Override // com.facebook.imagepipeline.memory.BasePool
    public final void LIZLLL(InterfaceC1889120z9P interfaceC1889120z9P) {
        InterfaceC1889120z9P interfaceC1889120z9P2 = interfaceC1889120z9P;
        Preconditions.checkNotNull(interfaceC1889120z9P2);
        interfaceC1889120z9P2.close();
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    public final int LJII(InterfaceC1889120z9P interfaceC1889120z9P) {
        InterfaceC1889120z9P interfaceC1889120z9P2 = interfaceC1889120z9P;
        Preconditions.checkNotNull(interfaceC1889120z9P2);
        return interfaceC1889120z9P2.getSize();
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    public final boolean LJIIJJI(InterfaceC1889120z9P interfaceC1889120z9P) {
        Preconditions.checkNotNull(interfaceC1889120z9P);
        return !r2.isClosed();
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    public final int LJI(int i) {
        if (i > 0) {
            for (int i2 : this.i) {
                if (i2 >= i) {
                    return i2;
                }
            }
            return i;
        }
        throw new BasePool.InvalidSizeException(Integer.valueOf(i));
    }

    public AbstractC1889670zAI(InterfaceC1889020z9F interfaceC1889020z9F, C1889730zAO c1889730zAO, InterfaceC1890790zC6 interfaceC1890790zC6) {
        super(interfaceC1889020z9F, c1889730zAO, interfaceC1890790zC6);
        SparseIntArray sparseIntArray = c1889730zAO.bucketSizes;
        this.i = new int[sparseIntArray.size()];
        int i = 0;
        while (true) {
            int[] iArr = this.i;
            if (i < iArr.length) {
                iArr[i] = sparseIntArray.keyAt(i);
                i++;
            } else {
                this.b.registerMemoryTrimmable(this);
                this.h.setBasePool(this);
                return;
            }
        }
    }
}
