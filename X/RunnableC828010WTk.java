package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.monitor.BlackScreenDetector;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WTk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC828010WTk implements Runnable {
    public static final RunnableC828010WTk a = new RunnableC828010WTk();
    public CallbackRunnable _d_p;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.0WTl] */
    @Override // java.lang.Runnable
    public final void run() {
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof IMainActivity) && ((IMainActivity) topActivity).onFeedPage()) {
            Lazy lazy = BlackScreenDetector.LIZ;
            if (Build.VERSION.SDK_INT > 26 && topActivity.getWindow() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(topActivity.getWindow()) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(topActivity.getWindow()).getWidth() != 0) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(topActivity.getWindow());
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                Rect rect = new Rect(0, (int) (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight() * 0.5f), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight());
                final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(rect.width(), rect.height(), Bitmap.Config.RGB_565);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                try {
                    BlackScreenDetector.LIZ(topActivity.getWindow(), rect, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0WTl
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i) {
                            boolean z = true;
                            if (i == 0) {
                                Lazy lazy2 = BlackScreenDetector.LIZ;
                                Rect rect2 = new Rect(0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight());
                                int[][] iArr = new int[400][];
                                for (int i2 = 0; i2 < 400; i2++) {
                                    iArr[i2] = new int[2];
                                }
                                int i3 = 0;
                                do {
                                    iArr[i3][0] = ((int) (((Math.random() * 1.0d) + 0.0d) * rect2.width())) + rect2.left;
                                    iArr[i3][1] = ((int) (((Math.random() * 1.0d) + 0.0d) * rect2.height())) + rect2.top;
                                    i3++;
                                } while (i3 < 400);
                                Lazy lazy3 = BlackScreenDetector.LIZ;
                                Bitmap bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                if (bitmap != null) {
                                    int i4 = 0;
                                    do {
                                        int[] iArr2 = iArr[i4];
                                        if (iArr2.length == 2) {
                                            int i5 = iArr2[0];
                                            int i6 = iArr2[1];
                                            if (i5 >= 0 && i6 >= 0 && i5 < bitmap.getWidth() && i6 < bitmap.getHeight()) {
                                                int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, i5, i6);
                                                float[] fArr = new float[3];
                                                Color.colorToHSV(iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel, fArr);
                                                if (fArr[2] < 0.1f && fArr[1] < 0.1f) {
                                                    i4++;
                                                } else {
                                                    z = false;
                                                    break;
                                                }
                                            } else {
                                                throw new IllegalArgumentException("Coordinates out of bounds");
                                            }
                                        } else {
                                            throw new IllegalArgumentException("Each coordinate must have exactly two elements");
                                        }
                                    } while (i4 < 400);
                                    Lazy lazy4 = BlackScreenDetector.LIZ;
                                    BlackScreenDetector.LIZIZ(0, System.currentTimeMillis() - jCurrentTimeMillis, z);
                                    return;
                                }
                                throw new IllegalArgumentException("Invalid bitmap or coordinates");
                            }
                            Lazy lazy5 = BlackScreenDetector.LIZ;
                            BlackScreenDetector.LIZIZ(1, System.currentTimeMillis() - jCurrentTimeMillis, false);
                        }
                    }, (Handler) BlackScreenDetector.LIZ.getValue());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mon.bla2", "det1blascr", "java/lang/Exception", ProfileManager.VERSION);
                    BlackScreenDetector.LIZIZ(2, System.currentTimeMillis() - jCurrentTimeMillis, false);
                }
            }
        }
    }
}
