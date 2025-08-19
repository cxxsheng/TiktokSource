package X;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0HY9, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HY9 {

    @SerializedName("allow_effect_time")
    public int LIZ;

    @SerializedName("sleep_interval")
    public long LIZIZ;

    @SerializedName("max_alive_duration")
    public long LIZJ;
    public String LIZLLL;

    public final String toString() {
        if (!TextUtils.isEmpty(this.LIZLLL)) {
            return this.LIZLLL;
        }
        String strLIZIZ = C0HW1.LIZIZ(this);
        this.LIZLLL = strLIZIZ;
        return strLIZIZ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0HY9)) {
            return false;
        }
        C0HY9 c0hy9 = (C0HY9) obj;
        if (c0hy9.LIZ == this.LIZ && c0hy9.LIZIZ == this.LIZIZ && c0hy9.LIZJ == this.LIZJ) {
            return true;
        }
        return false;
    }
}
