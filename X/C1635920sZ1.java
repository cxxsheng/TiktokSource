package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0sZ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635920sZ1 {

    @SerializedName("need_frequent")
    public boolean LIZ;

    @SerializedName("drop_count")
    public int LIZIZ = 5;

    @SerializedName("rate")
    public int LIZJ = 10;

    @SerializedName("need_frequent_level")
    public List<Integer> LIZLLL = CollectionsKt__CollectionsJVMKt.listOf(0);

    @SerializedName("gift_id")
    public List<Long> LJ = CollectionsKt__CollectionsKt.emptyList();

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final List<Long> LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final List<Integer> LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZJ;
    }
}
