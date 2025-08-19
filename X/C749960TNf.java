package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasGesture;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.ugc.aweme.creative.AspectRatioData;
import com.ss.ugc.aweme.creative.VideoModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749960TNf {
    public static VideoModel LIZ(AwemeDraft draft) {
        boolean zLLLIIIL;
        boolean zLJFF;
        AspectRatioData aspectRatioDataLIZLLL;
        int iLJI;
        long jLJ;
        String strLJJJJLI;
        String strLJLZ;
        String strLJZ;
        boolean enableGesture;
        CanvasExtra extra;
        CanvasGesture canvasGesture;
        Intrinsics.checkNotNullParameter(draft, "draft");
        boolean zLLLIIL = false;
        Boolean boolValueOf = null;
        VideoModel videoModel = new VideoModel(false, false, false, null, null, null, null, null, 0, 0L, 0, false, null, false, null, null, null, 0, null, false, 0L, false);
        C750150TNy c750150TNyLJJJJI = draft.LJJJJI();
        if (c750150TNyLJJJJI != null) {
            zLLLIIIL = c750150TNyLJJJJI.LLLIIIL();
        } else {
            zLLLIIIL = false;
        }
        videoModel.setVideoMuted(zLLLIIIL);
        C750150TNy c750150TNyLJJJJI2 = draft.LJJJJI();
        if (c750150TNyLJJJJI2 != null) {
            zLJFF = c750150TNyLJJJJI2.LJFF();
        } else {
            zLJFF = false;
        }
        videoModel.setAutoEnhanceOn(zLJFF);
        C750150TNy c750150TNyLJJJJI3 = draft.LJJJJI();
        Map<String, Object> mapLLJLLIL = null;
        if (c750150TNyLJJJJI3 != null) {
            aspectRatioDataLIZLLL = c750150TNyLJJJJI3.LIZLLL();
        } else {
            aspectRatioDataLIZLLL = null;
        }
        videoModel.setAspectRatioData(aspectRatioDataLIZLLL);
        C750150TNy c750150TNyLJJJJI4 = draft.LJJJJI();
        if (c750150TNyLJJJJI4 != null) {
            iLJI = c750150TNyLJJJJI4.LJI();
        } else {
            iLJI = 0;
        }
        videoModel.setAutoEnhanceType(iLJI);
        C750150TNy c750150TNyLJJJJI5 = draft.LJJJJI();
        if (c750150TNyLJJJJI5 != null) {
            jLJ = c750150TNyLJJJJI5.LJ();
        } else {
            jLJ = 0;
        }
        videoModel.setAudioAecDelayTime(jLJ);
        videoModel.setDuration(draft.LJIIZILJ().LJI());
        videoModel.setVideoLength(draft.LJIIZILJ().LJI());
        C750150TNy c750150TNyLJJJJI6 = draft.LJJJJI();
        if (c750150TNyLJJJJI6 != null) {
            zLLLIIL = c750150TNyLJJJJI6.LLLIIL();
        }
        videoModel.setNewComerVideo(zLLLIIL);
        C750150TNy c750150TNyLJJJJI7 = draft.LJJJJI();
        if (c750150TNyLJJJJI7 != null) {
            strLJJJJLI = c750150TNyLJJJJI7.LJJJJLI();
        } else {
            strLJJJJLI = null;
        }
        videoModel.setEncodeAudioOutputFile(strLJJJJLI);
        C750150TNy c750150TNyLJJJJI8 = draft.LJJJJI();
        if (c750150TNyLJJJJI8 != null) {
            strLJLZ = c750150TNyLJJJJI8.LJLZ();
        } else {
            strLJLZ = null;
        }
        videoModel.setOutputFile(strLJLZ);
        C750150TNy c750150TNyLJJJJI9 = draft.LJJJJI();
        if (c750150TNyLJJJJI9 != null) {
            strLJZ = c750150TNyLJJJJI9.LJZ();
        } else {
            strLJZ = null;
        }
        videoModel.setParallelUploadOutputFile(strLJZ);
        C750150TNy c750150TNyLJJJJI10 = draft.LJJJJI();
        if (c750150TNyLJJJJI10 != null) {
            boolValueOf = Boolean.valueOf(c750150TNyLJJJJI10.LJJJI());
        }
        videoModel.setDurationmode(boolValueOf);
        videoModel.setHardEncode(draft.LJJJZ());
        C750150TNy c750150TNyLJJJJI11 = draft.LJJJJI();
        if (c750150TNyLJJJJI11 != null && c750150TNyLJJJJI11.LLJLLIL() != null) {
            Gson gsonLIZLLL = CreativeNetworkFactory.LIZLLL();
            C750150TNy c750150TNyLJJJJI12 = draft.LJJJJI();
            if (c750150TNyLJJJJI12 != null) {
                mapLLJLLIL = c750150TNyLJJJJI12.LLJLLIL();
            }
            videoModel.setVideoPartMetadata(GsonProtectorUtils.toJson(gsonLIZLLL, mapLLJLLIL));
        }
        CanvasVideoData canvasVideoDataLJIJJ = draft.LJIJJ();
        if (canvasVideoDataLJIJJ != null && (extra = canvasVideoDataLJIJJ.getExtra()) != null && (canvasGesture = extra.getCanvasGesture()) != null) {
            enableGesture = canvasGesture.getEnableGesture();
        } else {
            enableGesture = true;
        }
        videoModel.setCanvasEnableGesture(enableGesture);
        return videoModel;
    }
}
