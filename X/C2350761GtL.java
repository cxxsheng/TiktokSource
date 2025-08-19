package X;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GtL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350761GtL extends AbstractC15876063j {
    public final boolean a;
    public final boolean b;
    public TTVideoEngine c;
    public InterfaceC2350821GtR d;
    public InterfaceC2350791GtO e;
    public ILivePlayerClient f;
    public C1588680rKp g;
    public boolean h;
    public final ArrayList<InterfaceC1590880rON> i = new ArrayList<>();

    @Override // X.InterfaceC1588630rKk
    public final C1588680rKp getPlaying() {
        return this.g;
    }

    @Override // X.InterfaceC1588630rKk
    public final boolean isPlaying() {
        if (this.g != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1588630rKk
    public final void RQ0() {
        C1588680rKp c1588680rKp = this.g;
        if (c1588680rKp == null) {
            return;
        }
        this.g = null;
        al1(c1588680rKp);
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            tTVideoEngine.stop();
            ILivePlayerClient iLivePlayerClient = this.f;
            if (iLivePlayerClient != null) {
                iLivePlayerClient.setPlayerVolume(1.0f);
                return;
            }
            return;
        }
        InterfaceC2350791GtO interfaceC2350791GtO = this.e;
        if (interfaceC2350791GtO == null) {
            return;
        }
        interfaceC2350791GtO.stop();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.i.clear();
        this.g = null;
        this.h = false;
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            tTVideoEngine.stop();
            tTVideoEngine.release();
            this.c = null;
        }
        InterfaceC2350791GtO interfaceC2350791GtO = this.e;
        if (interfaceC2350791GtO != null) {
            interfaceC2350791GtO.stop();
            interfaceC2350791GtO.release();
            this.e = null;
        }
        ILivePlayerClient iLivePlayerClient = this.f;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.setPlayerVolume(1.0f);
            this.f = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1GtM] */
    public final void Yk1() {
        InterfaceC2350821GtR interfaceC2350821GtR;
        if (this.a && !this.b) {
            if (this.e == null && (interfaceC2350821GtR = this.d) != null) {
                this.e = interfaceC2350821GtR.createPlayer();
                ?? r1 = new AbstractC2350811GtQ() { // from class: X.1GtM
                    @Override // X.C0P8X
                    public final void onCompletion() {
                        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                        final C2350761GtL c2350761GtL = this.LIZ;
                        schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0rZ5
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C2350761GtL c2350761GtL2 = c2350761GtL;
                                C1588680rKp c1588680rKp = c2350761GtL2.g;
                                c2350761GtL2.g = null;
                                if (c1588680rKp != null) {
                                    Iterator<InterfaceC1590880rON> it = c2350761GtL2.i.iterator();
                                    while (it.hasNext()) {
                                        it.next().LIZJ(c1588680rKp);
                                    }
                                }
                            }
                        });
                    }

                    @Override // X.C0P8X
                    public final void onPrepared() {
                        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                        final C2350761GtL c2350761GtL = this.LIZ;
                        schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.1GtP
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC2350791GtO interfaceC2350791GtO = c2350761GtL.e;
                                if (interfaceC2350791GtO != null) {
                                    interfaceC2350791GtO.start();
                                }
                            }
                        });
                    }

                    @Override // X.C0P8X
                    public final void onError(Exception e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                        final C2350761GtL c2350761GtL = this.LIZ;
                        schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.1GtN
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC2350791GtO interfaceC2350791GtO = c2350761GtL.e;
                                if (interfaceC2350791GtO != null) {
                                    interfaceC2350791GtO.stop();
                                }
                                C2350761GtL c2350761GtL2 = c2350761GtL;
                                C1588680rKp c1588680rKp = c2350761GtL2.g;
                                c2350761GtL2.g = null;
                                c2350761GtL2.al1(c1588680rKp);
                            }
                        });
                    }
                };
                InterfaceC2350791GtO interfaceC2350791GtO = this.e;
                if (interfaceC2350791GtO != 0) {
                    interfaceC2350791GtO.LIZ(r1);
                }
                InterfaceC2350821GtR interfaceC2350821GtR2 = this.d;
                if (interfaceC2350821GtR2 != null) {
                    interfaceC2350821GtR2.LIZ();
                }
                this.c = null;
                return;
            }
            return;
        }
        if (this.c != null && new SettingKey<Boolean>() { // from class: X.080v
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return;
        }
        TTVideoEngine tTVideoEngine = this.c;
        if (tTVideoEngine != null) {
            tTVideoEngine.stop();
            tTVideoEngine.release();
            this.c = null;
        }
        TTVideoEngine tTVideoEngine2 = new TTVideoEngine(C442650HHg.LIZ(), 0);
        this.c = tTVideoEngine2;
        tTVideoEngine2.setListener(new C1795570wiW() { // from class: X.1GtJ
            @Override // X.C1795570wiW, com.ss.ttvideoengine.VideoEngineListener
            public final void onCompletion(TTVideoEngine engine) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                ILivePlayerClient iLivePlayerClient = this.a.f;
                if (iLivePlayerClient != null) {
                    iLivePlayerClient.setPlayerVolume(1.0f);
                }
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                final C2350761GtL c2350761GtL = this.a;
                schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0rZ4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2350761GtL c2350761GtL2 = c2350761GtL;
                        C1588680rKp c1588680rKp = c2350761GtL2.g;
                        c2350761GtL2.g = null;
                        if (c1588680rKp != null) {
                            Iterator<InterfaceC1590880rON> it = c2350761GtL2.i.iterator();
                            while (it.hasNext()) {
                                it.next().LIZJ(c1588680rKp);
                            }
                        }
                    }
                });
            }

            @Override // X.C1795570wiW, com.ss.ttvideoengine.VideoEngineListener
            public final void onError(Error error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                final C2350761GtL c2350761GtL = this.a;
                schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.1GtK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2350761GtL c2350761GtL2 = c2350761GtL;
                        C1588680rKp c1588680rKp = c2350761GtL2.g;
                        c2350761GtL2.g = null;
                        c2350761GtL2.al1(c1588680rKp);
                    }
                });
            }
        });
        this.e = null;
    }

    @Override // X.InterfaceC1588630rKk
    public final void wg0(InterfaceC2350821GtR liveStream) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        this.d = liveStream;
    }

    @Override // X.InterfaceC1588630rKk
    public final void ge1(InterfaceC1590880rON listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i.remove(listener);
    }

    @Override // X.InterfaceC1588630rKk
    public final void z41(InterfaceC1590880rON listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i.add(listener);
    }

    public final void al1(C1588680rKp c1588680rKp) {
        if (c1588680rKp == null) {
            return;
        }
        Iterator<InterfaceC1590880rON> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().LIZ(c1588680rKp);
        }
    }

    public final void Zk1(Context context) {
        boolean z;
        Object systemService = context.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        boolean z2 = this.h;
        if (!audioManager.isWiredHeadsetOn() && !audioManager.isBluetoothA2dpOn()) {
            z = false;
        } else {
            z = true;
        }
        if (z2 != z) {
            audioManager.setSpeakerphoneOn(this.h);
            this.h = !this.h;
        }
    }

    public C2350761GtL(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    @Override // X.InterfaceC1588630rKk
    public final void EJ0(Context context, C1588670rKo audioInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(audioInfo, "audioInfo");
        Yk1();
        Zk1(context);
        C1588680rKp c1588680rKp = this.g;
        this.g = audioInfo;
        al1(c1588680rKp);
        C1588680rKp c1588680rKp2 = this.g;
        if (c1588680rKp2 != null) {
            Iterator<InterfaceC1590880rON> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(c1588680rKp2);
            }
        }
        TTVideoEngine tTVideoEngine = this.c;
        String str = null;
        if (tTVideoEngine != null) {
            tTVideoEngine.stop();
            C1588680rKp c1588680rKp3 = this.g;
            if (c1588680rKp3 != null) {
                str = c1588680rKp3.LIZ;
            }
            tTVideoEngine.setLocalURL(str);
            if (this.f == null) {
                this.f = LivePlatformPlayerManager.getCurrentClient();
            }
            ILivePlayerClient iLivePlayerClient = this.f;
            if (iLivePlayerClient != null) {
                iLivePlayerClient.setPlayerVolume(0.1f);
            }
            TTVideoEngine tTVideoEngine2 = this.c;
            if (tTVideoEngine2 != null) {
                tTVideoEngine2.setTag("livesdk_video");
                tTVideoEngine2.setSubTag("live_audio_message_play");
                tTVideoEngine2.play();
                return;
            }
            return;
        }
        InterfaceC2350791GtO interfaceC2350791GtO = this.e;
        if (interfaceC2350791GtO == null) {
            return;
        }
        interfaceC2350791GtO.stop();
        C1588680rKp c1588680rKp4 = this.g;
        if (c1588680rKp4 != null) {
            str = c1588680rKp4.LIZ;
        }
        interfaceC2350791GtO.setDataSource(str);
        interfaceC2350791GtO.prepareAsync();
    }

    @Override // X.InterfaceC1588630rKk
    public final void IE(Context context, C1588670rKo audioInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(audioInfo, "audioInfo");
        Yk1();
        Zk1(context);
        C1588680rKp c1588680rKp = this.g;
        this.g = audioInfo;
        al1(c1588680rKp);
        C1588680rKp c1588680rKp2 = this.g;
        if (c1588680rKp2 != null) {
            Iterator<InterfaceC1590880rON> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(c1588680rKp2);
            }
        }
        TTVideoEngine tTVideoEngine = this.c;
        String str = null;
        if (tTVideoEngine != null) {
            tTVideoEngine.stop();
            C1588680rKp c1588680rKp3 = this.g;
            if (c1588680rKp3 != null) {
                str = c1588680rKp3.LIZ;
            }
            tTVideoEngine.setDirectURL(str);
            if (this.f == null) {
                this.f = LivePlatformPlayerManager.getCurrentClient();
            }
            ILivePlayerClient iLivePlayerClient = this.f;
            if (iLivePlayerClient != null) {
                iLivePlayerClient.setPlayerVolume(0.1f);
            }
            TTVideoEngine tTVideoEngine2 = this.c;
            if (tTVideoEngine2 != null) {
                tTVideoEngine2.setTag("livesdk_video");
                tTVideoEngine2.setSubTag("live_audio_message_play");
                tTVideoEngine2.play();
                return;
            }
            return;
        }
        InterfaceC2350791GtO interfaceC2350791GtO = this.e;
        if (interfaceC2350791GtO == null) {
            return;
        }
        interfaceC2350791GtO.stop();
        C1588680rKp c1588680rKp4 = this.g;
        if (c1588680rKp4 != null) {
            str = c1588680rKp4.LIZ;
        }
        interfaceC2350791GtO.setDataSource(str);
        interfaceC2350791GtO.prepareAsync();
    }
}
