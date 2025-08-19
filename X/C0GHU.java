package X;

import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GHU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GHU {
    public static final AiGenerationTaskMediaEnum LIZ(int i) {
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum = AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage;
        if (i != aiGenerationTaskMediaEnum.getValue()) {
            AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum2 = AiGenerationTaskMediaEnum.AiGenerationTaskMediaVideo;
            if (i != aiGenerationTaskMediaEnum2.getValue()) {
                aiGenerationTaskMediaEnum2 = AiGenerationTaskMediaEnum.AiGenerationTaskMediaLivePhoto;
                if (i != aiGenerationTaskMediaEnum2.getValue()) {
                    aiGenerationTaskMediaEnum2 = AiGenerationTaskMediaEnum.AiGenerationTaskMediaMusic;
                    if (i != aiGenerationTaskMediaEnum2.getValue()) {
                        aiGenerationTaskMediaEnum2 = AiGenerationTaskMediaEnum.AiGenerationTaskMediaMixed;
                        if (i == aiGenerationTaskMediaEnum2.getValue()) {
                        }
                    }
                }
            }
            return aiGenerationTaskMediaEnum2;
        }
        return aiGenerationTaskMediaEnum;
    }

    public static final AigcMediaEnum LIZIZ(AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum, boolean z) {
        Intrinsics.checkNotNullParameter(aiGenerationTaskMediaEnum, "<this>");
        int i = C0GHT.LIZ[aiGenerationTaskMediaEnum.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        C1212670hYM.LIZIZ("unknown media type");
                        return AigcMediaEnum.Image;
                    }
                    if (z) {
                        return AigcMediaEnum.Slides;
                    }
                    return AigcMediaEnum.Video;
                }
                return AigcMediaEnum.LivePhoto;
            }
            return AigcMediaEnum.Video;
        }
        return AigcMediaEnum.Image;
    }
}
