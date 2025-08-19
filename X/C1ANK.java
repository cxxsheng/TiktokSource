package X;

import com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution;
import com.ss.android.ugc.aweme.videoquality.processor2.SourceStageImportSceneSilentVideoCutProcessor;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ANK, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ANK {
    public static final /* synthetic */ int LIZ = 0;

    public static C1ANJ LIZ(int i, String outputPath, List segments) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        return new SourceStageImportSceneSilentVideoCutProcessor(new C1ANV(segments, outputPath, null, new CompileConfigResolution(-1, -1), i, C704590Rde.LIZLLL(), VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_H264, C705080ReR.LIZ(), 544)).LIZ();
    }
}
