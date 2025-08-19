package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0UBD, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UBD {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("message")
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C0UBJ LIZLLL;

    @SerializedName("data")
    public C0UBE LJ = new C0UBE();

    public final C0UBE LIZ() {
        return this.LJ;
    }
}
