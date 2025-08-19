package X;

import android.os.Looper;
import android.os.Message;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DQG, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DQG extends C1DQL {
    public C1DQH LJIILL;
    public C1DQI LJIILLIIL;
    public Toast LJIIZILJ;

    @Override // X.C1DQL, X.InterfaceC2199501Avx
    public final void LJJI() {
        this.LIZJ.LIZLLL(new InterfaceC20285014Ir() { // from class: X.1DQV
            @Override // X.InterfaceC20285014Ir
            public final void LIZ(int i) {
                C1DQG c1dqg = this.LIZ;
                C1DQU c1dqu = c1dqg.LIZ;
                if (c1dqu != null) {
                    c1dqu.Ex(c1dqg.LJII, 0L);
                }
            }
        });
    }

    @Override // X.C1DQL, X.InterfaceC2199501Avx
    public final void onDestroy() {
        super.onDestroy();
        C1DQH c1dqh = this.LJIILL;
        if (c1dqh != null) {
            QmiHandler.removeCallbacksAndMessages2(c1dqh, null);
            c1dqh.sendEmptyMessage(0);
        }
        C1DQ3 c1dq3 = this.LIZJ;
        c1dq3.LIZ(null);
        c1dq3.LJIIIIZZ();
        c1dq3.LIZLLL(null);
    }

    @Override // X.C1DQL
    public final void LJ() {
        C1DQK c1dqk = this.LJIIIZ;
        if (c1dqk != null) {
            c1dqk.cancel();
        }
        if (this.LJIILL == null) {
            C1DQ3 c1dq3 = this.LIZJ;
            if (c1dq3 != null) {
                c1dq3.pause();
                return;
            }
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        C1DQH c1dqh = this.LJIILL;
        if (c1dqh != null) {
            c1dqh.sendMessage(messageObtain);
        }
    }

    public C1DQG(C2199721AwJ iDownloadPlayView) {
        Intrinsics.checkNotNullParameter(iDownloadPlayView, "iDownloadPlayView");
        this.LIZ = iDownloadPlayView;
        this.LIZJ = new C1DQ3(null);
        this.LIZLLL = new C1DRO(true, true, true, "video_record_page");
        LJJI();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    @Override // X.C1DQL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r4, final android.content.Context r5) {
        /*
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r2 = 0
            if (r4 == 0) goto L1e
            boolean r0 = r4.isPlayUrlValid()
            if (r0 != 0) goto L1e
            r0 = 2131845175(0x7f116037, float:1.9323764E38)
            java.lang.String r1 = r5.getString(r0)
            com.ss.android.ugc.aweme.music.util.IAVMusicDownloadPlayHelper$showToast$1 r0 = new com.ss.android.ugc.aweme.music.util.IAVMusicDownloadPlayHelper$showToast$1
            r0.<init>()
            X.C02SC.LIZ(r0)
            return r2
        L1e:
            com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService r0 = com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt.LIZ()
            com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig r0 = r0.LJIIIZ()
            boolean r0 = r0.LJI()
            if (r0 == 0) goto L5e
            if (r4 == 0) goto L61
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel$MusicType r1 = r4.getMusicType()
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel$MusicType r0 = com.ss.android.ugc.aweme.music.new_model.MusicBuzModel.MusicType.BAIDU
            if (r1 == r0) goto L40
        L36:
            com.ss.android.ugc.aweme.music.model.Music r0 = r4.getMusic()
            int r0 = r0.getMusicStatus()
            if (r0 != 0) goto L61
        L40:
            com.ss.android.ugc.aweme.music.model.Music r0 = r4.getMusic()
            java.lang.String r1 = r0.getOfflineDesc()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L55
            r0 = 2131845162(0x7f11602a, float:1.9323737E38)
            java.lang.String r1 = r5.getString(r0)
        L55:
            com.ss.android.ugc.aweme.music.util.IAVMusicDownloadPlayHelper$showToast$1 r0 = new com.ss.android.ugc.aweme.music.util.IAVMusicDownloadPlayHelper$showToast$1
            r0.<init>()
            X.C02SC.LIZ(r0)
            return r2
        L5e:
            if (r4 == 0) goto L61
            goto L36
        L61:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DQG.LIZ(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel, android.content.Context):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1DQI, java.lang.Thread] */
    @Override // X.C1DQL, X.InterfaceC2199501Avx
    public final void LJJIII(int i, MusicBuzModel musicBuzModel, boolean z) {
        final C1DQJ c1dqj = new C1DQJ(i, musicBuzModel);
        if (this.LJIILLIIL == null) {
            ?? r0 = new TransmitThread() { // from class: X.1DQI
                public CallbackRunnable _d_p;

                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay((IContextGetter) this);
                        LIZLLL();
                    } finally {
                        StackCarrier.restore((IContextGetter) this);
                    }
                }

                public final void LIZLLL() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
                    C1DQG c1dqg = this.u;
                    Looper looperMyLooper = Looper.myLooper();
                    if (looperMyLooper == null) {
                        looperMyLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                    }
                    final C1DQG c1dqg2 = this.u;
                    TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper) { // from class: X.1DQH
                        @Override // android.os.Handler
                        public final void handleMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                LJI(message);
                            } finally {
                                StackCarrier.restore();
                            }
                        }

                        public final void LJI(Message msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            int i2 = msg.what;
                            if (i2 == 0) {
                                Looper looperMyLooper2 = Looper.myLooper();
                                if (looperMyLooper2 != null) {
                                    ThreadMethodProxy.quit(looperMyLooper2);
                                }
                                C1DQ3 c1dq3 = c1dqg2.LIZJ;
                                if (c1dq3 != null) {
                                    c1dq3.release();
                                }
                                c1dqg2.LJIILLIIL = null;
                                return;
                            }
                            if (i2 == 2) {
                                C1DQ3 c1dq32 = c1dqg2.LIZJ;
                                if (c1dq32 == null) {
                                    return;
                                }
                                c1dq32.pause();
                                return;
                            }
                            if (i2 != 1) {
                                return;
                            }
                            Object obj = msg.obj;
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.util.PlayMusicInfo");
                            C1DQJ c1dqj2 = (C1DQJ) obj;
                            MusicBuzModel musicBuzModel2 = c1dqj2.LIZ;
                            super/*X.1DQL*/.LJJIII(c1dqj2.LIZIZ, musicBuzModel2, c1dqj2.LIZJ);
                        }
                    };
                    QmiHandler.setName2(transmitHandler, "IAVMusicDownloadPlayHelper$play$1_com_ss_android_ugc_aweme_music_util_IAVMusicDownloadPlayHelper$play$1_fork_by_async_run");
                    c1dqg.LJIILL = (C1DQH) transmitHandler;
                    C1DQG c1dqg3 = this.u;
                    C1DQJ c1dqj2 = c1dqj;
                    super/*X.1DQL*/.LJJIII(c1dqj2.LIZIZ, c1dqj2.LIZ, c1dqj2.LIZJ);
                    Looper.loop();
                }
            };
            ThreadMethodProxy.start(r0);
            this.LJIILLIIL = r0;
        } else {
            if (this.LJIILL == null) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = c1dqj;
            C1DQH c1dqh = this.LJIILL;
            if (c1dqh == null) {
                return;
            }
            c1dqh.sendMessage(messageObtain);
        }
    }
}
