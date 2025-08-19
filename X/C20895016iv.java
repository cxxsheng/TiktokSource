package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;

/* renamed from: X.16iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20895016iv {

    @SerializedName("target_id")
    public String LIZIZ;

    @SerializedName("target_uid")
    public String LIZJ;

    @SerializedName("target_uid_str")
    public String LIZLLL;

    @SerializedName("send_id")
    public String LJ;

    @SerializedName("send_uid")
    public String LJFF;

    @SerializedName("send_uid_str")
    public String LJI;

    @SerializedName("type")
    public int LJIIIIZZ;

    @SerializedName(MicroConstants.Key.VERSION)
    public String LIZ = ProfileManager.VERSION;

    @SerializedName("priority")
    public int LJII = 1;

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final void LJI() {
        this.LIZJ = "0";
    }

    public final void LJII() {
        this.LIZLLL = "0";
    }

    public final void LJIIIIZZ() {
        this.LIZIZ = "0";
    }

    public final void LJ(String str) {
        this.LJI = str;
    }

    public final void LJFF(String str) {
        this.LJ = str;
    }

    public final void LJIIIZ(int i) {
        this.LJIIIIZZ = i;
    }
}
