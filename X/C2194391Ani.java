package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.luna.biz.entitlement.bean.SubsInfo;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.MDBackgroundPlayControllerService;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.preload.luna.LunaPreloadService;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.MusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.player.MusicPlayerService;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.ScaleType;
import com.ss.android.ugc.aweme.player.plugin.ICheckService;
import com.ss.android.ugc.aweme.player.plugin.IExternalAudioLogService;
import com.ss.android.ugc.aweme.player.plugin.ILunaPlayActionReportService;
import com.ss.android.ugc.aweme.player.plugin.ILunaPreloadService;
import com.ss.android.ugc.aweme.player.plugin.mediasession.MusicMediaSessionService;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ani, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194391Ani implements InterfaceC2195401ApL, InterfaceC2195121Aot {
    public final String a;
    public final boolean b;
    public InterfaceC2195411ApM c;
    public InterfaceC2191971Ajo d;
    public IExternalAudioLogService e;
    public InterfaceC2194661Ao9 f;
    public boolean g;
    public final boolean h;
    public final PageContext i;

    @Override // X.InterfaceC2195121Aot
    public final void oP() {
    }

    @Override // X.InterfaceC2195121Aot
    public final void tZ0() {
    }

    @Override // X.InterfaceC2195401ApL
    public final String getNameSpace() {
        return this.a;
    }

    @Override // X.InterfaceC2195401ApL
    public final void detach() {
        stop(new C18RH("STOP_FROM_EXTERNAL_PAGE_EXIT"));
        Lazy<VipRefresher> lazy = VipRefresher.f;
        C2191661AjJ.LIZ().LJIIJ(this);
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.a;
        serviceCenter.getClass();
        ServiceCenter.LJ(str);
    }

    @Override // X.InterfaceC2195401ApL
    public final C2194581Ao1 getCurrent() {
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.a;
        serviceCenter.getClass();
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, str);
        if (interfaceC2194751AoI != null) {
            return interfaceC2194751AoI.getCurrent();
        }
        return null;
    }

    @Override // X.InterfaceC2195401ApL
    public final void LIZ() {
        PlaybackState playbackStateLIZ;
        IExternalAudioLogService iExternalAudioLogService;
        if (this.b) {
            ServiceCenter serviceCenter = ServiceCenter.LIZ;
            String str = this.a;
            serviceCenter.getClass();
            ServiceCenter.LJFF(InterfaceC2194171AnM.class, str);
        }
        if (this.d != null) {
            ServiceCenter serviceCenter2 = ServiceCenter.LIZ;
            String str2 = this.a;
            serviceCenter2.getClass();
            ServiceCenter.LJFF(InterfaceC2191971Ajo.class, str2);
        }
        IExternalAudioLogService iExternalAudioLogService2 = this.e;
        if (iExternalAudioLogService2 != null) {
            iExternalAudioLogService2.LJJIJLIJ();
        }
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = this.f;
        if (interfaceC2194661Ao9 != null) {
            playbackStateLIZ = interfaceC2194661Ao9.LIZ();
        } else {
            playbackStateLIZ = null;
        }
        if (playbackStateLIZ == PlaybackState.PLAYBACK_STATE_PLAYING && (iExternalAudioLogService = this.e) != null) {
            iExternalAudioLogService.onPageChangeToMiniLuna();
        }
        this.g = false;
    }

    @Override // X.InterfaceC2195121Aot
    public final void HI0() {
        InterfaceC2194661Ao9 interfaceC2194661Ao9;
        TrackPlayable trackPlayableLIZIZ;
        C2194581Ao1 current = getCurrent();
        PlaybackState playbackStateLIZ = null;
        if (current == null || (trackPlayableLIZIZ = C2194621Ao5.LIZIZ(current)) == null || C2194531Anw.LJIIJJI(trackPlayableLIZIZ) == null) {
            ServiceCenter serviceCenter = ServiceCenter.LIZ;
            String str = this.a;
            serviceCenter.getClass();
            InterfaceC2194661Ao9 interfaceC2194661Ao92 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
            if (interfaceC2194661Ao92 != null) {
                playbackStateLIZ = interfaceC2194661Ao92.LIZ();
            }
            boolean z = false;
            if (playbackStateLIZ == PlaybackState.PLAYBACK_STATE_PLAYING || ((interfaceC2194661Ao9 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, this.a)) != null && interfaceC2194661Ao9.LJIIJJI())) {
                z = true;
            }
            C18RH c18rh = new C18RH("vip status change");
            InterfaceC2194801AoN interfaceC2194801AoN = (InterfaceC2194801AoN) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, this.a);
            if (interfaceC2194801AoN != null) {
                interfaceC2194801AoN.LIZLLL(current, c18rh);
            }
            if (z) {
                C18RH c18rh2 = new C18RH("vip status change");
                InterfaceC2194661Ao9 interfaceC2194661Ao93 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, this.a);
                if (interfaceC2194661Ao93 != null) {
                    interfaceC2194661Ao93.play(c18rh2);
                }
            }
        }
    }

    @Override // X.InterfaceC2195401ApL
    public final void LIZIZ() {
        IExternalAudioLogService iExternalAudioLogService;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        IMusicPlayerServiceProvider iMusicPlayerServiceProviderLJIIZILJ = MusicPlayerServiceProvider.LJIIZILJ();
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.a;
        MusicPlayerService musicPlayerServiceLJ = iMusicPlayerServiceProviderLJIIZILJ.LJ(applicationContext);
        musicPlayerServiceLJ.LJFF(ScaleType.ASPECT_FILL);
        this.f = musicPlayerServiceLJ;
        serviceCenter.LIZIZ(str, InterfaceC2194661Ao9.class, musicPlayerServiceLJ);
        serviceCenter.LIZIZ(this.a, InterfaceC2194801AoN.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIJ());
        String str2 = this.a;
        MusicMediaSessionService musicMediaSessionServiceLJIIL = iMusicPlayerServiceProviderLJIIZILJ.LJIIL(applicationContext);
        this.c = musicMediaSessionServiceLJIIL;
        serviceCenter.LIZIZ(str2, InterfaceC2195411ApM.class, musicMediaSessionServiceLJIIL);
        serviceCenter.LIZIZ(this.a, InterfaceC2197421Asb.class, new MDBackgroundPlayControllerService());
        serviceCenter.LIZIZ(this.a, InterfaceC2192601Akp.class, iMusicPlayerServiceProviderLJIIZILJ.LIZLLL(applicationContext));
        String str3 = this.a;
        C2194441Ann c2194441AnnLJII = iMusicPlayerServiceProviderLJIIZILJ.LJII();
        this.d = c2194441AnnLJII;
        serviceCenter.LIZIZ(str3, InterfaceC2191971Ajo.class, c2194441AnnLJII);
        serviceCenter.LIZIZ(this.a, ICheckService.class, iMusicPlayerServiceProviderLJIIZILJ.LIZJ());
        serviceCenter.LIZIZ(this.a, ILunaPreloadService.class, new LunaPreloadService());
        serviceCenter.LIZIZ(this.a, ILunaPlayActionReportService.class, new C2194151AnK(this.i));
        serviceCenter.LIZIZ(this.a, InterfaceC2195421ApN.class, iMusicPlayerServiceProviderLJIIZILJ.LIZIZ(true));
        String str4 = this.a;
        InterfaceC2192231AkE interfaceC2192231AkELJI = iMusicPlayerServiceProviderLJIIZILJ.LJI(MusicLoggerUtil.LJI(this.i), true, this.i);
        if (interfaceC2192231AkELJI instanceof IExternalAudioLogService) {
            iExternalAudioLogService = (IExternalAudioLogService) interfaceC2192231AkELJI;
        } else {
            iExternalAudioLogService = null;
        }
        this.e = iExternalAudioLogService;
        if (iExternalAudioLogService != null) {
            iExternalAudioLogService.setExternalSceneName("im_page");
        }
        serviceCenter.LIZIZ(str4, InterfaceC2192231AkE.class, interfaceC2192231AkELJI);
        String str5 = this.a;
        HashMap mapLJI = MusicLoggerUtil.LJI(this.i);
        mapLJI.put("dsp_type", DspType.MINI.getType());
        serviceCenter.LIZIZ(str5, InterfaceC2194211AnQ.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIJJI(mapLJI, this.i));
        if (this.b) {
            serviceCenter.LIZIZ(this.a, InterfaceC2192051Ajw.class, iMusicPlayerServiceProviderLJIIZILJ.LJIILJJIL());
        }
        Lazy<VipRefresher> lazy = VipRefresher.f;
        C2191661AjJ.LIZ().LIZJ(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006d  */
    @Override // X.InterfaceC2195401ApL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter r4 = com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LIZ
            java.lang.String r1 = r6.a
            java.lang.Class<X.1Akp> r0 = X.InterfaceC2192601Akp.class
            r4.getClass()
            X.1AwX r5 = com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LIZLLL(r0, r1)
            X.1Akp r5 = (X.InterfaceC2192601Akp) r5
            if (r5 == 0) goto L1b
            long r2 = java.lang.System.currentTimeMillis()
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 + r0
            r5.LJJJ(r2)
        L1b:
            X.1ApM r0 = r6.c
            r3 = 1
            if (r0 == 0) goto L23
            r0.LJJIII(r3)
        L23:
            boolean r0 = r6.g
            if (r0 != 0) goto L68
            boolean r0 = r6.b
            if (r0 == 0) goto L37
            java.lang.String r2 = r6.a
            java.lang.Class<X.1AnM> r1 = X.InterfaceC2194171AnM.class
            com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.LunaFeedLoadMoreService r0 = new com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.LunaFeedLoadMoreService
            r0.<init>()
            r4.LIZIZ(r2, r1, r0)
        L37:
            X.1Ajo r2 = r6.d
            if (r2 == 0) goto L42
            java.lang.String r1 = r6.a
            java.lang.Class<X.1Ajo> r0 = X.InterfaceC2191971Ajo.class
            r4.LIZIZ(r1, r0, r2)
        L42:
            boolean r0 = r6.h
            r2 = 0
            if (r0 == 0) goto L6d
            X.1Ao9 r0 = r6.f
            if (r0 == 0) goto L6b
            com.ss.android.ugc.aweme.player.player.PlaybackState r1 = r0.LIZ()
        L4f:
            com.ss.android.ugc.aweme.player.player.PlaybackState r0 = com.ss.android.ugc.aweme.player.player.PlaybackState.PLAYBACK_STATE_PLAYING
            if (r1 != r0) goto L6d
            X.1Ao9 r2 = r6.f
            if (r2 == 0) goto L61
            X.18RH r1 = new X.18RH
            java.lang.String r0 = "STOP_FROM_EXTERNAL_PAGE_EXIT"
            r1.<init>(r0)
            r2.stop(r1)
        L61:
            com.ss.android.ugc.aweme.player.plugin.IExternalAudioLogService r0 = r6.e
            if (r0 == 0) goto L68
            r0.LJIJ()
        L68:
            r6.g = r3
            return
        L6b:
            r1 = r2
            goto L4f
        L6d:
            boolean r0 = r6.h
            if (r0 != 0) goto L61
            X.1Ao9 r0 = r6.f
            if (r0 == 0) goto L79
            com.ss.android.ugc.aweme.player.player.PlaybackState r2 = r0.LIZ()
        L79:
            com.ss.android.ugc.aweme.player.player.PlaybackState r0 = com.ss.android.ugc.aweme.player.player.PlaybackState.PLAYBACK_STATE_PLAYING
            if (r2 != r0) goto L61
            com.ss.android.ugc.aweme.player.plugin.IExternalAudioLogService r0 = r6.e
            if (r0 == 0) goto L61
            r0.onPageChangeToExternal()
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2194391Ani.LIZJ():void");
    }

    @Override // X.InterfaceC2195401ApL
    public final void pause(C18RH c18rh) {
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.a;
        serviceCenter.getClass();
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
        if (interfaceC2194661Ao9 != null) {
            interfaceC2194661Ao9.pause(c18rh);
        }
    }

    @Override // X.InterfaceC2195401ApL
    public final void resume(C18RH c18rh) {
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.a;
        serviceCenter.getClass();
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
        if (interfaceC2194661Ao9 != null) {
            interfaceC2194661Ao9.resume(c18rh);
        }
    }

    @Override // X.InterfaceC2195401ApL
    public final void stop(C18RH c18rh) {
        IExternalAudioLogService iExternalAudioLogService = this.e;
        if (iExternalAudioLogService != null) {
            iExternalAudioLogService.LJJIJLIJ();
        }
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.a;
        serviceCenter.getClass();
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
        if (interfaceC2194661Ao9 != null) {
            interfaceC2194661Ao9.stop(c18rh);
        }
    }

    @Override // X.InterfaceC2195121Aot
    @Deprecated(message = "一期回调，用[onVipStatusChanged]代替")
    public final void cW(SubsInfo oldState, SubsInfo newState) {
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2194391Ani(java.lang.String r4, boolean r5, com.ss.android.ugc.aweme.external.DspParam r6) {
        /*
            r3 = this;
            java.lang.String r0 = "namespace"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r3.<init>()
            r3.a = r4
            r3.b = r5
            com.ss.android.ugc.aweme.external.PageParam r0 = r6.getPageParam()
            if (r0 == 0) goto L39
            boolean r1 = r0.getStopWhenExit()
            r0 = 1
            if (r1 != r0) goto L39
        L19:
            r3.h = r0
            com.ss.android.ugc.aweme.player.player.PageContext r2 = new com.ss.android.ugc.aweme.player.player.PageContext
            int r0 = r3.hashCode()
            java.lang.String r1 = "im_page"
            com.ss.android.ugc.aweme.dsp.MDPageKey r0 = X.C14R6.LIZ(r0, r1)
            r2.<init>(r0, r1)
            com.ss.android.ugc.aweme.external.MobParam r0 = r6.getMobParam()
            r2.c = r0
            com.ss.android.ugc.aweme.external.PageParam r0 = r6.getPageParam()
            r2.d = r0
            r3.i = r2
            return
        L39:
            r0 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2194391Ani.<init>(java.lang.String, boolean, com.ss.android.ugc.aweme.external.DspParam):void");
    }
}
