package X;

import android.os.Message;
import android.text.TextUtils;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.v3.PlaySessionConfig;
import com.ss.android.ugc.aweme.player.sdk.windowfocus.IWindowFocusTransmitter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PrepareData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.13dz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20100013dz implements InterfaceC20091613cd, InterfaceC20076313aA {
    public static int LJJIIJ;
    public final int LIZ;
    public final PlayerConfig.Type LIZIZ;
    public final List<InterfaceC20110413ff> LIZJ;
    public final List<InterfaceC20110413ff> LIZLLL;
    public List<C20072813Zb> LJFF;
    public C20072813Zb LJI;
    public C20072813Zb LJII;
    public C20072813Zb LJIIIIZZ;
    public boolean LJIIIZ;
    public final boolean LJIIJ;
    public IPlayInfoCallback LJIIJJI;
    public final PlaySessionConfig LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public volatile boolean LJIJJLI;
    public volatile boolean LJIL;
    public final C20100413e3 LJJ;
    public InterfaceC20110413ff LJJI;
    public HandlerC20100213e1 LJJIFFI;
    public IPrePrepareEventTimeListener LJJII;
    public int LJIJJ = -1;
    public final Object LJJIII = new Object();
    public final List<C20072813Zb> LJ = new CopyOnWriteArrayList();

    @Override // X.InterfaceC20076313aA
    public final C20072813Zb LIZJ() {
        return this.LJI;
    }

    @Override // X.InterfaceC20076313aA
    public final C20072813Zb LJIIIZ() {
        C20072813Zb c20072813ZbLJIILLIIL = LJIILLIIL(null);
        this.LJI = c20072813ZbLJIILLIIL;
        return c20072813ZbLJIILLIIL;
    }

    @Override // X.InterfaceC20076313aA
    public final void LJIIJ() {
        this.LJJ.LIZIZ(this);
        this.LJJ.LIZJ();
    }

    @Override // X.InterfaceC20076313aA
    public final void LJIIL() {
        C20072813Zb c20072813Zb = this.LJI;
        if (c20072813Zb != null) {
            c20072813Zb.LJIILIIL();
        }
        this.LJI = null;
    }

    @Override // X.InterfaceC20076313aA
    public final void LJFF() {
        C20072813Zb c20072813Zb = this.LJII;
        if (c20072813Zb != null) {
            c20072813Zb.LJIILIIL();
        }
        this.LJII = null;
        C20072813Zb c20072813Zb2 = this.LJIIIIZZ;
        if (c20072813Zb2 != null) {
            c20072813Zb2.LJIILIIL();
        }
        this.LJIIIIZZ = null;
        HandlerC20100213e1 handlerC20100213e1 = this.LJJIFFI;
        if (handlerC20100213e1 != null && !handlerC20100213e1.f4105t) {
            handlerC20100213e1.sendEmptyMessage(3);
        }
    }

    public final void LJIJ() {
        if (PlayerSettingCenter.INSTANCE.getAcceleratePlaySessionUseNotOnlyOnce()) {
            this.LJJIFFI = null;
            if (this.LJJI != null) {
                C20110113fc.LIZ().LIZ(this.LJJI);
            }
            this.LJJI = null;
            this.LJIJJLI = false;
        }
    }

    @Override // X.InterfaceC20076313aA
    public final void LJIIJJI() {
        HandlerC20100213e1 handlerC20100213e1;
        if (PlayerSettingCenter.INSTANCE.getAcceleratePlaySessionUseNotOnlyOnce() && (handlerC20100213e1 = this.LJJIFFI) != null) {
            if (!handlerC20100213e1.f4105t) {
                handlerC20100213e1.sendEmptyMessage(3);
            }
            this.LJJIFFI = null;
            this.LJJI = null;
            this.LJIJJLI = false;
            C20072813Zb c20072813Zb = this.LJI;
            if (c20072813Zb != null && c20072813Zb.LJI()) {
                this.LJI = null;
            }
        }
    }

    public final void LJIILIIL() {
        if (this.LJJI == null || this.LJJIFFI == null) {
            this.LJJI = C20110113fc.LIZ().LIZIZ("acceleratePlayHandlerThread");
            HandlerC20100213e1 handlerC20100213e1 = new HandlerC20100213e1(this, this.LJJI);
            QmiHandler.setName2(handlerC20100213e1, "PlaySessionManager_acceleratePlayInit_acceleratePlayHandler");
            this.LJJIFFI = handlerC20100213e1;
        }
    }

    public final void LJIIZILJ() {
        if (PlayerLog.LIZ) {
            PlayerLog.LIZIZ("PlaySessionManager", "initThreadPool max:" + this.LJIIL.LIZLLL + ", core:" + this.LJIIL.LJ);
        }
        for (int i = 0; i < this.LJIIL.LJ; i++) {
            try {
                this.LIZJ.add(C20110113fc.LIZ().LIZIZ("play_thread_" + i));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.v3.pla39", "inthpoo", "java/lang/Exception", ProfileManager.VERSION);
                if (PlayerLog.LIZ) {
                    PlayerLog.LIZIZ("PlaySessionManager", "create init thread fail, may use main looper");
                }
            }
        }
        this.LJIILIIL = System.currentTimeMillis();
    }

    @Override // X.InterfaceC20076313aA
    public final void release() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release mCurrentSession:");
            sb.append(this.LJI);
            PlayerLog.LIZIZ("PlaySessionManager", StringBuilderCache.release(sb));
        }
        C20072813Zb c20072813Zb = this.LJI;
        if (c20072813Zb != null) {
            c20072813Zb.LJIILJJIL(true);
        }
        this.LJI = null;
        C20072813Zb c20072813Zb2 = this.LJII;
        if (c20072813Zb2 != null) {
            c20072813Zb2.LJIILJJIL(true);
        }
        this.LJII = null;
        C20072813Zb c20072813Zb3 = this.LJIIIIZZ;
        if (c20072813Zb3 != null) {
            c20072813Zb3.LJIILJJIL(true);
        }
        this.LJIIIIZZ = null;
        HandlerC20100213e1 handlerC20100213e1 = this.LJJIFFI;
        if (handlerC20100213e1 != null) {
            if (!handlerC20100213e1.f4105t) {
                handlerC20100213e1.sendEmptyMessage(3);
            }
            if (PlayerSettingCenter.INSTANCE.getAcceleratePlaySessionUseNotOnlyOnce()) {
                this.LJJIFFI = null;
                this.LJJI = null;
                this.LJIJJLI = false;
                this.LJIL = false;
            }
        }
        Iterator it = ((CopyOnWriteArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            C20110113fc.LIZ().LIZ((InterfaceC20110413ff) it.next());
        }
        if (this.LJFF != null) {
            if (PlayerLog.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("release session pool:");
                sb2.append(((CopyOnWriteArrayList) this.LJFF).size());
                PlayerLog.LIZIZ("PlaySessionManager", StringBuilderCache.release(sb2));
            }
            if (((CopyOnWriteArrayList) this.LJFF).size() > 0) {
                Iterator it2 = ((CopyOnWriteArrayList) this.LJFF).iterator();
                while (it2.hasNext()) {
                    ((C20072813Zb) it2.next()).LJIILIIL();
                }
            }
            ((CopyOnWriteArrayList) this.LJFF).clear();
        }
        ((CopyOnWriteArrayList) this.LIZJ).clear();
        ((CopyOnWriteArrayList) this.LIZLLL).clear();
        ((CopyOnWriteArrayList) this.LJ).clear();
        this.LJIIIZ = true;
        this.LJIILL = System.currentTimeMillis();
        this.LJIJI = ThreadMethodProxy.currentThread().getName();
        this.LJJ.LIZ();
        C20100413e3 c20100413e3 = this.LJJ;
        c20100413e3.LJIILIIL = null;
        IWindowFocusTransmitter iWindowFocusTransmitter = C20101413eD.LIZ;
        if (iWindowFocusTransmitter != null) {
            iWindowFocusTransmitter.removeWindowFocusListener(c20100413e3.LJIIJJI);
        }
    }

    @Override // X.InterfaceC20076313aA
    public final void LIZ(IPlayInfoCallback iPlayInfoCallback) {
        this.LJIIJJI = iPlayInfoCallback;
    }

    @Override // X.InterfaceC20076313aA
    public final void setMute(boolean z) {
        C20072813Zb c20072813Zb;
        this.LJJ.LIZLLL = z;
        if (!z && (c20072813Zb = this.LJI) != null) {
            if (c20072813Zb.LJFF.isPlaying() || this.LJI.LJII()) {
                LJIIJ();
            }
        }
    }

    @Override // X.InterfaceC20076313aA
    public final void LIZLLL(C20110613fh c20110613fh) {
        synchronized (this.LJJIII) {
            if (this.LJIJJLI) {
                return;
            }
            LJIILIIL();
            if (!this.LJJIFFI.f4105t) {
                this.LJJII = c20110613fh;
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = c20110613fh;
                this.LJJIFFI.sendMessage(messageObtain);
            }
        }
    }

    @Override // X.InterfaceC20076313aA
    public final int LJ(String str) {
        C20072813Zb c20072813Zb;
        if (TextUtils.isEmpty(str) || (c20072813Zb = this.LJII) == null || c20072813Zb.LJIIIZ || c20072813Zb.LJIIJ || !TextUtils.equals(c20072813Zb.LIZ, str)) {
            return 100;
        }
        if (this.LJII.LJFF.getState() == 1) {
            return 101;
        }
        if (this.LJII.LJFF.getState() != 2) {
            return 100;
        }
        return 102;
    }

    public final boolean LJIILL(C20072813Zb c20072813Zb) {
        if (c20072813Zb == null) {
            return false;
        }
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        if (playerSettingCenter.getENGINE_REUSE_RESTRICT_DECODE_TYPE() && !c20072813Zb.LJIILJJIL) {
            c20072813Zb.LJIILL();
            c20072813Zb.LJIILIIL();
            return false;
        }
        if (playerSettingCenter.getPLAYER_SESSION_MANAGER_V3_CONFIG().getDisableSRRecycle() && c20072813Zb.LJIIIIZZ()) {
            c20072813Zb.LJIILL();
            c20072813Zb.LJIILIIL();
            return false;
        }
        if (playerSettingCenter.getEnableForceNotReusePlayerSession() && c20072813Zb.LJIJ) {
            c20072813Zb.LJIILL();
            c20072813Zb.LJIILIIL();
            return false;
        }
        this.LJIIL.getClass();
        this.LJFF.add(c20072813Zb);
        return true;
    }

    public final void LJIILJJIL(C20072813Zb c20072813Zb) {
        List<C20072813Zb> list;
        if (c20072813Zb != null && (list = this.LJFF) != null && !list.contains(c20072813Zb)) {
            if (this.LJFF.size() < this.LJIIL.LJFF) {
                this.LJFF.add(c20072813Zb);
                return;
            }
            ArrayList arrayList = new ArrayList(3);
            for (C20072813Zb c20072813Zb2 : this.LJFF) {
                if (c20072813Zb2.LJIILIIL == c20072813Zb.LJIILIIL) {
                    c20072813Zb.LJIILIIL();
                    return;
                } else {
                    if (arrayList.contains(Integer.valueOf(c20072813Zb2.LJIILIIL))) {
                        this.LJFF.remove(c20072813Zb2);
                        c20072813Zb2.LJIILIIL();
                        this.LJFF.add(c20072813Zb);
                        return;
                    }
                    arrayList.add(Integer.valueOf(c20072813Zb2.LJIILIIL));
                }
            }
            if (1 == this.LJFF.size()) {
                C20072813Zb c20072813Zb3 = this.LJFF.get(0);
                if (c20072813Zb3 != null) {
                    c20072813Zb3.LJIILIIL();
                }
                this.LJFF.remove(0);
                this.LJFF.add(c20072813Zb);
                return;
            }
            c20072813Zb.LJIILIIL();
        }
    }

    public final boolean LJIJI(C20072813Zb c20072813Zb) {
        PrepareData prepareData;
        DashPlayInfo dashPlayInfo;
        if (c20072813Zb == null || c20072813Zb.LJIIIZ || c20072813Zb.LJIIJ || !this.LJIIJ) {
            return false;
        }
        boolean z = true;
        if (!this.LJIIL.LJII && (prepareData = c20072813Zb.LJII) != null && (dashPlayInfo = prepareData.LJJJJLL) != null && (dashPlayInfo.LIZIZ != null || !TextUtils.isEmpty(dashPlayInfo.LJ))) {
            return false;
        }
        PlaySessionConfig playSessionConfig = this.LJIIL;
        if (playSessionConfig.LJIIJ ? this.LJFF == null : this.LJIIIIZZ != null) {
            z = false;
        }
        if (playSessionConfig.LJIIIIZZ && this.LJFF != null && c20072813Zb.LJIILIIL == 0 && !((CopyOnWriteArrayList) this.LJFF).isEmpty()) {
            z = false;
        }
        this.LJIIL.getClass();
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        if (playerSettingCenter.getENGINE_REUSE_RESTRICT_DECODE_TYPE() && !c20072813Zb.LJIILJJIL) {
            z = false;
        }
        if (playerSettingCenter.getPLAYER_SESSION_MANAGER_V3_CONFIG().getDisableSRRecycle() && c20072813Zb.LJIIIIZZ()) {
            z = false;
        }
        if (playerSettingCenter.getEnableForceNotReusePlayerSession() && c20072813Zb.LJIJ) {
            return false;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00ad A[PHI: r6
      0x00ad: PHI (r6v9 X.13ff) = (r6v8 X.13ff), (r6v14 X.13ff) binds: [B:12:0x0072, B:19:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C20072813Zb LJIILLIIL(com.ss.android.ugc.playerkit.model.PrepareData r13) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20100013dz.LJIILLIIL(com.ss.android.ugc.playerkit.model.PrepareData):X.13Zb");
    }

    @Override // X.InterfaceC20076313aA
    public final void LIZIZ(PrepareData prepareData, InterfaceC20099213dr interfaceC20099213dr) {
        synchronized (this.LJJIII) {
            if (this.LJIJJLI) {
                if (prepareData != null) {
                    LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = C469520IMp.LIZ;
                    C469520IMp.LIZJ(14, prepareData.LJI, prepareData.LJIJ);
                }
                return;
            }
            LJIILIIL();
            if (!this.LJJIFFI.f4105t) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 2;
                prepareData.LIZ = interfaceC20099213dr;
                messageObtain.obj = prepareData;
                LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache2 = C469520IMp.LIZ;
                C469520IMp.LIZJ(-1, prepareData.LJI, prepareData.LJIJ);
                this.LJJIFFI.sendMessage(messageObtain);
            } else if (prepareData != null) {
                LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache3 = C469520IMp.LIZ;
                C469520IMp.LIZJ(15, prepareData.LJI, prepareData.LJIJ);
            }
        }
    }

    @Override // X.InterfaceC20076313aA
    public final <T> T execCommand(String str, PlayerCommand<T> playerCommand) {
        C20072813Zb c20072813Zb;
        C20072813Zb c20072813Zb2;
        if (playerCommand instanceof C1298350jmY) {
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            if (playerSettingCenter.getPLAYER_SESSION_MANAGER_CLEAN_CURRENT_ENABLE() && (c20072813Zb2 = this.LJI) != null) {
                c20072813Zb2.LJIILLIIL();
                this.LJI.LJIILIIL();
                this.LJI = null;
            }
            if (playerSettingCenter.getPLAYER_SESSION_MANAGER_CLEAN_NEXT_ENABLE() && (c20072813Zb = this.LJII) != null) {
                c20072813Zb.LJIILLIIL();
                this.LJII.LJIILIIL();
                this.LJII = null;
            }
            return (T) playerCommand.LIZ();
        }
        C20072813Zb c20072813Zb3 = this.LJI;
        if (c20072813Zb3 != null) {
            return (T) c20072813Zb3.LIZIZ(str, playerCommand);
        }
        return (T) playerCommand.LIZ();
    }

    public C20100013dz(PlayerConfig.Type type, PlaySessionConfig playSessionConfig) {
        this.LIZ = -1;
        this.LIZIZ = type;
        this.LJIIL = playSessionConfig;
        if (playSessionConfig == null) {
            this.LJIIL = new PlaySessionConfig();
        }
        PlaySessionConfig playSessionConfig2 = this.LJIIL;
        if (playSessionConfig2.LIZIZ && playSessionConfig2.LJFF > 0) {
            this.LJFF = new CopyOnWriteArrayList();
        }
        PlaySessionConfig playSessionConfig3 = this.LJIIL;
        if (playSessionConfig3.LIZ) {
            playSessionConfig3.LIZLLL = 1;
            playSessionConfig3.LJ = 1;
        }
        if (playSessionConfig3.LIZLLL == 1 && playSessionConfig3.LJ == 1 && playSessionConfig3.LIZIZ) {
            playSessionConfig3.LJFF = 0;
        }
        if (playSessionConfig.LIZLLL < 1) {
            playSessionConfig.LIZLLL = 5;
        }
        int i = playSessionConfig.LJ;
        int i2 = playSessionConfig.LIZLLL;
        if (i > i2 || i < 1) {
            playSessionConfig.LJ = i2;
        }
        if (playSessionConfig3.LIZIZ) {
            int i3 = playSessionConfig3.LJFF;
            int i4 = playSessionConfig3.LJ;
            if (i3 > i4) {
                playSessionConfig3.LJFF = i4;
            }
        }
        this.LJIIJ = playSessionConfig3.LJI;
        this.LIZJ = new CopyOnWriteArrayList();
        this.LIZLLL = new CopyOnWriteArrayList();
        LJIIZILJ();
        int i5 = LJJIIJ + 1;
        LJJIIJ = i5;
        this.LIZ = i5;
        this.LJJ = new C20100413e3();
    }

    @Override // X.InterfaceC20091613cd
    public final void LJI(C20072813Zb c20072813Zb, InterfaceC20110413ff interfaceC20110413ff) {
        Object objValueOf;
        ((CopyOnWriteArrayList) this.LJ).remove(c20072813Zb);
        this.LJIJ = ThreadMethodProxy.currentThread().getName();
        this.LJIJJ = 0;
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSessionRelease session:");
            sb.append(c20072813Zb);
            sb.append(", idle size:");
            sb.append(((CopyOnWriteArrayList) this.LIZJ).size());
            sb.append(", working size:");
            sb.append(((CopyOnWriteArrayList) this.LIZLLL).size());
            sb.append(", session list size:");
            sb.append(((CopyOnWriteArrayList) this.LJ).size());
            sb.append(", session pool size:");
            List<C20072813Zb> list = this.LJFF;
            if (list == null) {
                objValueOf = "null";
            } else {
                objValueOf = Integer.valueOf(list.size());
            }
            sb.append(objValueOf);
            PlayerLog.LIZIZ("PlaySessionManager", StringBuilderCache.release(sb));
        }
        if (interfaceC20110413ff.LIZIZ() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            ((CopyOnWriteArrayList) this.LIZLLL).removeAll(Collections.singleton(interfaceC20110413ff));
            ((CopyOnWriteArrayList) this.LIZJ).removeAll(Collections.singleton(interfaceC20110413ff));
            this.LJIIZILJ = interfaceC20110413ff.toString();
            this.LJIILLIIL = System.currentTimeMillis();
            this.LJIJJ = 1;
            if (PlayerLog.LIZ) {
                PlayerLog.LIZLLL("PlaySessionManager", "onSessionRelease main looper thread");
                return;
            }
            return;
        }
        if (this.LJIIIZ) {
            C20110113fc.LIZ().LIZ(interfaceC20110413ff);
            this.LJIIZILJ = interfaceC20110413ff.toString();
            this.LJIILLIIL = System.currentTimeMillis();
            this.LJIJJ = 2;
            ((CopyOnWriteArrayList) this.LIZLLL).clear();
            ((CopyOnWriteArrayList) this.LIZJ).clear();
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            if (((C20072813Zb) it.next()).LIZLLL == interfaceC20110413ff) {
                return;
            }
        }
        if (((CopyOnWriteArrayList) this.LIZJ).size() < this.LJIIL.LJ) {
            if (!((CopyOnWriteArrayList) this.LIZJ).contains(interfaceC20110413ff)) {
                ((CopyOnWriteArrayList) this.LIZJ).add(interfaceC20110413ff);
            }
            ((CopyOnWriteArrayList) this.LIZLLL).removeAll(Collections.singleton(interfaceC20110413ff));
            this.LJIIZILJ = interfaceC20110413ff.toString();
            this.LJIILLIIL = System.currentTimeMillis();
            this.LJIJJ = 3;
            if (!PlayerLog.LIZ) {
                return;
            }
            PlayerLog.LIZIZ("PlaySessionManager", "onSessionRelease recycle to idle pool");
            return;
        }
        C20110113fc.LIZ().LIZ(interfaceC20110413ff);
        this.LJIIZILJ = interfaceC20110413ff.toString();
        this.LJIILLIIL = System.currentTimeMillis();
        this.LJIJJ = 4;
        ((CopyOnWriteArrayList) this.LIZLLL).removeAll(Collections.singleton(interfaceC20110413ff));
        ((CopyOnWriteArrayList) this.LIZJ).removeAll(Collections.singleton(interfaceC20110413ff));
        if (!PlayerLog.LIZ) {
            return;
        }
        PlayerLog.LIZIZ("PlaySessionManager", "onSessionRelease quit thread");
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0190, code lost:
    
        ((java.util.concurrent.CopyOnWriteArrayList) r7.LJFF).remove(r2);
        r2.LJIJI.set(0);
     */
    @Override // X.InterfaceC20076313aA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.ss.android.ugc.playerkit.model.PrepareData r8, X.InterfaceC20099213dr r9) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20100013dz.LJII(com.ss.android.ugc.playerkit.model.PrepareData, X.13dr):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0700  */
    @Override // X.InterfaceC20076313aA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.ss.android.ugc.playerkit.model.PrepareData r12, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener r13, X.InterfaceC20099213dr r14) {
        /*
            Method dump skipped, instructions count: 1916
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20100013dz.LJIIIIZZ(com.ss.android.ugc.playerkit.model.PrepareData, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener, X.13dr):void");
    }
}
