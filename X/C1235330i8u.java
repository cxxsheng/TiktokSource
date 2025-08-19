package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: X.0i8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235330i8u {

    @SerializedName("scene_name")
    public final String LIZ;

    @SerializedName("scene_info")
    public final Map<String, Object> LIZIZ;
    public final transient Set<String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235330i8u) {
            return CheckNpe.checkEqual(((C1235330i8u) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SceneItem:%s,%s,%s", LIZ());
    }

    public final Map<String, Object> LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1235330i8u(String str, Map<String, ? extends Object> map, Set<String> set) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = set;
    }
}
