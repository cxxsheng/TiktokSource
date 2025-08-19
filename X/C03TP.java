package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03TP, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03TP {
    public static final C03TQ LJII = new Object() { // from class: X.03TQ
    };

    @SerializedName("id")
    public String LIZ;

    @SerializedName("s_ts")
    public long LIZIZ;

    @SerializedName("p_t_a")
    public long LIZJ;

    @SerializedName("custom")
    public Map<String, ? extends Object> LIZLLL;

    @SerializedName("is_dup")
    public int LJ;

    @SerializedName("from_gid")
    public String LJFF;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, ? extends Object> LJI;

    public final Object[] LJFF() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ), this.LJFF, this.LJI};
    }

    public final void LJIIJ() {
        this.LJ = 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03TP) {
            return CheckNpe.checkEqual(((C03TP) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SequenceItem:%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final Map<String, Object> LIZIZ() {
        return this.LIZLLL;
    }

    public final Map<String, Object> LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final long LJI() {
        return this.LIZJ;
    }

    public final long LJII() {
        return this.LIZIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJ;
    }

    public C03TP() {
        this("", 0L, 0L, MapsKt__MapsKt.emptyMap(), 0, "", MapsKt__MapsKt.emptyMap());
    }

    public final void LJIILIIL(long j) {
        this.LIZJ = j;
    }

    public final void LJIILJJIL(long j) {
        this.LIZIZ = j;
    }

    public final void LJIIIZ(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LIZLLL = map;
    }

    public final void LJIIJJI(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LJI = map;
    }

    public final void LJIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public static C03TP LIZ(C03TP c03tp) {
        String id = c03tp.LIZ;
        long j = c03tp.LIZIZ;
        long j2 = c03tp.LIZJ;
        Map<String, ? extends Object> custom = c03tp.LIZLLL;
        int i = c03tp.LJ;
        String fromGid = c03tp.LJFF;
        Map<String, ? extends Object> extra = c03tp.LJI;
        c03tp.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(custom, "custom");
        Intrinsics.checkNotNullParameter(fromGid, "fromGid");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return new C03TP(id, j, j2, custom, i, fromGid, extra);
    }

    public C03TP(String id, long j, long j2, Map<String, ? extends Object> custom, int i, String fromGid, Map<String, ? extends Object> extra) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(custom, "custom");
        Intrinsics.checkNotNullParameter(fromGid, "fromGid");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = id;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = custom;
        this.LJ = i;
        this.LJFF = fromGid;
        this.LJI = extra;
    }
}
