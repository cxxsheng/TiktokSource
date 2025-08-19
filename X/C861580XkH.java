package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XkH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861580XkH {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Boolean LJ;
    public final Boolean LJFF;
    public boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C861580XkH)) {
            return false;
        }
        C861580XkH c861580XkH = (C861580XkH) obj;
        return Intrinsics.areEqual(this.LIZ, c861580XkH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c861580XkH.LIZIZ) && this.LIZJ == c861580XkH.LIZJ && this.LIZLLL == c861580XkH.LIZLLL && Intrinsics.areEqual(this.LJ, c861580XkH.LJ) && Intrinsics.areEqual(this.LJFF, c861580XkH.LJFF) && this.LJI == c861580XkH.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Boolean bool = this.LJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJFF;
        return ((iHashCode3 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotosChangeEvent(eventType=");
        sb.append(this.LIZ);
        sb.append(", aid=");
        sb.append(this.LIZIZ);
        sb.append(", curPos=");
        sb.append(this.LIZJ);
        sb.append(", searchPos=");
        sb.append(this.LIZLLL);
        sb.append(", shouldMute=");
        sb.append(this.LJ);
        sb.append(", shouldAutoPlay=");
        sb.append(this.LJFF);
        sb.append(", hasCustomCurrEvent=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C861580XkH(String str, String str2, int i, int i2, Boolean bool, Boolean bool2, int i3) {
        bool = (i3 & 16) != 0 ? null : bool;
        bool2 = (i3 & 32) != 0 ? null : bool2;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = bool;
        this.LJFF = bool2;
        this.LJI = false;
    }
}
