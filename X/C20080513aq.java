package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13aq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20080513aq extends C20065113Wc {
    public final String LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20080513aq) {
            return CheckNpe.checkEqual(((C20080513aq) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    @Override // X.C20065113Wc
    public final String toString() {
        return CheckNpe.toStringFormat("ProgressEvent:%s,%s,%s", LIZIZ());
    }

    @Override // X.C20065113Wc
    public final String LIZ() {
        return this.LIZIZ;
    }

    public C20080513aq(String str, long j, long j2) {
        super(str);
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
