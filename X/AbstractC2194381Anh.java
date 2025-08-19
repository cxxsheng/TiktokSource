package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.luna.biz.entitlement.bean.SubsInfo;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.MDBackgroundPlayControllerService;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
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
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Anh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2194381Anh implements InterfaceC2197641Asx, InterfaceC2195121Aot {
    public String a;
    public PageContext b;

    @Override // X.InterfaceC2195121Aot
    public final void oP() {
    }

    @Override // X.InterfaceC2195121Aot
    public final void tZ0() {
    }

    @Override // X.InterfaceC2197641Asx
    public final PageContext LJJIIJ() {
        return this.b;
    }

    @Override // X.InterfaceC2197641Asx
    public final PlaybackState LIZ() {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL = LJIIL();
        if (interfaceC2194661Ao9LJIIL != null) {
            return interfaceC2194661Ao9LJIIL.LIZ();
        }
        return null;
    }

    public final boolean LIZJ() {
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = LJIILLIIL();
        if (interfaceC2194801AoNLJIILLIIL != null) {
            return interfaceC2194801AoNLJIILLIIL.LJIIL();
        }
        return false;
    }

    public final InterfaceC2192231AkE LJFF() {
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.a;
        serviceCenter.getClass();
        return (InterfaceC2192231AkE) ServiceCenter.LIZLLL(InterfaceC2192231AkE.class, str);
    }

    public final InterfaceC2194661Ao9 LJIIL() {
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.a;
        serviceCenter.getClass();
        return (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
    }

    public final C2194581Ao1 LJIILL() {
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = LJIILLIIL();
        if (interfaceC2194801AoNLJIILLIIL != null) {
            return interfaceC2194801AoNLJIILLIIL.LJJJJLL(-1);
        }
        return null;
    }

    public final InterfaceC2194801AoN LJIILLIIL() {
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.a;
        serviceCenter.getClass();
        return (InterfaceC2194801AoN) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, str);
    }

    public final boolean LJIJJLI() {
        if (LIZ() == PlaybackState.PLAYBACK_STATE_PLAYING) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2197641Asx
    public final C2194581Ao1 getCurrent() {
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = LJIILLIIL();
        if (interfaceC2194801AoNLJIILLIIL != null) {
            return interfaceC2194801AoNLJIILLIIL.getCurrent();
        }
        return null;
    }

    @Override // X.InterfaceC2197641Asx
    public final C2194581Ao1 getNext() {
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = LJIILLIIL();
        if (interfaceC2194801AoNLJIILLIIL != null) {
            return interfaceC2194801AoNLJIILLIIL.LJJIIJ(-1);
        }
        return null;
    }

    @Override // X.InterfaceC2197641Asx
    public final PlayMode getPlayMode() {
        PlayMode playMode;
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = LJIILLIIL();
        if (interfaceC2194801AoNLJIILLIIL == null || (playMode = interfaceC2194801AoNLJIILLIIL.getPlayMode()) == null) {
            return PlayMode.LIST_LOOP;
        }
        return playMode;
    }

    public final Long LJIIIIZZ() {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL = LJIIL();
        if (interfaceC2194661Ao9LJIIL != null) {
            return Long.valueOf(interfaceC2194661Ao9LJIIL.getCurrentPlaybackTime());
        }
        return null;
    }

    public final Long LJIIJ() {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL = LJIIL();
        if (interfaceC2194661Ao9LJIIL != null) {
            return Long.valueOf(interfaceC2194661Ao9LJIIL.getDuration());
        }
        return null;
    }

    @Override // X.InterfaceC2197641Asx
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    public final DspPlaylist LJIILIIL() {
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL;
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = LJIILLIIL();
        if (interfaceC2194801AoNLJIILLIIL != null) {
            interfaceC2195061AonLJIILIIL = interfaceC2194801AoNLJIILLIIL.LJIILIIL();
        } else {
            interfaceC2195061AonLJIILIIL = null;
        }
        if (!(interfaceC2195061AonLJIILIIL instanceof DspPlaylist)) {
            return null;
        }
        return (DspPlaylist) interfaceC2195061AonLJIILIIL;
    }

    public final int LJIIZILJ() {
        C2195711Apq c2195711Apq;
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.a;
        serviceCenter.getClass();
        InterfaceC2199861AwX interfaceC2199861AwXLIZLLL = ServiceCenter.LIZLLL(ICheckService.class, str);
        if ((interfaceC2199861AwXLIZLLL instanceof C2195711Apq) && (c2195711Apq = (C2195711Apq) interfaceC2199861AwXLIZLLL) != null) {
            return c2195711Apq.f;
        }
        return -1;
    }

    public final Boolean LJIJJ() {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL = LJIIL();
        if (interfaceC2194661Ao9LJIIL != null) {
            return Boolean.valueOf(interfaceC2194661Ao9LJIIL.LJIIJJI());
        }
        return null;
    }

    public final void LJJIFFI() {
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.a;
        serviceCenter.getClass();
        InterfaceC2192231AkE interfaceC2192231AkE = (InterfaceC2192231AkE) ServiceCenter.LIZLLL(InterfaceC2192231AkE.class, str);
        if (interfaceC2192231AkE != null) {
            interfaceC2192231AkE.onShow();
        }
    }

    public void LJJ() {
        Lazy<VipRefresher> lazy = VipRefresher.f;
        C2191661AjJ.LIZ().LJIIJ(this);
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL = LJIIL();
        if (interfaceC2194661Ao9LJIIL != null) {
            interfaceC2194661Ao9LJIIL.stop(new C18RH("STOP_FROM_PAGE_EXIT"));
        }
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.a;
        serviceCenter.getClass();
        ServiceCenter.LJ(str);
    }

    @Override // X.InterfaceC2195121Aot
    public final void HI0() {
        boolean z;
        TrackPlayable trackPlayableLIZIZ;
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = LJIILLIIL();
        C2194581Ao1 current = null;
        if (interfaceC2194801AoNLJIILLIIL == null || (current = interfaceC2194801AoNLJIILLIIL.getCurrent()) == null || (trackPlayableLIZIZ = C2194621Ao5.LIZIZ(current)) == null || C2194531Anw.LJIIJJI(trackPlayableLIZIZ) == null) {
            if (!LJIJJLI() && !Intrinsics.areEqual(LJIJJ(), Boolean.TRUE)) {
                z = false;
            } else {
                z = true;
            }
            LIZLLL(current, new C18RH("vip status change"));
            if (z) {
                play(new C18RH("vip status change"));
            }
        }
    }

    public final MiniLunaPlayParams LJIIJJI() {
        MDLunaDataSource mDLunaDataSource;
        String str;
        Boolean boolValueOf;
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL;
        DspPlaylist dspPlaylist;
        C2194451Ano c2194451Ano;
        C2194451Ano c2194451Ano2;
        C2194581Ao1 current = getCurrent();
        String str2 = null;
        if (!(current instanceof MDLunaDataSource) || (mDLunaDataSource = (MDLunaDataSource) current) == null) {
            return null;
        }
        PlayMode playMode = getPlayMode();
        InterfaceC2192231AkE interfaceC2192231AkELJFF = LJFF();
        if (!(interfaceC2192231AkELJFF instanceof C2194451Ano) || (c2194451Ano2 = (C2194451Ano) interfaceC2192231AkELJFF) == null || (str = c2194451Ano2.d.j) == null) {
            str = "";
        }
        InterfaceC2192231AkE interfaceC2192231AkELJFF2 = LJFF();
        if ((interfaceC2192231AkELJFF2 instanceof C2194451Ano) && (c2194451Ano = (C2194451Ano) interfaceC2192231AkELJFF2) != null) {
            boolValueOf = Boolean.valueOf(c2194451Ano.d.k);
        } else {
            boolValueOf = null;
        }
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = LJIILLIIL();
        if (interfaceC2194801AoNLJIILLIIL != null) {
            interfaceC2195061AonLJIILIIL = interfaceC2194801AoNLJIILLIIL.LJIILIIL();
        } else {
            interfaceC2195061AonLJIILIIL = null;
        }
        if ((interfaceC2195061AonLJIILIIL instanceof DspPlaylist) && (dspPlaylist = (DspPlaylist) interfaceC2195061AonLJIILIIL) != null) {
            str2 = dspPlaylist.LJII;
        }
        return C2192061Ajx.LIZ(mDLunaDataSource, playMode, str, boolValueOf, str2);
    }

    public void LJIJI() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        IMusicPlayerServiceProvider iMusicPlayerServiceProviderLJIIZILJ = MusicPlayerServiceProvider.LJIIZILJ();
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.a;
        MusicPlayerService musicPlayerServiceLJ = iMusicPlayerServiceProviderLJIIZILJ.LJ(applicationContext);
        musicPlayerServiceLJ.LJFF(ScaleType.ASPECT_FILL);
        serviceCenter.LIZIZ(str, InterfaceC2194661Ao9.class, musicPlayerServiceLJ);
        serviceCenter.LIZIZ(this.a, InterfaceC2194801AoN.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIJ());
        serviceCenter.LIZIZ(this.a, InterfaceC2195421ApN.class, iMusicPlayerServiceProviderLJIIZILJ.LIZIZ(false));
        serviceCenter.LIZIZ(this.a, InterfaceC2197461Asf.class, iMusicPlayerServiceProviderLJIIZILJ.LJFF());
        serviceCenter.LIZIZ(this.a, InterfaceC2195411ApM.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIL(applicationContext));
        serviceCenter.LIZIZ(this.a, InterfaceC2197421Asb.class, new MDBackgroundPlayControllerService());
        serviceCenter.LIZIZ(this.a, InterfaceC2192231AkE.class, iMusicPlayerServiceProviderLJIIZILJ.LJI(MusicLoggerUtil.LJI(this.b), false, null));
        serviceCenter.LIZIZ(this.a, InterfaceC2194211AnQ.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIJJI(MusicLoggerUtil.LJI(this.b), null));
        serviceCenter.LIZIZ(this.a, InterfaceC2192601Akp.class, iMusicPlayerServiceProviderLJIIZILJ.LIZLLL(applicationContext));
        serviceCenter.LIZIZ(this.a, InterfaceC2197441Asd.class, new C2194431Anm());
    }

    public AbstractC2194381Anh(String mNamespace) {
        Intrinsics.checkNotNullParameter(mNamespace, "mNamespace");
        this.a = mNamespace;
    }

    public static boolean LJ(AbstractC2194381Anh abstractC2194381Anh) {
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = abstractC2194381Anh.LJIILLIIL();
        if (interfaceC2194801AoNLJIILLIIL != null) {
            return interfaceC2194801AoNLJIILLIIL.LJJI(-1);
        }
        return false;
    }

    public final void LIZIZ(InterfaceC2199991Awk interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL = LJIIL();
        if (interfaceC2194661Ao9LJIIL != null) {
            interfaceC2194661Ao9LJIIL.LJJJIL(interceptor);
        }
    }

    @Override // X.InterfaceC2197641Asx
    public final boolean LJI(int i) {
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = LJIILLIIL();
        if (interfaceC2194801AoNLJIILLIIL != null) {
            return interfaceC2194801AoNLJIILLIIL.LJI(i);
        }
        return false;
    }

    @Override // X.InterfaceC2197641Asx
    public final void LJII(InterfaceC2199061AvF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL = LJIIL();
        if (interfaceC2194661Ao9LJIIL != null) {
            interfaceC2194661Ao9LJIIL.LJJJJZ(listener);
        }
    }

    @Override // X.InterfaceC2197641Asx
    public final void LJIJ(InterfaceC2199061AvF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL = LJIIL();
        if (interfaceC2194661Ao9LJIIL != null) {
            interfaceC2194661Ao9LJIIL.LJJJJI(listener);
        }
    }

    public final void LJJII(C18RH c18rh) {
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = LJIILLIIL();
        if (interfaceC2194801AoNLJIILLIIL != null) {
            interfaceC2194801AoNLJIILLIIL.LJJJI(c18rh);
        }
    }

    public final void LJJIII(InterfaceC2199991Awk interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL = LJIIL();
        if (interfaceC2194661Ao9LJIIL != null) {
            interfaceC2194661Ao9LJIIL.LJJ(interceptor);
        }
    }

    public final void LJJIIJZLJL(C18RH c18rh) {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL = LJIIL();
        if (interfaceC2194661Ao9LJIIL != null) {
            interfaceC2194661Ao9LJIIL.resume(c18rh);
        }
    }

    public final void LJJIJIIJI(boolean z) {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL = LJIIL();
        if (interfaceC2194661Ao9LJIIL != null) {
            interfaceC2194661Ao9LJIIL.setRadioMode(z);
        }
    }

    @Override // X.InterfaceC2197641Asx
    public final void addMusicQueueListener(IMusicQueueListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = LJIILLIIL();
        if (interfaceC2194801AoNLJIILLIIL != null) {
            interfaceC2194801AoNLJIILLIIL.addMusicQueueListener(listener);
        }
    }

    @Override // X.InterfaceC2197641Asx
    public final void pause(C18RH c18rh) {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL = LJIIL();
        if (interfaceC2194661Ao9LJIIL != null) {
            interfaceC2194661Ao9LJIIL.pause(c18rh);
        }
    }

    @Override // X.InterfaceC2197641Asx
    public void play(C18RH c18rh) {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL = LJIIL();
        if (interfaceC2194661Ao9LJIIL != null) {
            interfaceC2194661Ao9LJIIL.play(c18rh);
        }
    }

    @Override // X.InterfaceC2197641Asx
    public final void removeMusicQueueListener(IMusicQueueListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = LJIILLIIL();
        if (interfaceC2194801AoNLJIILLIIL != null) {
            interfaceC2194801AoNLJIILLIIL.removeMusicQueueListener(listener);
        }
    }

    @Override // X.InterfaceC2197641Asx
    public final void stop(C18RH c18rh) {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL = LJIIL();
        if (interfaceC2194661Ao9LJIIL != null) {
            interfaceC2194661Ao9LJIIL.stop(c18rh);
        }
    }

    public final void LJJIJIIJIL(boolean z) {
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.a;
        serviceCenter.getClass();
        InterfaceC2195411ApM interfaceC2195411ApM = (InterfaceC2195411ApM) ServiceCenter.LIZLLL(InterfaceC2195411ApM.class, str);
        if (interfaceC2195411ApM != null) {
            interfaceC2195411ApM.LJJIII(z);
        }
    }

    public void LJIL(PageContext pageContext) {
        String str;
        MDPageKey mDPageKey;
        this.b = pageContext;
        StringBuilder sb = StringBuilderCache.get();
        PageContext pageContext2 = this.b;
        if (pageContext2 != null && (mDPageKey = pageContext2.b) != null) {
            str = mDPageKey.a;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append('_');
        sb.append(this.a);
        this.a = StringBuilderCache.release(sb);
        LJIJI();
        Lazy<VipRefresher> lazy = VipRefresher.f;
        C2191661AjJ.LIZ().LIZJ(this);
    }

    public static void LJJIIZ(AbstractC2194381Anh abstractC2194381Anh, long j) {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL = abstractC2194381Anh.LJIIL();
        if (interfaceC2194661Ao9LJIIL != null) {
            interfaceC2194661Ao9LJIIL.LIZIZ(j, null);
        }
    }

    @Override // X.InterfaceC2197641Asx
    public final void LIZLLL(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = LJIILLIIL();
        if (interfaceC2194801AoNLJIILLIIL != null) {
            interfaceC2194801AoNLJIILLIIL.LIZLLL(c2194581Ao1, c18rh);
        }
    }

    @Override // X.InterfaceC2197641Asx
    public final void LJIIIZ(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = LJIILLIIL();
        if (interfaceC2194801AoNLJIILLIIL != null) {
            interfaceC2194801AoNLJIILLIIL.LJIIIZ(c2194581Ao1, c18rh);
        }
    }

    @Override // X.InterfaceC2195121Aot
    @Deprecated(message = "一期回调，用[onVipStatusChanged]代替")
    public final void cW(SubsInfo oldState, SubsInfo newState) {
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    @Override // X.InterfaceC2197641Asx
    public final void LJJI(PlayMode mode, boolean z) {
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL;
        DspPlaylist dspPlaylist;
        C2189241AfP c2189241AfPLJIIJJI;
        DspPlaylist dspPlaylist2;
        Intrinsics.checkNotNullParameter(mode, "mode");
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = LJIILLIIL();
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL2 = null;
        if (interfaceC2194801AoNLJIILLIIL != null) {
            interfaceC2195061AonLJIILIIL = interfaceC2194801AoNLJIILLIIL.LJIILIIL();
        } else {
            interfaceC2195061AonLJIILIIL = null;
        }
        if ((interfaceC2195061AonLJIILIIL instanceof DspPlaylist) && (dspPlaylist2 = (DspPlaylist) interfaceC2195061AonLJIILIIL) != null) {
            dspPlaylist2.LJIILL(mode);
        }
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL2 = LJIILLIIL();
        if (interfaceC2194801AoNLJIILLIIL2 == null || interfaceC2194801AoNLJIILLIIL2.getPlayMode() != mode) {
            InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL3 = LJIILLIIL();
            if (interfaceC2194801AoNLJIILLIIL3 != null) {
                interfaceC2194801AoNLJIILLIIL3.LJJIZ(mode);
            }
            InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL4 = LJIILLIIL();
            if (interfaceC2194801AoNLJIILLIIL4 != null) {
                interfaceC2195061AonLJIILIIL2 = interfaceC2194801AoNLJIILLIIL4.LJIILIIL();
            }
            if ((interfaceC2195061AonLJIILIIL2 instanceof DspPlaylist) && (dspPlaylist = (DspPlaylist) interfaceC2195061AonLJIILIIL2) != null && (c2189241AfPLJIIJJI = dspPlaylist.LJIIJJI()) != null && c2189241AfPLJIIJJI.LIZ() && z) {
                Lazy lazy = MusicKVUtils.LIZ;
                MusicKVUtils.LJI(Integer.valueOf(mode.ordinal()), "KEY_MODE");
            }
        }
    }

    public final void LJJIIZI(DspPlaylist newPlaylist, boolean z) {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIL;
        Intrinsics.checkNotNullParameter(newPlaylist, "newPlaylist");
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = LJIILLIIL();
        if (interfaceC2194801AoNLJIILLIIL != null) {
            InterfaceC2195061Aon interfaceC2195061AonLJIILIIL = interfaceC2194801AoNLJIILLIIL.LJIILIIL();
            if (!(interfaceC2195061AonLJIILIIL instanceof DspPlaylist)) {
                interfaceC2195061AonLJIILIIL = null;
            }
            if (Intrinsics.areEqual(interfaceC2195061AonLJIILIIL, newPlaylist)) {
                C2194581Ao1 c2194581Ao1 = newPlaylist.LJIIIIZZ().LIZ;
                C2194581Ao1 c2194581Ao12 = (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(newPlaylist.LIZIZ(), newPlaylist.getCurrentIndex());
                if (!Intrinsics.areEqual(c2194581Ao1, c2194581Ao12) || LIZ() == PlaybackState.PLAYBACK_STATE_STOPPED || LIZ() == PlaybackState.PLAYBACK_STATE_ERROR) {
                    interfaceC2194801AoNLJIILLIIL.LIZLLL(c2194581Ao12, new C18RH("FROM_CLICK_QUEUE"));
                }
            } else {
                interfaceC2194801AoNLJIILLIIL.LJJIIZ(newPlaylist, new C18RH("FROM_CHANGE_PLAYLIST_AUTO_SET_DATA_SOURCE"), true);
            }
            if (z && (interfaceC2194661Ao9LJIIL = LJIIL()) != null) {
                interfaceC2194661Ao9LJIIL.play(new C18RH("click_page"));
            }
        }
    }

    public static void LJJIJ(AbstractC2194381Anh abstractC2194381Anh, DspPlaylist dspPlaylist, C18RH c18rh, int i) {
        boolean z;
        if ((i & 2) != 0) {
            c18rh = null;
        }
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL = abstractC2194381Anh.LJIILLIIL();
        if (interfaceC2194801AoNLJIILLIIL != null) {
            interfaceC2194801AoNLJIILLIIL.LJJIIZ(dspPlaylist, c18rh, z);
        }
    }
}
