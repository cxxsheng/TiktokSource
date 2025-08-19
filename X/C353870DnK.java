package X;

import com.bytedance.android.ec.model.api.LogPbData;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0DnK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C353870DnK {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("error_form")
    public final C354150Dnm LIZJ;

    @SerializedName("yata_data")
    public final DownLinkData LIZLLL;

    @SerializedName("log_pb")
    public final LogPbData LJ;

    public final C354150Dnm LIZ() {
        return this.LIZJ;
    }

    public final LogPbData LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final DownLinkData LJ() {
        return this.LIZLLL;
    }

    public C353870DnK() {
        this(-1, "", null, null, null);
    }

    public C353870DnK(Integer num, String str, C354150Dnm c354150Dnm, DownLinkData downLinkData, LogPbData logPbData) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = c354150Dnm;
        this.LIZLLL = downLinkData;
        this.LJ = logPbData;
    }
}
