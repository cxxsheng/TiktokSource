package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.124e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197377124e {

    @SerializedName("game_package")
    public String LIZ = "";

    @SerializedName("init_timeout")
    public long LIZIZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("login_timeout")
    public long LIZJ = 20000;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }
}
