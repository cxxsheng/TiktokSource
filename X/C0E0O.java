package X;

import com.bytedance.android.ec.yata.common.protocol.data.BaseResponse;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0E0O, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E0O extends BaseResponse {

    @SerializedName("yata_response")
    public final DownLinkDataResponse LJ;

    @SerializedName("version")
    public final int LJFF;

    @SerializedName("first_chunk")
    public final boolean LJI;

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final DownLinkDataResponse LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LJI;
    }

    public C0E0O(DownLinkDataResponse downLinkDataResponse, int i, boolean z) {
        this.LJ = downLinkDataResponse;
        this.LJFF = i;
        this.LJI = z;
    }
}
