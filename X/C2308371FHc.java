package X;

import android.media.MediaPlayer;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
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
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FHc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2308371FHc {
    public final MediaPlayer LIZ;
    public final C1FHQ LIZIZ;
    public C1FHV LIZJ;
    public final PthreadHandlerThreadV2 LIZLLL;
    public final TransmitHandler LJ;
    public final C1FHP LJFF;
    public boolean LJI;
    public boolean LJII;

    public final void LIZJ() {
        Message messageObtain = Message.obtain(this.LJFF);
        messageObtain.what = 2;
        messageObtain.sendToTarget();
    }

    public final int LIZ() {
        try {
            return this.LIZ.getVideoHeight();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.com7.al.pre2.pla10.vid29", "gvihe", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public final int LIZIZ() {
        try {
            return this.LIZ.getVideoWidth();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.com7.al.pre2.pla10.vid29", "gviwid1", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public final void LJ() {
        Message messageObtain = Message.obtain(this.LJFF);
        messageObtain.what = 7;
        messageObtain.obj = Boolean.TRUE;
        messageObtain.sendToTarget();
    }

    public C2308371FHc() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.LIZ = mediaPlayer;
        this.LIZIZ = new C1FHQ();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("thread-creativex-player");
        this.LIZLLL = pthreadHandlerThreadV2;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VideoPlayer_<init>_uiHandler");
        this.LJ = transmitHandler;
        this.LJI = true;
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: X.1FHX
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                final C2308371FHc c2308371FHc = this.a;
                c2308371FHc.LJ.post(new Runnable() { // from class: X.1FHW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1FHV c1fhv = c2308371FHc.LIZJ;
                        if (c1fhv != null) {
                            c1fhv.onError();
                        }
                    }
                });
                return true;
            }
        });
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.1FHZ
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) {
                final C2308371FHc c2308371FHc = this.a;
                c2308371FHc.LJ.post(new Runnable() { // from class: X.1FHY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1FHV c1fhv = c2308371FHc.LIZJ;
                        if (c1fhv != null) {
                            c1fhv.onCompletion();
                        }
                    }
                });
            }
        });
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: X.1FHb
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer2) {
                final C2308371FHc c2308371FHc = this.a;
                c2308371FHc.LJ.post(new Runnable() { // from class: X.1FHa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2308371FHc c2308371FHc2 = c2308371FHc;
                        C1FHV c1fhv = c2308371FHc2.LIZJ;
                        if (c1fhv != null) {
                            c1fhv.LIZIZ(c2308371FHc2);
                        }
                    }
                });
            }
        });
        mediaPlayer.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: X.1FHd
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public final void onVideoSizeChanged(MediaPlayer mediaPlayer2, final int i, final int i2) {
                final C2308371FHc c2308371FHc = this.a;
                c2308371FHc.LJ.post(new Runnable(i, i2) { // from class: X.1FHe
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2308371FHc c2308371FHc2 = this.a;
                        C1FHV c1fhv = c2308371FHc2.LIZJ;
                        if (c1fhv != null) {
                            c1fhv.LIZ(c2308371FHc2);
                        }
                    }
                });
            }
        });
        mediaPlayer.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: X.1FHf
            @Override // android.media.MediaPlayer.OnInfoListener
            public final boolean onInfo(MediaPlayer mediaPlayer2, int i, int i2) {
                C1FHV c1fhv;
                if (i == 3 && (c1fhv = this.a.LIZJ) != null) {
                    c1fhv.onRenderStart();
                    return false;
                }
                return false;
            }
        });
        mediaPlayer.setScreenOnWhilePlaying(true);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = pthreadHandlerThreadV2.getLooper();
        TransmitHandler transmitHandler2 = new TransmitHandler(looper) { // from class: X.1FHP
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
                                final C2308371FHc c2308371FHc = this.r;
                                int iIntValue = ((Number) obj).intValue();
                                if (!c2308371FHc.LJII) {
                                    c2308371FHc.LIZ.prepare();
                                    c2308371FHc.LJII = true;
                                }
                                c2308371FHc.LIZ.seekTo(iIntValue);
                                C1FHQ c1fhq = c2308371FHc.LIZIZ;
                                if (c1fhq.LIZ == 2) {
                                    c1fhq.LIZ = 1;
                                    SystemClock.elapsedRealtime();
                                    c1fhq.getClass();
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(c2308371FHc.LIZ);
                                c2308371FHc.LJ.post(new Runnable() { // from class: X.1FHU
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1FHV c1fhv = c2308371FHc.LIZJ;
                                        if (c1fhv != null) {
                                            c1fhv.onStart();
                                        }
                                    }
                                });
                                break;
                            } else {
                                final C2308371FHc c2308371FHc2 = this.r;
                                if (!c2308371FHc2.LJII) {
                                    c2308371FHc2.LIZ.prepare();
                                    c2308371FHc2.LJII = true;
                                }
                                C1FHQ c1fhq2 = c2308371FHc2.LIZIZ;
                                if (c1fhq2.LIZ == 2) {
                                    c1fhq2.LIZ = 1;
                                    SystemClock.elapsedRealtime();
                                    c1fhq2.getClass();
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(c2308371FHc2.LIZ);
                                c2308371FHc2.LJ.post(new Runnable() { // from class: X.1FHT
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1FHV c1fhv = c2308371FHc2.LIZJ;
                                        if (c1fhv != null) {
                                            c1fhv.onStart();
                                        }
                                    }
                                });
                                break;
                            }
                        case 2:
                            final C2308371FHc c2308371FHc3 = this.r;
                            C1FHQ c1fhq3 = c2308371FHc3.LIZIZ;
                            if (c1fhq3.LIZ == 1) {
                                c1fhq3.LIZ = 2;
                                SystemClock.elapsedRealtime();
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(c2308371FHc3.LIZ);
                            c2308371FHc3.LJ.post(new Runnable() { // from class: X.1FHR
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1FHV c1fhv = c2308371FHc3.LIZJ;
                                    if (c1fhv != null) {
                                        c1fhv.onStop();
                                    }
                                }
                            });
                            break;
                        case 3:
                            final C2308371FHc c2308371FHc4 = this.r;
                            C1FHQ c1fhq4 = c2308371FHc4.LIZIZ;
                            if (c1fhq4.LIZ == 1) {
                                c1fhq4.LIZ = 2;
                                SystemClock.elapsedRealtime();
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(c2308371FHc4.LIZ);
                            c2308371FHc4.LJII = false;
                            c2308371FHc4.LJ.post(new Runnable() { // from class: X.1FHS
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1FHV c1fhv = c2308371FHc4.LIZJ;
                                    if (c1fhv != null) {
                                        c1fhv.onStop();
                                    }
                                }
                            });
                            break;
                        case 4:
                            final C2308371FHc c2308371FHc5 = this.r;
                            C1FHQ c1fhq5 = c2308371FHc5.LIZIZ;
                            if (c1fhq5.LIZ == 1) {
                                c1fhq5.LIZ = 2;
                                SystemClock.elapsedRealtime();
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(c2308371FHc5.LIZ);
                            c2308371FHc5.LJII = false;
                            c2308371FHc5.LJ.post(new Runnable() { // from class: X.1FHS
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1FHV c1fhv = c2308371FHc5.LIZJ;
                                    if (c1fhv != null) {
                                        c1fhv.onStop();
                                    }
                                }
                            });
                            c2308371FHc5.LIZLLL.quit();
                            C1FHQ c1fhq6 = c2308371FHc5.LIZIZ;
                            c1fhq6.getClass();
                            if (c1fhq6.LIZ == 1) {
                                SystemClock.elapsedRealtime();
                                c1fhq6.getClass();
                            }
                            c2308371FHc5.LIZ.release();
                            break;
                        case 5:
                            C2308371FHc c2308371FHc6 = this.r;
                            Object obj2 = msg.obj;
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj2;
                            C1FHQ c1fhq7 = c2308371FHc6.LIZIZ;
                            c1fhq7.LIZ = 2;
                            c1fhq7.getClass();
                            c2308371FHc6.LIZ.setDataSource(str);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("setDataSource ");
                            sb.append(str);
                            StringBuilderCache.release(sb);
                            break;
                        case 6:
                            C2308371FHc c2308371FHc7 = this.r;
                            Object obj3 = msg.obj;
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                            int iIntValue2 = ((Integer) obj3).intValue();
                            if (!c2308371FHc7.LJII) {
                                c2308371FHc7.LIZ.prepare();
                                c2308371FHc7.LJII = true;
                            }
                            if (Build.VERSION.SDK_INT >= 26) {
                                c2308371FHc7.LIZ.seekTo(iIntValue2, 3);
                            } else {
                                c2308371FHc7.LIZ.seekTo(iIntValue2);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("seek to ");
                            sb2.append(iIntValue2);
                            StringBuilderCache.release(sb2);
                            break;
                        case 7:
                            C2308371FHc c2308371FHc8 = this.r;
                            Object obj4 = msg.obj;
                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            c2308371FHc8.LIZ.setLooping(((Boolean) obj4).booleanValue());
                            break;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.a.ed.com7.al.pre2.pla10.VideoPlayer$6", "com_ss_ugc_android_editor_components_album_preview_play_VideoPlayer$6_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        QmiHandler.setName2(transmitHandler2, "VideoPlayer_<init>");
        this.LJFF = (C1FHP) transmitHandler2;
    }

    public final void LJFF(C1AT7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
    }

    public final void LIZLLL(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        boolean zExists = file.exists();
        boolean zCanRead = file.canRead();
        if (zExists && zCanRead) {
            this.LJI = true;
            Message messageObtain = Message.obtain(this.LJFF);
            messageObtain.what = 5;
            messageObtain.obj = path;
            messageObtain.sendToTarget();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("path=");
        sb.append(path);
        sb.append(" exist=");
        sb.append(zExists);
        sb.append(" readable=");
        sb.append(zCanRead);
        StringBuilderCache.release(sb);
        this.LJI = false;
    }
}
