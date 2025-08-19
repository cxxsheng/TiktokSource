package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.BitmapUtils;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KfO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527310KfO {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZLLL(String path) {
        boolean z;
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(path, "path");
        VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(path);
        if (videoFileInfo != null && (i2 = videoFileInfo.height) != 0 && (i3 = videoFileInfo.width) != 0) {
            if (videoFileInfo.rotation % 180 != 0) {
                return new Pair(Integer.valueOf(i2), Integer.valueOf(videoFileInfo.width));
            }
            return new Pair(Integer.valueOf(i3), Integer.valueOf(videoFileInfo.height));
        }
        int pictureDegree = BitmapUtils.readPictureDegree(path);
        if (pictureDegree != 90 && pictureDegree != 270) {
            z = false;
        } else {
            z = true;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(path, options);
        int i4 = options.outWidth;
        if (i4 > 0 && (i = options.outHeight) > 0) {
            if (z) {
                return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(options.outWidth));
            }
            return TuplesKt.to(Integer.valueOf(i4), Integer.valueOf(options.outHeight));
        }
        return TuplesKt.to(0, 0);
    }

    public static File LIZ(String filePath, File targetFilePath) {
        Bitmap bitmapRotateBitmap;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(targetFilePath, "targetFilePath");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(filePath, options);
        int iLJ = FileMetaInfoQueryManager.LJ(38, filePath);
        if (iLJ == 0) {
            return new File(filePath);
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(filePath);
        if (iLJ > 0) {
            bitmapRotateBitmap = BitmapUtils.rotateBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, iLJ);
        } else {
            bitmapRotateBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(targetFilePath);
        Throwable th = null;
        try {
            bitmapRotateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            CloseableKt.closeFinally(fileOutputStream, null);
            if (!Intrinsics.areEqual(bitmapRotateBitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile)) {
                bitmapRotateBitmap.recycle();
            }
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
            return targetFilePath;
        } finally {
        }
    }

    public static Bitmap LIZJ(int i, int i2, String filePath) {
        int i3;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(filePath, options);
        int iLJ = FileMetaInfoQueryManager.LJ(38, filePath);
        if (iLJ != 90 && iLJ != 270) {
            i3 = options.outWidth;
            i4 = options.outHeight;
        } else {
            i3 = options.outHeight;
            i4 = options.outWidth;
        }
        if (i4 <= i2 && i3 <= i) {
            i5 = 1;
        } else {
            int i6 = i4 / 2;
            int i7 = i3 / 2;
            i5 = 1;
            while (i6 / i5 >= i2 && i7 / i5 >= i) {
                i5 *= 2;
            }
        }
        options.inSampleSize = i5;
        options.inJustDecodeBounds = false;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(filePath, options);
        if (iLJ != 0) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = BitmapUtils.rotateBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, iLJ);
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, i, i2, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
        if (!Intrinsics.areEqual(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile)) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
    }

    public static String LIZIZ(String filePath, int i, int i2, String targetFilePath, Bitmap.CompressFormat format) {
        int i3;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(targetFilePath, "targetFilePath");
        Intrinsics.checkNotNullParameter(format, "format");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(filePath, options);
        int pictureDegree = BitmapUtils.readPictureDegree(filePath);
        if (pictureDegree != 90 && pictureDegree != 270) {
            i3 = options.outWidth;
            i4 = options.outHeight;
        } else {
            i3 = options.outHeight;
            i4 = options.outWidth;
        }
        if (i4 <= i2 && i3 <= i) {
            i5 = 1;
        } else {
            int i6 = i4 / 2;
            int i7 = i3 / 2;
            i5 = 1;
            while (i6 / i5 >= i2 && i7 / i5 >= i) {
                i5 *= 2;
            }
        }
        options.inSampleSize = i5;
        options.inJustDecodeBounds = false;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(filePath, options);
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile == null || (pictureDegree != 0 && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = BitmapUtils.rotateBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, pictureDegree)) == null)) {
            return null;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, i, i2, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
        if (!Intrinsics.areEqual(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile)) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
        }
        if (!C540660L2f.LJII(100, format, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, new File(targetFilePath))) {
            return null;
        }
        return targetFilePath;
    }
}
