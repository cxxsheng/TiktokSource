package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.15WY, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15WY {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName("link")
    public String LIZIZ;

    @SerializedName("laws_separator")
    public String LIZJ = "";

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final void LIZLLL() {
        this.LIZJ = " ";
    }

    public final void LIZJ(String str) {
        this.LIZIZ = str;
    }

    public final void LJ(String str) {
        this.LIZ = str;
    }
}
