package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0aQv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C938980aQv {

    @SerializedName("start_show_second")
    public long LIZ = 16;

    @SerializedName("interval_minutes")
    public long LIZIZ = 20;

    @SerializedName("not_click_times")
    public long LIZJ = 3;

    @SerializedName("dont_show_days")
    public long LIZLLL = 3;

    @SerializedName("show_pages")
    public List<String> LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_follow", "homepage_fresh"});

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final List<String> LIZLLL() {
        return this.LJ;
    }

    public final long LJ() {
        return this.LIZ;
    }
}
