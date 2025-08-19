package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GlM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429090GlM {
    public static final C429090GlM LJI = new C429090GlM(0, null, null, true, -1, null, 48);
    public static final C429090GlM LJII = C423290Gc0.LIZIZ(1, true);
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final List<String> LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C429090GlM)) {
            return false;
        }
        C429090GlM c429090GlM = (C429090GlM) obj;
        return this.LIZ == c429090GlM.LIZ && Intrinsics.areEqual(this.LIZIZ, c429090GlM.LIZIZ) && this.LIZJ == c429090GlM.LIZJ && this.LIZLLL == c429090GlM.LIZLLL && Intrinsics.areEqual(this.LJ, c429090GlM.LJ) && Intrinsics.areEqual(this.LJFF, c429090GlM.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        List<String> list = this.LJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LJFF;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DraftRestoreResult(resultCode=");
        sb.append(this.LIZ);
        sb.append(", toastString=");
        sb.append(this.LIZIZ);
        sb.append(", priority=");
        sb.append(this.LIZJ);
        sb.append(", canContinue=");
        sb.append(this.LIZLLL);
        sb.append(", failedIds=");
        sb.append(this.LJ);
        sb.append(", errorMsg=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C429090GlM(int i, String str, String str2, boolean z, int i2, List list, int i3) {
        list = (i3 & 16) != 0 ? null : list;
        str2 = (i3 & 32) != 0 ? null : str2;
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = list;
        this.LJFF = str2;
    }
}
