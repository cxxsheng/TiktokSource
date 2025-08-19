package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0OeP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C628620OeP {

    @SerializedName("width")
    public int LIZ;

    @SerializedName("height")
    public int LIZIZ;

    @SerializedName("enableChooseBestCaptureResolution")
    public boolean LJFF;

    @SerializedName("gamma_correction")
    public boolean LJII;

    @SerializedName("cap_adapted_width")
    public int LJIIJ;

    @SerializedName("cap_adapted_height")
    public int LJIIJJI;

    @SerializedName("video_adapter_crop_mode")
    public int LJIILIIL;

    @SerializedName("BgPushWithAdaptedResolution")
    public boolean LIZJ = true;

    @SerializedName("videoAlgorithm")
    public int LIZLLL = UserPublishActiveness.INVALID_VALUE;

    @SerializedName("disableUpdateVideoCapture")
    public boolean LJ = true;

    @SerializedName("restartCameraWhenChangeResolution")
    public boolean LJI = true;

    @SerializedName("cameraSwitchInternal")
    public boolean LJIIIIZZ = true;

    @SerializedName("fps")
    public int LJIIIZ = 25;

    @SerializedName("forceAlignTo16")
    public boolean LJIIL = true;

    @SerializedName("cap_adapted_quirks")
    public int LJIILJJIL = 1;

    @SerializedName("oneKeyProcess")
    public C628640OeR LJIILL = new C628640OeR();
}
