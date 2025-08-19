package X;

import android.app.Application;
import android.media.AudioManager;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0wiA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795350wiA extends AbstractC1795360wiB {
    public final AudioManager LIZLLL;
    public final SparseArray<C1795440wiJ> LJ;
    public final List<Integer> LJFF;

    public C1795350wiA(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.LJ = new SparseArray<>();
        this.LJFF = new ArrayList();
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        if (hostApplication != null) {
            this.LIZLLL = (AudioManager) hostApplication.getSystemService("audio");
        }
    }

    public final boolean LJFF(C1795440wiJ c1795440wiJ) {
        TTVideoEngine tTVideoEngine;
        int iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(this.LIZLLL, c1795440wiJ.LJIIIIZZ, 3, 2);
        if ((iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus != 2 && iCom_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus != 1) || (tTVideoEngine = c1795440wiJ.LJIILIIL) == null) {
            return false;
        }
        c1795440wiJ.LJIILJJIL = false;
        tTVideoEngine.play();
        c1795440wiJ.LJIILL = false;
        c1795440wiJ.LJIIJJI = false;
        if (c1795440wiJ.LIZ != 0 && c1795440wiJ.LIZ != 6) {
            LIZ(c1795440wiJ.LJIIIZ, "play", null);
            c1795440wiJ.LIZ = 2;
        }
        return true;
    }

    public static String LIZIZ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", audioId == ");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(int i, C1795490wiO c1795490wiO) {
        C1795440wiJ c1795440wiJ = this.LJ.get(i);
        if (c1795440wiJ == null) {
            if (c1795490wiO != null) {
                c1795490wiO.LIZ(3, LIZIZ(i, "audio init fail"));
                return;
            }
            return;
        }
        if (c1795440wiJ.LJIILIIL == null) {
            if (c1795490wiO != null) {
                c1795490wiO.LIZ(4, LIZIZ(i, "audio create fail"));
                return;
            }
            return;
        }
        c1795440wiJ.LJIILJJIL = false;
        c1795440wiJ.LJIIJJI = false;
        if (c1795440wiJ.LIZ == 7) {
            if (c1795490wiO != null) {
                c1795490wiO.LIZ(7, LIZIZ(i, "audio state fail"));
                return;
            }
            return;
        }
        if (c1795440wiJ.LIZ == 2) {
            try {
                LIZ(i, "pause", null);
                c1795440wiJ.LJIILIIL.pause();
                c1795440wiJ.LIZ = 4;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.au.ttv3", "pau", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("tmg_TTVideoAudio", "pause", e);
                if (c1795490wiO != null) {
                    c1795490wiO.LIZ(8, "audio pause fail");
                    return;
                }
                return;
            }
        }
        if (c1795490wiO != null) {
            c1795490wiO.onSuccess();
        }
    }

    public final void LJ(int i, C1795490wiO c1795490wiO) {
        C1795440wiJ c1795440wiJ = this.LJ.get(i);
        if (c1795440wiJ == null) {
            if (c1795490wiO != null) {
                c1795490wiO.LIZ(3, LIZIZ(i, "audio init fail"));
                return;
            }
            return;
        }
        if (c1795440wiJ.LJIILIIL == null) {
            if (c1795490wiO != null) {
                c1795490wiO.LIZ(4, LIZIZ(i, "audio create fail"));
                return;
            }
            return;
        }
        if (AbstractC1795360wiB.LIZJ) {
            if (c1795490wiO != null) {
                c1795490wiO.LIZ(5, LIZIZ(i, "app in background"));
            }
        } else {
            if (LJFF(c1795440wiJ)) {
                if (c1795440wiJ.LIZ == 0 || c1795440wiJ.LIZ == 6) {
                    c1795440wiJ.LIZJ = true;
                }
                if (c1795490wiO != null) {
                    c1795490wiO.onSuccess();
                    return;
                }
                return;
            }
            if (c1795490wiO == null) {
                return;
            }
            c1795490wiO.LIZ(6, LIZIZ(i, "request focus and play"));
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00a6 -> B:45:0x00b6). Please report as a decompilation issue!!! */
    public final C1795370wiC LIZJ(int i, C1795530wiS c1795530wiS) {
        boolean z;
        C1795530wiS c1795530wiS2 = c1795530wiS;
        if (c1795530wiS2 == null) {
            c1795530wiS2 = new C1795530wiS();
        }
        C1795440wiJ c1795440wiJ = this.LJ.get(i);
        if (c1795440wiJ == null) {
            c1795530wiS2.LIZ.append((Object) LIZIZ(i, "audio init fail"));
            return null;
        }
        if (c1795440wiJ.LJIILIIL == null) {
            c1795530wiS2.LIZ.append((Object) LIZIZ(i, "audio create fail"));
            return null;
        }
        C1795370wiC c1795370wiC = new C1795370wiC();
        c1795370wiC.LIZ = c1795440wiJ.LIZIZ;
        try {
            if (c1795440wiJ.LJIIJ) {
                c1795370wiC.LIZLLL = 0L;
            } else {
                c1795370wiC.LIZLLL = r12.getDuration();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.au.ttv3", "gausta1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("tmg_TTVideoAudio", "mediaPlayer is not Playing", e);
            c1795370wiC.LIZLLL = 0L;
        }
        AppBrandLogger.d("tmg_TTVideoAudio", "audioState.src ", c1795370wiC.LIZ, " ", Long.valueOf(c1795370wiC.LIZLLL));
        try {
            if (c1795440wiJ.LJIIJ) {
                c1795370wiC.LIZJ = 0L;
            } else if (c1795440wiJ.LJIILJJIL) {
                c1795370wiC.LIZJ = r12.getDuration();
            } else {
                c1795370wiC.LIZJ = r12.getCurrentPlaybackTime();
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.au.ttv3", "gausta1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("tmg_TTVideoAudio", "mediaPlayer is not Playing", e2);
            c1795370wiC.LIZJ = 0L;
        }
        try {
            if (c1795440wiJ.LIZ == 8) {
                if (c1795440wiJ.LJIIJJI) {
                    c1795370wiC.LIZIZ = false;
                } else {
                    c1795370wiC.LIZIZ = true;
                }
            } else {
                if (c1795440wiJ.LIZ != 2) {
                    z = true;
                } else {
                    z = false;
                }
                c1795370wiC.LIZIZ = z;
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.mi.me.m.au.ttv3", "gausta1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("tmg_TTVideoAudio", "mediaPlayer is not Playing", e3);
            c1795370wiC.LIZIZ = true;
        }
        c1795370wiC.LJFF = c1795440wiJ.LJI;
        c1795370wiC.LJ = c1795440wiJ.LJFF;
        c1795370wiC.LJI = c1795440wiJ.LIZLLL;
        c1795370wiC.LJII = c1795440wiJ.LJ;
        c1795370wiC.LJIIIIZZ = c1795440wiJ.LJII;
        return c1795370wiC;
    }

    public final void LJI(final int i, final int i2, final C1795490wiO c1795490wiO) {
        final C1795440wiJ c1795440wiJ = this.LJ.get(i);
        if (c1795440wiJ == null) {
            c1795490wiO.LIZ(3, LIZIZ(i, "audio init fail"));
            return;
        }
        if (c1795440wiJ.LJIILIIL == null) {
            c1795490wiO.LIZ(4, LIZIZ(i, "audio create fail"));
            return;
        }
        c1795440wiJ.LJIILJJIL = false;
        if (c1795440wiJ.LIZ == 2) {
            c1795440wiJ.LJIIJJI = true;
        } else {
            c1795440wiJ.LJIIJJI = false;
        }
        if ((!c1795440wiJ.LJIILL && c1795440wiJ.LIZ == 4) || ((c1795440wiJ.LJIILL && c1795440wiJ.LIZ == 9) || (c1795440wiJ.LJIILL && c1795440wiJ.LIZ == 5))) {
            c1795440wiJ.LJIILL = true;
        } else {
            c1795440wiJ.LJIILL = false;
        }
        if (i2 > c1795440wiJ.LJIILIIL.getDuration() - 1000) {
            c1795440wiJ.LJIILJJIL = true;
        }
        LIZ(i, "seeking", null);
        c1795440wiJ.LJIILIIL.seekTo(i2, new SeekCompletionListener() { // from class: X.0wiE
            @Override // com.ss.ttvideoengine.SeekCompletionListener
            public final void onCompletion(boolean z) {
                if (z) {
                    this.e.LIZ(i, "seeked", null);
                    InterfaceC1795540wiT interfaceC1795540wiT = c1795490wiO;
                    if (interfaceC1795540wiT != null) {
                        interfaceC1795540wiT.onSuccess();
                    }
                } else {
                    c1795440wiJ.LJIILIIL.setStartTime(i2);
                    C1795440wiJ c1795440wiJ2 = c1795440wiJ;
                    if (c1795440wiJ2.LJIIJJI) {
                        c1795440wiJ2.LJIILIIL.play();
                    } else {
                        c1795440wiJ2.LJIILIIL.pause();
                    }
                    this.e.LIZ(i, "seeked", null);
                    InterfaceC1795540wiT interfaceC1795540wiT2 = c1795490wiO;
                    if (interfaceC1795540wiT2 != null) {
                        interfaceC1795540wiT2.onSuccess();
                    }
                }
                C1795440wiJ c1795440wiJ3 = c1795440wiJ;
                if (c1795440wiJ3.LJIIJJI) {
                    c1795440wiJ3.LIZ = 2;
                } else {
                    c1795440wiJ3.LIZ = 9;
                }
            }
        });
    }
}
