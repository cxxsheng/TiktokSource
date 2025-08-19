package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.16QT, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16QT extends C16QX {

    @SerializedName("error_msg")
    public final String LIZLLL;

    @SerializedName("log_id")
    public final String LJ;

    @SerializedName("api_path")
    public final String LJFF;

    @SerializedName("response_body")
    public final String LJI;

    @SerializedName("params")
    public final String LJII;

    public C16QT() {
        this(null, null, null, null, null);
    }

    public C16QT(String str, String str2, String str3, String str4, String str5) {
        super("api_error", 1092, System.currentTimeMillis());
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
    }
}
