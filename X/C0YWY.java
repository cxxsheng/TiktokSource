package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.freeflowcard.strategy.FreeFlowStrategy;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptUseSingletonExperiment;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;

/* renamed from: X.0YWY, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YWY {
    public Aweme LIZ;
    public Aweme LIZIZ;
    public final VideoSurfaceHolderImpl LIZJ;
    public final OnUIPlayListener LIZLLL;
    public final C1971507h8 LJ;
    public final InterfaceC879650YWa LJFF;
    public IPlayerManager LJI;
    public String LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;

    public final void LJII() {
        IPlayerManager iPlayerManager = this.LJI;
        if (iPlayerManager != null) {
            iPlayerManager.LJFF();
        }
    }

    public final void LJIIIIZZ() {
        IPlayerManager iPlayerManager = this.LJI;
        if (iPlayerManager != null) {
            iPlayerManager.LJIIIZ();
        }
    }

    public final void LJIILL() {
        IPlayerManager iPlayerManager = this.LJI;
        if (iPlayerManager != null) {
            iPlayerManager.LJLJLJ();
        }
    }

    public final long LIZLLL() {
        IPlayerManager iPlayerManager = this.LJI;
        if (iPlayerManager != null) {
            return iPlayerManager.getCurrentPosition();
        }
        return 0L;
    }

    public final long LJI() {
        IPlayerManager iPlayerManager = this.LJI;
        if (iPlayerManager != null) {
            return iPlayerManager.getDuration();
        }
        return 0L;
    }

    public final void LIZJ() {
        OnUIPlayListener onUIPlayListener;
        IPlayerManager iPlayerManager = this.LJI;
        if (iPlayerManager != null && (onUIPlayListener = this.LIZLLL) != null && iPlayerManager.LJIL(onUIPlayListener)) {
            this.LJI.setOnUIPlayListener(null);
        }
    }

    public final String LJ() {
        if (!TextUtils.isEmpty(this.LJII)) {
            return this.LJII;
        }
        C1971507h8 c1971507h8 = this.LJ;
        if (c1971507h8 != null) {
            return c1971507h8.LIZ();
        }
        return "";
    }

    public final VideoUrlModel LIZ() {
        VideoUrlModel properPlayAddr;
        String aid;
        Video videoLIZ = this.LJFF.LIZ(this.LIZ);
        if (videoLIZ == null || (properPlayAddr = videoLIZ.getProperPlayAddr()) == null) {
            return null;
        }
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            Aweme aweme2 = this.LIZIZ;
            if (aweme2 == null) {
                aid = aweme.getAid();
            } else {
                aid = aweme2.getAid();
            }
            if (aid != null) {
                videoLIZ.setRationAndSourceId(aid);
            }
        }
        return properPlayAddr;
    }

    public final boolean LIZIZ() {
        Aweme aweme;
        if (!this.LIZJ.isTextureAvailable() || ((aweme = this.LIZ) != null && aweme.getStatus() != null && this.LIZ.getStatus().isDelete())) {
            return false;
        }
        FreeFlowStrategy.LIZJ().LIZIZ(LJ(), CommonAdDataBaseUtils.LJJJ(this.LIZ));
        return true;
    }

    public final String LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("play_newfollow_video_helper_");
        sb.append(LJ());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init tag, subTag: ");
        sb2.append(strRelease);
        ALog.i("PlayVideoHelper", StringBuilderCache.release(sb2));
        return strRelease;
    }

    public final void LJIIJ() {
        String aid;
        if (!LIZIZ()) {
            Object[] objArr = new Object[2];
            objArr[0] = LJ();
            Aweme aweme = this.LIZ;
            if (aweme == null) {
                aid = "null";
            } else {
                aid = aweme.getAid();
            }
            objArr[1] = aid;
            String.format("resume, eventType: %s, aid: %s, checkPlayCondition false", objArr);
            return;
        }
        LJIIJJI();
    }

    public final void LJIIJJI() {
        IPlayerManager iPlayerManager;
        if (LIZ() != null && (iPlayerManager = this.LJI) != null) {
            OnUIPlayListener onUIPlayListener = this.LIZLLL;
            if (onUIPlayListener != null) {
                iPlayerManager.setOnUIPlayListener(onUIPlayListener);
            }
            this.LJI.setSurface(this.LIZJ.getSurface());
            IPlayerManager iPlayerManager2 = this.LJI;
            Video videoLIZ = this.LJFF.LIZ(this.LIZ);
            OnUIPlayListener onUIPlayListener2 = this.LIZLLL;
            int i = this.LJIIIIZZ;
            String strLJFF = LJFF();
            Aweme aweme = this.LIZ;
            String str = "";
            if (aweme != null && aweme.isMultiImage()) {
                str = "multiImage";
            }
            iPlayerManager2.LJLLJ(videoLIZ, onUIPlayListener2, i, strLJFF, false, str, PlayerSettingCenter.INSTANCE.getOpenSrForAllScene(), !FlowFeedPlayOptUseSingletonExperiment.LIZ(), this.LJIIIZ, this.LJIIJ);
        }
    }

    public final void LJIILJJIL(IPlayerManager iPlayerManager) {
        LIZJ();
        this.LJI = iPlayerManager;
    }

    public final void LJIILIIL(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        if (aweme.getAwemeType() == 13) {
            this.LIZIZ = aweme;
            this.LIZ = aweme.getForwardItem();
        } else {
            this.LIZIZ = null;
            this.LIZ = aweme;
        }
    }

    public final void LJIIL(float f) {
        IPlayerManager iPlayerManager;
        if (LIZIZ() && (iPlayerManager = this.LJI) != null) {
            OnUIPlayListener onUIPlayListener = this.LIZLLL;
            if (onUIPlayListener != null) {
                iPlayerManager.setOnUIPlayListener(onUIPlayListener);
            }
            this.LJI.setSurface(this.LIZJ.getSurface());
            this.LJI.seek(f);
        }
    }

    public final void LJIIIZ(int i) {
        IPlayerManager iPlayerManager;
        if (i <= 0) {
            LJIIJ();
            return;
        }
        if (!LIZIZ() || LIZ() == null || (iPlayerManager = this.LJI) == null) {
            return;
        }
        OnUIPlayListener onUIPlayListener = this.LIZLLL;
        if (onUIPlayListener != null) {
            iPlayerManager.setOnUIPlayListener(onUIPlayListener);
        }
        this.LJI.setSurface(this.LIZJ.getSurface());
        IPlayerManager iPlayerManager2 = this.LJI;
        Video videoLIZ = this.LJFF.LIZ(this.LIZ);
        OnUIPlayListener onUIPlayListener2 = this.LIZLLL;
        String strLJFF = LJFF();
        Aweme aweme = this.LIZ;
        String str = "";
        if (aweme != null && aweme.isMultiImage()) {
            str = "multiImage";
        }
        iPlayerManager2.LJLLJ(videoLIZ, onUIPlayListener2, i, strLJFF, false, str, PlayerSettingCenter.INSTANCE.getOpenSrForAllScene(), !FlowFeedPlayOptUseSingletonExperiment.LIZ(), -1, -1);
    }

    public C0YWY(KeepSurfaceTextureView keepSurfaceTextureView, OnUIPlayListener onUIPlayListener) {
        C0YWZ c0ywz = InterfaceC879650YWa.LIZ;
        VideoSurfaceHolderImpl videoSurfaceHolderImplLJJIIJ = VideoSurfaceHolderImpl.LJJIIJ(keepSurfaceTextureView);
        this.LJIIIZ = -1;
        this.LJIIJ = -1;
        this.LIZJ = videoSurfaceHolderImplLJJIIJ;
        this.LIZLLL = onUIPlayListener;
        this.LJ = null;
        this.LJFF = c0ywz;
    }
}
