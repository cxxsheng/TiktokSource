package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.model.AVTextExtraStruct;
import java.util.List;

/* renamed from: X.0TNp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750060TNp {

    @SerializedName("desc")
    public String LIZ;

    @SerializedName("text_extra")
    public List<AVTextExtraStruct> LIZIZ;

    @SerializedName("cha_list")
    public List<AVChallenge> LIZJ;

    @SerializedName("record_challenge")
    public AVChallenge LIZLLL;

    @SerializedName("video_length")
    public int LJ;

    @SerializedName("title_chain")
    public String LJFF;

    @SerializedName("disable_delete_title_chain")
    public boolean LJI;

    @SerializedName("challenge_center")
    public ChallengeCenter LJII;

    public final ChallengeCenter LIZ() {
        return this.LJII;
    }

    public final List<AVChallenge> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final AVChallenge LIZLLL() {
        return this.LIZLLL;
    }

    public final List<AVTextExtraStruct> LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final int LJI() {
        return this.LJ;
    }

    public final boolean LJII() {
        return this.LJI;
    }
}
