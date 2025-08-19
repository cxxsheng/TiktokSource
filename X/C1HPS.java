package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* renamed from: X.1HPS, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HPS {

    @SerializedName("status_code")
    public int LIZ = -1;

    @SerializedName("is_valid")
    public Boolean LIZIZ;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public String LIZJ;

    @SerializedName("reason_detail_url")
    public String LIZLLL;

    @SerializedName("unavailable_notice")
    public C1HPT LJ;

    public final C1HPT LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final Boolean LIZLLL() {
        return this.LIZIZ;
    }
}
