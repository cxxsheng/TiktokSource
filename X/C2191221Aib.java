package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.MDBackgroundPlayControllerService;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.preload.luna.LunaPreloadService;
import com.ss.android.ugc.aweme.external.AggregatedParams;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.MusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.player.MusicPlayerService;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.ScaleType;
import com.ss.android.ugc.aweme.player.plugin.ICheckService;
import com.ss.android.ugc.aweme.player.plugin.ILunaPlayActionReportService;
import com.ss.android.ugc.aweme.player.plugin.ILunaPreloadService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191221Aib {
    public C2192911AlK LIZ;
    public C2192731Al2 LIZIZ;
    public C2194401Anj LIZJ;
    public final C2194421Anl LIZLLL;
    public boolean LJ;
    public AbstractC2194381Anh LJFF;

    public final C2194401Anj LIZIZ() {
        C2194401Anj c2194401Anj = this.LIZJ;
        if (c2194401Anj == null) {
            return new C2194401Anj();
        }
        return c2194401Anj;
    }

    public final void LJ() {
        this.LIZ.LJJ();
        this.LIZIZ.LJJ();
        this.LIZLLL.LJJ();
    }

    public final AbstractC2194381Anh LIZ() {
        if (this.LIZ.LJIJJLI()) {
            return this.LIZ;
        }
        if (this.LIZIZ.LJIJJLI()) {
            return this.LIZIZ;
        }
        C2194401Anj c2194401Anj = this.LIZJ;
        if (c2194401Anj != null && c2194401Anj.LJIJJLI()) {
            return this.LIZJ;
        }
        if (this.LIZLLL.LJIJJLI()) {
            return this.LIZLLL;
        }
        return null;
    }

    public final void LIZJ(final MDPageKey mDPageKey) {
        this.LIZ.LIZIZ(new InterfaceC2199991Awk() { // from class: X.1Aia
            @Override // X.InterfaceC2199991Awk
            public final boolean pause(C18RH c18rh) {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean resume(C18RH c18rh) {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean seek() {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean stop(C18RH c18rh) {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final C2194581Ao1 processPlayable(C2194581Ao1 playable) {
                Intrinsics.checkNotNullParameter(playable, "playable");
                return playable;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean play(C18RH c18rh) {
                C2191221Aib c2191221AibLIZLLL;
                this.LIZIZ.stop(new C18RH("STOP_FROM_MAIN_PLAYER"));
                this.LIZIZ.LJJIJIIJIL(false);
                this.LIZLLL.stop(new C18RH("STOP_FROM_MAIN_PLAYER"));
                C2191221Aib c2191221Aib = this;
                c2191221Aib.LJFF = c2191221Aib.LIZ;
                MDPageKey mDPageKey2 = mDPageKey;
                if (mDPageKey2 != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey2)) != null) {
                    c2191221AibLIZLLL.LIZIZ().LJJIJIIJIL(false);
                }
                return false;
            }
        });
        this.LIZIZ.LIZIZ(new InterfaceC2199991Awk() { // from class: X.1Aic
            @Override // X.InterfaceC2199991Awk
            public final boolean pause(C18RH c18rh) {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean resume(C18RH c18rh) {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean seek() {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean stop(C18RH c18rh) {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final C2194581Ao1 processPlayable(C2194581Ao1 playable) {
                Intrinsics.checkNotNullParameter(playable, "playable");
                return playable;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean play(C18RH c18rh) {
                C2191221Aib c2191221AibLIZLLL;
                this.LIZ.pause(null);
                this.LIZ.LJJIJIIJIL(false);
                this.LIZLLL.pause(null);
                C2191221Aib c2191221Aib = this;
                c2191221Aib.LJFF = c2191221Aib.LIZIZ;
                MDPageKey mDPageKey2 = mDPageKey;
                if (mDPageKey2 != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey2)) != null) {
                    c2191221AibLIZLLL.LIZIZ().LJJIJIIJIL(false);
                }
                return false;
            }
        });
        this.LIZLLL.LIZIZ(new InterfaceC2199991Awk() { // from class: X.1Aid
            @Override // X.InterfaceC2199991Awk
            public final boolean pause(C18RH c18rh) {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean resume(C18RH c18rh) {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean seek() {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean stop(C18RH c18rh) {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final C2194581Ao1 processPlayable(C2194581Ao1 playable) {
                Intrinsics.checkNotNullParameter(playable, "playable");
                return playable;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean play(C18RH c18rh) {
                C2191221Aib c2191221AibLIZLLL;
                this.LIZ.pause(null);
                this.LIZ.LJJIJIIJIL(false);
                this.LIZIZ.pause(null);
                C2191221Aib c2191221Aib = this;
                c2191221Aib.LJFF = c2191221Aib.LIZLLL;
                MDPageKey mDPageKey2 = mDPageKey;
                if (mDPageKey2 != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey2)) != null) {
                    c2191221AibLIZLLL.LIZIZ().LJJIJIIJIL(false);
                }
                return false;
            }
        });
    }

    public final void LIZLLL(PageContext pageContext) {
        this.LIZ.LJIL(pageContext);
        this.LIZIZ.LJIL(pageContext);
        this.LIZLLL.LJIL(pageContext);
        LIZJ(null);
    }

    public C2191221Aib(boolean z) {
        C2192911AlK c2192911AlK;
        C2192731Al2 c2192731Al2;
        C2194421Anl c2194421Anl;
        int i = 0;
        if (z) {
            c2192911AlK = new C2192911AlK() { // from class: X.1Ank
                @Override // X.AbstractC2194381Anh
                public final void LJIJI() {
                    AggregatedParams aggregatedParams;
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    IMusicPlayerServiceProvider iMusicPlayerServiceProviderLJIIZILJ = MusicPlayerServiceProvider.LJIIZILJ();
                    ServiceCenter serviceCenter = ServiceCenter.LIZ;
                    String str = this.a;
                    MusicPlayerService musicPlayerServiceLJ = iMusicPlayerServiceProviderLJIIZILJ.LJ(applicationContext);
                    musicPlayerServiceLJ.LJFF(ScaleType.ASPECT_FILL);
                    serviceCenter.LIZIZ(str, InterfaceC2194661Ao9.class, musicPlayerServiceLJ);
                    serviceCenter.LIZIZ(this.a, InterfaceC2194801AoN.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIJ());
                    serviceCenter.LIZIZ(this.a, InterfaceC2195411ApM.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIL(applicationContext));
                    serviceCenter.LIZIZ(this.a, InterfaceC2197421Asb.class, new MDBackgroundPlayControllerService());
                    serviceCenter.LIZIZ(this.a, InterfaceC2192231AkE.class, iMusicPlayerServiceProviderLJIIZILJ.LJI(MusicLoggerUtil.LJI(this.b), true, this.b));
                    String str2 = this.a;
                    HashMap mapLJI = MusicLoggerUtil.LJI(this.b);
                    mapLJI.put("dsp_type", DspType.MINI.getType());
                    serviceCenter.LIZIZ(str2, InterfaceC2194211AnQ.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIJJI(mapLJI, this.b));
                    serviceCenter.LIZIZ(this.a, InterfaceC2192601Akp.class, iMusicPlayerServiceProviderLJIIZILJ.LIZLLL(applicationContext));
                    serviceCenter.LIZIZ(this.a, ICheckService.class, new C2195711Apq());
                    serviceCenter.LIZIZ(this.a, ILunaPreloadService.class, new LunaPreloadService());
                    serviceCenter.LIZIZ(this.a, ILunaPlayActionReportService.class, new C2194151AnK(this.b));
                    serviceCenter.LIZIZ(this.a, InterfaceC2195421ApN.class, new C2194221AnR());
                    PageContext pageContext = this.b;
                    if (pageContext != null && (aggregatedParams = pageContext.i) != null && !aggregatedParams.getAddChorusServiceForRecommendation()) {
                        return;
                    }
                    serviceCenter.LIZIZ(this.a, InterfaceC2192051Ajw.class, iMusicPlayerServiceProviderLJIIZILJ.LJIILJJIL());
                }
            };
        } else {
            c2192911AlK = new C2192911AlK(i);
        }
        this.LIZ = c2192911AlK;
        if (z) {
            c2192731Al2 = new C2192731Al2() { // from class: X.1AnN
                @Override // X.C2192731Al2, X.AbstractC2194381Anh
                public final void LJIJI() {
                    super.LJIJI();
                    IMusicPlayerServiceProvider iMusicPlayerServiceProviderLJIIZILJ = MusicPlayerServiceProvider.LJIIZILJ();
                    ServiceCenter serviceCenter = ServiceCenter.LIZ;
                    serviceCenter.LIZIZ(this.a, InterfaceC2192231AkE.class, iMusicPlayerServiceProviderLJIIZILJ.LJI(MusicLoggerUtil.LJI(this.b), true, this.b));
                    serviceCenter.LIZIZ(this.a, ICheckService.class, new C2195711Apq());
                    serviceCenter.LIZIZ(this.a, ILunaPlayActionReportService.class, new C2194151AnK(this.b));
                    serviceCenter.LIZIZ(this.a, InterfaceC2195421ApN.class, new C2194221AnR());
                    serviceCenter.LIZIZ(this.a, ILunaPreloadService.class, new LunaPreloadService());
                    String str = this.a;
                    HashMap mapLJI = MusicLoggerUtil.LJI(this.b);
                    mapLJI.put("dsp_type", DspType.MINI.getType());
                    serviceCenter.LIZIZ(str, InterfaceC2194211AnQ.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIJJI(mapLJI, this.b));
                }
            };
        } else {
            c2192731Al2 = new C2192731Al2(i);
        }
        this.LIZIZ = c2192731Al2;
        if (z) {
            c2194421Anl = new C2194421Anl() { // from class: X.1AnO
                @Override // X.C2194421Anl, X.AbstractC2194381Anh
                public final void LJIJI() {
                    super.LJIJI();
                    IMusicPlayerServiceProvider iMusicPlayerServiceProviderLJIIZILJ = MusicPlayerServiceProvider.LJIIZILJ();
                    ServiceCenter serviceCenter = ServiceCenter.LIZ;
                    serviceCenter.LIZIZ(this.a, InterfaceC2192231AkE.class, iMusicPlayerServiceProviderLJIIZILJ.LJI(MusicLoggerUtil.LJI(this.b), true, this.b));
                    serviceCenter.LIZIZ(this.a, ICheckService.class, new C2195711Apq());
                    serviceCenter.LIZIZ(this.a, ILunaPlayActionReportService.class, new C2194151AnK(this.b));
                    serviceCenter.LIZIZ(this.a, InterfaceC2195421ApN.class, new C2194221AnR());
                    serviceCenter.LIZIZ(this.a, ILunaPreloadService.class, new LunaPreloadService());
                    String str = this.a;
                    HashMap mapLJI = MusicLoggerUtil.LJI(this.b);
                    mapLJI.put("dsp_type", DspType.MINI.getType());
                    serviceCenter.LIZIZ(str, InterfaceC2194211AnQ.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIJJI(mapLJI, this.b));
                }

                @Override // X.AbstractC2194381Anh, X.InterfaceC2197641Asx
                public final void play(C18RH c18rh) {
                    if (LIZ() == PlaybackState.PLAYBACK_STATE_PAUSED) {
                        LJJIIJZLJL(c18rh);
                    } else {
                        super.play(c18rh);
                    }
                }
            };
        } else {
            c2194421Anl = new C2194421Anl(i);
        }
        this.LIZLLL = c2194421Anl;
        this.LJ = true;
    }
}
