package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nZ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1443780nZ7 {

    @SerializedName("id")
    public int LIZ;

    @SerializedName("challenge_id")
    public long LIZIZ;

    @SerializedName("challenge_name")
    public String LIZJ;

    @SerializedName("challenge_source")
    public String LIZLLL;

    public C1443780nZ7() {
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        String str = this.LIZJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String LIZJ() {
        String str = this.LIZLLL;
        if (str == null) {
            return "";
        }
        return str;
    }

    public C1443780nZ7(int i, long j, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
