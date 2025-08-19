package cn.everphoto.sdk.extension;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes30.dex */
public final class BitmapProcessor {
    public static final BitmapProcessor INSTANCE = new BitmapProcessor();

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("ec_jpeg_decoder");
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    private final native BitmapInfo decode(String str, int i);

    private final Bitmap handlePreferConfig(Bitmap bitmap, BitmapFactory.Options options) {
        if (bitmap == null || bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
            return bitmap;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(byteArrayInputStream, null, options);
    }

    public final int calculateSample(int i, int i2, int i3) {
        if (i2 > i) {
            i = i2;
        }
        if (i > i3) {
            return (int) Math.ceil(i / i3);
        }
        return 1;
    }

    public final Bitmap getBitmap(String filePath, int i) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        System.currentTimeMillis();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(filePath, options);
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        options.inJustDecodeBounds = false;
        options.inSampleSize = calculateSample(i2, i3, i);
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        return handlePreferConfig(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(filePath, options), options);
    }

    public final BitmapInfo getBitmapInfo(String filePath, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        int iCalculateSample = calculateSample(i, i2, i3);
        try {
            boolean z = StringsKt__StringsJVMKt.endsWith$default(filePath, "jpg", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(filePath, "jpeg", false, 2, null);
            if (iCalculateSample <= 8 && z) {
                return decode(filePath, i3);
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        Bitmap bitmap = getBitmap(filePath, i3);
        BitmapInfo bitmapInfo = new BitmapInfo();
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmapInfo.setBuffer(getBytes(bitmap));
            bitmapInfo.setWidth(bitmap.getWidth());
            bitmapInfo.setHeight(bitmap.getHeight());
            bitmapInfo.setStride(bitmap.getRowBytes());
        }
        return bitmapInfo;
    }

    public final byte[] getBytes(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "buf.array()");
        return bArrArray;
    }
}
