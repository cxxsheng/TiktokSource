package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0zx3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919900zx3 {

    @SerializedName("interval")
    public final Long LIZ;

    @SerializedName("top_image")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("desc")
    public final String LIZLLL;

    @SerializedName("btn_text")
    public final String LJ;

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final Long LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1919900zx3() {
        this(null, null, null, null, null);
    }

    public C1919900zx3(Long l, String str, String str2, String str3, String str4) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
