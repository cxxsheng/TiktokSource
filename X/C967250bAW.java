package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bAW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967250bAW {

    @SerializedName("hint_text")
    public final String LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    @SerializedName("day_show_times")
    public final int LIZJ;

    @SerializedName("frequency_show_interval")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967250bAW)) {
            return false;
        }
        C967250bAW c967250bAW = (C967250bAW) obj;
        return Intrinsics.areEqual(this.LIZ, c967250bAW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967250bAW.LIZIZ) && this.LIZJ == c967250bAW.LIZJ && this.LIZLLL == c967250bAW.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagConfig(hintText=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", dayShowTimes=");
        sb.append(this.LIZJ);
        sb.append(", frequencyShowInterval=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C967250bAW() {
        this(null, null, 0, 0);
    }

    public final boolean LJ() {
        if (!TextUtils.isEmpty(this.LIZ) && !TextUtils.isEmpty(this.LIZIZ) && this.LIZJ > 0 && this.LIZLLL > 0) {
            return true;
        }
        return false;
    }

    public C967250bAW(String str, String str2, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
