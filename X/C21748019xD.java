package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.archivepatcher.shared.PatchConstants$DeltaFormat;

/* renamed from: X.19xD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21748019xD extends AbstractC21748919xM {
    public final PatchConstants$DeltaFormat LIZ;
    public final AbstractC21749319xQ LIZIZ;
    public final AbstractC21749319xQ LIZJ;
    public final long LIZLLL;

    @Override // X.AbstractC21748919xM
    public final PatchConstants$DeltaFormat LIZ() {
        return this.LIZ;
    }

    @Override // X.AbstractC21748919xM
    public final AbstractC21749319xQ LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC21748919xM
    public final AbstractC21749319xQ LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC21748919xM
    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = (((((this.LIZ.hashCode() ^ 1000003) * 1000003) ^ this.LIZIZ.hashCode()) * 1000003) ^ this.LIZJ.hashCode()) * 1000003;
        long j = this.LIZLLL;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeltaDescriptor{deltaFormat=");
        sb.append(this.LIZ);
        sb.append(", deltaFriendlyOldFileRange=");
        sb.append(this.LIZIZ);
        sb.append(", deltaFriendlyNewFileRange=");
        sb.append(this.LIZJ);
        sb.append(", deltaLength=");
        sb.append(this.LIZLLL);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC21748919xM)) {
            return false;
        }
        AbstractC21748919xM abstractC21748919xM = (AbstractC21748919xM) obj;
        if (this.LIZ.equals(abstractC21748919xM.LIZ()) && this.LIZIZ.equals(abstractC21748919xM.LIZJ()) && this.LIZJ.equals(abstractC21748919xM.LIZIZ()) && this.LIZLLL == abstractC21748919xM.LIZLLL()) {
            return true;
        }
        return false;
    }

    public C21748019xD(PatchConstants$DeltaFormat patchConstants$DeltaFormat, C21748819xL c21748819xL, C21748819xL c21748819xL2, long j) {
        if (patchConstants$DeltaFormat != null) {
            this.LIZ = patchConstants$DeltaFormat;
            this.LIZIZ = c21748819xL;
            this.LIZJ = c21748819xL2;
            this.LIZLLL = j;
            return;
        }
        throw new NullPointerException("Null deltaFormat");
    }
}
