package X;

import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ANV, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ANV {
    public final List<VideoSegment> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final CompileConfigResolution LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final VEVideoEncodeSettings.ENCODE_STANDARD LJI;
    public final String LJII;
    public final float LJIIIIZZ;

    public C1ANV(List segments, String videoPath, String str, CompileConfigResolution videoResolution, int i, boolean z, VEVideoEncodeSettings.ENCODE_STANDARD encodeStandard, String externalSetting, int i2) {
        videoResolution = (i2 & 8) != 0 ? new CompileConfigResolution(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H) : videoResolution;
        i = (i2 & 16) != 0 ? 30 : i;
        z = (i2 & 64) != 0 ? false : z;
        encodeStandard = (i2 & 128) != 0 ? VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_H264 : encodeStandard;
        externalSetting = (i2 & 256) != 0 ? "" : externalSetting;
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(videoResolution, "videoResolution");
        Intrinsics.checkNotNullParameter(encodeStandard, "encodeStandard");
        Intrinsics.checkNotNullParameter(externalSetting, "externalSetting");
        this.LIZ = segments;
        this.LIZIZ = videoPath;
        this.LIZJ = str;
        this.LIZLLL = videoResolution;
        this.LJ = i;
        this.LJFF = z;
        this.LJI = encodeStandard;
        this.LJII = externalSetting;
        this.LJIIIIZZ = 0.0f;
    }
}
