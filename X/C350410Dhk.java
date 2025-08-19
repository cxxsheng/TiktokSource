package X;

import com.bytedance.android.ec.yata.common.protocol.data.BaseResponse;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.shopping.buynow.data.remote.LogPB;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Dhk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350410Dhk extends BaseResponse {

    @SerializedName("yata_data")
    public DownLinkData LJ;

    @SerializedName("error_form")
    public final C352500Dl7 LJFF;

    @SerializedName("log_pb")
    public final LogPB LJI;

    public final C352500Dl7 LIZIZ() {
        return this.LJFF;
    }

    public final LogPB LIZJ() {
        return this.LJI;
    }

    public final DownLinkData getYataData() {
        return this.LJ;
    }

    public C350410Dhk() {
        this(null, null, null);
    }

    public final void LIZLLL(DownLinkData downLinkData) {
        this.LJ = downLinkData;
    }

    public C350410Dhk(DownLinkData downLinkData, C352500Dl7 c352500Dl7, LogPB logPB) {
        this.LJ = downLinkData;
        this.LJFF = c352500Dl7;
        this.LJI = logPB;
    }
}
