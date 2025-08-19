package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0i8W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235090i8W {

    @SerializedName("proto")
    public final String LIZ;

    @SerializedName("label_desc")
    public final Map<String, Map<String, C5748025v>> LIZIZ;

    @SerializedName("pool_option")
    public final C2015107oA LIZJ;

    @SerializedName("scene_desc")
    public final Map<String, C1235290i8q> LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235090i8W) {
            return CheckNpe.checkEqual(((C1235090i8W) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SfwConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final Map<String, Map<String, C5748025v>> LIZ() {
        return this.LIZIZ;
    }

    public final C2015107oA LIZJ() {
        return this.LIZJ;
    }

    public final Map<String, C1235290i8q> LIZLLL() {
        return this.LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1235090i8W(String str, Map<String, ? extends Map<String, C5748025v>> map, C2015107oA c2015107oA, Map<String, C1235290i8q> map2) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = c2015107oA;
        this.LIZLLL = map2;
    }
}
