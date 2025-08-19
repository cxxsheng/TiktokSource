package X;

import com.bytedance.android.ec.yata.common.protocol.data.BaseResponse;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0DjK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351390DjK extends BaseResponse {

    @SerializedName("yata_data")
    public DownLinkData LJ;

    @SerializedName("biz_error_code")
    public final String LJFF;

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final DownLinkData getYataData() {
        return this.LJ;
    }

    public C351390DjK() {
        this(null, null);
    }

    public C351390DjK(DownLinkData downLinkData, String str) {
        this.LJ = downLinkData;
        this.LJFF = str;
    }
}
