package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0nej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447260nej {

    @SerializedName("close_retry_enable")
    public boolean LIZ;

    @SerializedName("close_retry_times")
    public int LIZIZ = 1;

    @SerializedName("close_retry_code")
    public List<Integer> LIZJ = CollectionsKt__CollectionsKt.mutableListOf(-106, Integer.valueOf(LivePhotoEditExperiments.DEFAULT), 501, 502, 503, -998, -997, -999);

    @SerializedName("continue_click_block")
    public boolean LIZLLL;

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }
}
