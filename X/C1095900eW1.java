package X;

import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEMatrix;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentChromaChannel;
import com.bytedance.ies.nle.editor_jni.NLESegmentFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentMask;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nlemediajava.ChromaProperty;
import com.bytedance.ies.nlemediajava.IntensityProperty;
import com.bytedance.ies.nlemediajava.MaskProperty;
import com.bytedance.ies.nlemediajava.StickerProperty;
import com.bytedance.ies.nlemediajava.TextProperty;
import com.bytedance.ies.nlemediajava.VideoProperty;
import com.bytedance.ies.nlemediajava.VideoVolumeProperty;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eW1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1095900eW1 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(NLESegment segment, NLETrackSlot slot, String filterType, Gson gson, NLEMatrix nLEMatrix, boolean z) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        Intrinsics.checkNotNullParameter(gson, "gson");
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) segment);
        if (nLESegmentVideoDynamicCast != null) {
            if (Intrinsics.areEqual(filterType, "canvas blend")) {
                String json = GsonProtectorUtils.toJson(gson, new VideoProperty(nLESegmentVideoDynamicCast, slot, nLEMatrix, z));
                Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(VideoPropert…leMatrix,keyFrameOnSlot))");
                return json;
            }
            if (Intrinsics.areEqual(filterType, "audio volume filter")) {
                String json2 = GsonProtectorUtils.toJson(gson, new VideoVolumeProperty(nLESegmentVideoDynamicCast, slot, nLEMatrix));
                Intrinsics.checkNotNullExpressionValue(json2, "gson.toJson(VideoVolumeP…y(this, slot, nleMatrix))");
                return json2;
            }
        }
        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) segment);
        if (nLESegmentAudioDynamicCast != null && Intrinsics.areEqual(filterType, "audio volume filter")) {
            String json3 = GsonProtectorUtils.toJson(gson, new VideoVolumeProperty(nLESegmentAudioDynamicCast, slot, nLEMatrix));
            Intrinsics.checkNotNullExpressionValue(json3, "gson.toJson(VideoVolumeP…y(this, slot, nleMatrix))");
            return json3;
        }
        NLESegmentSticker nLESegmentStickerLIZ = NLESegmentSticker.LIZ(segment);
        if (nLESegmentStickerLIZ != null) {
            if (Intrinsics.areEqual(filterType, "sticker_text")) {
                NLESegmentTextSticker nLESegmentTextStickerLJIIIZ = NLESegmentTextSticker.LJIIIZ(segment);
                if (nLESegmentTextStickerLJIIIZ != null) {
                    String json4 = GsonProtectorUtils.toJson(gson, new TextProperty(nLESegmentTextStickerLJIIIZ, slot, nLEMatrix));
                    Intrinsics.checkNotNullExpressionValue(json4, "gson.toJson(TextProperty…ticker, slot, nleMatrix))");
                    return json4;
                }
            } else {
                String json5 = GsonProtectorUtils.toJson(gson, new StickerProperty(nLESegmentStickerLIZ, slot, nLEMatrix));
                Intrinsics.checkNotNullExpressionValue(json5, "gson.toJson(StickerPrope…y(this, slot, nleMatrix))");
                return json5;
            }
        }
        NLESegmentFilter nLESegmentFilterLIZ = NLESegmentFilter.LIZ(segment);
        if (nLESegmentFilterLIZ == null) {
            NLESegmentMask nLESegmentMaskLIZ = NLESegmentMask.LIZ(segment);
            if (nLESegmentMaskLIZ == null) {
                long jNLESegmentChromaChannel_dynamicCast = NLEEditorJniJNI.NLESegmentChromaChannel_dynamicCast(NLENode.getCPtr(segment), segment);
                if (jNLESegmentChromaChannel_dynamicCast == 0) {
                    return "";
                }
                String json6 = GsonProtectorUtils.toJson(gson, new ChromaProperty(new NLESegmentChromaChannel(jNLESegmentChromaChannel_dynamicCast, true), slot, nLEMatrix));
                Intrinsics.checkNotNullExpressionValue(json6, "gson.toJson(ChromaProperty(this, slot, nleMatrix))");
                return json6;
            }
            String json7 = GsonProtectorUtils.toJson(gson, new MaskProperty(nLESegmentMaskLIZ, slot, nLEMatrix));
            Intrinsics.checkNotNullExpressionValue(json7, "gson.toJson(MaskProperty(this, slot, nleMatrix))");
            return json7;
        }
        String json8 = GsonProtectorUtils.toJson(gson, new IntensityProperty(nLESegmentFilterLIZ, slot, nLEMatrix));
        Intrinsics.checkNotNullExpressionValue(json8, "gson.toJson(IntensityPro…y(this, slot, nleMatrix))");
        return json8;
    }
}
