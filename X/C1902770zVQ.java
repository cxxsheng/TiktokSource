package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.0zVQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902770zVQ {
    public static final ConcurrentHashMap<Integer, LinkedBlockingQueue<Bitmap>> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(LottieDrawable lottieDrawable, DisplayMetrics displayMetrics) {
        Bitmap bitmapLIZ = C0OA8.LIZ(lottieDrawable, Bitmap.Config.ARGB_8888, displayMetrics);
        int iHashCode = lottieDrawable.hashCode();
        ConcurrentHashMap<Integer, LinkedBlockingQueue<Bitmap>> concurrentHashMap = LIZ;
        if (concurrentHashMap.get(Integer.valueOf(iHashCode)) == null) {
            concurrentHashMap.put(Integer.valueOf(iHashCode), new LinkedBlockingQueue<>());
        }
        if (bitmapLIZ != null) {
            LottieAnimationView host = lottieDrawable.getHost();
            if (host != null) {
                try {
                    Canvas canvas = new Canvas(bitmapLIZ);
                    canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    if (host.getBackground() != null) {
                        host.getBackground().setBounds(0, 0, bitmapLIZ.getWidth(), bitmapLIZ.getHeight());
                        if ((host.getScrollX() | GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(host)) == 0) {
                            host.getBackground().draw(canvas);
                        } else {
                            canvas.translate(host.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(host));
                            host.getBackground().draw(canvas);
                            canvas.translate(-host.getScrollX(), -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(host));
                        }
                    }
                    if (host.getImageMatrix() == null && host.getPaddingTop() == 0 && host.getPaddingLeft() == 0) {
                        lottieDrawable.drawNewVersion(canvas);
                    } else {
                        int saveCount = canvas.getSaveCount();
                        canvas.save();
                        if (host.getCropToPadding()) {
                            canvas.clipRect(host.getScrollX() + host.getPaddingLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(host) + host.getPaddingTop(), ((host.getScrollX() + host.getRight()) - host.getLeft()) - host.getPaddingRight(), ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(host) + host.getBottom()) - host.getTop()) - host.getPaddingBottom());
                        }
                        canvas.translate(host.getPaddingLeft(), host.getPaddingTop());
                        if (host.getImageMatrix() != null) {
                            canvas.concat(host.getImageMatrix());
                        }
                        lottieDrawable.drawNewVersion(canvas);
                        canvas.restoreToCount(saveCount);
                    }
                    LinkedBlockingQueue<Bitmap> linkedBlockingQueue = concurrentHashMap.get(Integer.valueOf(iHashCode));
                    if (linkedBlockingQueue != null) {
                        synchronized (linkedBlockingQueue) {
                            linkedBlockingQueue.add(bitmapLIZ);
                        }
                    }
                } catch (Exception unused) {
                    boolean z = C2368421Hgj.LIZ;
                }
            }
            if (C2368421Hgj.LIZ) {
                if (C1902780zVR.LIZ == null) {
                    C1902780zVR.LIZ = new Random();
                }
                C1902780zVR.LIZ.nextFloat();
            }
        }
    }
}
