package X;

import android.os.Build;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QY3, reason: invalid class name */
/* loaded from: classes9.dex */
public abstract class C0QY3 extends AbstractC1795460wiL {
    public final TransmitHandler a;
    public TTVideoEngine b;
    public final C0QY5 c;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0QY5] */
    public C0QY3() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AbsVideoEngineExtListener_<init>_mainHandler");
        this.a = transmitHandler;
        this.c = new Runnable() { // from class: X.0QY5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C0QY3 c0qy3 = this.a;
                TTVideoEngine tTVideoEngine = c0qy3.b;
                if (tTVideoEngine != null) {
                    final int currentPlaybackTime = tTVideoEngine.getCurrentPlaybackTime();
                    Runnable runnable = new Runnable() { // from class: X.0QY4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i;
                            C0QY3 c0qy32 = c0qy3;
                            int i2 = currentPlaybackTime;
                            C0QY2 c0qy2 = (C0QY2) c0qy32;
                            if (c0qy2.d.c2()) {
                                TTVideoEngine tTVideoEngine2 = c0qy2.d.f;
                                TTVideoEngine tTVideoEngine3 = null;
                                if (tTVideoEngine2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                                    tTVideoEngine2 = null;
                                }
                                if (i2 >= tTVideoEngine2.getDuration()) {
                                    TTVideoEngine tTVideoEngine4 = c0qy2.d.f;
                                    if (tTVideoEngine4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                                        tTVideoEngine4 = null;
                                    }
                                    tTVideoEngine4.seekTo(0, null);
                                    ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = c0qy2.d.q;
                                    if (toolsCustomizedUISeekBar != null) {
                                        toolsCustomizedUISeekBar.setProgress(0);
                                        return;
                                    }
                                    return;
                                }
                                TTVideoEngine tTVideoEngine5 = c0qy2.d.f;
                                if (tTVideoEngine5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("videoEngine");
                                } else {
                                    tTVideoEngine3 = tTVideoEngine5;
                                }
                                if (tTVideoEngine3.getDuration() > 500 && 1 <= (i = c0qy2.d.x - i2) && i < 500) {
                                    return;
                                }
                                if (Build.VERSION.SDK_INT < 24 || (i2 >= 0 && i2 < 151)) {
                                    ToolsCustomizedUISeekBar toolsCustomizedUISeekBar2 = c0qy2.d.q;
                                    if (toolsCustomizedUISeekBar2 == null) {
                                        return;
                                    }
                                    toolsCustomizedUISeekBar2.setProgress(i2);
                                    return;
                                }
                                ToolsCustomizedUISeekBar toolsCustomizedUISeekBar3 = c0qy2.d.q;
                                if (toolsCustomizedUISeekBar3 == null) {
                                    return;
                                }
                                toolsCustomizedUISeekBar3.setProgress(i2, true);
                            }
                        }
                    };
                    if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                        runnable.run();
                    } else {
                        c0qy3.a.post(runnable);
                    }
                }
                C0QY3 c0qy32 = this.a;
                c0qy32.a.postDelayed(c0qy32.c, 100L);
            }
        };
    }

    @Override // X.AbstractC1795460wiL, com.ss.ttvideoengine.VideoEngineListener
    public void onError(Error error) {
        LIZ(false);
    }

    @Override // X.AbstractC1795460wiL, com.ss.ttvideoengine.VideoEngineListener
    public void onPrepared(TTVideoEngine tTVideoEngine) {
        if (tTVideoEngine != null && !Intrinsics.areEqual(tTVideoEngine, this.b)) {
            this.b = tTVideoEngine;
        }
    }

    public final void LIZ(boolean z) {
        QmiHandler.removeCallbacks2(this.a, this.c);
        if (z) {
            this.a.postDelayed(this.c, 100L);
        }
    }

    @Override // X.AbstractC1795460wiL, com.ss.ttvideoengine.VideoEngineListener
    public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
        if (i != 1) {
            if (i == 2) {
                LIZ(false);
                return;
            }
            return;
        }
        LIZ(true);
    }

    @Override // X.AbstractC1795460wiL, com.ss.ttvideoengine.VideoEngineListener
    public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LIZ(false);
                    return;
                }
                return;
            }
            LIZ(false);
            return;
        }
        LIZ(true);
    }
}
