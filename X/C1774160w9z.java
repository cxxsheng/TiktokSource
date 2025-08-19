package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.ImageReader;
import android.os.Handler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774160w9z {
    public final Handler LIZ;
    public final long LIZIZ;
    public final Bitmap.Config LIZJ;
    public final Long LIZLLL;
    public final ImageReader LJ;
    public volatile boolean LJFF;
    public long LJI;

    public C1774160w9z(int i, int i2, int i3, HandlerC1774190wA2 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = handler;
        this.LIZIZ = 0L;
        this.LIZJ = null;
        this.LIZLLL = null;
        ImageReader imageReaderNewInstance = ImageReader.newInstance(i, i2, i3, 3);
        Intrinsics.checkNotNullExpressionValue(imageReaderNewInstance, "newInstance(screenWidth,…, pixelFormat, maxImages)");
        this.LJ = imageReaderNewInstance;
    }

    public static Bitmap LIZIZ(int i, int i2, ByteBuffer byteBuffer, C1774150w9y option) {
        Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
        Intrinsics.checkNotNullParameter(option, "option");
        try {
            Bitmap.Config config = option.LIZIZ;
            if (config == null) {
                C1774210wA4 c1774210wA4 = C1774220wA5.LIZ;
                Bitmap bitmapLIZIZ = C1774220wA5.LIZIZ(i, i2, option.LIZ);
                bitmapLIZIZ.copyPixelsFromBuffer(byteBuffer);
                return bitmapLIZIZ;
            }
            return LIZ(i, i2, option.LIZ, config, byteBuffer);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.liv7.co.liv52", "cbit", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("LiveCastImageDecoder", "createBitmap error:", e);
            return null;
        }
    }

    public static Bitmap LIZ(int i, int i2, Bitmap.Config config, Bitmap.Config config2, ByteBuffer byteBuffer) {
        try {
            Bitmap bitmapLIZIZ = C1774220wA5.LIZIZ(i, i2, config);
            bitmapLIZIZ.copyPixelsFromBuffer(byteBuffer);
            Bitmap bitmapLIZIZ2 = C1774220wA5.LIZIZ(i, i2, config2);
            Canvas canvas = new Canvas();
            canvas.setBitmap(bitmapLIZIZ2);
            canvas.drawBitmap(bitmapLIZIZ, 0.0f, 0.0f, new Paint());
            C1774220wA5.LIZJ(bitmapLIZIZ);
            return bitmapLIZIZ2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.liv7.co.liv52", "con1tpre19for", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("LiveCastImageDecoder", "convertToPreferredFormat fail:", e);
            return null;
        }
    }
}
