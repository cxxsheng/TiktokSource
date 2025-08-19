package X;

import android.text.TextUtils;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongVideo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager;
import com.ss.android.ugc.playerkit.videoview.urlselector.Input;
import com.ss.android.ugc.playerkit.videoview.urlselector.Output;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import java.util.List;

/* renamed from: X.13Pq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20048313Pq implements VideoUrlHook {
    public static boolean a;
    public static String b;

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean LIZIZ() {
        return VideoUrlHook.CC.$default$isEnableOnRetry(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final String getName() {
        return "SplashAdLocalUrlHook";
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean hookBeforeSelect() {
        return VideoUrlHook.CC.$default$hookBeforeSelect(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean isValid() {
        return VideoUrlHook.CC.$default$isValid(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final Output process(VideoUrlHook.Chain chain) {
        Aweme awemeById;
        List<LongVideo> longVideos;
        Video video;
        Input input = chain.input();
        VideoUrlModel videoUrlModelLJIILJJIL = C20055213Sh.LJIILJJIL(input.getUrlModel());
        if (videoUrlModelLJIILJJIL != null) {
            String sourceId = videoUrlModelLJIILJJIL.getSourceId();
            double duration = videoUrlModelLJIILJJIL.getDuration();
            if (!TextUtils.isEmpty(sourceId) && (awemeById = AwemeService.LJIJI().getAwemeById(sourceId)) != null && (longVideos = awemeById.getLongVideos()) != null && !longVideos.isEmpty()) {
                for (LongVideo longVideo : longVideos) {
                    if (longVideo != null && (video = longVideo.getVideo()) != null && video.getDuration() == duration) {
                        return chain.proceed(input);
                    }
                }
            }
            String sourceId2 = videoUrlModelLJIILJJIL.getSourceId();
            if (!TextUtils.isEmpty(sourceId2)) {
                if (sourceId2.equals(b)) {
                    SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleSlides:");
                    sb.append(b);
                    splashAdLogger.i("SplashAdLocalUrlHook", StringBuilderCache.release(sb));
                } else {
                    Aweme awemeLJI = AwemeService.LJIJI().LJI(sourceId2);
                    if (CommonAdDataBaseUtils.LJL(awemeLJI)) {
                        String strLIZJ = SplashAdServices.getSplashAdService().getPreloadManager().LIZJ(videoUrlModelLJIILJJIL);
                        if (!TextUtils.isEmpty(strLIZJ)) {
                            SplashAdLogger.COMMON.i("SplashAdLocalUrlHook", "handleSlides");
                            b = LocalVideoPlayerManager.LIZLLL().LJII(strLIZJ, null, null, awemeLJI, awemeLJI.images.get(0));
                        }
                    }
                }
                a = true;
                return chain.proceed(input);
            }
            a = false;
            String strLIZJ2 = SplashAdServices.getSplashAdService().getPreloadManager().LIZJ(videoUrlModelLJIILJJIL);
            if (!TextUtils.isEmpty(strLIZJ2)) {
                return new Output(strLIZJ2, this, input);
            }
        }
        return chain.proceed(input);
    }
}
