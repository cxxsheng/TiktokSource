package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.video.preload.IPreloader;
import com.ss.android.ugc.aweme.video.preload.PreloadSessionManager;
import com.ss.android.ugc.aweme.video.preload.PreloadType;
import com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;

/* renamed from: X.13RM, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13RM implements C0IOL {
    public C20042513Nk LIZ;
    public final /* synthetic */ SimVideoUrlModel LIZIZ;
    public final /* synthetic */ PreloadSessionManager.PreloadSession LIZJ;
    public final /* synthetic */ boolean LIZLLL;
    public final /* synthetic */ long LJ;
    public final /* synthetic */ IPreloader.TaskConfig LJFF;
    public final /* synthetic */ PreloadType LJI;
    public final /* synthetic */ long LJII;
    public final /* synthetic */ String LJIIIIZZ;
    public final /* synthetic */ EnginePreloader LJIIIZ;

    public final String LIZ() {
        String str;
        if (this.LIZ == null) {
            LIZJ();
        }
        C20042513Nk c20042513Nk = this.LIZ;
        if (c20042513Nk != null) {
            str = c20042513Nk.LIZJ;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.LJIIIIZZ)) {
            this.LJIIIZ.LJLL(str, this.LJIIIIZZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getKey key:");
        sb.append(str);
        sb.append(", sourceId:");
        sb.append(this.LJIIIIZZ);
        StringBuilderCache.release(sb);
        EnginePreloader.LJLJL();
        return str;
    }

    public final String[] LIZJ() {
        if (this.LIZ == null) {
            int iLJLI = this.LJIIIZ.LJLI();
            this.LIZ = this.LJIIIZ.LJIJJ.createVideoUrlProcessor().LIZLLL(this.LIZIZ, Config.getInstance().getPlayerType());
            if (this.LIZJ != null && (this.LJIIIZ.LJJJJZI(this.LIZIZ) <= 0 || this.LIZLLL)) {
                this.LIZJ.speed = iLJLI;
            }
        }
        C20042513Nk c20042513Nk = this.LIZ;
        if (c20042513Nk != null) {
            return c20042513Nk.LIZ;
        }
        return null;
    }

    public final long LIZIZ() {
        boolean z;
        long jLJLIIL;
        int iPlayerAbPreloadSizeOffsetThresholdExp;
        long jLJLIL;
        if (this.LIZ == null) {
            LIZJ();
        }
        long size = this.LJ;
        if (this.LIZ != null) {
            if (PlayerSettingCenter.INSTANCE.isConsiderHeaderForPreload()) {
                if (this.LIZ.LIZLLL != null) {
                    EnginePreloader enginePreloader = this.LJIIIZ;
                    double duration = this.LIZIZ.getDuration();
                    long fps = this.LIZ.LIZLLL.getFps();
                    enginePreloader.getClass();
                    jLJLIL = EnginePreloader.LJLIL(duration, fps);
                } else {
                    EnginePreloader enginePreloader2 = this.LJIIIZ;
                    double duration2 = this.LIZIZ.getDuration();
                    enginePreloader2.getClass();
                    jLJLIL = EnginePreloader.LJLIL(duration2, 30L);
                }
                size += jLJLIL;
            }
            IPreloader.TaskConfig taskConfig = this.LJFF;
            if (taskConfig != null && taskConfig.LIZIZ) {
                z = true;
                jLJLIIL = this.LJIIIZ.LJLIIL(this.LIZ.LIZLLL, this.LIZIZ);
            } else {
                z = false;
                jLJLIIL = -1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mp4 dynamic preload size = ");
            sb.append(jLJLIIL);
            sb.append(", result = ");
            sb.append(size);
            sb.append(", usDynamicPreload = ");
            sb.append(z);
            StringBuilderCache.release(sb);
            EnginePreloader.LJLJLJ();
            if (jLJLIIL > 0) {
                size = jLJLIIL;
            }
            EnginePreloader enginePreloader3 = this.LJIIIZ;
            PreloadType preloadType = this.LJI;
            enginePreloader3.getClass();
            if (preloadType != C20053113Rm.LIZIZ || (iPlayerAbPreloadSizeOffsetThresholdExp = PlayerSettingCenter.getUnreadPreloadOffsetThreshold().intValue()) <= 0) {
                iPlayerAbPreloadSizeOffsetThresholdExp = enginePreloader3.LJIJJ.getExperiment().PlayerAbPreloadSizeOffsetThresholdExp();
            }
            C13NO c13no = this.LIZ.LIZLLL;
            if (c13no != null) {
                if (c13no.getSize() > size && this.LIZ.LIZLLL.getSize() - size <= iPlayerAbPreloadSizeOffsetThresholdExp) {
                    size = this.LIZ.LIZLLL.getSize();
                }
            } else if (this.LIZIZ.getSize() > size && this.LIZIZ.getSize() - size <= iPlayerAbPreloadSizeOffsetThresholdExp) {
                size = (int) this.LIZIZ.getSize();
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("callback mp4 preload size = ");
        sb2.append(size);
        sb2.append(" input preload size = ");
        sb2.append(this.LJII);
        sb2.append(" limit preload size = ");
        sb2.append(this.LJ);
        StringBuilderCache.release(sb2);
        EnginePreloader.LJLJLJ();
        return size;
    }

    public C13RM(EnginePreloader enginePreloader, SimVideoUrlModel simVideoUrlModel, PreloadSessionManager.PreloadSession preloadSession, boolean z, long j, IPreloader.TaskConfig taskConfig, PreloadType preloadType, long j2, String str) {
        this.LJIIIZ = enginePreloader;
        this.LIZIZ = simVideoUrlModel;
        this.LIZJ = preloadSession;
        this.LIZLLL = z;
        this.LJ = j;
        this.LJFF = taskConfig;
        this.LJI = preloadType;
        this.LJII = j2;
        this.LJIIIIZZ = str;
    }
}
