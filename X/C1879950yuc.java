package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask;
import com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.image.ImageRecommendFrameTask$handleResult$1;
import com.ss.android.ugc.aweme.property.ExtractFeatureOptV2;
import com.ss.android.ugc.aweme.property.TarotExtractFrameNewRatioConfig;
import com.ss.android.ugc.aweme.property.UploadExtractFrameNewRatioConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yuc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879950yuc extends AbstractTarotTask<C1879630yu6> {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZJ;

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final Pair<Float, Float> LJFF() {
        if (C1294640jgZ.LIZ()) {
            return TuplesKt.to(Float.valueOf(UploadExtractFrameNewRatioConfig.LIZ().LIZJ()), Float.valueOf(UploadExtractFrameNewRatioConfig.LIZ().LIZ()));
        }
        if (ExtractFeatureOptV2.LIZ()) {
            return TuplesKt.to(Float.valueOf(TarotExtractFrameNewRatioConfig.LIZ().LIZJ()), Float.valueOf(TarotExtractFrameNewRatioConfig.LIZ().LIZ()));
        }
        return TuplesKt.to(Float.valueOf(432.0f), Float.valueOf(432.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1879950yuc(C1879840yuR dependencyTask) {
        super(dependencyTask);
        Intrinsics.checkNotNullParameter(dependencyTask, "dependencyTask");
        this.LIZJ = "ImageRecommendFrameTask";
    }

    public final Pair<Float, Float> LJ(C756160Ted c756160Ted) {
        int i;
        Integer numValueOf;
        int i2;
        Pair pair = TuplesKt.to(LJFF().getFirst(), LJFF().getSecond());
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

    public final Bitmap LJI(String str) {
        float f;
        float f2;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i = 1;
            options.inJustDecodeBounds = true;
            FileAdapterUtils.LIZLLL(str, options);
            int i2 = options.outWidth;
            int i3 = options.outHeight;
            Pair pair = TuplesKt.to(LJFF().getFirst(), LJFF().getSecond());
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.imp2.tas.ima.ima45", "res9pic1", "java/lang/Throwable", ProfileManager.VERSION);
            C0UAS c0uas = C0UAS.LIZIZ;
            ToolsLogUtil.e(c0uas, "resizePicture src path:" + str + ", exist:" + FileUtils.LIZJ(str));
            StringBuilder sb = new StringBuilder("resizePicture error:");
            sb.append(Log.getStackTraceString(th));
            ToolsLogUtil.e(c0uas, sb.toString());
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final void LIZJ(final TaskCallback<C1879630yu6> taskCallback, C1879630yu6 c1879630yu6, int i, final C1880290yvA taskContext, final C1880220yv3 pipelineContext) {
        boolean z;
        Integer num;
        final C1879630yu6 c1879630yu62 = c1879630yu6;
        Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
        if (c1879630yu62 != null) {
            TransmitHandler transmitHandler = C1108550eqQ.LIZ;
            C1108550eqQ.LIZ(new ImageRecommendFrameTask$handleResult$1(taskCallback), 0.3f, 0.3f);
            taskCallback.onResult(i, c1879630yu62);
            boolean z2 = false;
            if (C1877370yqS.LIZ(pipelineContext.LIZJ) && C0QMD.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            Integer num2 = pipelineContext.LIZJ;
            if ((num2 != null && num2.intValue() == 49) || (((num = pipelineContext.LIZJ) != null && num.intValue() == 14) || z)) {
                z2 = true;
            }
            if (ShortVideoContext.LJLLJ(Boolean.valueOf(z2), pipelineContext.LIZLLL)) {
                InterfaceC1880350yvG interfaceC1880350yvG = pipelineContext.LJFF;
                if (interfaceC1880350yvG != null) {
                    interfaceC1880350yvG.LIZIZ(pipelineContext, this.LIZJ);
                    return;
                }
                return;
            }
            DefaultSchedules.LJ().execute(new Runnable() { // from class: X.0yug
                public CallbackRunnable _d_p;

                /* JADX WARN: Not initialized variable reg: 0, insn: 0x0321: IGET (r4 I:X.0yv3) = (r0 I:X.0yug) (LINE:525089) X.0yug.e X.0yv3, block:B:98:0x0316 */
                /* JADX WARN: Removed duplicated region for block: B:32:0x00a1 A[Catch: all -> 0x0315, TryCatch #0 {all -> 0x0315, blocks: (B:3:0x0003, B:5:0x0051, B:12:0x0061, B:14:0x0067, B:16:0x0073, B:18:0x0077, B:19:0x007a, B:24:0x0088, B:36:0x00a9, B:39:0x00b7, B:42:0x00bc, B:44:0x00c0, B:45:0x00c3, B:47:0x00cc, B:48:0x00d9, B:50:0x00dc, B:52:0x00ef, B:54:0x0176, B:55:0x0183, B:58:0x01a0, B:60:0x01a6, B:63:0x01b7, B:65:0x01f0, B:67:0x01f4, B:70:0x01f9, B:80:0x022c, B:71:0x020b, B:73:0x0215, B:75:0x0219, B:78:0x021e, B:28:0x0093, B:31:0x009c, B:32:0x00a1, B:82:0x0254, B:84:0x0290, B:86:0x02a0, B:88:0x02d6, B:89:0x02dd, B:95:0x030d, B:90:0x02e9, B:93:0x02f1, B:94:0x02fd), top: B:103:0x0003 }] */
                /* JADX WARN: Type inference failed for: r0v0, types: [X.0yug] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 833
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1879990yug.run():void");
                }
            });
        }
    }
}
