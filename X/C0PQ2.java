package X;

import com.bytedance.android.live.ktv.common.model.bean.SetBgmFunctionType;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.log.RTChorusJoinChorusMonitor;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PQ2, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PQ2 implements C0PQP {
    public KtvCoreController LIZ;
    public MusicPanel LIZIZ;
    public final CompositeDisposable LIZJ = new CompositeDisposable();
    public RTChorusJoinChorusMonitor LIZLLL;

    public final long LIZIZ() {
        Long lLJ;
        KtvCoreController ktvCoreController = this.LIZ;
        if (ktvCoreController != null && (lLJ = ktvCoreController.LJ()) != null) {
            return lLJ.longValue();
        }
        return 0L;
    }

    public static InterfaceC639450Ovs LIZJ() {
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        if (C270760AcZ.LJIIIIZZ()) {
            InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ != null && (liveStream = interfaceC1591810rPsLJ.getLiveStream()) != null) {
                return liveStream.getValue();
            }
            return null;
        }
        InterfaceC648860PQj.LLLIIIL.getClass();
        InterfaceC648860PQj interfaceC648860PQjLIZ = C314320CDr.LIZ();
        if (interfaceC648860PQjLIZ != null) {
            return interfaceC648860PQjLIZ.guestLiveStream();
        }
        return null;
    }

    public final void LJFF() {
        String title;
        KtvMusic music;
        KtvCoreController ktvCoreController = this.LIZ;
        if (ktvCoreController != null && !ktvCoreController.LJIILL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(hashCode());
            sb.append(' ');
            sb.append(ThreadMethodProxy.currentThread().getName());
            sb.append(" : ");
            sb.append(ThreadMethodProxy.currentThread().getId());
            sb.append(" pause ");
            MusicPanel musicPanel = this.LIZIZ;
            if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
                title = music.getTitle();
            } else {
                title = null;
            }
            sb.append(title);
            C0AZG.LIZ("RealTimeChorusPlayer", StringBuilderCache.release(sb));
            KtvCoreController ktvCoreController2 = this.LIZ;
            if (ktvCoreController2 != null) {
                ktvCoreController2.LJIILL = true;
                IAudioFilterManager iAudioFilterManagerLIZLLL = ktvCoreController2.LIZLLL();
                if (iAudioFilterManagerLIZLLL != null) {
                    iAudioFilterManagerLIZLLL.pause();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            r5 = this;
            X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r0.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            X.04Zy r0 = r0.nl1()
            java.lang.Object r1 = r0.getValue()
            r0 = 0
            if (r1 == 0) goto L30
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r1 = X.C0PWP.LJI()
            X.04Zy r1 = r1.nl1()
            java.lang.Object r1 = r1.getValue()
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r1 = (com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController) r1
            if (r1 == 0) goto Leb
            X.0Ovs r2 = r1.LIZ
        L26:
            X.0Ovs r1 = LIZJ()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 != 0) goto L74
        L30:
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r1 = X.C0PWP.LJI()
            if (r1 == 0) goto Lee
            X.04Zy r1 = r1.tl1()
            if (r1 == 0) goto Lee
            java.lang.Object r2 = r1.getValue()
            X.0PRc r2 = (X.InterfaceC649050PRc) r2
            if (r2 == 0) goto Lee
            boolean r1 = X.C270760AcZ.LJIIIIZZ()
            X.0Ovs r1 = r2.LJIIIIZZ(r1)
            if (r1 == 0) goto Lee
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r1 = X.C0PWP.LJI()
            X.04Zy r4 = r1.nl1()
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r3 = new com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController
            X.0Ovs r2 = LIZJ()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r1 = X.C0PWP.LJI()
            if (r1 == 0) goto L6e
            X.04Zy r1 = r1.tl1()
            if (r1 == 0) goto L6e
            java.lang.Object r0 = r1.getValue()
            X.0PRc r0 = (X.InterfaceC649050PRc) r0
        L6e:
            r3.<init>(r2, r0)
            r4.setValue(r3)
        L74:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "initPlayer "
            r2.append(r0)
            int r0 = r5.hashCode()
            r2.append(r0)
            r0 = 32
            r2.append(r0)
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
            java.lang.String r0 = r0.getName()
            r2.append(r0)
            java.lang.String r0 = " : "
            r2.append(r0)
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
            long r0 = r0.getId()
            r2.append(r0)
            java.lang.String r0 = "   ktvCoreController == "
            r2.append(r0)
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r0 = r5.LIZ
            r1 = 0
            if (r0 == 0) goto Le9
            int r0 = r0.hashCode()
        Lb2:
            r2.append(r0)
            java.lang.String r0 = " ;; ktvCoreController2 == "
            r2.append(r0)
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            X.04Zy r0 = r0.nl1()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto Lcc
            int r1 = r0.hashCode()
        Lcc:
            r2.append(r1)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "RealTimeChorusPlayer"
            X.C0AZG.LIZ(r0, r1)
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            X.04Zy r0 = r0.nl1()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r0 = (com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController) r0
            r5.LIZ = r0
            return
        Le9:
            r0 = 0
            goto Lb2
        Leb:
            r2 = r0
            goto L26
        Lee:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PQ2.LIZLLL():void");
    }

    public final void LJIIIIZZ() {
        String title;
        boolean z;
        Object objValueOf;
        String strLJIJJ;
        Long lValueOf;
        InteractiveSongUserInfo topUser;
        KtvMusic music;
        KtvMusic music2;
        KtvMusic music3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(' ');
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(" : ");
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append(" stop ");
        MusicPanel musicPanel = this.LIZIZ;
        if (musicPanel != null && (music3 = musicPanel.getMusic()) != null) {
            title = music3.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        sb.append(" ktvCoreController == null : ");
        if (this.LIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C0AZG.LIZ("RealTimeChorusPlayer", StringBuilderCache.release(sb));
        MusicPanel musicPanel2 = this.LIZIZ;
        JSONObject jSONObject = new JSONObject();
        if (musicPanel2 != null && (music2 = musicPanel2.getMusic()) != null) {
            objValueOf = Long.valueOf(music2.LJIILIIL());
        } else {
            objValueOf = "0";
        }
        jSONObject.put("music_id", objValueOf);
        if (musicPanel2 == null || (music = musicPanel2.getMusic()) == null || (strLJIJJ = music.LJIJJ()) == null) {
            strLJIJJ = "";
        }
        jSONObject.put("music_name", strLJIJJ);
        if (musicPanel2 != null && (topUser = musicPanel2.getTopUser()) != null) {
            lValueOf = Long.valueOf(topUser.getId());
        } else {
            lValueOf = null;
        }
        jSONObject.put("order_user_id", String.valueOf(lValueOf));
        C0PQL.LJFF(jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusFlow, "MusicStop", 0, null, jSONObject, 88);
        this.LIZIZ = null;
        C311420C2n.c.getClass();
        InterfaceC648780PQb interfaceC648780PQbLIZJ = C648770PQa.LIZJ();
        if (interfaceC648780PQbLIZJ != null) {
            interfaceC648780PQbLIZJ.o3(false);
        }
        KtvContext.L1.getClass();
        C0PWP.LJI().gl1().setValue(Boolean.FALSE);
        KtvCoreController ktvCoreController = this.LIZ;
        if (ktvCoreController != null) {
            ktvCoreController.LJIJJ();
        }
        KtvCoreController ktvCoreController2 = this.LIZ;
        if (ktvCoreController2 != null) {
            ktvCoreController2.LJIIJJI();
        }
        KtvCoreController ktvCoreController3 = this.LIZ;
        if (ktvCoreController3 != null) {
            ktvCoreController3.LJIIIZ();
        }
        InterfaceC1162704Zy<KtvCoreController> interfaceC1162704ZyNl1 = C0PWP.LJI().nl1();
        if (interfaceC1162704ZyNl1 != null) {
            interfaceC1162704ZyNl1.setValue(null);
        }
        this.LIZ = null;
    }

    public final boolean LJ(MusicPanel panel) {
        KtvMusic music;
        Intrinsics.checkNotNullParameter(panel, "panel");
        MusicPanel musicPanel = this.LIZIZ;
        if (musicPanel != null && (music = musicPanel.getMusic()) != null && panel.getMusic().LJIILIIL() == music.LJIILIIL()) {
            return true;
        }
        return false;
    }

    public final void LJI(String source) {
        String title;
        KtvMusic music;
        Intrinsics.checkNotNullParameter(source, "source");
        KtvCoreController ktvCoreController = this.LIZ;
        if (ktvCoreController != null && ktvCoreController.LJIILL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(source);
            sb.append(' ');
            sb.append(hashCode());
            sb.append(' ');
            sb.append(ThreadMethodProxy.currentThread().getName());
            sb.append(" : ");
            sb.append(ThreadMethodProxy.currentThread().getId());
            sb.append(" resume ");
            MusicPanel musicPanel = this.LIZIZ;
            if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
                title = music.getTitle();
            } else {
                title = null;
            }
            sb.append(title);
            sb.append(' ');
            C0AZG.LIZ("RealTimeChorusPlayer", StringBuilderCache.release(sb));
            KtvCoreController ktvCoreController2 = this.LIZ;
            if (ktvCoreController2 != null) {
                ktvCoreController2.LJIL();
            }
            C0PQL.LIZJ(this.LIZIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(long r5) {
        /*
            r4 = this;
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 >= 0) goto L7
            return
        L7:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            int r0 = r4.hashCode()
            r3.append(r0)
            r2 = 32
            r3.append(r2)
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
            java.lang.String r0 = r0.getName()
            r3.append(r0)
            java.lang.String r0 = " : "
            r3.append(r0)
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
            long r0 = r0.getId()
            r3.append(r0)
            r3.append(r2)
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = r4.LIZIZ
            if (r0 == 0) goto L9a
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r0.getMusic()
            if (r0 == 0) goto L9a
            java.lang.String r0 = r0.getTitle()
        L43:
            r3.append(r0)
            java.lang.String r0 = "   seek progress "
            r3.append(r0)
            r3.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            java.lang.String r0 = "RealTimeChorusPlayer"
            X.C0AZG.LIZ(r0, r1)
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r2 = r4.LIZ
            if (r2 == 0) goto L88
            boolean r0 = r2.LJIIIIZZ(r5)
            if (r0 != 0) goto L90
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "seekProgress: progress is invalid, progress: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", duration: "
            r1.append(r0)
            java.lang.Long r0 = r2.LJFF()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "KtvCoreController"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvSettingHelper.LJIJJ()
            if (r0 == 0) goto L90
        L88:
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r0 = r4.LIZ
            if (r0 == 0) goto L8f
            r0.LJIILJJIL(r5)
        L8f:
            return
        L90:
            com.ss.avframework.livestreamv2.filter.IAudioFilterManager r0 = r2.LIZLLL()
            if (r0 == 0) goto L88
            r0.seek(r5)
            goto L88
        L9a:
            r0 = 0
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PQ2.LJII(long):void");
    }

    @Override // X.C0PQP
    public final void LIZ(MusicPanel panel, int i, long j, Long l, boolean z) throws JSONException {
        String title;
        Long lValueOf;
        boolean z2;
        boolean z3;
        boolean z4;
        InterfaceC639450Ovs interfaceC639450Ovs;
        InterfaceC639450Ovs interfaceC639450Ovs2;
        IAudioFilterManager audioFilterMgr;
        Object objValueOf;
        String strLJIJJ;
        KtvCoreController ktvCoreController;
        RTChorusJoinChorusMonitor rTChorusJoinChorusMonitorWb;
        KtvMusic music;
        KtvMusic music2;
        Intrinsics.checkNotNullParameter(panel, "panel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepareBGM# playingMusic:");
        MusicPanel musicPanel = this.LIZIZ;
        Long lValueOf2 = null;
        if (musicPanel != null && (music2 = musicPanel.getMusic()) != null) {
            title = music2.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        sb.append('_');
        MusicPanel musicPanel2 = this.LIZIZ;
        if (musicPanel2 != null && (music = musicPanel2.getMusic()) != null) {
            lValueOf = Long.valueOf(music.LJIILIIL());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", role:");
        C311420C2n.c.getClass();
        sb.append(C648770PQa.LIZIZ());
        sb.append(", coreController is null:");
        boolean z5 = false;
        if (this.LIZ == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append(", liveStream is null:");
        if (LIZJ() == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb.append(z3);
        sb.append(", obtainTuningCore is null:");
        if (KSongTuningPanelHelperKt.LIZLLL() == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        sb.append(z4);
        C0AZG.LIZ("RealTimeChorusPlayer", StringBuilderCache.release(sb));
        if (((Boolean) KtvSettingHelper.LLIIJI.getValue()).booleanValue() && C648770PQa.LIZIZ() != 2) {
            return;
        }
        if (this.LIZ == null) {
            LIZLLL();
        }
        if (KSongTuningPanelHelperKt.LIZLLL() == null) {
            return;
        }
        if (this.LIZIZ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(hashCode());
            sb2.append(' ');
            sb2.append(ThreadMethodProxy.currentThread().getName());
            sb2.append(" : ");
            sb2.append(ThreadMethodProxy.currentThread().getId());
            sb2.append(" prepareBGM ");
            sb2.append(panel.getMusic().getTitle());
            sb2.append(" ;; is playing music ");
            C0AZG.LIZ("RealTimeChorusPlayer", StringBuilderCache.release(sb2));
            return;
        }
        if (LIZJ() == null) {
            return;
        }
        if (KtvSettingHelper.LJIIZILJ().getEnableOptimize()) {
            int iLIZIZ = C648770PQa.LIZIZ();
            boolean zLJIILIIL = KtvUtilsKt.LJIILIIL(panel);
            if (iLIZIZ == 2 && zLJIILIIL) {
                InterfaceC648780PQb interfaceC648780PQbLIZJ = C648770PQa.LIZJ();
                if (interfaceC648780PQbLIZJ != null) {
                    interfaceC648780PQbLIZJ.o3(true);
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(hashCode());
                sb3.append(' ');
                sb3.append(ThreadMethodProxy.currentThread().getName());
                sb3.append(" : ");
                sb3.append(ThreadMethodProxy.currentThread().getId());
                sb3.append(" prepareBGM ");
                sb3.append(panel.getMusic().getTitle());
                sb3.append(" ;; music not ready ;; chorusRole == ");
                sb3.append(iLIZIZ);
                sb3.append(" ;; isMusicMainResourceDownloaded == ");
                sb3.append(zLJIILIIL);
                C0AZG.LIZ("RealTimeChorusPlayer", StringBuilderCache.release(sb3));
                return;
            }
        }
        if (this.LIZLLL == null) {
            InterfaceC648780PQb interfaceC648780PQbLIZJ2 = C648770PQa.LIZJ();
            if (interfaceC648780PQbLIZJ2 != null) {
                rTChorusJoinChorusMonitorWb = interfaceC648780PQbLIZJ2.wb();
            } else {
                rTChorusJoinChorusMonitorWb = null;
            }
            if (!(rTChorusJoinChorusMonitorWb instanceof RTChorusJoinChorusMonitor)) {
                rTChorusJoinChorusMonitorWb = null;
            }
            this.LIZLLL = rTChorusJoinChorusMonitorWb;
        }
        RTChorusJoinChorusMonitor rTChorusJoinChorusMonitor = this.LIZLLL;
        if (rTChorusJoinChorusMonitor != null) {
            rTChorusJoinChorusMonitor.LIZJ(System.currentTimeMillis(), "music_set_time");
        }
        KtvCoreController ktvCoreController2 = this.LIZ;
        if (ktvCoreController2 != null) {
            interfaceC639450Ovs = ktvCoreController2.LIZ;
        } else {
            interfaceC639450Ovs = null;
        }
        if (!Intrinsics.areEqual(interfaceC639450Ovs, LIZJ()) && (ktvCoreController = this.LIZ) != null) {
            ktvCoreController.LIZ = LIZJ();
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(hashCode());
        sb4.append(' ');
        sb4.append(ThreadMethodProxy.currentThread().getName());
        sb4.append(" : ");
        sb4.append(ThreadMethodProxy.currentThread().getId());
        sb4.append(" setBGMMusic ");
        sb4.append(panel.getMusic().getTitle());
        sb4.append(" ktvCoreController == null : ");
        if (this.LIZ == null) {
            z5 = true;
        }
        sb4.append(z5);
        sb4.append(" coreController liveStream ");
        KtvCoreController ktvCoreController3 = this.LIZ;
        if (ktvCoreController3 != null) {
            interfaceC639450Ovs2 = ktvCoreController3.LIZ;
        } else {
            interfaceC639450Ovs2 = null;
        }
        sb4.append(interfaceC639450Ovs2);
        sb4.append(" guestLiveStream ");
        sb4.append(LIZJ());
        sb4.append("  ");
        InterfaceC639450Ovs interfaceC639450OvsLIZJ = LIZJ();
        if (interfaceC639450OvsLIZJ != null) {
            audioFilterMgr = interfaceC639450OvsLIZJ.getAudioFilterMgr();
        } else {
            audioFilterMgr = null;
        }
        sb4.append(audioFilterMgr);
        C0AZG.LIZ("RealTimeChorusPlayer", StringBuilderCache.release(sb4));
        KtvContext.L1.getClass();
        C0PWP.LJI().gl1().setValue(Boolean.TRUE);
        this.LIZIZ = panel;
        KtvCoreController ktvCoreController4 = this.LIZ;
        if (ktvCoreController4 != null) {
            ktvCoreController4.LJIILL(panel, SetBgmFunctionType.MULTI_KTV, i, j, l, true);
        }
        if (!z) {
            LJFF();
        } else {
            LJI("prepareBGM");
        }
        JSONObject jSONObject = new JSONObject();
        KtvMusic music3 = panel.getMusic();
        if (music3 != null) {
            objValueOf = Long.valueOf(music3.LJIILIIL());
        } else {
            objValueOf = "0";
        }
        jSONObject.put("music_id", objValueOf);
        KtvMusic music4 = panel.getMusic();
        if (music4 == null || (strLJIJJ = music4.LJIJJ()) == null) {
            strLJIJJ = "";
        }
        jSONObject.put("music_name", strLJIJJ);
        InteractiveSongUserInfo topUser = panel.getTopUser();
        if (topUser != null) {
            lValueOf2 = Long.valueOf(topUser.getId());
        }
        jSONObject.put("order_user_id", String.valueOf(lValueOf2));
        C0PQL.LJFF(jSONObject);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusFlow, "PlayMusic", 0, null, jSONObject, 88);
    }
}
