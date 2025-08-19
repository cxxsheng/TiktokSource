package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.16QX, reason: invalid class name */
/* loaded from: classes38.dex */
public class C16QX {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("biz_code")
    public final int LIZIZ;

    @SerializedName("local_time")
    public final long LIZJ;

    public C16QX() {
        this(null, 1092, System.currentTimeMillis());
    }

    public C16QX(String str, int i, long j) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = j;
    }
}
