package X;

import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0sxV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651100sxV {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public GiftExtraInfo LIZ;

    @SerializedName("extra_object")
    public Object LIZIZ;

    public final GiftExtraInfo LIZ() {
        return this.LIZ;
    }

    public final void LIZIZ(GiftExtraInfo giftExtraInfo) {
        this.LIZ = giftExtraInfo;
    }

    public final void LIZJ(JsonObject jsonObject) {
        this.LIZIZ = jsonObject;
    }
}
