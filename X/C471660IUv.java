package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0IUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471660IUv {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("conf")
    public final Map<String, Object> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471660IUv) {
            return CheckNpe.checkEqual(((C471660IUv) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EngineRuleModel:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C471660IUv(String str, Map<String, Object> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
