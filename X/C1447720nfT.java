package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nfT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447720nfT {

    @SerializedName("effect_id")
    public List<Long> LIZ = new ArrayList();

    @SerializedName("need_fetch_room")
    public boolean LIZIZ = true;

    @SerializedName("finish_other")
    public boolean LIZJ;

    @SerializedName("timestamp")
    public long LIZLLL;

    @SerializedName("activity_hash_code")
    public int LJ;

    public final void LJIIIIZZ() {
        this.LIZIZ = false;
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final List<Long> LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public final void LJFF(int i) {
        this.LJ = i;
    }

    public final void LJII(boolean z) {
        this.LIZJ = z;
    }

    public final void LJIIIZ(long j) {
        this.LIZLLL = j;
    }

    public final void LJI(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZ = list;
    }
}
