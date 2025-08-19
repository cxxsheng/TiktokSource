package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Mcx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576760Mcx {

    @SerializedName("android_min_version")
    public final Long LIZ;

    @SerializedName("send_default_text")
    public final String LIZIZ;

    @SerializedName("recv_default_text")
    public final String LIZJ;

    @SerializedName("use_ref_hint_content")
    public final Boolean LIZLLL;

    public final Long LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Boolean LIZLLL() {
        return this.LIZLLL;
    }

    public C576760Mcx() {
        this(null, null, null, Boolean.FALSE);
    }

    public C576760Mcx(Long l, String str, String str2, Boolean bool) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = bool;
    }
}
