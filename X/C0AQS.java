package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0AQS, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQS {

    @SerializedName("tip_enable")
    public final boolean LIZ;

    @SerializedName("bg_color")
    public final List<String> LIZIZ;

    @SerializedName("tips_duration")
    public final int LIZJ;

    @SerializedName("tip_size")
    public final String LIZLLL;

    @SerializedName("text_color")
    public final String LJ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0AQS) {
            return CheckNpe.checkEqual(((C0AQS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TipConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0AQS(boolean z, List<String> list, int i, String str, String str2, String str3) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
    }
}
