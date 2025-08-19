package X;

import android.view.View;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.experiment.VideoBottomMaskExp;
import com.ss.android.ugc.aweme.feed.mask.ui.MultiSegmentMaskView;
import com.ss.android.ugc.aweme.feed.mask.utils.CheckType;
import com.ss.android.ugc.aweme.feed.mask.utils.VideoMaskChecker;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import kotlin.Lazy;

/* renamed from: X.14AV, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14AV extends C14AW {
    public static final C14AV LIZ = new C14AV();

    public final boolean LJIIL(Aweme aweme, View view, MultiSegmentMaskView multiSegmentMaskView, View view2) {
        if (multiSegmentMaskView == null) {
            return false;
        }
        boolean zLIZIZ = C14AW.LIZIZ(multiSegmentMaskView);
        boolean zLJIIJJI = LJIIJJI(aweme, view2, multiSegmentMaskView, view, CheckType.EXPAND);
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDescExpand start : isHide = ");
        sb.append(zLJIIJJI);
        sb.append(",des = ");
        sb.append(aweme.getDesc());
        sb.append(",maskViewHeight = ");
        sb.append(Integer.valueOf(multiSegmentMaskView.getMeasuredHeight()));
        log.d("VideoMaskHider", StringBuilderCache.release(sb));
        if (zLIZIZ ^ zLJIIJJI) {
            if (zLJIIJJI) {
                C14AW.LIZ(multiSegmentMaskView);
                C14AW.LJI(view2);
                C14AW.LJFF(multiSegmentMaskView);
            } else {
                C14AW.LJIIIIZZ(multiSegmentMaskView);
                C14AW.LJIIIZ(view2);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onDescExpand end : isHide = ");
        sb2.append(zLJIIJJI);
        sb2.append(",des = ");
        sb2.append(aweme.getDesc());
        sb2.append(",visibility = ");
        sb2.append(Integer.valueOf(multiSegmentMaskView.getVisibility()));
        sb2.append(",maskViewHeight = ");
        sb2.append(Integer.valueOf(multiSegmentMaskView.getMeasuredHeight()));
        log.d("VideoMaskHider", StringBuilderCache.release(sb2));
        return zLJIIJJI;
    }

    public static boolean LJIIJJI(Aweme aweme, View view, MultiSegmentMaskView multiSegmentMaskView, View view2, CheckType checkType) {
        float fFloatValue;
        if (PlayerSettingCenter.INSTANCE.getVideoBrightConfig().LJJII()) {
            if (C14AW.LIZIZ(multiSegmentMaskView)) {
                Log.INSTANCE.d("VideoMaskHider", "canMaskHide : isHideBefore = true");
                return true;
            }
            C14AO c14aoLIZJ = VideoMaskChecker.LIZJ(aweme, view, multiSegmentMaskView, view2, checkType);
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme:");
            sb.append(aweme.getAid());
            sb.append(",desc = ");
            sb.append(aweme.getDesc());
            sb.append(",checkType = ");
            sb.append(checkType);
            sb.append(",result = ");
            sb.append(c14aoLIZJ);
            log.d("VideoMaskHider", StringBuilderCache.release(sb));
            if (c14aoLIZJ == null) {
                return false;
            }
            return c14aoLIZJ.LIZLLL;
        }
        Video video = aweme.getVideo();
        if (video == null) {
            return false;
        }
        Float fLJII = CommonAdUtilsKt.LJII(aweme, "brightness_mean");
        if (fLJII != null) {
            fFloatValue = fLJII.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        Log log2 = Log.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("canMaskHide : videoBrightNess = ");
        sb2.append(fFloatValue);
        sb2.append(",des = ");
        sb2.append(aweme.getDesc());
        sb2.append(",width = ");
        sb2.append(video.getWidth());
        sb2.append(",height = ");
        sb2.append(video.getHeight());
        log2.d("VideoMaskHider", StringBuilderCache.release(sb2));
        Lazy lazy = VideoBottomMaskExp.LIZIZ;
        if (((C959350axm) lazy.getValue()).LJ() > 0.0f && fFloatValue > 0.0f && ((C959350axm) lazy.getValue()).LJ() > fFloatValue) {
            log2.d("VideoMaskHider", "canMaskHide : videoBrightNess satisfy");
            return true;
        }
        if (video.getWidth() >= video.getHeight()) {
            log2.d("VideoMaskHider", "canMaskHide : Horizontal Video satisfy");
            return true;
        }
        return C14AW.LIZJ(view, view2);
    }
}
