package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* renamed from: X.142X, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C142X {

    @SerializedName("log_pb")
    public LogPbBean LIZ;

    @SerializedName("has_more")
    public boolean LIZIZ;

    @SerializedName("total")
    public long LIZJ = -1;

    @SerializedName("follow_session_id")
    public long LIZLLL;

    @SerializedName("need_push_anchor_ids")
    public List<Long> LJ;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final LogPbBean LIZIZ() {
        return this.LIZ;
    }

    public final List<Long> LIZJ() {
        return this.LJ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LIZJ;
    }
}
