package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.19RA, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19RA {

    @SerializedName("enable_change")
    public final Boolean LIZ;

    @SerializedName("change_url")
    public final String LIZIZ;

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C19RA() {
        this(Boolean.TRUE, "sslocal://webcast_redirect?entry=im_report");
    }

    public C19RA(Boolean bool, String str) {
        this.LIZ = bool;
        this.LIZIZ = str;
    }
}
