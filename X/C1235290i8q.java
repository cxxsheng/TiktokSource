package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0i8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235290i8q {

    @SerializedName("cel")
    public final String LIZ;

    @SerializedName("child")
    public final List<C1235290i8q> LIZIZ;

    @SerializedName("collect")
    public final Map<String, List<String>> LIZJ;

    @SerializedName("cel_collect")
    public final Map<String, C470630IQw> LIZLLL;

    public final Object[] LJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235290i8q) {
            return CheckNpe.checkEqual(((C1235290i8q) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SceneRule:%s,%s,%s,%s", LJ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Map<String, C470630IQw> LIZIZ() {
        return this.LIZLLL;
    }

    public final List<C1235290i8q> LIZJ() {
        return this.LIZIZ;
    }

    public final Map<String, List<String>> LIZLLL() {
        return this.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1235290i8q(String str, List<C1235290i8q> list, Map<String, ? extends List<String>> map, Map<String, C470630IQw> map2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = map;
        this.LIZLLL = map2;
    }
}
