package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.ToolsCompileImageHeifConfig;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.ToolsCompileImageHeifSaveLocalEnable;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.ToolsCompileWatermarkImageHeifEnable;
import com.ss.android.vesdk.VEUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TcL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754740TcL {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031 A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:4:0x0016, B:6:0x001a, B:8:0x0020, B:10:0x0026, B:42:0x007c, B:14:0x0031, B:16:0x0037, B:21:0x0043, B:23:0x0049, B:25:0x004f, B:27:0x0055, B:29:0x005b, B:36:0x006b, B:38:0x0071), top: B:60:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0043 A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:4:0x0016, B:6:0x001a, B:8:0x0020, B:10:0x0026, B:42:0x007c, B:14:0x0031, B:16:0x0037, B:21:0x0043, B:23:0x0049, B:25:0x004f, B:27:0x0055, B:29:0x005b, B:36:0x006b, B:38:0x0071), top: B:60:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:4:0x0016, B:6:0x001a, B:8:0x0020, B:10:0x0026, B:42:0x007c, B:14:0x0031, B:16:0x0037, B:21:0x0043, B:23:0x0049, B:25:0x004f, B:27:0x0055, B:29:0x005b, B:36:0x006b, B:38:0x0071), top: B:60:0x0016 }] */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap LIZ(android.content.Context r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C754740TcL.LIZ(android.content.Context):android.graphics.Bitmap");
    }

    public static void LIZIZ(Context context, String image) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(image, "image");
        if (C746640TAl.LIZ()) {
            return;
        }
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(image);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile == null) {
                return;
            }
            int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth();
            int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight();
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.eraseColor(0);
            Bitmap bitmap = null;
            canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 0.0f, 0.0f, (Paint) null);
            Bitmap bitmapLIZ = LIZ(context);
            if (bitmapLIZ != null) {
                float fMin = (Math.min(width, height) / 2.0f) / bitmapLIZ.getWidth();
                float width2 = bitmapLIZ.getWidth() * fMin;
                float height2 = bitmapLIZ.getHeight() * fMin;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapLIZ, (int) width2, (int) height2, true);
                canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, (width - width2) / 2.0f, height - height2, (Paint) null);
                if (((Boolean) ToolsCompileWatermarkImageHeifEnable.LIZ.getValue()).booleanValue() && ((Boolean) ToolsCompileImageHeifSaveLocalEnable.LIZ.getValue()).booleanValue()) {
                    VEUtils.resizeBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, image, width, height, VEUtils.ImgType.Img_heif, ToolsCompileImageHeifConfig.LIZ());
                } else {
                    C1765130vvQ.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, image, Bitmap.CompressFormat.JPEG);
                }
                bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
            }
            C540660L2f.LJI(bitmap);
            C540660L2f.LJI(bitmapLIZ);
            C540660L2f.LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            C540660L2f.LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pu.editsavelocal.wat.PhotoWatermark", "sealWatermark", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
