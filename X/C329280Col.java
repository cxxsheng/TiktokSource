package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0Col, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329280Col {

    @SerializedName("btm_code")
    public final String LIZ;

    @SerializedName("bcm_context")
    public final Map<String, Object> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C329280Col) {
            return CheckNpe.checkEqual(((C329280Col) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BTMFields:%s,%s", LIZJ());
    }

    public final Map<String, Object> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C329280Col() {
        this(null, null);
    }

    public C329280Col(String str, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
