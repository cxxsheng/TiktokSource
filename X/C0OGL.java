package X;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.playback.ReplayCards;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0OGL, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OGL extends ECApiData {

    @SerializedName("replay_cards")
    public final ReplayCards a;

    @SerializedName("promotions")
    public final List<ECPromotion> b;

    @SerializedName("page_header")
    public final C0OG6 c;

    @SerializedName("total")
    public final long d;

    @SerializedName("next_offset")
    public final long e;

    @SerializedName("server_time")
    public final long f;

    public final long LIZ() {
        return this.e;
    }

    public final C0OG6 LIZIZ() {
        return this.c;
    }

    public final List<ECPromotion> getPromotions() {
        return this.b;
    }

    public final long getServerTime() {
        return this.f;
    }
}
