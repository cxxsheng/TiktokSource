package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.model.meta.BarrageMaskInfo;

/* renamed from: X.13P4, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13P4 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        String meta;
        Video video;
        Video video2;
        if (!LongerVideoSizeUtils.LIZJ(aweme)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isMaskAvailable: meta=");
        String meta2 = null;
        if (aweme != null && (video2 = aweme.getVideo()) != null) {
            meta = video2.getMeta();
        } else {
            meta = null;
        }
        sb.append(meta);
        StringBuilderCache.release(sb);
        if (aweme != null && (video = aweme.getVideo()) != null) {
            meta2 = video.getMeta();
        }
        BarrageMaskInfo barrageMaskInfo = MetaInfo.from(meta2).getBarrageMaskInfo();
        if (barrageMaskInfo == null || !barrageMaskInfo.isValid()) {
            return false;
        }
        return true;
    }
}
