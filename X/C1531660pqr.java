package X;

import android.graphics.Bitmap;
import com.facebook.common.references.CloseableReference;

/* renamed from: X.0pqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531660pqr implements InterfaceC1531730pqy {
    public final CloseableReference<Bitmap> LIZ;
    public final long LIZIZ;
    public final Long LIZJ;

    public C1531660pqr() {
        throw null;
    }

    @Override // com.bytedance.ies.bullet.service.base.utils.ReleaseComputable
    public final long size() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.ies.bullet.service.base.utils.ReleaseComputable
    public final void release() {
        CloseableReference<Bitmap> closeableReference = this.LIZ;
        if (closeableReference != null) {
            closeableReference.close();
        }
    }

    @Override // X.InterfaceC1531730pqy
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

    public C1531660pqr(CloseableReference closeableReference, long j) {
        this.LIZ = closeableReference;
        this.LIZIZ = j;
        this.LIZJ = null;
    }
}
