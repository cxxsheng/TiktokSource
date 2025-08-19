package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEFrame;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RJu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698110RJu {
    public final Throwable LIZ;
    public final VEFrame LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public Integer LJFF = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C698110RJu)) {
            return false;
        }
        C698110RJu c698110RJu = (C698110RJu) obj;
        return Intrinsics.areEqual(this.LIZ, c698110RJu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c698110RJu.LIZIZ) && this.LIZJ == c698110RJu.LIZJ && this.LIZLLL == c698110RJu.LIZLLL && this.LJ == c698110RJu.LJ && Intrinsics.areEqual(this.LJFF, c698110RJu.LJFF);
    }

    public final int hashCode() {
        Throwable th = this.LIZ;
        int iHashCode = (th == null ? 0 : th.hashCode()) * 31;
        VEFrame vEFrame = this.LIZIZ;
        int iHashCode2 = vEFrame == null ? 0 : vEFrame.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJ;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        Integer num = this.LJFF;
        return i3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HDPhotoVEFrame(error=");
        sb.append(this.LIZ);
        sb.append(", frame=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(", endTime=");
        sb.append(this.LIZLLL);
        sb.append(", duration=");
        sb.append(this.LJ);
        sb.append(", iso=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C698110RJu(Throwable th, VEFrame vEFrame, long j, long j2, long j3) {
        this.LIZ = th;
        this.LIZIZ = vEFrame;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
    }
}
