package X;

import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.media.Image;
import android.media.ImageReader;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.livedetect.view.LiveDetectView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.nio.ByteBuffer;
import java.util.concurrent.ArrayBlockingQueue;

/* renamed from: X.0wAH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774340wAH implements ImageReader.OnImageAvailableListener {
    public C0WMF a;
    public final C1774410wAO b;
    public C0WO4 c;
    public boolean d;

    public final void LIZJ() {
        C0WO4 c0wo4 = this.c;
        if (c0wo4 != null) {
            c0wo4.v = null;
            c0wo4.x.set(true);
            c0wo4.w.set(true);
            ArrayBlockingQueue<C0X8L> arrayBlockingQueue = c0wo4.u;
            if (arrayBlockingQueue != null) {
                arrayBlockingQueue.clear();
            }
            c0wo4.interrupt();
            this.c = null;
        }
        this.a = null;
    }

    public final void LIZIZ(C0X8L c0x8l) {
        C0WO4 c0wo4 = this.c;
        if (c0wo4 == null) {
            C0WO4 c0wo42 = new C0WO4(this.a);
            this.c = c0wo42;
            c0wo42.LJ(c0x8l);
            ThreadMethodProxy.start(this.c);
            return;
        }
        c0wo4.LJ(c0x8l);
    }

    public static byte[] LIZ(Image image) {
        int i;
        int i2;
        int format = image.getFormat();
        int i3 = 1;
        if (format != 17 && format != 35 && format != 842094169) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can't convert Image to byte array, format ");
            sb.append(image.getFormat());
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        Rect cropRect = image.getCropRect();
        int format2 = image.getFormat();
        int iWidth = cropRect.width();
        int iHeight = cropRect.height();
        Image.Plane[] planes = image.getPlanes();
        int i4 = iWidth * iHeight;
        byte[] bArr = new byte[(ImageFormat.getBitsPerPixel(format2) * i4) / 8];
        byte[] bArr2 = new byte[planes[0].getRowStride()];
        int i5 = 0;
        int i6 = 0;
        while (i5 < planes.length) {
            if (i5 != 0) {
                if (i5 != i3) {
                    if (i5 == 2) {
                        i6 = (int) (i4 * 1.25d);
                    }
                } else {
                    i6 = i4;
                }
            } else {
                i6 = 0;
            }
            ByteBuffer buffer = planes[i5].getBuffer();
            int rowStride = planes[i5].getRowStride();
            int pixelStride = planes[i5].getPixelStride();
            if (i5 == 0) {
                i = 0;
            } else {
                i = 1;
            }
            int i7 = iWidth >> i;
            int i8 = iHeight >> i;
            buffer.position(((cropRect.top >> i) * rowStride) + ((cropRect.left >> i) * pixelStride));
            for (int i9 = 0; i9 < i8; i9++) {
                if (pixelStride == 1) {
                    buffer.get(bArr, i6, i7);
                    i6 += i7;
                    i2 = i7;
                } else {
                    i2 = ((i7 - 1) * pixelStride) + 1;
                    buffer.get(bArr2, 0, i2);
                    for (int i10 = 0; i10 < i7; i10++) {
                        bArr[i6] = bArr2[i10 * pixelStride];
                        i6++;
                    }
                }
                if (i9 < i8 - 1) {
                    buffer.position((buffer.position() + rowStride) - i2);
                }
            }
            i5++;
            i3 = 1;
        }
        return bArr;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        TransmitHandler transmitHandler;
        int i;
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        Image imageAcquireNextImage = null;
        try {
            try {
                imageAcquireNextImage = imageReader.acquireNextImage();
                if (!this.d) {
                    StringBuilder sb = new StringBuilder("image_width:");
                    if (imageAcquireNextImage == null) {
                        objValueOf = "0";
                    } else {
                        objValueOf = Integer.valueOf(imageAcquireNextImage.getWidth());
                    }
                    sb.append(objValueOf);
                    sb.append(";image_height:");
                    if (imageAcquireNextImage == null) {
                        objValueOf2 = "0";
                    } else {
                        objValueOf2 = Integer.valueOf(imageAcquireNextImage.getHeight());
                    }
                    sb.append(objValueOf2);
                    sb.append(";image_format:");
                    if (imageAcquireNextImage == null) {
                        objValueOf3 = "0";
                    } else {
                        objValueOf3 = Integer.valueOf(imageAcquireNextImage.getFormat());
                    }
                    sb.append(objValueOf3);
                    C0WMG.LIZIZ().LIZJ("onImageAvailable", sb.toString());
                    this.d = true;
                }
                int width = imageAcquireNextImage.getWidth();
                int height = imageAcquireNextImage.getHeight();
                byte[] bArrLIZ = LIZ(imageAcquireNextImage);
                if (bArrLIZ.length > 0) {
                    C1774410wAO c1774410wAO = this.b;
                    synchronized (c1774410wAO) {
                        i = c1774410wAO.LIZLLL;
                    }
                    LIZIZ(new C0X8L(width, height, i, bArrLIZ));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.cam1.CameraFrameDataReader", "oimava", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                C0WMF c0wmf = this.a;
                if (c0wmf != null) {
                    LiveDetectView liveDetectView = (LiveDetectView) c0wmf;
                    if (liveDetectView.f != null && (transmitHandler = liveDetectView.c) != null) {
                        transmitHandler.post(new RunnableC826060WLx(liveDetectView, 40003, e));
                    }
                }
                if (0 == 0) {
                    return;
                }
            }
            imageAcquireNextImage.close();
        } catch (Throwable th) {
            if (0 != 0) {
                imageAcquireNextImage.close();
            }
            throw th;
        }
    }

    public C1774340wAH(C0WMF c0wmf, C1774410wAO c1774410wAO) {
        this.a = c0wmf;
        this.b = c1774410wAO;
    }
}
