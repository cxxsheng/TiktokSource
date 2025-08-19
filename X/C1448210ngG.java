package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0ngG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448210ngG {

    @SerializedName("close_retry_enable")
    public boolean LIZ;

    @SerializedName("pause_retry_enable")
    public boolean LIZIZ;

    @SerializedName("close_retry_times")
    public int LIZJ = 2;

    @SerializedName("close_retry_interval")
    public long LIZLLL = 200;

    @SerializedName("close_retry_code")
    public List<Integer> LJ = CollectionsKt__CollectionsKt.mutableListOf(-106, Integer.valueOf(LivePhotoEditExperiments.DEFAULT), 501, 502, 503, -998, -997, -999);

    public final List<Integer> LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }
}
