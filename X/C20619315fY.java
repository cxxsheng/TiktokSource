package X;

import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.15fY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20619315fY {

    @SerializedName("infos")
    public final List<Object> LIZ;

    @SerializedName("cards")
    public final List<InFeedProductV2> LIZIZ;

    @SerializedName("pa_conf")
    public final C20622415g3 LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C20619115fW LIZLLL;

    public final List<InFeedProductV2> LIZ() {
        return this.LIZIZ;
    }

    public final C20619115fW LIZIZ() {
        return this.LIZLLL;
    }

    public final C20622415g3 LIZJ() {
        return this.LIZJ;
    }
}
