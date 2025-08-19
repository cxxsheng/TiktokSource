package X;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.live.alphaplayer.listener.ILoopListener;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskSrc;
import com.ss.android.ugc.aweme.live.alphaplayer.model.VideoInfo;
import com.ss.android.ugc.aweme.live.alphaplayer.player.PlayerState;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.1GzU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354571GzU implements InterfaceC21407218jL, Handler.Callback, ByteXGenericLifecycleObserver {
    public final C1FS9 A;
    public long a;
    public boolean b;
    public boolean c;
    public final List<MaskSrc> d = new ArrayList();
    public PlayerState e = PlayerState.NOT_PREPARED;
    public Context f;
    public InterfaceC21406918jI g;
    public InterfaceC21407118jK h;
    public InterfaceC2354601GzX<C658060Pkn<C658060Pkn>> i;
    public TransmitHandler j;
    public final TransmitHandler k;
    public PthreadHandlerThreadV2 l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC2354591GzW f4945m;
    public int n;
    public int o;
    public int p;
    public int q;
    public volatile boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final C2354581GzV f4946t;
    public LifecycleOwner u;
    public InterfaceC2354661Gzd v;
    public ILoopListener w;
    public boolean x;
    public final InterfaceC2354641Gzb y;
    public final C1FS8 z;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJIIJ(message);
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        pause();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        resume();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        stop();
    }

    @Override // X.InterfaceC21407218jL
    public final void cancel() {
        LJIILLIIL(LJIIL(12, null));
    }

    @Override // X.InterfaceC21407218jL
    public final String getPlayerType() {
        InterfaceC2354601GzX<C658060Pkn<C658060Pkn>> interfaceC2354601GzX = this.i;
        if (interfaceC2354601GzX != null) {
            return interfaceC2354601GzX.LJI();
        }
        return "unknown";
    }

    @Override // X.InterfaceC21407218jL
    public final View getView() {
        InterfaceC2354591GzW interfaceC2354591GzW = this.f4945m;
        if (interfaceC2354591GzW != null) {
            return interfaceC2354591GzW.getView();
        }
        return null;
    }

    @Override // X.InterfaceC21407218jL
    public final boolean isPlaying() {
        InterfaceC2354601GzX<C658060Pkn<C658060Pkn>> interfaceC2354601GzX = this.i;
        if (interfaceC2354601GzX != null && interfaceC2354601GzX.isPlaying()) {
            return true;
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        LJIILLIIL(LJIIL(6, null));
    }

    @Override // X.InterfaceC21407218jL
    public final void pause() {
        LJIILLIIL(LJIIL(3, null));
    }

    @Override // X.InterfaceC21407218jL
    public final void reset() {
        LJIILLIIL(LJIIL(9, null));
    }

    @Override // X.InterfaceC21407218jL
    public final void resume() {
        LJIILLIIL(LJIIL(4, null));
    }

    @Override // X.InterfaceC21407218jL
    public final void stop() {
        LJIILLIIL(LJIIL(5, null));
    }

    public final void LJIIJJI() {
        this.b = false;
        this.a = 0L;
        this.k.post(new Runnable() { // from class: X.18jc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC21407118jK interfaceC21407118jK = this.a.h;
                if (interfaceC21407118jK != null) {
                    interfaceC21407118jK.LIZ();
                }
            }
        });
        this.f4946t.LIZLLL();
    }

    @Override // X.InterfaceC21407218jL
    public final int getDuration() {
        InterfaceC2354601GzX<C658060Pkn<C658060Pkn>> interfaceC2354601GzX = this.i;
        if (interfaceC2354601GzX == null) {
            return -1;
        }
        try {
            return interfaceC2354601GzX.getVideoInfo().getDuration();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.alp.con2.pla57", "gdu", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    @Override // X.InterfaceC21407218jL
    public final void release() {
        LJIILLIIL(LJIIL(6, null));
        LifecycleOwner lifecycleOwner = this.u;
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().removeObserver(this);
            this.u = null;
        }
    }

    @Override // X.InterfaceC21407218jL
    public final int LJ() {
        if (this.i == null || this.q == 0) {
            return -1;
        }
        float duration = getDuration();
        if (duration <= 0.0f) {
            return -1;
        }
        float currentPosition = this.i.getCurrentPosition() / duration;
        if (currentPosition > 1.0f) {
            currentPosition -= (long) currentPosition;
        }
        return (int) Math.ceil(currentPosition * this.q);
    }

    public final void LJIILJJIL() {
        if (this.p <= 0) {
            VideoInfo videoInfo = this.i.getVideoInfo();
            this.n = videoInfo.getVideoWidth() / 2;
            this.o = videoInfo.getVideoHeight();
        }
        this.f4945m.LIZLLL(this.n, this.o);
        final DataSource.ScaleType scaleType = this.f4945m.getScaleType();
        this.k.post(new Runnable() { // from class: X.18jp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2354571GzU c2354571GzU = this.b;
                InterfaceC21407118jK interfaceC21407118jK = c2354571GzU.h;
                if (interfaceC21407118jK != null) {
                    interfaceC21407118jK.LIZIZ(c2354571GzU.n, c2354571GzU.o, scaleType);
                }
            }
        });
    }

    public final void LJIILL() {
        InterfaceC2354601GzX<C658060Pkn<C658060Pkn>> interfaceC2354601GzX = this.i;
        if (interfaceC2354601GzX == null) {
            return;
        }
        PlayerState playerState = this.e;
        if (playerState == PlayerState.NOT_PREPARED || playerState == PlayerState.STOPPED) {
            interfaceC2354601GzX.LJ(this.z);
            this.i.LIZ(this.A);
            this.i.prepareAsync();
        }
    }

    @Override // X.InterfaceC21407218jL
    public final void LIZLLL() {
        if (this.i != null) {
            int i = C2354621GzZ.LIZ[this.e.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 && i != 4) {
                        return;
                    }
                    try {
                        LJIILL();
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.alp.con2.pla57", "stpl", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        LJIILIIL(0, 0, "prepare and start MediaPlayer failure.", false);
                        LJIIJJI();
                        return;
                    }
                }
                this.i.start();
                this.e = PlayerState.STARTED;
                this.f4946t.LIZJ();
                return;
            }
            this.i.start();
            this.b = true;
            this.e = PlayerState.STARTED;
            this.k.post(new Runnable() { // from class: X.18jb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC21407118jK interfaceC21407118jK = this.a.h;
                    if (interfaceC21407118jK != null) {
                        interfaceC21407118jK.LIZLLL();
                    }
                }
            });
            this.f4946t.LIZJ();
        }
    }

    @Override // X.InterfaceC21407218jL
    public final InterfaceC21407218jL LJIIIIZZ(InterfaceC21407118jK interfaceC21407118jK) {
        this.h = interfaceC21407118jK;
        return this;
    }

    @Override // X.InterfaceC21407218jL
    public final void LIZIZ(InterfaceC21406918jI interfaceC21406918jI) {
        this.g = interfaceC21406918jI;
        this.y.LIZIZ(interfaceC21406918jI);
    }

    @Override // X.InterfaceC21407218jL
    public final void LJI(DataSource dataSource) {
        LJII(dataSource, false);
    }

    public final void LJIIZILJ(InterfaceC21398518hw interfaceC21398518hw) {
        this.f4945m.setFirstGLFrameListener(interfaceC21398518hw);
    }

    public final void LJIJ(InterfaceC21409018jd interfaceC21409018jd) {
        this.f4945m.setOnElementClickListener(interfaceC21409018jd);
    }

    @Override // X.InterfaceC21407218jL
    public final void seekTo(int i) {
        InterfaceC2354601GzX<C658060Pkn<C658060Pkn>> interfaceC2354601GzX = this.i;
        if (interfaceC2354601GzX != null) {
            interfaceC2354601GzX.seekTo(i);
        }
    }

    @Override // X.InterfaceC21407218jL
    public final void LIZ(ViewGroup viewGroup) {
        InterfaceC2354591GzW interfaceC2354591GzW = this.f4945m;
        if (interfaceC2354591GzW != null && interfaceC2354591GzW.LJ(viewGroup)) {
            this.r = true;
        }
    }

    @Override // X.InterfaceC21407218jL
    public final void LIZJ(ViewGroup viewGroup) {
        InterfaceC2354591GzW interfaceC2354591GzW = this.f4945m;
        if (interfaceC2354591GzW != null && interfaceC2354591GzW.LIZIZ(viewGroup)) {
            this.r = false;
        }
    }

    @Override // X.InterfaceC21407218jL
    public final void LJIIIZ(MaskSrc maskSrc) {
        LJIILLIIL(LJIIL(11, maskSrc));
    }

    @Override // X.InterfaceC21407218jL
    public final void setSurface(Surface surface) {
        LJIILLIIL(LJIIL(7, surface));
    }

    public final void LJIILLIIL(Message message) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.l;
        if (pthreadHandlerThreadV2 != null && ThreadMethodProxy.isAlive(pthreadHandlerThreadV2) && !this.l.isInterrupted()) {
            if (this.j == null) {
                TransmitHandler transmitHandler = new TransmitHandler(this.l.getLooper(), this);
                QmiHandler.setName2(transmitHandler, "PlayerController_sendMessage_workHandler");
                this.j = transmitHandler;
            }
            this.j.sendMessageDelayed(message, 0L);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0058, code lost:
    
        if ((kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r6, "https://", false, 2, null) | kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r6, "http://", false, 2, null)) == false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource r10) {
        /*
            r9 = this;
            boolean r0 = r9.r
            r7 = 0
            if (r0 != 0) goto Le
            java.lang.String r0 = "alphaVideoView is not attach"
            r9.LJIILIIL(r7, r7, r0, r7)
            r9.LJIIJJI()
            return
        Le:
            X.1GzX<X.0Pkn<X.0Pkn>> r0 = r9.i
            r0.reset()
            com.ss.android.ugc.aweme.live.alphaplayer.player.PlayerState r0 = com.ss.android.ugc.aweme.live.alphaplayer.player.PlayerState.NOT_PREPARED
            r9.e = r0
            android.content.Context r0 = r9.f
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r8 = r0.orientation
            com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource$DataInfo r3 = r10.getDataInfo(r8)
            r2 = 1
            if (r3 == 0) goto L5a
            java.lang.String r0 = r3.getPath()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L5a
            java.io.File r1 = new java.io.File
            java.lang.String r0 = r3.getPath()
            r1.<init>(r0)
            boolean r0 = r1.exists()
            if (r0 != 0) goto L7c
            java.lang.String r6 = r3.getPath()
            if (r6 == 0) goto L5a
            java.lang.String r0 = "http://"
            r5 = 2
            r4 = 0
            boolean r1 = kotlin.text.StringsKt.startsWith$default(r6, r0, r7, r5, r4)
            java.lang.String r0 = "https://"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r6, r0, r7, r5, r4)
            r0 = r0 | r1
            if (r0 != 0) goto L7c
        L5a:
            if (r2 != r8) goto L73
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "dataPath is empty or File is not exists. path: "
            r1.append(r0)
            if (r3 != 0) goto L77
            java.lang.String r0 = "null"
        L69:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r9.LJIILIIL(r7, r7, r0, r7)
        L73:
            r9.LJIIJJI()
            return
        L77:
            java.lang.String r0 = r3.getPath()
            goto L69
        L7c:
            X.1GzW r0 = r9.f4945m
            r0.setConfigParams(r3)
            X.1GzW r1 = r9.f4945m
            java.util.List<com.ss.android.ugc.aweme.live.alphaplayer.model.MaskSrc> r0 = r9.d
            r1.LIZJ(r0)
            X.1GzX<X.0Pkn<X.0Pkn>> r1 = r9.i
            java.lang.String r0 = r3.getPath()
            r1.setDataSource(r0)
            boolean r1 = r10.getLoop()
            r9.x = r1
            X.1GzX<X.0Pkn<X.0Pkn>> r0 = r9.i
            r0.setLooping(r1)
            int r0 = r3.getTotalFrame()
            r9.q = r0
            int r0 = r3.getActualWidth()
            r9.n = r0
            int r0 = r3.getActualHeight()
            r9.o = r0
            int r0 = r3.getVersion()
            r9.p = r0
            boolean r0 = r10.getAutoRelease()
            r9.s = r0
            X.1GzW r0 = r9.f4945m
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto Lc6
            r9.LJIILL()
            return
        Lc6:
            r9.c = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2354571GzU.LJIJI(com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource):void");
    }

    public final void LJIIJ(Message message) {
        String strLJI;
        System.currentTimeMillis();
        switch (message.what) {
            case 1:
                if (message.obj instanceof DataSource) {
                    TransmitHandler transmitHandler = this.j;
                    if (transmitHandler != null) {
                        QmiHandler.removeMessages2(transmitHandler, 8);
                    }
                    try {
                        LJIJI((DataSource) message.obj);
                        break;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.alp.con2.pla57", "sedso", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        LJIIJJI();
                        LJIILIIL(0, 0, "alphaVideoView set dataSource failure:" + Log.getStackTraceString(e), false);
                        return;
                    }
                }
                break;
            case 2:
                try {
                    LJIILJJIL();
                    this.e = PlayerState.PREPARED;
                    InterfaceC2354661Gzd interfaceC2354661Gzd = this.v;
                    if (interfaceC2354661Gzd == null || !interfaceC2354661Gzd.LIZ()) {
                        LIZLLL();
                    }
                    InterfaceC2354601GzX<C658060Pkn<C658060Pkn>> interfaceC2354601GzX = this.i;
                    if (interfaceC2354601GzX != null) {
                        this.y.LIZJ(interfaceC2354601GzX.getVideoInfo());
                    }
                    InterfaceC2354661Gzd interfaceC2354661Gzd2 = this.v;
                    if (interfaceC2354661Gzd2 != null) {
                        interfaceC2354661Gzd2.onPrepared();
                        break;
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.alp.con2.pla57", "com_ss_android_ugc_aweme_live_alphaplayer_controller_PlayerController_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                    LJIIJJI();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start video failure:");
                    sb.append(Log.getStackTraceString(e2));
                    LJIILIIL(0, 0, StringBuilderCache.release(sb), false);
                    return;
                }
                break;
            case 3:
                InterfaceC2354601GzX<C658060Pkn<C658060Pkn>> interfaceC2354601GzX2 = this.i;
                if (interfaceC2354601GzX2 != null && this.e == PlayerState.STARTED) {
                    interfaceC2354601GzX2.pause();
                    this.f4946t.LIZLLL();
                    this.e = PlayerState.PAUSED;
                    break;
                }
                break;
            case 4:
                if (this.b) {
                    LIZLLL();
                    break;
                } else if (this.c) {
                    try {
                        LJIILL();
                        this.c = false;
                        break;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.l.alp.con2.pla57", "com_ss_android_ugc_aweme_live_alphaplayer_controller_PlayerController_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        LJIILIIL(0, 0, "RESUME: prepare and start MediaPlayer failure.", false);
                        LJIIJJI();
                        return;
                    }
                }
                break;
            case 5:
                InterfaceC2354601GzX<C658060Pkn<C658060Pkn>> interfaceC2354601GzX3 = this.i;
                if (interfaceC2354601GzX3 != null) {
                    PlayerState playerState = this.e;
                    if (playerState == PlayerState.STARTED || playerState == PlayerState.PAUSED) {
                        interfaceC2354601GzX3.pause();
                        this.f4946t.LIZLLL();
                        this.e = PlayerState.PAUSED;
                        break;
                    }
                }
                break;
            case 6:
                this.f4945m.onPause();
                this.f4946t.LIZLLL();
                C2354581GzV c2354581GzV = this.f4946t;
                c2354581GzV.LIZ();
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = c2354581GzV.LJ;
                if (pthreadHandlerThreadV2 != null) {
                    pthreadHandlerThreadV2.quit();
                    c2354581GzV.LJ = null;
                }
                c2354581GzV.LIZ = null;
                c2354581GzV.LIZJ = 500L;
                c2354581GzV.LIZIZ = C2354581GzV.LJFF;
                InterfaceC2354601GzX<C658060Pkn<C658060Pkn>> interfaceC2354601GzX4 = this.i;
                if (interfaceC2354601GzX4 == null) {
                    this.e = PlayerState.NOT_PREPARED;
                    break;
                } else {
                    if (this.e == PlayerState.STARTED) {
                        interfaceC2354601GzX4.pause();
                        this.e = PlayerState.PAUSED;
                    }
                    if (this.e == PlayerState.PAUSED) {
                        this.i.stop();
                        this.e = PlayerState.STOPPED;
                    }
                    this.i.release();
                    this.f4945m.release();
                    this.e = PlayerState.RELEASE;
                    PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.l;
                    if (pthreadHandlerThreadV22 != null) {
                        pthreadHandlerThreadV22.quit();
                        this.l.interrupt();
                        break;
                    }
                }
                break;
            case 7:
                try {
                    this.i.setSurface((Surface) message.obj);
                    break;
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.l.alp.con2.pla57", "com_ss_android_ugc_aweme_live_alphaplayer_controller_PlayerController_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                    LJIIJJI();
                    LJIILIIL(0, 0, "surface has been released", false);
                    return;
                }
            case 9:
                InterfaceC2354601GzX<C658060Pkn<C658060Pkn>> interfaceC2354601GzX5 = this.i;
                if (interfaceC2354601GzX5 != null) {
                    interfaceC2354601GzX5.reset();
                    this.f4946t.LIZLLL();
                    this.e = PlayerState.NOT_PREPARED;
                    this.b = false;
                    break;
                }
                break;
            case 10:
                try {
                    this.i.LIZLLL();
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.l.alp.con2.pla57", "inmedpla", "java/lang/Exception", ProfileManager.VERSION);
                    InterfaceC21406918jI interfaceC21406918jI = this.g;
                    if (interfaceC21406918jI != null) {
                        InterfaceC2354601GzX<C658060Pkn<C658060Pkn>> interfaceC2354601GzX6 = this.i;
                        if (interfaceC2354601GzX6 != null) {
                            strLJI = interfaceC2354601GzX6.LJI();
                        } else {
                            strLJI = "unknown";
                        }
                        interfaceC21406918jI.LIZIZ(e5, strLJI);
                    }
                    C1FRC c1frc = new C1FRC();
                    c1frc.LIZLLL();
                    this.i = c1frc;
                    this.f4946t.LIZ = c1frc;
                }
                this.i.LIZIZ();
                this.i.setLooping(this.x);
                this.i.LIZJ(new InterfaceC657980Pkf<C658060Pkn<C658060Pkn>>() { // from class: X.1FS7
                    @Override // X.InterfaceC657980Pkf
                    public final void LIZ(C658060Pkn c658060Pkn) {
                        this.LIZ.f4945m.onFirstFrame();
                    }
                });
                this.i.LJFF(new InterfaceC657960Pkd<C658060Pkn<C658060Pkn>>() { // from class: X.1GzY
                    @Override // X.InterfaceC657960Pkd
                    public final void LIZ(C658060Pkn c658060Pkn) {
                        ILoopListener iLoopListener;
                        if (this.LIZ.r) {
                            C2354571GzU c2354571GzU = this.LIZ;
                            if (c2354571GzU.x && ((iLoopListener = c2354571GzU.w) == null || iLoopListener.needContinueLoop())) {
                                return;
                            }
                        }
                        C2354571GzU c2354571GzU2 = this.LIZ;
                        if (c2354571GzU2.s) {
                            c2354571GzU2.f4945m.onCompletion();
                            ((ArrayList) this.LIZ.d).clear();
                        }
                        C2354571GzU c2354571GzU3 = this.LIZ;
                        c2354571GzU3.e = PlayerState.PAUSED;
                        c2354571GzU3.y.onPlayEnd();
                        this.LIZ.LJIILIIL(0, 0, null, true);
                        this.LIZ.LJIIJJI();
                    }
                });
                break;
            case 11:
                Object obj = message.obj;
                if (obj instanceof MaskSrc) {
                    MaskSrc maskSrc = (MaskSrc) obj;
                    if (maskSrc.getType() == 0 && !TextUtils.isEmpty(maskSrc.getText())) {
                        try {
                            maskSrc.setBitmap(C838940Wor.LIZ(maskSrc));
                        } catch (Exception e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.l.alp.con2.pla57", "com_ss_android_ugc_aweme_live_alphaplayer_controller_PlayerController_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(e6.getMessage());
                            sb2.append(" ");
                            sb2.append(Arrays.toString(e6.getStackTrace()));
                            LJIILIIL(1, 0, StringBuilderCache.release(sb2), false);
                        } catch (OutOfMemoryError e7) {
                            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.l.alp.con2.pla57", "com_ss_android_ugc_aweme_live_alphaplayer_controller_PlayerController_fork_by_async_handleMessage", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(e7.getMessage());
                            sb3.append(" ");
                            sb3.append(Arrays.toString(e7.getStackTrace()));
                            LJIILIIL(1, 0, StringBuilderCache.release(sb3), false);
                        }
                    }
                    if (maskSrc.getBitmap() != null) {
                        if (maskSrc.isUseBitmapSize()) {
                            maskSrc.setWidth(maskSrc.getBitmap().getWidth());
                            maskSrc.setHeight(maskSrc.getBitmap().getHeight());
                        }
                        ((ArrayList) this.d).add(maskSrc);
                        break;
                    }
                }
                break;
            case 12:
                InterfaceC2354601GzX<C658060Pkn<C658060Pkn>> interfaceC2354601GzX7 = this.i;
                if (interfaceC2354601GzX7 != null) {
                    interfaceC2354601GzX7.stop();
                    this.e = PlayerState.STOPPED;
                    this.b = false;
                    this.f4946t.LIZLLL();
                    InterfaceC2354591GzW interfaceC2354591GzW = this.f4945m;
                    if (interfaceC2354591GzW != null) {
                        interfaceC2354591GzW.onCompletion();
                        break;
                    }
                }
                break;
        }
    }

    public static Message LJIIL(int i, Object obj) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.obj = obj;
        return messageObtain;
    }

    @Override // X.InterfaceC21407218jL
    public final void LJFF(InterfaceC2335641GNz interfaceC2335641GNz, long j) {
        C2354581GzV c2354581GzV = this.f4946t;
        if (interfaceC2335641GNz != null) {
            c2354581GzV.LIZIZ = interfaceC2335641GNz;
        } else {
            c2354581GzV.LIZIZ = C2354581GzV.LJFF;
        }
        c2354581GzV.LIZJ = j;
    }

    @Override // X.InterfaceC21407218jL
    public final void LJII(DataSource dataSource, boolean z) {
        this.y.LJ();
        this.f4945m.setLastFrameHold(z);
        DataSource dataSourceCopy = DataSource.copy(dataSource);
        this.a = dataSource.getMessageId();
        if (dataSource.isValid()) {
            this.f4945m.setVisibility(0);
            this.f4945m.bringToFront();
            LJIILLIIL(LJIIL(1, dataSourceCopy));
        } else {
            LJIIJJI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dataSource is invalid. ErrorInfo: ");
            sb.append(dataSourceCopy.getErrorInfo());
            LJIILIIL(0, 0, StringBuilderCache.release(sb), false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1FS8] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1FS9] */
    public C2354571GzU(final C2339031GaQ c2339031GaQ, C658060Pkn c658060Pkn) {
        InterfaceC2354641Gzb interfaceC2354641Gzb;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayerController_<init>_mainHandler");
        this.k = transmitHandler;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = false;
        this.s = true;
        C2354581GzV c2354581GzV = new C2354581GzV();
        this.f4946t = c2354581GzV;
        this.u = null;
        this.z = new InterfaceC657990Pkg<C658060Pkn<C658060Pkn>>() { // from class: X.1FS8
            @Override // X.InterfaceC657990Pkg
            public final void LIZ(InterfaceC2354601GzX interfaceC2354601GzX) {
                this.LIZ.LJIILLIIL(C2354571GzU.LJIIL(2, null));
            }
        };
        this.A = new InterfaceC657970Pke<C658060Pkn<C658060Pkn>>() { // from class: X.1FS9
            @Override // X.InterfaceC657970Pke
            public final void LIZ(int i, int i2, String str, C658060Pkn c658060Pkn2) {
                C2354571GzU c2354571GzU = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mediaPlayer error, info:");
                sb.append(str);
                c2354571GzU.LJIILIIL(i, i2, StringBuilderCache.release(sb), false);
                this.LIZ.LJIIJJI();
            }
        };
        if (c2339031GaQ.LJIIIZ) {
            interfaceC2354641Gzb = new InterfaceC2354641Gzb(c2339031GaQ) { // from class: X.1CFH
                public int LIZ;
                public VideoInfo LIZIZ;
                public DataSource.ScaleType LIZJ;
                public int LIZLLL;
                public int LJ;
                public long LJFF;
                public long LJI;
                public long LJII;
                public long LJIIIIZZ;
                public int LJIIIZ;
                public long LJIIJ;
                public final ConcurrentLinkedQueue<Long> LJIIJJI = new ConcurrentLinkedQueue<>();
                public int LJIIL;
                public long LJIILIIL;
                public long LJIILJJIL;
                public InterfaceC21406918jI LJIILL;
                public final C2339031GaQ LJIILLIIL;

                @Override // X.InterfaceC2354641Gzb
                public final void onFrameAvailable() {
                    long j = this.LJIILIIL;
                    if (j > 0) {
                        this.LJIILJJIL += SystemClock.uptimeMillis() - j;
                    }
                    this.LJIIL++;
                    this.LJIILIIL = SystemClock.uptimeMillis();
                }

                @Override // X.InterfaceC2354641Gzb
                public final void LJ() {
                    this.LIZIZ = null;
                    this.LIZJ = null;
                    this.LJFF = 0L;
                    this.LJI = 0L;
                    this.LJII = 0L;
                    this.LJIIIIZZ = 0L;
                    this.LJIIIZ = 0;
                    this.LJIIJ = 0L;
                    this.LJIIJJI.clear();
                    this.LJIIL = 0;
                    this.LJIILIIL = 0L;
                    this.LJIILJJIL = 0L;
                    this.LJFF = SystemClock.uptimeMillis();
                }

                @Override // X.InterfaceC2354641Gzb
                public final void onPlayEnd() {
                    String strValueOf;
                    String strValueOf2;
                    String strValueOf3;
                    String strValueOf4;
                    String strName;
                    this.LJIIIIZZ = SystemClock.uptimeMillis();
                    this.LIZ++;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    long j = this.LJIIIIZZ - this.LJFF;
                    linkedHashMap.put("play_time", String.valueOf(j));
                    linkedHashMap.put("frame_cnt", String.valueOf(this.LJIIIZ));
                    String strValueOf5 = GeckoXAdapter.INVALID_BUCKET_ID;
                    if (j > 0) {
                        strValueOf = String.valueOf((this.LJIIIZ * 1000.0f) / j);
                    } else {
                        strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
                    }
                    linkedHashMap.put("fps", strValueOf);
                    linkedHashMap.put("first_frame_time", String.valueOf(this.LJI - this.LJFF));
                    int i = this.LJIIIZ;
                    String strValueOf6 = "0.00";
                    if (i <= 0) {
                        strValueOf2 = "0.00";
                    } else {
                        strValueOf2 = String.valueOf(this.LJIIJ / i);
                    }
                    linkedHashMap.put("avg_render_time", strValueOf2);
                    linkedHashMap.put("jank_cnt", String.valueOf(this.LJIIJJI.size()));
                    if (j <= 0) {
                        strValueOf3 = "0.00";
                    } else {
                        strValueOf3 = String.valueOf(CollectionsKt___CollectionsKt.sumOfLong(this.LJIIJJI) / j);
                    }
                    linkedHashMap.put("jank_rate", strValueOf3);
                    ConcurrentLinkedQueue<Long> concurrentLinkedQueue = this.LJIIJJI;
                    ArrayList arrayList = new ArrayList();
                    Iterator<Long> it = concurrentLinkedQueue.iterator();
                    while (it.hasNext()) {
                        Long next = it.next();
                        if (next.longValue() > this.LJIILLIIL.LJIIIIZZ) {
                            arrayList.add(next);
                        }
                    }
                    linkedHashMap.put("big_jank_cnt", String.valueOf(arrayList.size()));
                    if (j > 0) {
                        strValueOf6 = String.valueOf(CollectionsKt___CollectionsKt.sumOfLong(arrayList) / j);
                    }
                    linkedHashMap.put("big_jank_rate", strValueOf6);
                    linkedHashMap.put("player_frame_cnt", String.valueOf(this.LJIIL));
                    if (j > 0) {
                        strValueOf4 = String.valueOf((this.LJIIL * 1000.0f) / j);
                    } else {
                        strValueOf4 = GeckoXAdapter.INVALID_BUCKET_ID;
                    }
                    linkedHashMap.put("player_fps", strValueOf4);
                    int i2 = this.LJIIL;
                    if (i2 > 0) {
                        strValueOf5 = String.valueOf(this.LJIILJJIL / i2);
                    }
                    linkedHashMap.put("player_frame_interval", strValueOf5);
                    VideoInfo videoInfo = this.LIZIZ;
                    if (videoInfo != null) {
                        linkedHashMap.put("duration", String.valueOf(videoInfo.getDuration()));
                        linkedHashMap.put("video_width", String.valueOf(videoInfo.getVideoWidth()));
                        linkedHashMap.put("video_height", String.valueOf(videoInfo.getVideoHeight()));
                    }
                    linkedHashMap.put("surface_width", String.valueOf(this.LIZLLL));
                    linkedHashMap.put("surface_height", String.valueOf(this.LJ));
                    linkedHashMap.put("play_times", String.valueOf(this.LIZ));
                    DataSource.ScaleType scaleType = this.LIZJ;
                    if (scaleType == null || (strName = scaleType.name()) == null) {
                        strName = "";
                    }
                    linkedHashMap.put("scale_type", strName);
                    InterfaceC21406918jI interfaceC21406918jI = this.LJIILL;
                    if (interfaceC21406918jI != null) {
                        interfaceC21406918jI.LIZJ(linkedHashMap);
                    }
                }

                @Override // X.InterfaceC2354641Gzb
                public final void LIZ(DataSource.ScaleType scaleType) {
                    this.LIZJ = scaleType;
                }

                @Override // X.InterfaceC2354641Gzb
                public final void LIZIZ(InterfaceC21406918jI interfaceC21406918jI) {
                    this.LJIILL = interfaceC21406918jI;
                }

                @Override // X.InterfaceC2354641Gzb
                public final void LIZJ(VideoInfo videoInfo) {
                    this.LIZIZ = videoInfo;
                }

                {
                    this.LJIILLIIL = c2339031GaQ;
                }

                @Override // X.InterfaceC2354641Gzb
                public final void LIZLLL(long j) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    if (this.LJIIIZ == 0) {
                        this.LJI = jUptimeMillis;
                    } else {
                        long jUptimeMillis2 = SystemClock.uptimeMillis() - this.LJII;
                        if (jUptimeMillis2 > this.LJIILLIIL.LJII) {
                            this.LJIIJJI.add(Long.valueOf(jUptimeMillis2));
                        }
                    }
                    this.LJIIIZ++;
                    this.LJII = jUptimeMillis;
                    this.LJIIJ += jUptimeMillis - j;
                }

                @Override // X.InterfaceC2354641Gzb
                public final void LJFF(int i, int i2) {
                    this.LIZLLL = i;
                    this.LJ = i2;
                }
            };
        } else {
            interfaceC2354641Gzb = new InterfaceC2354641Gzb() { // from class: X.1CFJ
                @Override // X.InterfaceC2354641Gzb
                public final void LIZ(DataSource.ScaleType scaleType) {
                }

                @Override // X.InterfaceC2354641Gzb
                public final void LIZIZ(InterfaceC21406918jI interfaceC21406918jI) {
                }

                @Override // X.InterfaceC2354641Gzb
                public final void LIZJ(VideoInfo videoInfo) {
                }

                @Override // X.InterfaceC2354641Gzb
                public final void LIZLLL(long j) {
                }

                @Override // X.InterfaceC2354641Gzb
                public final void LJ() {
                }

                @Override // X.InterfaceC2354641Gzb
                public final void LJFF(int i, int i2) {
                }

                @Override // X.InterfaceC2354641Gzb
                public final void onFrameAvailable() {
                }

                @Override // X.InterfaceC2354641Gzb
                public final void onPlayEnd() {
                }
            };
        }
        this.y = interfaceC2354641Gzb;
        Context context = c2339031GaQ.LIZ;
        LifecycleOwner lifecycleOwner = c2339031GaQ.LIZIZ;
        String str = c2339031GaQ.LIZLLL;
        this.f = context;
        this.u = lifecycleOwner;
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver(this);
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(str, c2339031GaQ.LJ);
        this.l = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler2 = new TransmitHandler(this.l.getLooper(), this);
        QmiHandler.setName2(transmitHandler2, "PlayerController_init_workHandler");
        this.j = transmitHandler2;
        int i = c2339031GaQ.LIZJ;
        boolean z = c2339031GaQ.LJIIJJI;
        if (i == 1) {
            this.f4945m = new C2354801Gzr(this.f);
        } else {
            this.f4945m = new C2354791Gzq(this.f);
        }
        this.f4945m.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f4945m.setPlayerController(this);
        InterfaceC2354591GzW interfaceC2354591GzW = this.f4945m;
        interfaceC2354591GzW.setVideoRenderer(new C2354731Gzk(interfaceC2354591GzW, c2339031GaQ, this.j, interfaceC2354641Gzb));
        this.f4945m.setEnableElementEvent(z);
        this.f4945m.setConfiguration(c2339031GaQ);
        this.i = c658060Pkn;
        c2354581GzV.LIZ = c658060Pkn;
        LJIILLIIL(LJIIL(10, null));
    }

    public final void LJIILIIL(int i, int i2, String str, boolean z) {
        String strLJI;
        InterfaceC21406918jI interfaceC21406918jI = this.g;
        if (interfaceC21406918jI == null) {
            return;
        }
        InterfaceC2354601GzX<C658060Pkn<C658060Pkn>> interfaceC2354601GzX = this.i;
        if (interfaceC2354601GzX != null) {
            strLJI = interfaceC2354601GzX.LJI();
        } else {
            strLJI = "unknown";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", messageId: ");
        sb.append(this.a);
        interfaceC21406918jI.LIZ(i, i2, strLJI, StringBuilderCache.release(sb), z);
    }
}
