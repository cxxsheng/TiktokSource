package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasGesture;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.social.SocialData;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LL7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LL7 {
    public static void LIZ(SocialData socialData, AwemeDraft draft) {
        CanvasVideoData canvasVideoDataLJIJJ;
        String sourcePath;
        int i;
        Pair pair;
        CanvasExtra extra;
        CanvasSegment canvasSegment;
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (socialData != null && (canvasVideoDataLJIJJ = draft.LJIJJ()) != null) {
            List<CanvasSegment> sourceInfo = canvasVideoDataLJIJJ.getSourceInfo();
            int i2 = 0;
            if (sourceInfo == null || (canvasSegment = sourceInfo.get(0)) == null || (sourcePath = canvasSegment.getSourcePath()) == null) {
                sourcePath = "";
            }
            if (sourcePath.length() == 0) {
                pair = TuplesKt.to(0, 0);
            } else {
                VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(sourcePath);
                if (videoFileInfo != null) {
                    i = videoFileInfo.width;
                } else {
                    i = 0;
                }
                Integer numValueOf = Integer.valueOf(i);
                if (videoFileInfo != null) {
                    i2 = videoFileInfo.height;
                }
                pair = TuplesKt.to(numValueOf, Integer.valueOf(i2));
            }
            if (canvasVideoDataLJIJJ.getExtra() == null) {
                extra = new CanvasExtra(0, 0, 0, 0, 0, 0.25f, 10.0f, false, null, null, null, new CanvasGesture(true, true, true, true, 2), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null);
            } else {
                extra = canvasVideoDataLJIJJ.getExtra();
            }
            Intrinsics.checkNotNull(extra);
            canvasVideoDataLJIJJ.setExtra(extra.copy(socialData.getExtraSocialExpressType(), extra.fromRecordType, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), extra.duration, extra.scaleMinLimit, extra.scaleMaxLimit, extra.enableInteract, extra.interactContext, extra.interactContextV2, extra.uploadContext, extra.canvasGesture, extra.extraUploadFrames, extra.extraUploadMedia, extra.extraUploadText));
        }
    }
}
