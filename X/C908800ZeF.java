package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.platformplayer.layout.LivePlayerEvent;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.service.IFeedRevenueContext;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0ZeF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908800ZeF {
    public static final /* synthetic */ int LJIJ = 0;
    public final ViewGroup LIZ;
    public final int LIZIZ;
    public MessageHub LIZJ;
    public IRenderView LIZLLL;
    public InterfaceC908850ZeK LJ;
    public IInteractFeedView LJFF;
    public Room LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ;
    public SeiAppData LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public boolean LJIILJJIL;
    public final Map<String, Long> LJIILL;
    public final C0ZT6 LJIILLIIL;
    public final C908790ZeE LJIIZILJ;

    public final void LIZ() {
        IInteractFeedView iInteractFeedView = this.LJFF;
        if (iInteractFeedView != null) {
            iInteractFeedView.reset();
            this.LJFF = null;
            this.LJIIJ = null;
        }
        if (this.LIZ.getVisibility() == 0) {
            this.LIZ.setVisibility(8);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ZT6] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ZeE] */
    public C908800ZeF(ViewGroup mContainer, int i) {
        Intrinsics.checkNotNullParameter(mContainer, "mContainer");
        this.LIZ = mContainer;
        this.LIZIZ = i;
        this.LJIILL = new LinkedHashMap();
        this.LJIILLIIL = new IFeedRevenueContext() { // from class: X.0ZT6
            public final boolean LIZ;

            @Override // com.bytedance.android.livesdkapi.service.IFeedRevenueContext
            public final LiveData<LivePlayerEvent> getPlayerEvent() {
                return null;
            }

            @Override // com.bytedance.android.livesdkapi.service.IFeedRevenueContext
            public final void requestPlayerRelayout(boolean z, int i2, boolean z2, int i3) {
            }

            @Override // com.bytedance.android.livesdkapi.service.IFeedRevenueContext
            public final boolean getInnerMovePlayer() {
                return this.LIZ;
            }

            {
                ILiveService liveService;
                ILiveService liveService2 = TTLiveService.getLiveService();
                this.LIZ = liveService2 == null || !liveService2.shouldUsePkFeedViewFix() || (liveService = TTLiveService.getLiveService()) == null || !liveService.shouldUseNewLivePlayerLayout();
            }
        };
        this.LJIIZILJ = new InterfaceC21043117Gg() { // from class: X.0ZeE
            @Override // X.InterfaceC21043117Gg
            public final void LJLL(VideoStateSeiData videoStateSeiData) {
            }

            @Override // X.InterfaceC909140Zen
            public final boolean Pd(int i2, int i3) {
                return i2 == 2;
            }

            @Override // X.InterfaceC21043117Gg
            public final void F4(String str) {
                IInteractFeedView iInteractFeedView;
                if (str != null && (iInteractFeedView = this.a.LJFF) != null) {
                    iInteractFeedView.LJJIJIIJI(str);
                }
            }

            @Override // X.InterfaceC21043117Gg
            public final void ca(String str) {
                IInteractFeedView iInteractFeedView;
                if (str != null && (iInteractFeedView = this.a.LJFF) != null) {
                    iInteractFeedView.LJJIL(str);
                }
            }

            @Override // X.InterfaceC21043117Gg
            public final void db(String str) {
                IInteractFeedView iInteractFeedView;
                if (str != null && (iInteractFeedView = this.a.LJFF) != null) {
                    iInteractFeedView.LJJJJ(str);
                }
            }

            @Override // X.InterfaceC21043117Gg
            public final void oa(JSONObject seiObj) {
                Intrinsics.checkNotNullParameter(seiObj, "seiObj");
                IInteractFeedView iInteractFeedView = this.a.LJFF;
                if (iInteractFeedView != null) {
                    iInteractFeedView.LJJJJLI(seiObj);
                }
            }

            @Override // X.InterfaceC21043117Gg
            public final void s7(String str) {
                IInteractFeedView iInteractFeedView;
                if (str != null && (iInteractFeedView = this.a.LJFF) != null) {
                    iInteractFeedView.LJJLL(str);
                }
            }

            @Override // X.InterfaceC909140Zen
            public final void onSeiUpdated(SeiAppData seiAppData) {
                IInteractFeedView interactFeedViewByVer;
                View viewCompat;
                IInteractFeedView iInteractFeedView;
                IInteractFeedView iInteractFeedView2;
                IInteractFeedView iInteractFeedView3;
                final C908800ZeF c908800ZeF = this.a;
                c908800ZeF.getClass();
                int iLJIILIIL = seiAppData.LJIILIIL();
                int iLJIIIIZZ = seiAppData.LJIIIIZZ();
                int iLJIIL = seiAppData.LJIIL();
                if (c908800ZeF.LJII == iLJIILIIL && c908800ZeF.LJIIIIZZ == iLJIIIIZZ) {
                    if (c908800ZeF.LJIIIZ != iLJIIL) {
                        IInteractFeedView iInteractFeedView4 = c908800ZeF.LJFF;
                        if (iInteractFeedView4 != null) {
                            iInteractFeedView4.LLLLLLL(iLJIILIIL, iLJIIL);
                        }
                        c908800ZeF.LJIIIZ = iLJIIL;
                    }
                } else {
                    c908800ZeF.LIZ();
                    ILiveService liveService = TTLiveService.getLiveService();
                    if (liveService != null) {
                        interactFeedViewByVer = liveService.getInteractFeedViewByVer(c908800ZeF.LIZ.getContext(), seiAppData, c908800ZeF.LIZIZ, c908800ZeF.LJIILLIIL);
                    } else {
                        interactFeedViewByVer = null;
                    }
                    c908800ZeF.LJFF = interactFeedViewByVer;
                    MessageHub messageHub = c908800ZeF.LIZJ;
                    if (messageHub != null && interactFeedViewByVer != null) {
                        interactFeedViewByVer.L0(messageHub);
                    }
                    IInteractFeedView iInteractFeedView5 = c908800ZeF.LJFF;
                    if (iInteractFeedView5 != null && (viewCompat = iInteractFeedView5.getViewCompat()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c908800ZeF.LIZ);
                        c908800ZeF.LIZ.setVisibility(0);
                        c908800ZeF.LIZ.addView(viewCompat);
                        IInteractFeedView iInteractFeedView6 = c908800ZeF.LJFF;
                        if (iInteractFeedView6 != null) {
                            if (c908800ZeF.LJIILJJIL) {
                                iInteractFeedView6.LIZIZ();
                            } else {
                                iInteractFeedView6.onViewHolderUnSelected();
                            }
                        }
                        IInteractFeedView iInteractFeedView7 = c908800ZeF.LJFF;
                        if (iInteractFeedView7 != null) {
                            iInteractFeedView7.setLivePlayerView(c908800ZeF.LIZLLL);
                        }
                        IInteractFeedView iInteractFeedView8 = c908800ZeF.LJFF;
                        if (iInteractFeedView8 != null) {
                            iInteractFeedView8.A0(c908800ZeF.LJIIL, c908800ZeF.LJIILIIL);
                        }
                        Room room = c908800ZeF.LJI;
                        if (room != null && (iInteractFeedView3 = c908800ZeF.LJFF) != null) {
                            iInteractFeedView3.updateRoom(room);
                        }
                        String str = c908800ZeF.LJIIJ;
                        if (str != null && (iInteractFeedView2 = c908800ZeF.LJFF) != null) {
                            iInteractFeedView2.LJIILJJIL(str);
                        }
                        SeiAppData seiAppData2 = c908800ZeF.LJIIJJI;
                        if (seiAppData2 != null && (iInteractFeedView = c908800ZeF.LJFF) != null) {
                            iInteractFeedView.onSeiUpdated(seiAppData2);
                        }
                        TimonTransmit.android_view_View_post(c908800ZeF.LIZ, new Runnable() { // from class: X.0ZeI
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c908800ZeF.LIZ.requestLayout();
                            }
                        });
                    }
                    c908800ZeF.LJII = iLJIILIIL;
                    c908800ZeF.LJIIIIZZ = iLJIIIIZZ;
                    c908800ZeF.LJIIIZ = iLJIIL;
                }
                C908800ZeF c908800ZeF2 = this.a;
                c908800ZeF2.LJIIJJI = seiAppData;
                IInteractFeedView iInteractFeedView9 = c908800ZeF2.LJFF;
                if (iInteractFeedView9 != null) {
                    iInteractFeedView9.onSeiUpdated(seiAppData);
                }
            }
        };
    }
}
