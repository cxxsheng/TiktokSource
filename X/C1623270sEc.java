package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;

/* renamed from: X.0sEc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1623270sEc {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("id")
    public int LIZIZ = -1;

    @SerializedName("upload_interval")
    public int LIZJ = 1800;

    @SerializedName("duration")
    public int LIZLLL = 600;

    @SerializedName("error")
    public String LJ = "";

    @SerializedName(PushMessageHelper.ERROR_TYPE)
    public String LJFF = "";

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }
}
