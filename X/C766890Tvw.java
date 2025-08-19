package X;

import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.INLEDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.canvas.ICanvasDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766890Tvw {
    public static void LIZIZ(NLETrackSlot slot, NLECanvasClip clip) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(clip, "clip");
        LIZJ(slot, clip, true);
    }

    public static void LIZ(NLEResourceAV av, CanvasClip clip) {
        NLEResType nLEResType;
        Intrinsics.checkNotNullParameter(av, "av");
        Intrinsics.checkNotNullParameter(clip, "clip");
        av.LJIILJJIL(clip.getResourcePath());
        av.LJIILL(clip.getOriginalPath());
        int resourceType = clip.getResourceType();
        if (resourceType != 1) {
            if (resourceType != 2) {
                nLEResType = NLEResType.VIDEO;
            } else {
                nLEResType = NLEResType.IMAGE_RAW;
            }
        } else {
            nLEResType = NLEResType.IMAGE;
        }
        av.LJIJ(nLEResType);
        av.LJIJI(clip.getResourceWidth());
        av.LJIILIIL(clip.getResourceHeight());
        av.LJIIJJI(clip.getDuration() * 1000);
        av.setExtra("originRotation", String.valueOf(clip.getRotation()));
        av.setExtra("original_path", clip.getOriginalPath());
        av.setExtra("clip_business_id", clip.getBusinessId());
        av.setExtra("origin_audio_business_id", clip.getOriginAudioBusinessId());
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stage:[setupNLEResourceData] clip.rotation:");
        sb.append(clip.getRotation());
        sb.append(" width:");
        sb.append(av.LJIIIZ());
        sb.append(" height:");
        sb.append(av.LIZJ());
        toolsLogger.LIZ(c1776250wDM, StringBuilderCache.release(sb));
    }

    public static void LIZJ(NLETrackSlot slot, NLECanvasClip clip, boolean z) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(clip, "clip");
        NLEStyCanvas nLEStyCanvas = new NLEStyCanvas();
        C712020Rpd.LJIJI(nLEStyCanvas, z);
        NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
        NLEResourceAV nLEResourceAV = new NLEResourceAV();
        LIZ(nLEResourceAV, clip);
        nLESegmentVideo.setAVFile(nLEResourceAV);
        nLESegmentVideo.setTimeClipStart(0L);
        nLESegmentVideo.setTimeClipEnd(clip.getDuration() * 1000);
        nLESegmentVideo.setSpeed(1.0f);
        nLESegmentVideo.setCanvasStyle(nLEStyCanvas);
        slot.LJLIIL(nLESegmentVideo);
        for (Map.Entry<String, INLEDecoration> entry : clip.getDecorationMap().entrySet()) {
            INLEDecoration value = entry.getValue();
            if (value instanceof IClipDecoration) {
                INLEDecoration value2 = entry.getValue();
                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration");
                ((IClipDecoration) value2).applyToClip(slot);
            } else if (value instanceof ICanvasDecoration) {
                INLEDecoration value3 = entry.getValue();
                Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.canvas.ICanvasDecoration");
                ((ICanvasDecoration) value3).applyToCanvas(nLEStyCanvas);
            }
        }
        String uuid = slot.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
        clip.updateUUID(uuid);
    }
}
