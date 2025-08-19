package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0aDA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930450aDA {

    @SerializedName("type")
    public int LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("icon")
    public ImageModel LIZJ;

    @SerializedName("text")
    public String LIZLLL;

    @SerializedName("schema")
    public String LJ;

    @SerializedName("is_onlive")
    public boolean LJFF;
    public boolean LJI;

    public final ImageModel LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LIZ;
    }

    public final void LJII() {
        this.LJ = "";
    }

    public final void LJIIIIZZ() {
        this.LIZIZ = "";
    }

    public final String LIZJ() {
        int i = this.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return "";
                }
                return "my_program";
            }
            return "my_history";
        }
        return "my_follow";
    }
}
