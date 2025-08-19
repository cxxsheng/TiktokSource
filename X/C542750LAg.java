package X;

import O.O;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LAg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542750LAg {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ() {
        String strLJII = C2268221DjV.LIZ().LIZ().getFileProvider().LJII("custom_sticker");
        if (!new File(strLJII).exists()) {
            new File(strLJII).mkdirs();
        }
        return strLJII;
    }

    @JvmStatic
    public static final Pair<Integer, Integer> LIZJ(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inScaled = false;
        FileAdapterUtils.LIZLLL(str, options);
        return new Pair<>(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
    }

    public static void LIZLLL(OutputStream outputStream) {
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inf2.cus3.h.cut7", "safclo", "java/lang/Throwable", ProfileManager.VERSION);
            C1G59.LJI(C1776250wDM.LIZIZ, O.C("CutoutImageHelper#saveImageBitmap failed. Msg:", th.getMessage()));
        }
    }

    public static File LIZ(Bitmap.CompressFormat compressFormat, String str) {
        String strLIZIZ;
        String strRelease;
        if (str != null && str.length() != 0) {
            strLIZIZ = C2268221DjV.LIZ().LJLL().LJ(str).LIZLLL(DraftResourceType.STICKER).getAbsolutePath();
        } else {
            strLIZIZ = LIZIZ();
        }
        if (!new File(strLIZIZ).exists()) {
            new File(strLIZIZ).mkdirs();
        }
        if (compressFormat == Bitmap.CompressFormat.PNG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZIZ);
            sb.append(File.separator);
            sb.append(C542850LAq.LJII(".png"));
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strLIZIZ);
            sb2.append(File.separator);
            sb2.append(C542850LAq.LJII(".jpg"));
            strRelease = StringBuilderCache.release(sb2);
        }
        return new File(strRelease);
    }

    @JvmStatic
    public static final File LJ(Bitmap bitmap, String str, Bitmap.CompressFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        if (bitmap == null) {
            return null;
        }
        File fileLIZ = LIZ(format, str);
        LJI(format, bitmap, fileLIZ);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return fileLIZ;
    }

    public static void LJI(Bitmap.CompressFormat compressFormat, Bitmap bitmap, File file) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    bitmap.compress(compressFormat, 80, bufferedOutputStream);
                    bufferedOutputStream.flush();
                    LIZLLL(bufferedOutputStream);
                } catch (Exception e) {
                    e = e;
                    bufferedOutputStream2 = bufferedOutputStream;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inf2.cus3.h.cut7", "saimbit", "java/lang/Exception", ProfileManager.VERSION);
                    C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CutoutImageHelper#saveImageBitmap failed. Msg:");
                    sb.append(e.getMessage());
                    C1G59.LJI(c1776250wDM, StringBuilderCache.release(sb));
                    LIZLLL(bufferedOutputStream2);
                } catch (Throwable th) {
                    th = th;
                    LIZLLL(bufferedOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = bufferedOutputStream2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
