package X;

import android.graphics.Typeface;

/* renamed from: X.0pqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531700pqv implements InterfaceC1531730pqy {
    public Typeface LIZ;
    public final long LIZIZ;
    public final Long LIZJ = null;

    @Override // com.bytedance.ies.bullet.service.base.utils.ReleaseComputable
    public final void release() {
        this.LIZ = null;
    }

    @Override // com.bytedance.ies.bullet.service.base.utils.ReleaseComputable
    public final long size() {
        return this.LIZIZ;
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

    public C1531700pqv(Typeface typeface, long j) {
        this.LIZ = typeface;
        this.LIZIZ = j;
    }
}
