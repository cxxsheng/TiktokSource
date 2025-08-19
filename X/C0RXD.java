package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import kotlin.Pair;
import kotlin.TuplesKt;

/* renamed from: X.0RXD, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RXD {
    public static Pair<? extends MusicModel, String> LIZ;

    public static void LIZ(MusicModel musicModel, String str) {
        String strLIZIZ;
        String urlKey;
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("=== MusicStreamDownload: === PhotoRecommendMusicHolder.saveRecommendMusicWhenGoEdit : musicPath:");
        sb.append(str);
        sb.append(" ===");
        ToolsLogUtil.i(c432510Gqs, StringBuilderCache.release(sb));
        String strLIZIZ2 = null;
        if (musicModel != null) {
            InterfaceC2259851DQm interfaceC2259851DQmLJ = IMusicExternalServiceKt.LIZ().LJ();
            if (interfaceC2259851DQmLJ != null) {
                UrlModel url = musicModel.getUrl();
                if (url != null) {
                    urlKey = url.getUrlKey();
                } else {
                    urlKey = null;
                }
                strLIZIZ = interfaceC2259851DQmLJ.LIZIZ(str, urlKey);
            } else {
                strLIZIZ = null;
            }
            if (StringExtKt.isNotNullOrEmpty(strLIZIZ)) {
                ToolsLogUtil.i(c432510Gqs, "=== MusicStreamDownload: === PhotoRecommendMusicHolder.saveRecommendMusicWhenGoEdit : fileExist:true ===");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("saveRecommendMusic: ");
                sb2.append(musicModel.getName());
                StringBuilderCache.release(sb2);
                InterfaceC2259851DQm interfaceC2259851DQmLJ2 = IMusicExternalServiceKt.LIZ().LJ();
                if (interfaceC2259851DQmLJ2 != null) {
                    UrlModel url2 = musicModel.getUrl();
                    if (url2 != null) {
                        strLIZIZ2 = url2.getUrlKey();
                    }
                    strLIZIZ2 = interfaceC2259851DQmLJ2.LIZIZ(str, strLIZIZ2);
                }
                LIZ = TuplesKt.to(musicModel, String.valueOf(strLIZIZ2));
                return;
            }
        }
        LIZ = null;
    }
}
