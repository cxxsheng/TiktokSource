package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;

/* renamed from: X.0kvA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1342130kvA {

    @SerializedName("status_code")
    public Integer LIZ;

    @SerializedName("status_msg")
    public String LIZIZ;

    @SerializedName("mv_info")
    public MvModel LIZJ;

    @SerializedName("template")
    public TemplateResponseItem LIZLLL;

    @SerializedName("log_pb")
    public LogPbBean LJ;

    @SerializedName("is_note")
    public boolean LJFF;

    public final LogPbBean LIZ() {
        return this.LJ;
    }

    public final MvModel LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final TemplateResponseItem LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LJFF;
    }

    public final void LJFF(LogPbBean logPbBean) {
        this.LJ = logPbBean;
    }

    public final void LJI(MvModel mvModel) {
        this.LIZJ = mvModel;
    }

    public final void LJII(boolean z) {
        this.LJFF = z;
    }

    public final void LJIIIIZZ(Integer num) {
        this.LIZ = num;
    }

    public final void LJIIIZ(String str) {
        this.LIZIZ = str;
    }

    public final void LJIIJ(TemplateResponseItem templateResponseItem) {
        this.LIZLLL = templateResponseItem;
    }
}
