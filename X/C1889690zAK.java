package X;

import android.util.SparseIntArray;
import com.facebook.common.internal.Preconditions;
import com.facebook.imagepipeline.memory.BasePool;

/* renamed from: X.0zAK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1889690zAK extends BasePool<byte[]> implements InterfaceC1889000z9D {
    public final int[] i;

    @Override // com.facebook.imagepipeline.memory.BasePool
    public final int LJIIIIZZ(int i) {
        return i;
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    public final byte[] LIZ(int i) {
        return new byte[i];
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    public final void LIZLLL(byte[] bArr) {
        Preconditions.checkNotNull(bArr);
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    public final int LJII(byte[] bArr) {
        byte[] bArr2 = bArr;
        Preconditions.checkNotNull(bArr2);
        return bArr2.length;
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

    public C1889690zAK(InterfaceC1889020z9F interfaceC1889020z9F, C1889730zAO c1889730zAO, InterfaceC1890790zC6 interfaceC1890790zC6) {
        super(interfaceC1889020z9F, c1889730zAO, interfaceC1890790zC6);
        SparseIntArray sparseIntArray = c1889730zAO.bucketSizes;
        this.i = new int[sparseIntArray.size()];
        for (int i = 0; i < sparseIntArray.size(); i++) {
            this.i[i] = sparseIntArray.keyAt(i);
        }
        this.b.registerMemoryTrimmable(this);
        this.h.setBasePool(this);
    }
}
