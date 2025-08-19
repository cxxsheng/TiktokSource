package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* renamed from: X.0OjW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C631790OjW {

    @SerializedName("enable")
    public boolean LIZ = true;

    @SerializedName("capture_image_interval")
    public int LIZIZ = LivePhotoEditExperiments.DEFAULT;

    @SerializedName("enable_dodge_ecom_live_capture")
    public boolean LIZJ = true;

    @SerializedName("dodge_ecom_live_capture_interval")
    public long LIZLLL = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }
}
