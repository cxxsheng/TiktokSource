package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.08Ub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2166608Ub {

    @SerializedName("item_label")
    public final String LIZ = "";

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZIZ = "";

    @SerializedName("send_corpus")
    public final String LIZJ = "";

    public final String LIZ() {
        String str = this.LIZIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String LIZIZ() {
        String str = this.LIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String LIZJ() {
        String str = this.LIZJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final boolean LIZLLL() {
        if (C1748690vUu.LIZ(this.LIZ) && C1748690vUu.LIZ(this.LIZIZ) && C1748690vUu.LIZ(this.LIZJ)) {
            return true;
        }
        return false;
    }
}
