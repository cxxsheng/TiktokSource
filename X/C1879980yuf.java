package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor;
import com.ss.android.ugc.aweme.property.ExtractFeatureOptV2;
import com.ss.android.ugc.aweme.property.TarotExtractFrameNewRatioConfig;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;

/* renamed from: X.0yuf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879980yuf extends AsyncProcessor<C1879630yu6> {
    public final String LJ;

    @Override // X.InterfaceC376410Eia
    public final TarotProcessorScene LIZ() {
        return TarotProcessorScene.ImageRecommendFrameProcessorScene;
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor
    public final CoroutineDispatcher LJ() {
        return ExecutorsKt.from(DefaultSchedules.LJ());
    }

    public final Pair<Float, Float> LJIIIIZZ() {
        if (ExtractFeatureOptV2.LIZ()) {
            return TuplesKt.to(Float.valueOf(TarotExtractFrameNewRatioConfig.LIZ().LIZJ()), Float.valueOf(TarotExtractFrameNewRatioConfig.LIZ().LIZ()));
        }
        return TuplesKt.to(Float.valueOf(432.0f), Float.valueOf(432.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1879980yuf(CoroutineScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LJ = TarotProcessorScene.ImageRecommendFrameProcessorScene.getScene();
    }

    public final Pair<Float, Float> LJII(C756160Ted c756160Ted) {
        int i;
        Integer numValueOf;
        int i2;
        Pair pair = TuplesKt.to(LJIIIIZZ().getFirst(), LJIIIIZZ().getSecond());
        float fFloatValue = ((Number) pair.getFirst()).floatValue();
        float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
        int i3 = c756160Ted.LIZ;
        if (i3 != 0 && (i = c756160Ted.LIZIZ) != 0) {
            int i4 = c756160Ted.LIZLLL;
            if (i4 != 90 && i4 != 270) {
                numValueOf = Integer.valueOf(i3);
                i2 = c756160Ted.LIZIZ;
            } else {
                numValueOf = Integer.valueOf(i);
                i2 = c756160Ted.LIZ;
            }
            Pair pair2 = TuplesKt.to(numValueOf, Integer.valueOf(i2));
            int iIntValue = ((Number) pair2.getFirst()).intValue();
            int iIntValue2 = ((Number) pair2.getSecond()).intValue();
            if (fFloatValue / fFloatValue2 > c756160Ted.LIZ / c756160Ted.LIZIZ) {
                return TuplesKt.to(Float.valueOf((iIntValue * fFloatValue2) / iIntValue2), Float.valueOf(fFloatValue2));
            }
            return TuplesKt.to(Float.valueOf(fFloatValue), Float.valueOf((iIntValue2 * fFloatValue) / iIntValue));
        }
        return TuplesKt.to(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2));
    }

    public final Bitmap LJIIIZ(String str) {
        float f;
        float f2;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i = 1;
            options.inJustDecodeBounds = true;
            FileAdapterUtils.LIZLLL(str, options);
            int i2 = options.outWidth;
            int i3 = options.outHeight;
            Pair pair = TuplesKt.to(LJIIIIZZ().getFirst(), LJIIIIZZ().getSecond());
            float fFloatValue = ((Number) pair.getFirst()).floatValue();
            float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
            if (C1294640jgZ.LIZ()) {
                f = i2;
                f2 = i3;
                if (fFloatValue / fFloatValue2 < f / f2) {
                    fFloatValue = (f * fFloatValue2) / f2;
                }
                fFloatValue2 = (f2 * fFloatValue) / f;
            } else {
                f = i2;
                f2 = i3;
                if (fFloatValue / fFloatValue2 >= f / f2) {
                    fFloatValue = (f * fFloatValue2) / f2;
                } else {
                    fFloatValue2 = (f2 * fFloatValue) / f;
                }
            }
            if (i3 > fFloatValue2 || i2 > fFloatValue) {
                int i4 = i3 / 2;
                int i5 = i2 / 2;
                while (i5 / i >= fFloatValue2 && i4 / i >= fFloatValue) {
                    i *= 2;
                }
            }
            options.inJustDecodeBounds = false;
            options.inSampleSize = i;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            Bitmap bitmapLIZLLL = FileAdapterUtils.LIZLLL(str, options);
            if (bitmapLIZLLL == null) {
                return null;
            }
            Matrix matrix = new Matrix();
            matrix.postScale(fFloatValue / bitmapLIZLLL.getWidth(), fFloatValue2 / bitmapLIZLLL.getHeight());
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLIZLLL, 0, 0, bitmapLIZLLL.getWidth(), bitmapLIZLLL.getHeight(), matrix, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            if (!bitmapLIZLLL.isRecycled()) {
                bitmapLIZLLL.recycle();
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.imp2.processors.ImageRecommendFrameProcessor", "res9pic1", "java/lang/Throwable", ProfileManager.VERSION);
            C0UAS c0uas = C0UAS.LIZIZ;
            ToolsLogUtil.e(c0uas, "resizePicture src path:" + str + ", exist:" + FileUtils.LIZJ(str));
            StringBuilder sb = new StringBuilder("resizePicture error:");
            sb.append(Log.getStackTraceString(th));
            ToolsLogUtil.e(c0uas, sb.toString());
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00eb A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:29:0x0057, B:31:0x0095, B:32:0x009c, B:33:0x009d, B:35:0x00a3, B:41:0x00b0, B:43:0x00b6, B:45:0x00be, B:47:0x00c2, B:48:0x00c5, B:53:0x00d2, B:64:0x00f2, B:66:0x00f5, B:69:0x0103, B:72:0x0108, B:74:0x010c, B:75:0x010f, B:77:0x0118, B:78:0x0125, B:80:0x0128, B:82:0x0139, B:84:0x01b1, B:85:0x01be, B:88:0x01db, B:90:0x01e1, B:93:0x01f0, B:95:0x0223, B:97:0x0227, B:100:0x022c, B:110:0x025c, B:101:0x023e, B:103:0x0246, B:105:0x024a, B:108:0x024f, B:57:0x00dd, B:60:0x00e6, B:61:0x00eb, B:112:0x027b, B:114:0x02a9, B:116:0x02b7, B:118:0x02e9, B:119:0x02ee, B:120:0x02f6, B:123:0x02fc, B:124:0x0306), top: B:132:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f2 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:29:0x0057, B:31:0x0095, B:32:0x009c, B:33:0x009d, B:35:0x00a3, B:41:0x00b0, B:43:0x00b6, B:45:0x00be, B:47:0x00c2, B:48:0x00c5, B:53:0x00d2, B:64:0x00f2, B:66:0x00f5, B:69:0x0103, B:72:0x0108, B:74:0x010c, B:75:0x010f, B:77:0x0118, B:78:0x0125, B:80:0x0128, B:82:0x0139, B:84:0x01b1, B:85:0x01be, B:88:0x01db, B:90:0x01e1, B:93:0x01f0, B:95:0x0223, B:97:0x0227, B:100:0x022c, B:110:0x025c, B:101:0x023e, B:103:0x0246, B:105:0x024a, B:108:0x024f, B:57:0x00dd, B:60:0x00e6, B:61:0x00eb, B:112:0x027b, B:114:0x02a9, B:116:0x02b7, B:118:0x02e9, B:119:0x02ee, B:120:0x02f6, B:123:0x02fc, B:124:0x0306), top: B:132:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f5 A[Catch: all -> 0x0313, TryCatch #0 {all -> 0x0313, blocks: (B:29:0x0057, B:31:0x0095, B:32:0x009c, B:33:0x009d, B:35:0x00a3, B:41:0x00b0, B:43:0x00b6, B:45:0x00be, B:47:0x00c2, B:48:0x00c5, B:53:0x00d2, B:64:0x00f2, B:66:0x00f5, B:69:0x0103, B:72:0x0108, B:74:0x010c, B:75:0x010f, B:77:0x0118, B:78:0x0125, B:80:0x0128, B:82:0x0139, B:84:0x01b1, B:85:0x01be, B:88:0x01db, B:90:0x01e1, B:93:0x01f0, B:95:0x0223, B:97:0x0227, B:100:0x022c, B:110:0x025c, B:101:0x023e, B:103:0x0246, B:105:0x024a, B:108:0x024f, B:57:0x00dd, B:60:0x00e6, B:61:0x00eb, B:112:0x027b, B:114:0x02a9, B:116:0x02b7, B:118:0x02e9, B:119:0x02ee, B:120:0x02f6, B:123:0x02fc, B:124:0x0306), top: B:132:0x0057 }] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0yvA, boolean] */
    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(final X.C1880290yvA r22, final X.C1880220yv3 r23, X.C1879630yu6 r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 818
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1879980yuf.LIZLLL(X.0yvA, X.0yv3, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
