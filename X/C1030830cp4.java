package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.dto.FeedHybridListData;
import com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.dto.HybridRespExtra;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0cp4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030830cp4 {

    @SerializedName("infos")
    public final List<FeedHybridListData> LIZ = new ArrayList();

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final HybridRespExtra LIZIZ;

    @SerializedName("status_msg")
    public final String LIZJ;

    @SerializedName("status_code")
    public final Integer LIZLLL;

    public final HybridRespExtra LIZ() {
        return this.LIZIZ;
    }

    public final List<FeedHybridListData> LIZIZ() {
        return this.LIZ;
    }
}
