package X;

import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0E3E, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E3E {

    @SerializedName("data")
    public final Map<String, NodeData> LIZ;

    @SerializedName("linkage")
    public final Map<String, Object> LIZIZ;

    @SerializedName("operator_type")
    public String LIZJ;

    @SerializedName("operator")
    public final String LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0E3E) {
            return CheckNpe.checkEqual(((C0E3E) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UplinkParam:%s,%s,%s,%s", LIZIZ());
    }

    public final Map<String, Object> LIZ() {
        return this.LIZIZ;
    }

    public C0E3E(Map<String, NodeData> map, Map<String, ? extends Object> map2, String str, String str2) {
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
