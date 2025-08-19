package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0AQV, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQV {

    @SerializedName("tip_enable")
    public final boolean LIZ;

    @SerializedName("bg_color")
    public final List<String> LIZIZ;

    @SerializedName("tips_duration")
    public final double LIZJ;

    @SerializedName("text_color")
    public final String LIZLLL;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Double.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0AQV) {
            return CheckNpe.checkEqual(((C0AQV) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyTaskTimerConfig$TipsConf:%s,%s,%s,%s,%s", LIZJ());
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final double LJFF() {
        return this.LIZJ;
    }

    public C0AQV(boolean z, List<String> list, double d, String str, String str2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = d;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
