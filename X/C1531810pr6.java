package X;

import android.graphics.Bitmap;
import com.facebook.common.references.CloseableReference;

/* renamed from: X.0pr6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531810pr6 implements InterfaceC1531840pr9 {
    public final CloseableReference<Bitmap> LIZ;
    public final long LIZIZ;
    public final Long LIZJ;

    public C1531810pr6() {
        throw null;
    }

    @Override // X.InterfaceC1531830pr8
    public final long size() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1531830pr8
    public final void release() {
        CloseableReference<Bitmap> closeableReference = this.LIZ;
        if (closeableReference != null) {
            closeableReference.close();
        }
    }

    @Override // X.InterfaceC1531840pr9
    public final boolean LIZ(long j) {
        long jLongValue;
        Long l = this.LIZJ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = j;
        }
        if (j > jLongValue) {
            return true;
        }
        return false;
    }

    public C1531810pr6(CloseableReference closeableReference, long j) {
        this.LIZ = closeableReference;
        this.LIZIZ = j;
        this.LIZJ = null;
    }
}
