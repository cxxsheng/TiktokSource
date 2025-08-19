package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174420gYf {

    @SerializedName("channel")
    public final String[] LIZ;

    @SerializedName("common")
    public final C1174190gYI LIZIZ;

    @SerializedName("middle")
    public final C1174190gYI LIZJ;

    @SerializedName("sug")
    public final C1174190gYI LIZLLL;

    @SerializedName("result")
    public final C1174190gYI LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchEditViewStyleConfig(channel=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", commonStyleConfig=");
        sb.append(this.LIZIZ);
        sb.append(", middleStyleConfig=");
        sb.append(this.LIZJ);
        sb.append(", sugStyleConfig=");
        sb.append(this.LIZLLL);
        sb.append(", resultStyleConfig=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZ;
    }

    public final C1174190gYI LIZIZ() {
        return this.LIZIZ;
    }

    public final C1174190gYI LIZJ() {
        return this.LIZJ;
    }

    public final C1174190gYI LIZLLL() {
        return this.LJ;
    }

    public final C1174190gYI LJ() {
        return this.LIZLLL;
    }

    public C1174420gYf() {
        this(null, null, null, null, null);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        String[] strArr = this.LIZ;
        int iHashCode5 = 0;
        if (strArr != null) {
            iHashCode = Arrays.hashCode(strArr);
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        C1174190gYI c1174190gYI = this.LIZIZ;
        if (c1174190gYI != null) {
            iHashCode2 = c1174190gYI.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        C1174190gYI c1174190gYI2 = this.LIZJ;
        if (c1174190gYI2 != null) {
            iHashCode3 = c1174190gYI2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        C1174190gYI c1174190gYI3 = this.LIZLLL;
        if (c1174190gYI3 != null) {
            iHashCode4 = c1174190gYI3.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        C1174190gYI c1174190gYI4 = this.LJ;
        if (c1174190gYI4 != null) {
            iHashCode5 = c1174190gYI4.hashCode();
        }
        return i4 + iHashCode5;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1174420gYf.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.common.config.SearchEditViewStyleConfig");
        C1174420gYf c1174420gYf = (C1174420gYf) obj;
        String[] strArr = this.LIZ;
        if (strArr != null) {
            String[] strArr2 = c1174420gYf.LIZ;
            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                return false;
            }
        } else if (c1174420gYf.LIZ != null) {
            return false;
        }
        if (Intrinsics.areEqual(this.LIZIZ, c1174420gYf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1174420gYf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1174420gYf.LIZLLL) && Intrinsics.areEqual(this.LJ, c1174420gYf.LJ)) {
            return true;
        }
        return false;
    }

    public C1174420gYf(String[] strArr, C1174190gYI c1174190gYI, C1174190gYI c1174190gYI2, C1174190gYI c1174190gYI3, C1174190gYI c1174190gYI4) {
        this.LIZ = strArr;
        this.LIZIZ = c1174190gYI;
        this.LIZJ = c1174190gYI2;
        this.LIZLLL = c1174190gYI3;
        this.LJ = c1174190gYI4;
    }
}
