package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.16QY, reason: invalid class name */
/* loaded from: classes38.dex */
public class C16QY {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("biz_code")
    public final int LIZIZ;

    @SerializedName("local_time")
    public final long LIZJ;

    public C16QY() {
        this(null, 1092, System.currentTimeMillis());
    }

    public C16QY(String str, int i, long j) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = j;
    }
}
