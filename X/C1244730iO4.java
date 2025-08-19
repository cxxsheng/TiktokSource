package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0iO4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244730iO4 {

    @SerializedName("unit_disable")
    public final int LIZ;
    public final Map<String, C963260b45> LIZIZ;

    @SerializedName("enter_background_duration_threshold")
    public final int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1244730iO4) {
            return CheckNpe.checkEqual(((C1244730iO4) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClipboardCertConfig:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1244730iO4() {
        this(0, MapsKt__MapsKt.emptyMap(), 30000);
    }

    public C1244730iO4(int i, Map<String, C963260b45> map, int i2) {
        this.LIZ = i;
        this.LIZIZ = map;
        this.LIZJ = i2;
    }
}
