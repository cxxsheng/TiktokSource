package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WjG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835470WjG {
    public static void LIZ(View view) {
        ViewGroup viewGroup;
        ALog.i("ImageBallView", "cancelAnimation with view");
        if (view.isAttachedToWindow()) {
            View rootView = view.getRootView();
            if ((rootView instanceof ViewGroup) && (viewGroup = (ViewGroup) rootView) != null) {
                try {
                    int childCount = viewGroup.getChildCount();
                    while (true) {
                        childCount--;
                        if (childCount >= 0) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C04EJ) {
                                ((C04EJ) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).c.cancel();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                            }
                        } else {
                            return;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.del1.ly.w.ima47", "can1aniint1", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("ImageBallView", "cancelAnimation exception:" + e);
                    EnsureManager.ensureNotReachHere(e, "cancelAnimation error");
                }
            }
        }
    }

    public static void LIZJ(Context context, final String url, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preLoadImage:");
        sb.append(url);
        sb.append(':');
        sb.append(z);
        ALog.i("ImageBallView", StringBuilderCache.release(sb));
        Uri uri = Uri.parse(url);
        if (!z) {
            InterfaceC1214770hbk interfaceC1214770hbkLIZ = Lighten.LIZ();
            if (interfaceC1214770hbkLIZ != null && interfaceC1214770hbkLIZ.LIZJ(uri) != null) {
                return;
            }
            InterfaceC1214770hbk interfaceC1214770hbkLIZ2 = Lighten.LIZ();
            if (interfaceC1214770hbkLIZ2 != null && interfaceC1214770hbkLIZ2.LJIIIIZZ(uri)) {
                return;
            }
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(url);
        lightenImageRequestBuilderLoad.with(context);
        lightenImageRequestBuilderLoad.callerId("delivery");
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0WjH
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                ALog.e("ImageBallView", "preLoadImage load bitmap onFailed");
                EnsureManager.ensureNotReachHere(th, "preLoadImage error");
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                InterfaceC1214770hbk interfaceC1214770hbkLIZ3;
                if (bitmap != null) {
                    String str = url;
                    Bitmap bitmapLIZIZ = C835470WjG.LIZIZ(Math.min(bitmap.getWidth(), bitmap.getHeight()), bitmap, bitmap.getWidth(), bitmap.getHeight());
                    if (bitmapLIZIZ != null && (interfaceC1214770hbkLIZ3 = Lighten.LIZ()) != null) {
                        interfaceC1214770hbkLIZ3.LJ(bitmapLIZIZ, Uri.parse(str));
                    }
                }
            }
        });
    }

    public static Bitmap LIZIZ(int i, Bitmap bitmap, int i2, int i3) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, i, i);
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), i / 2.0f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, new Rect((i2 - i) / 2, (i3 - i) / 2, (i2 + i) / 2, (i3 + i) / 2), rect, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:7|(6:9|(0)|36|(1:38)(1:45)|39|(2:41|(2:43|44)(1:51))(2:46|47))(1:12)|48|13|(1:24)(2:17|(7:19|(1:21)|(1:23)|36|(0)(0)|39|(0)(0)))|25|(2:27|(1:29))|30|(2:34|35)|36|(0)(0)|39|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c9, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ca, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, "c.s.a.u.aw.p.del1.ly.w.ima47", "stani", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r4 = com.bytedance.memoryx.StringBuilderCache.get();
        r4.append("get cache bitmap error:");
        r4.append(r8);
        com.ss.android.agilelogger.ALog.e("ImageBallView", com.bytedance.memoryx.StringBuilderCache.release(r4));
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(android.app.Activity r9, android.view.View r10, android.graphics.Point r11, android.graphics.Point r12, final android.graphics.Point r13, java.lang.String r14, int r15, int r16, long r17) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C835470WjG.LIZLLL(android.app.Activity, android.view.View, android.graphics.Point, android.graphics.Point, android.graphics.Point, java.lang.String, int, int, long):void");
    }
}
