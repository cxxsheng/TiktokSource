package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;

/* renamed from: X.0Ye0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883170Ye0 {
    public final VideoSurfaceHolderImpl LIZ;
    public final OnUIPlayListener LIZIZ;
    public final C1971507h8 LIZJ = null;
    public IPlayerManager LIZLLL;
    public Video LJ;

    public final void LIZ() {
        IPlayerManager iPlayerManager;
        if (this.LIZ.isTextureAvailable() && (iPlayerManager = this.LIZLLL) != null) {
            iPlayerManager.setOnUIPlayListener(this.LIZIZ);
            this.LIZLLL.setSurface(this.LIZ.getSurface());
            IPlayerManager iPlayerManager2 = this.LIZLLL;
            Video video = this.LJ;
            OnUIPlayListener onUIPlayListener = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("play_long_video_helper_");
            String strLIZ = null;
            if (TextUtils.isEmpty(null)) {
                C1971507h8 c1971507h8 = this.LIZJ;
                if (c1971507h8 != null) {
                    strLIZ = c1971507h8.LIZ();
                } else {
                    strLIZ = "";
                }
            }
            sb.append(strLIZ);
            iPlayerManager2.LJLLLL(video, onUIPlayListener, StringBuilderCache.release(sb));
        }
    }

    public C883170Ye0(C13ZT c13zt, C883160Ydz c883160Ydz, Video video) {
        this.LIZ = c13zt.b;
        this.LIZIZ = c883160Ydz;
        this.LJ = video;
    }
}
