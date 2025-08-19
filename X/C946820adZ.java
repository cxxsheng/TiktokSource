package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0adZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946820adZ {

    @SerializedName("countdown_to_next")
    public boolean LIZ;

    @SerializedName("action_type_limit")
    public boolean LIZIZ = true;

    @SerializedName("countdown_delay_time")
    public long LIZJ = -1;

    @SerializedName("countdown_time")
    public long LIZLLL = -1;

    @SerializedName("live_entrance_list")
    public List<String> LJ = CollectionsKt__CollectionsKt.emptyList();

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final List<String> LJ() {
        return this.LJ;
    }
}
