package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GPA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GPA {
    public final AiPortraitModelStruct LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public C0GPA() {
        this(null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GPA)) {
            return false;
        }
        C0GPA c0gpa = (C0GPA) obj;
        return Intrinsics.areEqual(this.LIZ, c0gpa.LIZ) && this.LIZIZ == c0gpa.LIZIZ && this.LIZJ == c0gpa.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0gpa.LIZLLL) && Intrinsics.areEqual(this.LJ, c0gpa.LJ) && Intrinsics.areEqual(this.LJFF, c0gpa.LJFF);
    }

    public final int hashCode() {
        AiPortraitModelStruct aiPortraitModelStruct = this.LIZ;
        int iHashCode = (((((aiPortraitModelStruct == null ? 0 : aiPortraitModelStruct.hashCode()) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoraPortraitManagerUISceneStates(aiPortraitModel=");
        sb.append(this.LIZ);
        sb.append(", remainingTimes=");
        sb.append(this.LIZIZ);
        sb.append(", enableMarginTopEvent=");
        sb.append(this.LIZJ);
        sb.append(", enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(", shootWay=");
        sb.append(this.LJ);
        sb.append(", tabName=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0GPA(String str, int i) {
        int i2;
        String str2 = str;
        if ((i & 2) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        this(null, i2, false, null, (i & 16) != 0 ? null : str2, null);
    }

    public C0GPA(AiPortraitModelStruct aiPortraitModelStruct, int i, boolean z, String str, String str2, String str3) {
        this.LIZ = aiPortraitModelStruct;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
    }

    public static C0GPA LIZ(C0GPA c0gpa, AiPortraitModelStruct aiPortraitModelStruct, int i, boolean z, String str, String str2, int i2) {
        String str3;
        String str4 = str2;
        String str5 = str;
        boolean z2 = z;
        int i3 = i;
        AiPortraitModelStruct aiPortraitModelStruct2 = aiPortraitModelStruct;
        if ((i2 & 1) != 0) {
            aiPortraitModelStruct2 = c0gpa.LIZ;
        }
        if ((i2 & 2) != 0) {
            i3 = c0gpa.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            z2 = c0gpa.LIZJ;
        }
        if ((i2 & 8) != 0) {
            str5 = c0gpa.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            str3 = c0gpa.LJ;
        } else {
            str3 = null;
        }
        if ((i2 & 32) != 0) {
            str4 = c0gpa.LJFF;
        }
        c0gpa.getClass();
        return new C0GPA(aiPortraitModelStruct2, i3, z2, str5, str3, str4);
    }
}
