package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.025q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5743025q {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("rules")
    public final List<C5744025r> LIZIZ;

    @SerializedName("sample")
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5743025q) {
            return CheckNpe.checkEqual(((C5743025q) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TessaReportFilter:%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ(Map<String, ?> map) {
        if (this.LIZIZ.isEmpty()) {
            return true;
        }
        List<C5744025r> list = this.LIZIZ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C5744025r) it.next()).LIZ(map)) {
                    return true;
                }
            }
        }
        return false;
    }

    public C5743025q(String str, List<C5744025r> list, int i) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = i;
    }
}
