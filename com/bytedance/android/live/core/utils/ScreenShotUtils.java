package com.bytedance.android.live.core.utils;

import X.InterfaceC1951407dt;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS21S0500000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ScreenShotUtils {
    public static InterfaceC1951407dt LIZ;

    @JvmStatic
    public static final void LIZ(Activity activity, final Function1<? super Bitmap, Unit> callback) {
        Window window;
        ILivePlayerClient iLivePlayerClientCurrentClient;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (activity != null && (window = activity.getWindow()) != null) {
            final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            InterfaceC1951407dt interfaceC1951407dt = LIZ;
            if (interfaceC1951407dt != null && (iLivePlayerClientCurrentClient = interfaceC1951407dt.currentClient()) != null) {
                iLivePlayerClientCurrentClient.saveFrame(new ALambdaS21S0500000_3(iLivePlayerClientCurrentClient, (ILivePlayerClient) canvas, (Canvas) window, (Window) callback, (Function1<? super Bitmap, Unit>) bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, (Bitmap) 0));
                return;
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).draw(canvas);
                TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), new Runnable() { // from class: X.024s
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        callback.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    }
                });
                return;
            }
        }
        ALogger.w("ScreenShotUtils", "window为空，截屏失败");
    }
}
