package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Zyj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921500Zyj {

    @SerializedName("is_on")
    public boolean LIZ;

    @SerializedName("codes")
    public List<Integer> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(20062, 30006, 10012, 4003034, 4003050, 4003073, 4003093, 10011, 4003136, 30019);

    @SerializedName("cold_time")
    public long LIZJ = 5000;

    public final long LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ(int i) {
        List<Integer> list = this.LIZIZ;
        if (list == null || !list.contains(Integer.valueOf(i))) {
            return false;
        }
        return true;
    }
}
