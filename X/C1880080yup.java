package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0yup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880080yup {
    public static final List LIZLLL(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.size() <= i) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        float size = ((list.size() - 1) * 1.0f) / (i - 1);
        int i2 = i - 2;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                arrayList.add(list.get(MathKt__MathJVMKt.roundToInt(i3 * size)));
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        arrayList.add(CollectionsKt___CollectionsKt.last(list));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int[] LIZJ(int r7, int r8) {
        /*
            int r6 = r8 - r7
            X.0ynU r2 = X.C1875520ynT.LIZ()
            r5 = 0
            r4 = 1
            r1 = 16
            if (r4 > r6) goto L2b
            if (r6 >= r1) goto L17
            int r3 = r2.LIZLLL()
        L12:
            r2 = 2
            if (r3 >= r2) goto L30
            r0 = 0
            return r0
        L17:
            r0 = 31
            if (r1 > r6) goto L2b
            if (r6 >= r0) goto L22
            int r3 = r2.LIZ()
            goto L12
        L22:
            r0 = 61
            if (r6 >= r0) goto L2b
            int r3 = r2.LIZIZ()
            goto L12
        L2b:
            int r3 = r2.LIZJ()
            goto L12
        L30:
            int r0 = r3 + (-1)
            int r6 = r6 / r0
            int[] r1 = new int[r3]
            r1[r5] = r7
            r1[r0] = r8
            int r3 = r3 - r2
            if (r4 > r3) goto L49
        L3c:
            int r0 = r4 * r6
            if (r0 <= r8) goto L41
            r0 = r8
        L41:
            int r0 = r0 + r7
            r1[r4] = r0
            if (r4 == r3) goto L49
            int r4 = r4 + 1
            goto L3c
        L49:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1880080yup.LIZJ(int, int):int[]");
    }

    public static final MediaExtractResult LJ(String resultFrom, List extractResults) {
        Intrinsics.checkNotNullParameter(extractResults, "extractResults");
        Intrinsics.checkNotNullParameter(resultFrom, "resultFrom");
        MediaExtractResult mediaExtractResult = new MediaExtractResult(new ArrayList(), new ArrayList(), null);
        Iterator it = extractResults.iterator();
        while (it.hasNext()) {
            MediaExtractResult mediaExtractResult2 = (MediaExtractResult) it.next();
            mediaExtractResult.getMedias().addAll(mediaExtractResult2.getMedias());
            mediaExtractResult.getExtractImages().addAll(mediaExtractResult2.getExtractImages());
        }
        mediaExtractResult.setResultFrom(resultFrom);
        return mediaExtractResult;
    }

    public static final Pair<Integer, Integer> LIZIZ(VEUtils.VEVideoFileInfo vEVideoFileInfo, int i, boolean z) {
        if (vEVideoFileInfo == null) {
            return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i));
        }
        return LIZ(vEVideoFileInfo.width, vEVideoFileInfo.height, i, z);
    }

    public static final Bitmap LJFF(int i, String path, boolean z) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i2 = 1;
            options.inJustDecodeBounds = true;
            FileAdapterUtils.LIZLLL(path, options);
            int i3 = options.outWidth;
            int i4 = options.outHeight;
            if (!z ? i3 >= i4 : i3 < i4) {
                f2 = i;
                f = (i4 * f2) / i3;
            } else {
                f = i;
                f2 = (i3 * f) / i4;
            }
            float f3 = i4;
            if (f3 > f || i3 > f2) {
                float f4 = 2;
                float f5 = f2 / f4;
                float f6 = f / f4;
                while (true) {
                    float f7 = i2;
                    if (f6 / f7 < f3 || f5 / f7 < i3) {
                        break;
                    }
                    i2 *= 2;
                }
            }
            options.inJustDecodeBounds = false;
            options.inSampleSize = i2;
            Bitmap bitmapLIZLLL = FileAdapterUtils.LIZLLL(path, options);
            if (bitmapLIZLLL == null) {
                return null;
            }
            Matrix matrix = new Matrix();
            matrix.postScale(f2 / bitmapLIZLLL.getWidth(), f / bitmapLIZLLL.getHeight());
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLIZLLL, 0, 0, bitmapLIZLLL.getWidth(), bitmapLIZLLL.getHeight(), matrix, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            if (!bitmapLIZLLL.isRecycled()) {
                bitmapLIZLLL.recycle();
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xra.fra2.ext3.fra19", "res9pic1", "java/lang/Throwable", ProfileManager.VERSION);
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            ToolsLogUtil.e(c1776250wDM, "resizePicture src path:" + path + ", exist:" + FileUtils.LIZJ(path));
            StringBuilder sb = new StringBuilder("resizePicture error:");
            sb.append(Log.getStackTraceString(th));
            ToolsLogUtil.e(c1776250wDM, sb.toString());
            return null;
        }
    }

    public static final Pair<Integer, Integer> LIZ(int i, int i2, int i3, boolean z) {
        if (i != 0 && i2 != 0) {
            if (z) {
                if (i > i2) {
                    if (i <= i3) {
                        return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
                    }
                    return TuplesKt.to(Integer.valueOf((int) ((i3 * i) / i2)), Integer.valueOf(i3));
                }
                if (i2 <= i3) {
                    return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
                }
                return TuplesKt.to(Integer.valueOf(i3), Integer.valueOf((int) ((i3 * i2) / i)));
            }
            if (i > i2) {
                if (i <= i3) {
                    return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
                }
                return TuplesKt.to(Integer.valueOf(i3), Integer.valueOf((int) ((i3 * i2) / i)));
            }
            if (i2 <= i3) {
                return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
            }
            return TuplesKt.to(Integer.valueOf((int) ((i3 * i) / i2)), Integer.valueOf(i3));
        }
        return TuplesKt.to(Integer.valueOf(i3), Integer.valueOf(i3));
    }
}
