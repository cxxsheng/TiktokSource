package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.15g0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20622115g0 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("short_title")
    public final String LIZIZ;

    @SerializedName("mid_title")
    public final String LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public C20622115g0() {
        this(null, null, null);
    }

    public C20622115g0(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
