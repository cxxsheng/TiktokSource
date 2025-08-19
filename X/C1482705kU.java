package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.05kU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1482705kU {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("desc")
    public final String LIZIZ;

    @SerializedName("positive")
    public final String LIZJ;

    @SerializedName("negative")
    public final String LIZLLL;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C1482705kU() {
        this(null, null, null, null);
    }

    public C1482705kU(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
