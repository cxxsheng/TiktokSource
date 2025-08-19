package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11kM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19629911kM {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    /* JADX WARN: Illegal instructions before constructor call */
    public C19629911kM() {
        String str = null;
        this(str, str, false, str, str, str, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19629911kM)) {
            return false;
        }
        C19629911kM c19629911kM = (C19629911kM) obj;
        return Intrinsics.areEqual(this.LIZ, c19629911kM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19629911kM.LIZIZ) && this.LIZJ == c19629911kM.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19629911kM.LIZLLL) && Intrinsics.areEqual(this.LJ, c19629911kM.LJ) && Intrinsics.areEqual(this.LJFF, c19629911kM.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppLaunchLiveParams(gameId=");
        sb.append(this.LIZ);
        sb.append(", promoteScene=");
        sb.append(this.LIZIZ);
        sb.append(", isAnchor=");
        sb.append(this.LIZJ);
        sb.append(", roomId=");
        sb.append(this.LIZLLL);
        sb.append(", videoId=");
        sb.append(this.LJ);
        sb.append(", promoterId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19629911kM(String str, String str2, boolean z, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
    }

    public /* synthetic */ C19629911kM(String str, String str2, boolean z, String str3, String str4, String str5, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) == 0 ? str5 : null);
    }
}
