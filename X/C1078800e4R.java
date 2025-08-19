package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e4R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078800e4R {

    @SerializedName("settings_title")
    public final String LIZ;

    @SerializedName("max_stay_familiar_ms")
    public final long LIZIZ;

    @SerializedName("freq_day")
    public final long LIZJ;

    @SerializedName("freq_num")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1078800e4R)) {
            return false;
        }
        C1078800e4R c1078800e4R = (C1078800e4R) obj;
        return Intrinsics.areEqual(this.LIZ, c1078800e4R.LIZ) && this.LIZIZ == c1078800e4R.LIZIZ && this.LIZJ == c1078800e4R.LIZJ && this.LIZLLL == c1078800e4R.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        return ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarDotNoticeConfig(settingTitle=");
        sb.append(this.LIZ);
        sb.append(", maxStayFamiliarMs=");
        sb.append(this.LIZIZ);
        sb.append(", frequencyDay=");
        sb.append(this.LIZJ);
        sb.append(", frequencyNum=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1078800e4R() {
        this("未读数字和圆点", 4000L, 7L, 3);
    }

    public C1078800e4R(String str, long j, long j2, int i) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i;
    }
}
