package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0U5C, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U5C {

    @SerializedName("id")
    public String LIZ;

    @SerializedName("name")
    public String LIZIZ;

    @SerializedName("icon_uri")
    public String LIZJ;

    @SerializedName("is_default")
    public Boolean LIZLLL;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZLLL;
    }

    public C0U5C() {
        this("", "", "", Boolean.FALSE);
    }

    public C0U5C(String str, String str2, String str3, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = bool;
    }
}
