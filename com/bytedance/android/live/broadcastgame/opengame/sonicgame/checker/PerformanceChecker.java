package com.bytedance.android.live.broadcastgame.opengame.sonicgame.checker;

import O.O;
import X.C0ZRR;
import X.C1476540oPx;
import X.PixelCopyOnPixelCopyFinishedListenerC619880OCx;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginInstance;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PerformanceChecker {
    public final ILivePluginInstance LIZ;
    public final PluginContext LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public PerformanceChecker(ILivePluginInstance iLivePluginInstance, PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.LIZ = iLivePluginInstance;
        this.LIZIZ = pluginContext;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 410));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 409));
    }

    public final void LIZ(final long j, final boolean z, final String loadResult, C0ZRR config, final Window window, boolean z2) {
        final Bitmap bitmapLIZ;
        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
        Intrinsics.checkNotNullParameter(config, "config");
        final C1476540oPx c1476540oPx = (C1476540oPx) this.LIZLLL.getValue();
        c1476540oPx.getClass();
        if (Build.VERSION.SDK_INT >= 26 && window != null && c1476540oPx.LIZIZ < c1476540oPx.LIZJ) {
            boolean z3 = true;
            if (c1476540oPx.LIZIZ == 0) {
                c1476540oPx.LIZIZ++;
                if (j >= c1476540oPx.LIZLLL) {
                    z3 = false;
                }
                c1476540oPx.LJ = z3;
            } else {
                if (!c1476540oPx.LJ) {
                    return;
                }
                c1476540oPx.LJ = false;
                c1476540oPx.LIZIZ++;
            }
            if (Intrinsics.areEqual(loadResult, "sonic_game_load_fail")) {
                c1476540oPx.LJ = false;
                return;
            }
            if (!Intrinsics.areEqual(loadResult, "sonic_game_load_unknown") && z) {
                final Rect rectLIZIZ = config.LIZIZ();
                if (rectLIZIZ == null || (bitmapLIZ = config.LIZ()) == null) {
                    return;
                }
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("game_black_screen_checker");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                final TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                QmiHandler.setName2(transmitHandler, "GameBlackScreenMonitor_realCheckBlackScreen_handler");
                final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.live.broadcastgame.opengame.sonicgame.checker.GameBlackScreenMonitor$realCheckBlackScreen$detectionTask$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public static void LIZ(Window window2, Rect rect, Bitmap bitmap, PixelCopyOnPixelCopyFinishedListenerC619880OCx pixelCopyOnPixelCopyFinishedListenerC619880OCx, Handler handler) {
                        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                            PixelCopy.request(window2, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC619880OCx, handler);
                            return;
                        }
                        Object[] objArr = {window2, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC619880OCx, handler};
                        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                            PixelCopy.request(window2, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC619880OCx, handler);
                            return;
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Window;Landroid/graphics/Rect;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                        extraInfo.setHashTokenValue(-262448365);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                        PixelCopy.request(window2, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC619880OCx, handler);
                    }

                    /* JADX WARN: Type inference failed for: r3v1, types: [X.0OCx] */
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        try {
                            Window window2 = window;
                            Rect rect = rectLIZIZ;
                            final Bitmap bitmap = bitmapLIZ;
                            final C1476540oPx c1476540oPx2 = c1476540oPx;
                            final boolean z4 = z;
                            final long j2 = j;
                            final String str = loadResult;
                            LIZ(window2, rect, bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0OCx
                                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                                public final void onPixelCopyFinished(int i) {
                                    if (i == 0) {
                                        Bitmap bitmap2 = bitmap;
                                        int width = bitmap2.getWidth();
                                        int height = bitmap2.getHeight();
                                        Pair pair = null;
                                        if (width > 0 && height > 0) {
                                            int i2 = width * height;
                                            int[] iArr = new int[i2];
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap2, iArr, 0, width, 0, 0, width, height);
                                            int i3 = iArr[0];
                                            int i4 = 0;
                                            while (true) {
                                                if (i4 < i2) {
                                                    if (i3 != iArr[i4]) {
                                                        pair = new Pair(Boolean.FALSE, null);
                                                        break;
                                                    }
                                                    i4++;
                                                } else {
                                                    Boolean bool = Boolean.TRUE;
                                                    AFLambdaS353S0000000_1 aFLambdaS353S0000000_1 = AFLambdaS353S0000000_1.get$arr$(8);
                                                    String hexString = Integer.toHexString(Color.alpha(i3));
                                                    Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
                                                    String str2 = (String) aFLambdaS353S0000000_1.invoke(hexString);
                                                    String hexString2 = Integer.toHexString(Color.red(i3));
                                                    Intrinsics.checkNotNullExpressionValue(hexString2, "toHexString(...)");
                                                    String str3 = (String) aFLambdaS353S0000000_1.invoke(hexString2);
                                                    String hexString3 = Integer.toHexString(Color.green(i3));
                                                    Intrinsics.checkNotNullExpressionValue(hexString3, "toHexString(...)");
                                                    String str4 = (String) aFLambdaS353S0000000_1.invoke(hexString3);
                                                    String hexString4 = Integer.toHexString(Color.blue(i3));
                                                    Intrinsics.checkNotNullExpressionValue(hexString4, "toHexString(...)");
                                                    String strC = O.C("0x", str2, str3, str4, (String) aFLambdaS353S0000000_1.invoke(hexString4));
                                                    Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
                                                    pair = new Pair(bool, strC);
                                                    break;
                                                }
                                            }
                                        }
                                        bitmap.recycle();
                                        if (pair != null) {
                                            C1476540oPx c1476540oPx3 = c1476540oPx2;
                                            boolean z5 = z4;
                                            long j3 = j2;
                                            String str5 = str;
                                            if (((Boolean) pair.getFirst()).booleanValue()) {
                                                c1476540oPx3.LIZ(str5, c1476540oPx3.LIZIZ, true, z5, (String) pair.getSecond(), j3);
                                                return;
                                            } else {
                                                c1476540oPx3.LIZ(str5, c1476540oPx3.LIZIZ, false, z5, null, j3);
                                                c1476540oPx3.LJ = false;
                                                return;
                                            }
                                        }
                                        return;
                                    }
                                    bitmap.recycle();
                                }
                            }, transmitHandler);
                        } catch (IllegalArgumentException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.son1.che.GameBlackScreenMonitor$realCheckBlackScreen$detectionTask$1", "inv1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (z2) {
                    transmitHandler.post(new Runnable() { // from class: X.0JZd
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            function0.invoke();
                        }
                    });
                    return;
                } else {
                    function0.invoke();
                    return;
                }
            }
            c1476540oPx.LIZ(loadResult, c1476540oPx.LIZIZ, true, z, "uncheck", j);
        }
    }
}
