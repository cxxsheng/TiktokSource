package X;

import android.view.SurfaceView;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame;
import com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus;
import com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPlayerPreviewMode;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.ss.android.ugc.aweme.shortvideo.payment.NLEPreviewData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0TxI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767730TxI implements InterfaceC1400080mQd, INLEListenerCommon, INLEListenerPlayerStatus, INLEListenerFirstFrame, INLEListenerVideoOutput {
    public final NLEPreviewData a;
    public final ArrayList<InterfaceC767750TxK> b = new ArrayList<>();
    public long c = -1;
    public NLEMediaSessionPublic d;
    public NLEEditor e;

    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
    public final void LLIIIL(int i, long j, float f, String str) {
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus
    public final void onStop() {
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus
    public final void onDestroy() {
        this.b.clear();
    }

    @Override // X.InterfaceC1400080mQd
    public final void play() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        NLEMediaSessionPublic nLEMediaSessionPublic = this.d;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).play();
        }
    }

    @Override // X.InterfaceC1400080mQd
    public final long LIZIZ() {
        long duration;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        NLEMediaSessionPublic nLEMediaSessionPublic = this.d;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            duration = ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).getDuration();
        } else {
            duration = -1;
        }
        return timeUnit.toMillis(duration);
    }

    @Override // X.InterfaceC1400080mQd
    public final long LJ() {
        long currentPosition;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        NLEMediaSessionPublic nLEMediaSessionPublic = this.d;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            currentPosition = ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).getCurrentPosition();
        } else {
            currentPosition = -1;
        }
        return timeUnit.toMillis(currentPosition);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerFirstFrame
    public final void LJIILLIIL() {
        Iterator<InterfaceC767750TxK> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onFirstFrame();
        }
    }

    @Override // X.InterfaceC1400080mQd
    public final boolean isPlaying() {
        NLEPlayerState nLEPlayerStateState;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        NLEMediaSessionPublic nLEMediaSessionPublic = this.d;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            nLEPlayerStateState = ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).state();
        } else {
            nLEPlayerStateState = null;
        }
        if (nLEPlayerStateState == NLEPlayerState.STARTED) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus
    public final void onPause() {
        Iterator<InterfaceC767750TxK> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus
    public final void onPlay() {
        Iterator<InterfaceC767750TxK> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPlay();
        }
    }

    @Override // X.InterfaceC1400080mQd
    public final void pause() {
        NLEMediaSessionPublic nLEMediaSessionPublic;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        if (isPlaying() && (nLEMediaSessionPublic = this.d) != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).pause();
        }
    }

    @Override // X.InterfaceC1400080mQd
    public final void release() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        NLEMediaSessionPublic nLEMediaSessionPublic = this.d;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            NLEPlayerPublic nLEPlayerPublic = (NLEPlayerPublic) iNLEPlayerLJIIIIZZ;
            nLEPlayerPublic.LLILZ();
            nLEPlayerPublic.S0();
            nLEPlayerPublic.destroy();
        }
        NLEEditor nLEEditor = this.e;
        if (nLEEditor != null) {
            nLEEditor.LIZLLL();
        }
    }

    public C767730TxI(NLEPreviewData nLEPreviewData) {
        this.a = nLEPreviewData;
    }

    @Override // X.InterfaceC1400080mQd
    public final void LIZJ(InterfaceC767750TxK l) {
        Intrinsics.checkNotNullParameter(l, "l");
        if (!this.b.contains(l)) {
            this.b.add(l);
        }
    }

    @Override // X.InterfaceC1400080mQd
    public final void LIZLLL(long j) {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        long micros = TimeUnit.MILLISECONDS.toMicros(j);
        NLEMediaSessionPublic nLEMediaSessionPublic = this.d;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).M0(micros, NLESeekFlag.EDITOR_SEEK_FLAG_OnGoing);
        }
    }

    @Override // X.InterfaceC1400080mQd
    public final void seekTo(long j) {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        NLEMediaSessionPublic nLEMediaSessionPublic = this.d;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).M0(TimeUnit.MILLISECONDS.toMicros(j), NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek);
        }
    }

    @Override // X.InterfaceC1400080mQd
    public final void LIZ(final SurfaceView surfaceView) {
        NLEModel nLEModelLJIIIZ;
        String str;
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        NLEModel nLEModelLJIIIZ2 = null;
        NLEMediaSessionPublic nLEMediaSessionPublicLIZ = C756850Tfk.LIZ(new NLEMediaConfig(), surfaceView, null);
        NLEEditor nLEEditor = new NLEEditor();
        this.e = nLEEditor;
        NLEPreviewData nLEPreviewData = this.a;
        if (nLEPreviewData != null && (str = nLEPreviewData.b) != null) {
            nLEEditor.LJIILIIL(str);
        }
        NLEEditor nLEEditor2 = this.e;
        if (nLEEditor2 != null && (nLEModelLJIIIZ = nLEEditor2.LJIIIZ()) != null) {
            C752070TVi.LJIIJ(nLEModelLJIIIZ);
        }
        ((C1114540f05) nLEMediaSessionPublicLIZ.LJFF()).LJIIL(true);
        NLEEditor nLEEditor3 = this.e;
        if (nLEEditor3 != null) {
            nLEModelLJIIIZ2 = nLEEditor3.LJIIIZ();
        }
        nLEMediaSessionPublicLIZ.LJIIIZ(nLEModelLJIIIZ2);
        ((NLEPlayerPublic) nLEMediaSessionPublicLIZ.LJIIIIZZ()).prepare();
        ((C1114520f03) nLEMediaSessionPublicLIZ.LJI()).LJJZ(NLEPlayerPreviewMode.FILL);
        ((NLEPlayerPublic) nLEMediaSessionPublicLIZ.LJIIIIZZ()).LJIILL = this;
        ((NLEPlayerPublic) nLEMediaSessionPublicLIZ.LJIIIIZZ()).X0(this);
        ((NLEPlayerPublic) nLEMediaSessionPublicLIZ.LJIIIIZZ()).W0(this);
        ((NLEPlayerPublic) nLEMediaSessionPublicLIZ.LJIIIIZZ()).LLFII(this);
        this.d = nLEMediaSessionPublicLIZ;
        TimonTransmit.android_view_View_post(surfaceView, new Runnable() { // from class: X.0TxJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C767730TxI c767730TxI = this.a;
                surfaceView.getWidth();
                c767730TxI.getClass();
                C767730TxI c767730TxI2 = this.a;
                surfaceView.getHeight();
                c767730TxI2.getClass();
            }
        });
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerVideoOutput
    public final void LLLILZLLLI(int i, long j) {
        long millis = TimeUnit.MICROSECONDS.toMillis(j);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.c > 500) {
            Iterator<InterfaceC767750TxK> it = this.b.iterator();
            while (it.hasNext()) {
                InterfaceC767750TxK next = it.next();
                LIZIZ();
                next.LLILZIL(millis);
            }
            this.c = jCurrentTimeMillis;
        }
    }
}
