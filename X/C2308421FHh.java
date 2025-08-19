package X;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import bytedance.io.BdMediaFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FHh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2308421FHh implements InterfaceC2312071FVi {
    public final Context LIZ;
    public final MediaPlayer LIZIZ;
    public final C2308591FHy LIZJ;
    public InterfaceC2308531FHs LIZLLL;
    public final PthreadHandlerThreadV2 LJ;
    public final TransmitHandler LJFF;
    public final HandlerC2308431FHi LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    @Override // X.InterfaceC2312071FVi
    public final boolean isPrepared() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC2312071FVi
    public final void pause() {
        Message messageObtain = Message.obtain(this.LJI);
        messageObtain.what = 2;
        messageObtain.sendToTarget();
    }

    @Override // X.InterfaceC2312071FVi
    public final void release() {
        Message messageObtain = Message.obtain(this.LJI);
        messageObtain.what = 4;
        messageObtain.sendToTarget();
    }

    @Override // X.InterfaceC2312071FVi
    public final void stop() {
        Message messageObtain = Message.obtain(this.LJI);
        messageObtain.what = 3;
        messageObtain.sendToTarget();
    }

    @Override // X.InterfaceC2312071FVi
    public final void LIZIZ() {
        Message messageObtain = Message.obtain(this.LJI);
        messageObtain.what = 7;
        messageObtain.obj = Boolean.TRUE;
        messageObtain.sendToTarget();
    }

    @Override // X.InterfaceC2312071FVi
    public final int LIZJ() {
        C2308591FHy c2308591FHy = this.LIZJ;
        if (c2308591FHy.LIZ == 1) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int i = (int) (jElapsedRealtime - c2308591FHy.LIZJ);
            if (i >= 0) {
                c2308591FHy.LIZIZ += i;
            }
            c2308591FHy.LIZJ = jElapsedRealtime;
        }
        return c2308591FHy.LIZIZ;
    }

    @Override // X.InterfaceC2312071FVi
    public final void LIZLLL() {
        Message messageObtain = Message.obtain(this.LJI);
        messageObtain.what = 6;
        messageObtain.obj = 0;
        messageObtain.sendToTarget();
    }

    @Override // X.InterfaceC2312071FVi
    public final int getVideoHeight() {
        try {
            return this.LIZIZ.getVideoHeight();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.med4.pre2.in.mai.vid29", "gvihe", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // X.InterfaceC2312071FVi
    public final int getVideoWidth() {
        try {
            return this.LIZIZ.getVideoWidth();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.med4.pre2.in.mai.vid29", "gviwid1", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // X.InterfaceC2312071FVi
    public final boolean isPlaying() {
        try {
            return this.LIZIZ.isPlaying();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.med4.pre2.in.mai.vid29", "ispla2", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.InterfaceC2312071FVi
    public final void play() {
        if (!this.LJII) {
            return;
        }
        Message messageObtain = Message.obtain(this.LJI);
        messageObtain.what = 1;
        messageObtain.sendToTarget();
    }

    @Override // X.InterfaceC2312071FVi
    public final void LJ(C2312051FVg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL = listener;
    }

    @Override // X.InterfaceC2312071FVi
    public final void setSurface(final Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        post(new Runnable() { // from class: X.18iH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (!surface.isValid()) {
                        return;
                    }
                    this.LIZIZ.setSurface(surface);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.cre.med4.pre2.in.mai.VideoPlayer$setSurface$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // X.InterfaceC2312071FVi
    public final void LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        boolean zLJIIIZ = BdMediaFileSystem.LJIIIZ(this.LIZ, uri);
        if (!zLJIIIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("path=");
            sb.append(uri);
            sb.append(" exist=");
            sb.append(zLJIIIZ);
            StringBuilderCache.release(sb);
            this.LJII = false;
            return;
        }
        this.LJII = true;
        Message messageObtain = Message.obtain(this.LJI);
        messageObtain.what = 5;
        messageObtain.obj = uri;
        messageObtain.sendToTarget();
    }

    public C2308421FHh(Context context, Function1<? super C0UQM, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        C0UQM c0uqm = new C0UQM(0);
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.LIZIZ = mediaPlayer;
        this.LIZJ = new C2308591FHy();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("thread-creativex-player");
        this.LJ = pthreadHandlerThreadV2;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VideoPlayer_<init>_uiHandler");
        this.LJFF = transmitHandler;
        this.LJII = true;
        if (function1 != null) {
            function1.invoke(c0uqm);
        }
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: X.1FHj
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                final C2308421FHh c2308421FHh = this.a;
                c2308421FHh.LJFF.post(new Runnable() { // from class: X.1FHp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2308531FHs interfaceC2308531FHs = c2308421FHh.LIZLLL;
                        if (interfaceC2308531FHs != null) {
                            interfaceC2308531FHs.onError();
                        }
                    }
                });
                return true;
            }
        });
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.1FHk
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) {
                final C2308421FHh c2308421FHh = this.a;
                c2308421FHh.LJFF.post(new Runnable() { // from class: X.1FHq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2308531FHs interfaceC2308531FHs = c2308421FHh.LIZLLL;
                        if (interfaceC2308531FHs != null) {
                            interfaceC2308531FHs.onCompletion();
                        }
                    }
                });
            }
        });
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: X.1FHl
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer2) {
                final C2308421FHh c2308421FHh = this.a;
                c2308421FHh.LJFF.post(new Runnable() { // from class: X.1FHn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2308421FHh c2308421FHh2 = c2308421FHh;
                        InterfaceC2308531FHs interfaceC2308531FHs = c2308421FHh2.LIZLLL;
                        if (interfaceC2308531FHs != null) {
                            interfaceC2308531FHs.LIZ(c2308421FHh2);
                        }
                    }
                });
            }
        });
        mediaPlayer.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: X.1FHm
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public final void onVideoSizeChanged(MediaPlayer mediaPlayer2, final int i, final int i2) {
                final C2308421FHh c2308421FHh = this.a;
                c2308421FHh.LJFF.post(new Runnable(i, i2) { // from class: X.1FHo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2308421FHh c2308421FHh2 = this.a;
                        InterfaceC2308531FHs interfaceC2308531FHs = c2308421FHh2.LIZLLL;
                        if (interfaceC2308531FHs != null) {
                            interfaceC2308531FHs.LIZIZ(c2308421FHh2);
                        }
                    }
                });
            }
        });
        mediaPlayer.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: X.1FHr
            @Override // android.media.MediaPlayer.OnInfoListener
            public final boolean onInfo(MediaPlayer mediaPlayer2, int i, int i2) {
                InterfaceC2308531FHs interfaceC2308531FHs;
                if (i == 3 && (interfaceC2308531FHs = this.a.LIZLLL) != null) {
                    interfaceC2308531FHs.onRenderStart();
                    return false;
                }
                return false;
            }
        });
        mediaPlayer.setScreenOnWhilePlaying(true);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = pthreadHandlerThreadV2.getLooper();
        TransmitHandler transmitHandler2 = new TransmitHandler(looper) { // from class: X.1FHi
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                Intrinsics.checkNotNullParameter(msg, "msg");
                try {
                    switch (msg.what) {
                        case 1:
                            Object obj = msg.obj;
                            if (obj instanceof Integer) {
                                final C2308421FHh c2308421FHh = this.r;
                                int iIntValue = ((Number) obj).intValue();
                                if (!c2308421FHh.LJIIIIZZ) {
                                    c2308421FHh.LIZIZ.prepare();
                                    c2308421FHh.LJIIIIZZ = true;
                                }
                                c2308421FHh.LIZIZ.seekTo(iIntValue);
                                C2308591FHy c2308591FHy = c2308421FHh.LIZJ;
                                if (c2308591FHy.LIZ == 2) {
                                    c2308591FHy.LIZ = 1;
                                    c2308591FHy.LIZJ = SystemClock.elapsedRealtime();
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(c2308421FHh.LIZIZ);
                                c2308421FHh.LJFF.post(new Runnable() { // from class: X.1FHw
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        InterfaceC2308531FHs interfaceC2308531FHs = c2308421FHh.LIZLLL;
                                        if (interfaceC2308531FHs != null) {
                                            interfaceC2308531FHs.onStart();
                                        }
                                    }
                                });
                                break;
                            } else {
                                final C2308421FHh c2308421FHh2 = this.r;
                                if (!c2308421FHh2.LJIIIIZZ) {
                                    c2308421FHh2.LIZIZ.prepare();
                                    c2308421FHh2.LJIIIIZZ = true;
                                }
                                C2308591FHy c2308591FHy2 = c2308421FHh2.LIZJ;
                                if (c2308591FHy2.LIZ == 2) {
                                    c2308591FHy2.LIZ = 1;
                                    c2308591FHy2.LIZJ = SystemClock.elapsedRealtime();
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(c2308421FHh2.LIZIZ);
                                c2308421FHh2.LJFF.post(new Runnable() { // from class: X.1FHv
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        InterfaceC2308531FHs interfaceC2308531FHs = c2308421FHh2.LIZLLL;
                                        if (interfaceC2308531FHs != null) {
                                            interfaceC2308531FHs.onStart();
                                        }
                                    }
                                });
                                break;
                            }
                        case 2:
                            final C2308421FHh c2308421FHh3 = this.r;
                            C2308591FHy c2308591FHy3 = c2308421FHh3.LIZJ;
                            if (c2308591FHy3.LIZ == 1) {
                                c2308591FHy3.LIZ = 2;
                                int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - c2308591FHy3.LIZJ);
                                if (iElapsedRealtime >= 0) {
                                    c2308591FHy3.LIZIZ += iElapsedRealtime;
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(c2308421FHh3.LIZIZ);
                            c2308421FHh3.LJFF.post(new Runnable() { // from class: X.1FHu
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC2308531FHs interfaceC2308531FHs = c2308421FHh3.LIZLLL;
                                    if (interfaceC2308531FHs != null) {
                                        interfaceC2308531FHs.onStop();
                                    }
                                }
                            });
                            break;
                        case 3:
                            final C2308421FHh c2308421FHh4 = this.r;
                            C2308591FHy c2308591FHy4 = c2308421FHh4.LIZJ;
                            if (c2308591FHy4.LIZ == 1) {
                                c2308591FHy4.LIZ = 2;
                                int iElapsedRealtime2 = (int) (SystemClock.elapsedRealtime() - c2308591FHy4.LIZJ);
                                if (iElapsedRealtime2 >= 0) {
                                    c2308591FHy4.LIZIZ += iElapsedRealtime2;
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(c2308421FHh4.LIZIZ);
                            c2308421FHh4.LJIIIIZZ = false;
                            c2308421FHh4.LJFF.post(new Runnable() { // from class: X.1FHx
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC2308531FHs interfaceC2308531FHs = c2308421FHh4.LIZLLL;
                                    if (interfaceC2308531FHs != null) {
                                        interfaceC2308531FHs.onStop();
                                    }
                                }
                            });
                            break;
                        case 4:
                            final C2308421FHh c2308421FHh5 = this.r;
                            C2308591FHy c2308591FHy5 = c2308421FHh5.LIZJ;
                            if (c2308591FHy5.LIZ == 1) {
                                c2308591FHy5.LIZ = 2;
                                int iElapsedRealtime3 = (int) (SystemClock.elapsedRealtime() - c2308591FHy5.LIZJ);
                                if (iElapsedRealtime3 >= 0) {
                                    c2308591FHy5.LIZIZ += iElapsedRealtime3;
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(c2308421FHh5.LIZIZ);
                            c2308421FHh5.LJIIIIZZ = false;
                            c2308421FHh5.LJFF.post(new Runnable() { // from class: X.1FHx
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC2308531FHs interfaceC2308531FHs = c2308421FHh5.LIZLLL;
                                    if (interfaceC2308531FHs != null) {
                                        interfaceC2308531FHs.onStop();
                                    }
                                }
                            });
                            c2308421FHh5.LJ.quit();
                            C2308591FHy c2308591FHy6 = c2308421FHh5.LIZJ;
                            c2308591FHy6.LIZIZ = 0;
                            if (c2308591FHy6.LIZ == 1) {
                                c2308591FHy6.LIZJ = SystemClock.elapsedRealtime();
                            }
                            c2308421FHh5.LIZIZ.release();
                            break;
                        case 5:
                            C2308421FHh c2308421FHh6 = this.r;
                            Object obj2 = msg.obj;
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.net.Uri");
                            Uri uri = (Uri) obj2;
                            C2308591FHy c2308591FHy7 = c2308421FHh6.LIZJ;
                            c2308591FHy7.LIZ = 2;
                            c2308591FHy7.LIZIZ = 0;
                            c2308591FHy7.LIZJ = 0L;
                            c2308421FHh6.LIZIZ.setDataSource(c2308421FHh6.LIZ, uri);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("setDataSource ");
                            sb.append(uri);
                            StringBuilderCache.release(sb);
                            break;
                        case 6:
                            C2308421FHh c2308421FHh7 = this.r;
                            Object obj3 = msg.obj;
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                            int iIntValue2 = ((Integer) obj3).intValue();
                            if (!c2308421FHh7.LJIIIIZZ) {
                                c2308421FHh7.LIZIZ.prepare();
                                c2308421FHh7.LJIIIIZZ = true;
                            }
                            if (Build.VERSION.SDK_INT >= 26) {
                                c2308421FHh7.LIZIZ.seekTo(iIntValue2, 3);
                            } else {
                                c2308421FHh7.LIZIZ.seekTo(iIntValue2);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("seek to ");
                            sb2.append(iIntValue2);
                            StringBuilderCache.release(sb2);
                            break;
                        case 7:
                            C2308421FHh c2308421FHh8 = this.r;
                            Object obj4 = msg.obj;
                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            c2308421FHh8.LIZIZ.setLooping(((Boolean) obj4).booleanValue());
                            break;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.cre.med4.pre2.in.mai.VideoPlayer$6", "com_bytedance_creativex_mediaimport_preview_internal_main_VideoPlayer$6_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        QmiHandler.setName2(transmitHandler2, "VideoPlayer_<init>");
        this.LJI = (HandlerC2308431FHi) transmitHandler2;
    }
}
