package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.10xk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19458110xk {

    @SerializedName("status_code")
    public Integer LIZ;

    @SerializedName("msg")
    public String LIZIZ;

    @SerializedName("collection_list")
    public ArrayList<C1030960cpH> LIZJ;

    @SerializedName("aweme_list")
    public List<? extends Aweme> LIZLLL;

    @SerializedName("cursor")
    public Long LJ;

    @SerializedName("has_more")
    public Boolean LJFF;

    @SerializedName("log_pb")
    public LogPbBean LJI;

    public final List<Aweme> LIZ() {
        return this.LIZLLL;
    }

    public final Long LIZIZ() {
        return this.LJ;
    }

    public final Boolean LIZJ() {
        return this.LJFF;
    }

    public final LogPbBean LIZLLL() {
        return this.LJI;
    }

    public final ArrayList<C1030960cpH> LJ() {
        return this.LIZJ;
    }

    public final void LJFF(Long l) {
        this.LJ = l;
    }

    public final void LJI(Boolean bool) {
        this.LJFF = bool;
    }
}
