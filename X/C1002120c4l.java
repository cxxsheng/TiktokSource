package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c4l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002120c4l {
    public final String LIZ;
    public final Float LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1002120c4l)) {
            return false;
        }
        C1002120c4l c1002120c4l = (C1002120c4l) obj;
        return Intrinsics.areEqual(this.LIZ, c1002120c4l.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c1002120c4l.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1002120c4l.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1002120c4l.LIZLLL) && Intrinsics.areEqual(this.LJ, c1002120c4l.LJ) && this.LJFF == c1002120c4l.LJFF && this.LJI == c1002120c4l.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return ((((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuildPageUiBean(lifeHalfContainerAddCloseButton=");
        sb.append(this.LIZ);
        sb.append(", lifeHalfContainerDisplayHeight=");
        sb.append(this.LIZIZ);
        sb.append(", lifeHalfContainerCloseGestureEnabled=");
        sb.append(this.LIZJ);
        sb.append(", lifeHalfContainerShowTopIndicator=");
        sb.append(this.LIZLLL);
        sb.append(", finalOpenSessionId=");
        sb.append(this.LJ);
        sb.append(", lifeHalfEnableNearbyDelegate=");
        sb.append(this.LJFF);
        sb.append(", lifeHalfEnablePartShowMaskClick=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1002120c4l(String str, Float f, String str2, String str3, String finalOpenSessionId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(finalOpenSessionId, "finalOpenSessionId");
        this.LIZ = str;
        this.LIZIZ = f;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = finalOpenSessionId;
        this.LJFF = z;
        this.LJI = z2;
    }
}
