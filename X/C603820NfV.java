package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0NfV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603820NfV {

    @SerializedName("id")
    public String LIZ;

    @SerializedName("bundle_url")
    public String LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZJ;

    @SerializedName("z_index")
    public Integer LIZLLL;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final void LIZLLL(String str) {
        this.LIZIZ = str;
    }
}
