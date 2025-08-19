package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0XGU, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XGU {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName("is_clicked")
    public boolean LIZIZ;

    @SerializedName("link_title_extra")
    public String LIZJ;

    public final void LIZ(boolean z) {
        this.LIZIZ = z;
    }

    public final void LIZIZ(String str) {
        this.LIZJ = str;
    }

    public final void LIZJ(String str) {
        this.LIZ = str;
    }
}
