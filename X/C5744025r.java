package X;

import com.bytedance.squirtle.security.dep.SecRulerAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.025r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5744025r {

    @SerializedName("cel")
    public final String LIZ;

    @SerializedName("rules")
    public final List<C5744025r> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5744025r) {
            return CheckNpe.checkEqual(((C5744025r) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SecRecursiveRule:%s,%s", LIZIZ());
    }

    public C5744025r() {
        this("", null);
    }

    public final boolean LIZ(Map<String, ?> map) {
        if (SecRulerAdapter.LIZJ.LIZ(this.LIZ, map)) {
            List<C5744025r> list = this.LIZIZ;
            if (list != null && !list.isEmpty()) {
                List<C5744025r> list2 = this.LIZIZ;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        if (((C5744025r) it.next()).LIZ(map)) {
                            return true;
                        }
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public C5744025r(String str, List<C5744025r> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
