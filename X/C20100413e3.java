package X;

import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.player.sdk.audio.SimAudioFocusManager;
import com.ss.android.ugc.aweme.player.sdk.windowfocus.IWindowFocusTransmitter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13e3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20100413e3 {
    public String LIZ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJIIIIZZ;
    public final TransmitHandler LJIIL;
    public InterfaceC20076313aA LJIILIIL;
    public float LIZIZ = -1.0f;
    public float LIZJ = -1.0f;
    public float LJI = 1.0f;
    public final SimAudioFocusManager LJII = SimAudioFocusManager.LJIIJ.getValue();
    public final C20100313e2 LJIIIZ = new InterfaceC20167513os() { // from class: X.13e2
        @Override // X.InterfaceC20167513os
        public final void LIZ(boolean z, boolean z2) {
            String str;
            C20072813Zb c20072813ZbLIZJ;
            C20072813Zb c20072813ZbLIZJ2;
            C20072813Zb c20072813ZbLIZJ3;
            String str2;
            C20072813Zb c20072813ZbLIZJ4;
            float playerVolume = -1.0f;
            C20072813Zb c20072813ZbLIZJ5 = null;
            if (z) {
                C20100413e3 c20100413e3 = this.LIZ;
                c20100413e3.LJIIIIZZ = true;
                if (c20100413e3.LJ && Config.getInstance().getAutoAudioFocus() && !c20100413e3.LIZLLL && c20100413e3.LJFF && c20100413e3.LIZIZ > 0.0f) {
                    InterfaceC20076313aA interfaceC20076313aA = c20100413e3.LJIILIIL;
                    if (interfaceC20076313aA != null && (c20072813ZbLIZJ3 = interfaceC20076313aA.LIZJ()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("doOnAudioFocusGain: setVolumeToLastVolume -> ");
                        sb.append(c20100413e3.LIZIZ);
                        SimRadar.keyScan("PlaySessionAudioFocusHelper", StringBuilderCache.release(sb), new Object[0]);
                        InterfaceC20076313aA interfaceC20076313aA2 = c20100413e3.LJIILIIL;
                        if (interfaceC20076313aA2 != null && (c20072813ZbLIZJ4 = interfaceC20076313aA2.LIZJ()) != null) {
                            str2 = (String) c20072813ZbLIZJ4.LIZIZ(null, C20070513Ye.e);
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.equals(str2, c20100413e3.LIZ) || !PlayerSettingCenter.isFixAudioGainVolumeErr().booleanValue()) {
                            float f = c20100413e3.LIZIZ;
                            c20072813ZbLIZJ3.LJJ(f, f);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(c20100413e3);
                        sb2.append(" doOnAudioFocusGain setVolume ");
                        sb2.append(c20100413e3.LIZIZ);
                        StringBuilderCache.release(sb2);
                    }
                    c20100413e3.LIZJ = -1.0f;
                    c20100413e3.LIZIZ = -1.0f;
                    c20100413e3.LIZ = null;
                    return;
                }
                return;
            }
            C20100413e3 c20100413e32 = this.LIZ;
            c20100413e32.LJIIIIZZ = false;
            if (!c20100413e32.LJ || !Config.getInstance().getAutoAudioFocus() || c20100413e32.LIZLLL || !c20100413e32.LJFF || c20100413e32.LIZJ >= 0.0f) {
                return;
            }
            InterfaceC20076313aA interfaceC20076313aA3 = c20100413e32.LJIILIIL;
            if (interfaceC20076313aA3 != null && (c20072813ZbLIZJ2 = interfaceC20076313aA3.LIZJ()) != null) {
                playerVolume = c20072813ZbLIZJ2.LJFF.getPlayerVolume();
            }
            c20100413e32.LIZIZ = playerVolume;
            if (playerVolume <= 0.0f) {
                return;
            }
            if (z2 && PlayerSettingCenter.INSTANCE.getDoNotDownVolumeOnAudioFocusLossBySelfCompete()) {
                return;
            }
            InterfaceC20076313aA interfaceC20076313aA4 = c20100413e32.LJIILIIL;
            if (interfaceC20076313aA4 != null && (c20072813ZbLIZJ = interfaceC20076313aA4.LIZJ()) != null) {
                str = (String) c20072813ZbLIZJ.LIZIZ(null, C20070513Ye.e);
            } else {
                str = null;
            }
            c20100413e32.LIZ = str;
            InterfaceC20076313aA interfaceC20076313aA5 = c20100413e32.LJIILIIL;
            if (interfaceC20076313aA5 != null) {
                c20072813ZbLIZJ5 = interfaceC20076313aA5.LIZJ();
            }
            float f2 = c20100413e32.LJI;
            if (f2 < 0.0f || c20072813ZbLIZJ5 == null) {
                return;
            }
            c20100413e32.LIZJ = c20100413e32.LIZIZ * f2;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("doOnAudioFocusLoss: setVolume from ");
            sb3.append(c20100413e32.LIZIZ);
            sb3.append(" to ");
            sb3.append(c20100413e32.LIZJ);
            SimRadar.keyScan("PlaySessionAudioFocusHelper", StringBuilderCache.release(sb3), new Object[0]);
            float f3 = c20100413e32.LIZJ;
            c20072813ZbLIZJ5.LJJ(f3, f3);
        }
    };
    public final C20101213eB LJIIJ = new InterfaceC1140870fgY() { // from class: X.13eB
        @Override // X.InterfaceC1140870fgY
        public final void onWindowFocusChanged(boolean z) {
            C20072813Zb c20072813ZbLIZJ;
            InterfaceC20076313aA interfaceC20076313aA = this.LIZ.LJIILIIL;
            if (interfaceC20076313aA != null) {
                c20072813ZbLIZJ = interfaceC20076313aA.LIZJ();
            } else {
                c20072813ZbLIZJ = null;
            }
            if (z && c20072813ZbLIZJ != null) {
                if (c20072813ZbLIZJ.LJFF.isPlaying() || c20072813ZbLIZJ.LJII()) {
                    this.LIZ.LIZJ();
                }
            }
        }
    };
    public final WeakReference<InterfaceC1140870fgY> LJIIJJI = new WeakReference<>(this.LJIIJ);

    public final void LIZJ() {
        if (!this.LJ || !Config.getInstance().getAutoAudioFocus() || this.LIZLLL || this.LJIIIIZZ) {
            return;
        }
        SimAudioFocusManager simAudioFocusManager = this.LJII;
        Intrinsics.checkNotNull(simAudioFocusManager);
        simAudioFocusManager.LIZIZ(this, this.LJIIIZ, this.LJIIL);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.13e2] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.13eB] */
    public C20100413e3() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlaySessionAudioFocusHelper_<init>_handler");
        this.LJIIL = transmitHandler;
    }

    public final void LIZ() {
        if (this.LJ && Config.getInstance().getAutoAudioFocus() && !this.LIZLLL) {
            SimAudioFocusManager simAudioFocusManager = this.LJII;
            Intrinsics.checkNotNull(simAudioFocusManager);
            C20100313e2 c20100313e2 = this.LJIIIZ;
            TransmitHandler transmitHandler = this.LJIIL;
            simAudioFocusManager.getClass();
            simAudioFocusManager.LJFF();
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            messageObtain.obj = new C20167113oo(2, this, c20100313e2, transmitHandler);
            HandlerC20166913om handlerC20166913om = simAudioFocusManager.LIZ;
            Intrinsics.checkNotNull(handlerC20166913om);
            handlerC20166913om.sendMessage(messageObtain);
            this.LJIIIIZZ = false;
            this.LIZJ = -1.0f;
            this.LIZIZ = -1.0f;
            this.LIZ = null;
        }
    }

    public final void LIZIZ(InterfaceC20076313aA playSessionManager) {
        IWindowFocusTransmitter iWindowFocusTransmitter;
        Intrinsics.checkNotNullParameter(playSessionManager, "playSessionManager");
        if (this.LJIILIIL == null) {
            this.LJIILIIL = playSessionManager;
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            this.LJ = playerSettingCenter.getENABLE_AUDIO_FOCUS_WHEN_PLAY();
            this.LJFF = playerSettingCenter.getDownVolumeOnAudioFocusLoss();
            this.LJI = playerSettingCenter.getDownVolumePercentOnAudioFocusLoss();
            if (this.LJ && (iWindowFocusTransmitter = C20101413eD.LIZ) != null) {
                iWindowFocusTransmitter.addWindowFocusListener(this.LJIIJJI);
            }
        }
    }
}
