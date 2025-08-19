package X;

import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.net.TTVNetClient;

/* renamed from: X.1HSI, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HSI extends C1HTH {
    public TTVideoEngine LIZIZ;
    public C2362261HSj LIZJ;
    public final C2362371HSu LIZLLL = new SeekCompletionListener() { // from class: X.1HSu
        @Override // com.ss.ttvideoengine.SeekCompletionListener
        public final void onCompletion(boolean z) {
            C1HSR c1hsr = this.a.LIZ;
            if (c1hsr != null) {
                c1hsr.responseSeekComplete(z);
            }
        }
    };

    public final void LIZLLL(Surface surface) {
        C1HSR c1hsr;
        if (this.LIZIZ != null && (c1hsr = this.LIZ) != null) {
            if (c1hsr.getVideoViewType() == 0) {
                this.LIZIZ.setSurface(surface);
            } else {
                if (this.LIZ.getVideoViewType() != 2) {
                    return;
                }
                this.LIZIZ.setSurfaceSync(surface);
            }
        }
    }

    public final void LJ(SurfaceHolder surfaceHolder) {
        if (this.LIZIZ != null) {
            C1HSR c1hsr = this.LIZ;
            if (c1hsr != null && c1hsr.prepareCalledPlayNotCalled()) {
                this.LIZIZ.setSurfaceHolderSync(surfaceHolder);
                VideoSurface textureSurface = this.LIZIZ.getTextureSurface();
                if (textureSurface != null) {
                    textureSurface.setIntOption(25, 1);
                    return;
                }
                return;
            }
            this.LIZIZ.setSurfaceHolder(surfaceHolder);
        }
    }

    public final void LIZJ(C1HSW c1hsw) {
        TTVideoEngine tTVideoEngine = this.LIZIZ;
        if (tTVideoEngine != null) {
            tTVideoEngine.setPlayAPIVersion(c1hsw.LIZ, c1hsw.LIZIZ);
            this.LIZIZ.setTag(c1hsw.LIZJ);
            this.LIZIZ.setSubTag(c1hsw.LIZLLL);
            this.LIZIZ.setDataSource(c1hsw.LJI);
            this.LIZIZ.setEncodedKey(c1hsw.LJ);
            this.LIZIZ.setDecryptionKey(c1hsw.LJFF);
            this.LIZIZ.setPlaybackParams(c1hsw.LJII);
            this.LIZIZ.setLooping(c1hsw.LJIIIIZZ);
            this.LIZIZ.setIsMute(c1hsw.LJIIIZ);
            this.LIZIZ.setDataSource(c1hsw.LJI);
            this.LIZIZ.setIntOption(4, c1hsw.LJIIJ);
            TTVNetClient tTVNetClient = c1hsw.LJIIJJI;
            if (tTVNetClient != null) {
                this.LIZIZ.setNetworkClient(tTVNetClient);
            }
            if (c1hsw.LJIIL != null && (this.LIZ.getVideoViewType() == 0 || this.LIZ.getVideoViewType() == 2)) {
                LIZLLL(c1hsw.LJIIL);
            } else {
                SurfaceHolder surfaceHolder = c1hsw.LJIILIIL;
                if (surfaceHolder != null) {
                    LJ(surfaceHolder);
                }
            }
            this.LIZIZ.setStartTime(c1hsw.LJIILJJIL);
        }
    }

    public final void LJFF(C2362261HSj c2362261HSj) {
        this.LIZJ = c2362261HSj;
        switch (c2362261HSj.LIZ) {
            case 1:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("_vid:");
                sb.append(c2362261HSj.LIZIZ);
                sb.append(" title:");
                sb.append(c2362261HSj.LJI);
                StringBuilderCache.release(sb);
                this.LIZIZ.setVideoID(c2362261HSj.LIZIZ);
                return;
            case 2:
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("_cache_video_model. vid:");
                sb2.append(c2362261HSj.LIZIZ);
                sb2.append(" title:");
                sb2.append(c2362261HSj.LJI);
                StringBuilderCache.release(sb2);
                this.LIZIZ.setVideoModel(c2362261HSj.LIZJ);
                return;
            case 3:
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("_local_url:");
                sb3.append(c2362261HSj.LIZLLL);
                StringBuilderCache.release(sb3);
                this.LIZIZ.setLocalURL(c2362261HSj.LIZLLL);
                return;
            case 4:
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("_direct_url:");
                sb4.append(c2362261HSj.LJ);
                StringBuilderCache.release(sb4);
                this.LIZIZ.setDirectURL(c2362261HSj.LJ);
                return;
            case 5:
                Pair<String, String> pair = c2362261HSj.LJFF;
                this.LIZIZ.setDirectUrlUseDataLoader((String) pair.first, (String) pair.second);
                return;
            case 6:
                throw null;
            default:
                return;
        }
    }

    public final void LIZ(boolean z, boolean z2) {
        C1HSR c1hsr = this.LIZ;
        if (c1hsr != null && this.LIZIZ != null) {
            int videoViewType = c1hsr.getVideoViewType();
            if (videoViewType != 0 && videoViewType != 2) {
                this.LIZIZ.setSurfaceHolder(null);
            } else {
                this.LIZIZ.setSurface(null);
            }
        }
        TTVideoEngine tTVideoEngine = this.LIZIZ;
        if (tTVideoEngine != null && z2) {
            if (z) {
                tTVideoEngine.releaseAsync();
            } else {
                tTVideoEngine.release();
            }
        }
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public final void LIZIZ(int i, Object obj) {
        TTVideoEngine tTVideoEngine = this.LIZIZ;
        if (tTVideoEngine != null) {
            if (obj instanceof Integer) {
                tTVideoEngine.setIntOption(i, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                tTVideoEngine.setLongOption(i, ((Long) obj).longValue());
            } else {
                if (!(obj instanceof String)) {
                    return;
                }
                tTVideoEngine.setStringOption(i, (String) obj);
            }
        }
    }
}
