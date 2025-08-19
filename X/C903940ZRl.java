package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0ZRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903940ZRl {

    @SerializedName("key_path")
    public final String LIZ;

    @SerializedName("index_loc")
    public final List<Integer> LIZIZ;

    @SerializedName("is_sub")
    public final boolean LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, Object> LIZLLL;

    public final Object[] LJ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C903940ZRl) {
            return CheckNpe.checkEqual(((C903940ZRl) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KeyPathInfo:%s,%s,%s,%s", LJ());
    }

    public final Map<String, Object> LIZIZ() {
        return this.LIZLLL;
    }

    public final List<Integer> LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public static C903940ZRl LIZ(C903940ZRl c903940ZRl, String str) {
        return new C903940ZRl(str, c903940ZRl.LIZIZ, c903940ZRl.LIZJ, c903940ZRl.LIZLLL);
    }

    public C903940ZRl(String str, List<Integer> list, boolean z, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = z;
        this.LIZLLL = map;
    }
}
