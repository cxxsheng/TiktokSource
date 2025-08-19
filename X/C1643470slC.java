package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0slC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643470slC {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("enable_pk")
    public boolean LIZLLL;

    @SerializedName("enable_pk_reset")
    public boolean LJ;

    @SerializedName("interval")
    public long LIZIZ = 30000;

    @SerializedName("predict_interval")
    public long LIZJ = 60000;

    @SerializedName("pk_time_to_end")
    public List<Long> LJFF = CollectionsKt__CollectionsJVMKt.listOf(30000L);

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }
}
