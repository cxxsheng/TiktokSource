package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r4l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578720r4l {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1578720r4l)) {
            return false;
        }
        C1578720r4l c1578720r4l = (C1578720r4l) obj;
        return Intrinsics.areEqual(this.LIZ, c1578720r4l.LIZ) && this.LIZIZ == c1578720r4l.LIZIZ && this.LIZJ == c1578720r4l.LIZJ && this.LIZLLL == c1578720r4l.LIZLLL && Intrinsics.areEqual(this.LJ, c1578720r4l.LJ) && Intrinsics.areEqual(this.LJFF, c1578720r4l.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreateChannelLogInfo(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", isGroup=");
        sb.append(this.LIZIZ);
        sb.append(", isRepeat=");
        sb.append(this.LIZJ);
        sb.append(", number=");
        sb.append(this.LIZLLL);
        sb.append(", friendList=");
        sb.append(this.LJ);
        sb.append(", groupList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1578720r4l(String str) {
        this(0, str, null, false, false, null);
    }

    public C1578720r4l(int i, String str, String str2, boolean z, boolean z2, String str3) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = i;
        this.LJ = str2;
        this.LJFF = str3;
    }
}
