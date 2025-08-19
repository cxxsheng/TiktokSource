package X;

import O.O;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KlR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531060KlR {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feedback");
        sb.append(File.separator);
        sb.append("upload");
        File fileLJIIIZ = FileHelper.LJIIIZ(StringBuilderCache.release(sb));
        if (fileLJIIIZ != null) {
            String path = fileLJIIIZ.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            return path;
        }
        return "";
    }

    public static void LIZLLL(int i) {
        if (i > 0) {
            FileHelper.LJIJI(LIZ());
        }
    }

    public static String LIZJ(String str) {
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Api.LIZIZ);
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        String str2 = Api.LIZJ;
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    public static String LIZIZ(File file, String fileName, int i) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(file, "file");
        int iMin = Math.min(i, OpenOptimizeTakePhotoMaxW.OPTION_W);
        if (iMin > 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                int i2 = 1;
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(fileName, options);
                int i3 = options.outWidth;
                if (i3 > iMin) {
                    int i4 = options.outHeight;
                    int i5 = (i4 * iMin) / i3;
                    if (i5 != 0 && (i3 > iMin || i4 > i5)) {
                        int i6 = i3 >> 1;
                        int i7 = i4 >> 1;
                        while (i6 / i2 > iMin && i7 / i2 > i5) {
                            i2 <<= 1;
                        }
                    }
                    options.inSampleSize = i2;
                    options.inJustDecodeBounds = false;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(fileName, options);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, "decodeFile(...)");
                    Bitmap bitmapRotateBitmap = BitmapUtils.rotateBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, BitmapUtils.readPictureDegree(fileName));
                    Intrinsics.checkNotNullExpressionValue(bitmapRotateBitmap, "rotateBitmap(...)");
                    String strLIZ = LIZ();
                    if (BitmapUtils.saveBitmapToSD(bitmapRotateBitmap, strLIZ, file.getName())) {
                        new StringBuilder();
                        fileName = O.C(strLIZ, File.separator, file.getName());
                    }
                    bitmapRotateBitmap.recycle();
                    return fileName;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fe.ut.upl41", "gres9fina", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return fileName;
    }

    public static void LJ(final int i, TransmitHandler handler, final String url, final String path) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(path, "path");
        C1008460cEz.LIZIZ().LIZ(handler, new Callable() { // from class: X.0KPV
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Api.LJFF(url, i, path, AvatarUri.class, "data", null);
            }
        }, 111);
    }
}
