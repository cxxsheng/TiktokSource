package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Ncm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602130Ncm {

    @SerializedName("text")
    public String LIZ;

    @SerializedName("text_color")
    public String LIZIZ;

    @SerializedName("show_duration")
    public Long LIZJ;

    @SerializedName("show_frequency_limit")
    public Integer LIZLLL;

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C602130Ncm() {
        this(null, null, null, null);
    }

    public C602130Ncm(String str, String str2, Long l, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
        this.LIZLLL = num;
    }
}
