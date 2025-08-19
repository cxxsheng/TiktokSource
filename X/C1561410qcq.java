package X;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0qcq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561410qcq {

    @SerializedName("fileName")
    public final String LIZ;

    @SerializedName("fileMd5")
    public final String LIZIZ;

    @SerializedName("fileSize")
    public final int LIZJ;

    @SerializedName("resourceType")
    public final String LIZLLL;

    @SerializedName("url")
    public final String LJ;

    @SerializedName("respHeader")
    public final C1555380qT7 LJFF;

    @SerializedName("type")
    public final int LJI;

    @SerializedName("charset")
    public final String LJII;

    @Expose(deserialize = false, serialize = false)
    public byte[] LJIIIIZZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final C1555380qT7 LIZIZ() {
        return this.LJFF;
    }

    public C1561410qcq(String str, String str2, int i, String str3, String str4, C1555380qT7 c1555380qT7, int i2, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = c1555380qT7;
        this.LJI = i2;
        this.LJII = str5;
    }
}
