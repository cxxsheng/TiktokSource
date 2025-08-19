package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lVD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1364480lVD extends AbstractC1363300lTJ implements InterfaceC2199061AvF {
    public final ViewStub e;
    public SmartImageView f;
    public SmartImageView g;
    public final ArrayList<String> h;
    public HandlerThreadC1364540lVJ i;
    public C1364490lVE j;

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.AbstractC1363300lTJ
    public final void LJIJJ() {
        InterfaceC2193541AmL interfaceC2193541AmL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        if (LJIILL() && (interfaceC2193541AmL = this.a) != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL.LJIJ(this);
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
        HandlerThreadC1364540lVJ handlerThreadC1364540lVJ = this.i;
        if (handlerThreadC1364540lVJ != null) {
            handlerThreadC1364540lVJ.b = true;
            if (!ThreadMethodProxy.isAlive(handlerThreadC1364540lVJ)) {
                ThreadMethodProxy.start(handlerThreadC1364540lVJ);
            } else {
                handlerThreadC1364540lVJ.LIZLLL();
            }
        }
    }

    @Override // X.AbstractC1363300lTJ
    public final ViewGroup LJIJI() {
        View viewInflate = this.e.inflate();
        viewInflate.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewInflate.getResources(), R.color.__res_0x7f0612d5));
        this.f = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tj__res_0x7f0a80b9);
        this.g = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tj__res_0x7f0a80ba);
        this.j = new C1364490lVE(this);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewInflate;
    }

    @Override // X.AbstractC1363300lTJ
    public final void LJIJJLI() {
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        if (LJIILL()) {
            InterfaceC2193541AmL interfaceC2193541AmL = this.a;
            if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null) {
                abstractC2194381AnhLJLLLL.LJIJ(this);
            }
            HandlerThreadC1364540lVJ handlerThreadC1364540lVJ = this.i;
            if (handlerThreadC1364540lVJ == null || !ThreadMethodProxy.isAlive(handlerThreadC1364540lVJ)) {
                HandlerThreadC1364540lVJ handlerThreadC1364540lVJ2 = new HandlerThreadC1364540lVJ();
                this.i = handlerThreadC1364540lVJ2;
                C1364490lVE c1364490lVE = this.j;
                if (c1364490lVE != null) {
                    handlerThreadC1364540lVJ2.d = c1364490lVE;
                }
            }
        }
    }

    @Override // X.AbstractC1363300lTJ, X.InterfaceC1384620m1h
    public final void onDetach() {
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        hide();
        if (LJIILL()) {
            InterfaceC2193541AmL interfaceC2193541AmL = this.a;
            if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null) {
                abstractC2194381AnhLJLLLL.LJII(this);
            }
            HandlerThreadC1364540lVJ handlerThreadC1364540lVJ = this.i;
            if (handlerThreadC1364540lVJ != null) {
                handlerThreadC1364540lVJ.quit();
            }
            this.i = null;
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    public C1364480lVD(ViewStub mVsPictures) {
        Intrinsics.checkNotNullParameter(mVsPictures, "mVsPictures");
        this.e = mVsPictures;
        this.h = new ArrayList<>();
    }

    @Override // X.AbstractC1363300lTJ
    public final void LJIJ(C2194521Anv c2194521Anv) {
        ArrayList<String> arrayList;
        this.h.clear();
        HandlerThreadC1364540lVJ handlerThreadC1364540lVJ = this.i;
        if (handlerThreadC1364540lVJ != null) {
            handlerThreadC1364540lVJ.c = 0;
            handlerThreadC1364540lVJ.b = false;
            TransmitHandler transmitHandler = handlerThreadC1364540lVJ.e;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            }
        }
        if (c2194521Anv == null || (arrayList = c2194521Anv.LIZJ()) == null) {
            arrayList = new ArrayList<>();
        }
        if (!arrayList.isEmpty()) {
            this.h.clear();
            this.h.addAll(arrayList);
        }
        C1364490lVE c1364490lVE = this.j;
        if (c1364490lVE != null) {
            int i = HandlerThreadC1364540lVJ.f;
            c1364490lVE.LIZ(C1364520lVH.LIZ(0));
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        PlaybackState playbackStateLIZ;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        InterfaceC2193541AmL interfaceC2193541AmL = this.a;
        if (interfaceC2193541AmL == null || (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) == null || (playbackStateLIZ = abstractC2194381AnhLJLLLL.LIZ()) == null) {
            playbackStateLIZ = PlaybackState.PLAYBACK_STATE_ERROR;
        }
        int i = C1364470lVC.LIZ[playbackStateLIZ.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4 && i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                HandlerThreadC1364540lVJ handlerThreadC1364540lVJ = this.i;
                if (handlerThreadC1364540lVJ != null) {
                    handlerThreadC1364540lVJ.b = true;
                    if (!ThreadMethodProxy.isAlive(handlerThreadC1364540lVJ)) {
                        ThreadMethodProxy.start(handlerThreadC1364540lVJ);
                        return;
                    } else {
                        handlerThreadC1364540lVJ.LIZLLL();
                        return;
                    }
                }
                return;
            }
            HandlerThreadC1364540lVJ handlerThreadC1364540lVJ2 = this.i;
            if (handlerThreadC1364540lVJ2 != null) {
                handlerThreadC1364540lVJ2.LJ(0L, false);
            }
            HandlerThreadC1364540lVJ handlerThreadC1364540lVJ3 = this.i;
            if (handlerThreadC1364540lVJ3 != null) {
                handlerThreadC1364540lVJ3.c = 0;
                handlerThreadC1364540lVJ3.b = false;
                TransmitHandler transmitHandler = handlerThreadC1364540lVJ3.e;
                if (transmitHandler != null) {
                    QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
                    return;
                }
                return;
            }
            return;
        }
        HandlerThreadC1364540lVJ handlerThreadC1364540lVJ4 = this.i;
        if (handlerThreadC1364540lVJ4 != null) {
            handlerThreadC1364540lVJ4.b = false;
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        Long lLJIIIIZZ;
        PlaybackState playbackStateLIZ;
        Long lLJIIIIZZ2;
        Intrinsics.checkNotNullParameter(seekState, "seekState");
        InterfaceC2193541AmL interfaceC2193541AmL = this.a;
        if (interfaceC2193541AmL != null) {
            abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL();
        } else {
            abstractC2194381AnhLJLLLL = null;
        }
        long jLongValue = 0;
        if (C1364470lVC.LIZIZ[seekState.ordinal()] == 1) {
            if (abstractC2194381AnhLJLLLL == null || (playbackStateLIZ = abstractC2194381AnhLJLLLL.LIZ()) == null) {
                playbackStateLIZ = PlaybackState.PLAYBACK_STATE_ERROR;
            }
            HandlerThreadC1364540lVJ handlerThreadC1364540lVJ = this.i;
            if (handlerThreadC1364540lVJ != null) {
                if (abstractC2194381AnhLJLLLL != null && (lLJIIIIZZ2 = abstractC2194381AnhLJLLLL.LJIIIIZZ()) != null) {
                    jLongValue = lLJIIIIZZ2.longValue();
                }
                handlerThreadC1364540lVJ.LJ(jLongValue, playbackStateLIZ.isPlayingState());
                return;
            }
            return;
        }
        HandlerThreadC1364540lVJ handlerThreadC1364540lVJ2 = this.i;
        if (handlerThreadC1364540lVJ2 == null) {
            return;
        }
        if (abstractC2194381AnhLJLLLL != null && (lLJIIIIZZ = abstractC2194381AnhLJLLLL.LJIIIIZZ()) != null) {
            jLongValue = lLJIIIIZZ.longValue();
        }
        handlerThreadC1364540lVJ2.LJ(jLongValue, false);
    }

    @Override // X.AbstractC1363300lTJ
    public final void LJIIZILJ(C2194521Anv c2194521Anv) {
        ArrayList<String> arrayList;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        Long lLJIIIIZZ;
        this.h.clear();
        HandlerThreadC1364540lVJ handlerThreadC1364540lVJ = this.i;
        if (handlerThreadC1364540lVJ != null) {
            handlerThreadC1364540lVJ.c = 0;
            handlerThreadC1364540lVJ.b = false;
            TransmitHandler transmitHandler = handlerThreadC1364540lVJ.e;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            }
        }
        if (c2194521Anv == null || (arrayList = c2194521Anv.LIZJ()) == null) {
            arrayList = new ArrayList<>();
        }
        if (!arrayList.isEmpty()) {
            this.h.clear();
            this.h.addAll(arrayList);
        }
        InterfaceC2193541AmL interfaceC2193541AmL = this.a;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null) {
            PlaybackState playbackStateLIZ = abstractC2194381AnhLJLLLL.LIZ();
            if (playbackStateLIZ != null && playbackStateLIZ.isPlayingState()) {
                HandlerThreadC1364540lVJ handlerThreadC1364540lVJ2 = this.i;
                if (handlerThreadC1364540lVJ2 != null) {
                    handlerThreadC1364540lVJ2.b = true;
                    if (!ThreadMethodProxy.isAlive(handlerThreadC1364540lVJ2)) {
                        ThreadMethodProxy.start(handlerThreadC1364540lVJ2);
                    } else {
                        handlerThreadC1364540lVJ2.LIZLLL();
                    }
                }
                Long lLJIIIIZZ2 = abstractC2194381AnhLJLLLL.LJIIIIZZ();
                if (lLJIIIIZZ2 != null) {
                    long jLongValue = lLJIIIIZZ2.longValue();
                    HandlerThreadC1364540lVJ handlerThreadC1364540lVJ3 = this.i;
                    if (handlerThreadC1364540lVJ3 != null) {
                        handlerThreadC1364540lVJ3.LJ(jLongValue, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (abstractC2194381AnhLJLLLL.LIZ() != PlaybackState.PLAYBACK_STATE_PAUSED || (lLJIIIIZZ = abstractC2194381AnhLJLLLL.LJIIIIZZ()) == null) {
                return;
            }
            long jLongValue2 = lLJIIIIZZ.longValue();
            HandlerThreadC1364540lVJ handlerThreadC1364540lVJ4 = this.i;
            if (handlerThreadC1364540lVJ4 == null) {
                return;
            }
            handlerThreadC1364540lVJ4.LJ(jLongValue2, false);
        }
    }

    public final void LJIL(SmartImageView smartImageView, int i) {
        if (this.h.isEmpty()) {
            return;
        }
        ArrayList<String> arrayList = this.h;
        String str = arrayList.get(i % arrayList.size());
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        String str2 = str;
        if (Intrinsics.areEqual(smartImageView.getTag(R.id.zyi), str2)) {
            return;
        }
        smartImageView.setTag(R.id.zyi, str2);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str2);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
    }
}
