package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.LoadControlConfig;
import com.ss.android.ugc.playerkit.session.Session;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.ttm.player.LoadControl;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Queue;

/* renamed from: X.13dw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20099713dw extends LoadControl {
    public int LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public int LJJIFFI;
    public int LJJIIJ;
    public WeakReference<InterfaceC20049613Qd> LJJIIJZLJL;
    public boolean LJJIIZ;
    public boolean LJJIIZI;
    public int LIZ = -1;
    public int LIZIZ = CameraPositionSearchWaitTime.DEFAULT;
    public int LIZJ = 1000;
    public int LIZLLL = 5000;
    public float LJ = 9.0f;
    public int LJFF = CameraPositionSearchWaitTime.DEFAULT;
    public int LJI = 100;
    public long LJIIL = -1;
    public long LJIJJ = -1;
    public long LJIJJLI = -1;
    public double LJIL = -1.0d;
    public long LJJ = -1;
    public long LJJI = -1;
    public final LoadControlConfig LJJII = PlayerSettingCenter.INSTANCE.getPLAYER_LOAD_CONTROL_CONFIG();
    public Queue<Long> LJJIII = new LinkedList();

    public final double LIZ() {
        LoadControlConfig loadControlConfig = this.LJJII;
        if (loadControlConfig != null) {
            double dPow = loadControlConfig.videoDurationParamA * Math.pow(this.LJJIIJ / 1000.0d, loadControlConfig.videoDurationParamB);
            LoadControlConfig loadControlConfig2 = this.LJJII;
            return (((-1.0d) / (dPow + loadControlConfig2.videoDurationParamC)) + loadControlConfig2.videoDurationParamD) * 1000.0d;
        }
        return this.LIZJ;
    }

    public final void LIZIZ() {
        this.LJII = 0;
        this.LJIIIZ = false;
        this.LJIIJ = false;
        this.LJIIJJI = false;
        this.LJIIL = -1L;
        this.LJIILL = 0;
        this.LJIILJJIL = false;
        this.LJIIIIZZ = 0;
        this.LJJIII = new LinkedList();
        this.LJIJJ = -1L;
        this.LJIJJLI = -1L;
        this.LJIL = -1.0d;
        this.LJJ = -1L;
        this.LJJI = -1L;
        this.LJJIFFI = 0;
        this.LJJIIZ = false;
    }

    @Override // com.ss.ttm.player.LoadControl
    public final int onFilterStackSelected(int i) {
        if (i != 2) {
            return 0;
        }
        return this.LJIJ;
    }

    @Override // com.ss.ttm.player.LoadControl
    public final int onCodecStackSelected(int i) {
        if (i != 1) {
            if (i != 2) {
                return 0;
            }
            return this.LJIIZILJ;
        }
        return this.LJIILLIIL;
    }

    @Override // com.ss.ttm.player.LoadControl
    public final int onTrackSelected(int i) {
        if (this.LJIILJJIL) {
            return this.LJIILL;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d0, code lost:
    
        if (r12 > r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d2, code lost:
    
        r11.LJIIJJI = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00df, code lost:
    
        if (r12 > r0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e7, code lost:
    
        if (r11.LJIIJJI != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e9, code lost:
    
        r11.LJIIJJI = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00eb, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(long r12, boolean r14) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20099713dw.LIZJ(long, boolean):boolean");
    }

    @Override // com.ss.ttm.player.LoadControl
    public final boolean shouldStartPlayback(long j, float f, boolean z) {
        Session sessionLJFF;
        int i;
        LoadControlConfig loadControlConfig;
        LoadControlConfig loadControlConfig2 = this.LJJII;
        if (loadControlConfig2 != null && loadControlConfig2.enable) {
            if (loadControlConfig2.enableStrategyOld()) {
                if (this.LJJIIZ && (loadControlConfig = this.LJJII) != null && loadControlConfig.enableAdjustAfterSeek) {
                    if (j >= loadControlConfig.minBufferThresholdAfterSeek) {
                        return true;
                    }
                    return false;
                }
                if (z) {
                    if (j == 0 && this.LJIJJLI != -1) {
                        return false;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (this.LJIJJLI == -1 && this.LJIJJ == -1) {
                        this.LJIJJLI = jElapsedRealtime;
                        this.LJIJJ = j;
                    }
                    long j2 = this.LJJ;
                    if (j2 != -1) {
                        if (this.LJJI != -1 && j >= j2) {
                            this.LJIL = ((j - j2) * 1.0d) / (jElapsedRealtime - r0);
                            LoadControlConfig loadControlConfig3 = this.LJJII;
                            double d = loadControlConfig3.speedThreshold * f;
                            if (loadControlConfig3.enableStrategyOld() && this.LJJII.enableLatestSpeedParam && this.LJIL > d) {
                                this.LJJIFFI++;
                            }
                        }
                    }
                    LoadControlConfig loadControlConfig4 = this.LJJII;
                    if (loadControlConfig4 != null && this.LJJIFFI > loadControlConfig4.latestSpeedFilterCnt && (!loadControlConfig4.enableMinBufferThreshold || j >= LIZ())) {
                        this.LJIJJ = -1L;
                        this.LJIJJLI = -1L;
                        this.LJIL = -1.0d;
                        this.LJJ = -1L;
                        this.LJJI = -1L;
                        this.LJJIFFI = 0;
                        return true;
                    }
                    this.LJJ = j;
                    this.LJJI = jElapsedRealtime;
                    return false;
                }
                LoadControlConfig loadControlConfig5 = this.LJJII;
                if (loadControlConfig5 != null && loadControlConfig5.enableAdjustWhenNotRebuffering) {
                    if (j >= LIZ()) {
                        return true;
                    }
                    return false;
                }
                if (this.LJIIIZ) {
                    i = this.LIZIZ;
                } else {
                    i = this.LIZJ;
                }
                if (j >= i) {
                    return true;
                }
                return false;
            }
            if (this.LJJII.enableStrategySeal()) {
                if (z) {
                    this.LJJII.getClass();
                } else {
                    InterfaceC20049613Qd interfaceC20049613Qd = this.LJJIIJZLJL.get();
                    if (interfaceC20049613Qd != null) {
                        String sourceId = interfaceC20049613Qd.getSourceId();
                        if (!TextUtils.isEmpty(sourceId) && (sessionLJFF = SessionManager.LJJIIZ.LJFF(sourceId)) != null && sessionLJFF.urlModel != null && this.LJJII.validCacheSize > 0) {
                            SimPlayerConfigCenter.instance().playerConfig().isCacheAboveOrComplete(sessionLJFF.urlModel, this.LJJII.validCacheSize);
                        }
                        this.LJJII.getClass();
                    }
                }
                return LIZJ(j, z);
            }
            return LIZJ(j, z);
        }
        return LIZJ(j, z);
    }
}
