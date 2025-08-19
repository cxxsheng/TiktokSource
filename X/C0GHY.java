package X;

import O.O;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.effectmanager.common.utils.FileUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationImageHelperKt$resizeImages$1;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GHY, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GHY {
    public static void LIZ(List list, Function1 filePathProvider, Function2 callback, int i) {
        Unit unit;
        Bitmap bitmap;
        AICreationImageHelperKt$resizeImages$1 resizeBitmapFunc = AICreationImageHelperKt$resizeImages$1.INSTANCE;
        Intrinsics.checkNotNullParameter(filePathProvider, "filePathProvider");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(resizeBitmapFunc, "resizeBitmapFunc");
        try {
            new StringBuilder();
            String strC = O.C(C1FEY.LJIILJJIL, "aigc/");
            FileUtils.INSTANCE.ensureDirExists(new File(strC));
            if (list != null) {
                for (Object obj : list) {
                    String str = (String) filePathProvider.invoke(obj);
                    if (FileUtils.INSTANCE.checkFileExists(str)) {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null && (bitmap = (Bitmap) resizeBitmapFunc.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, Integer.valueOf(i))) != null) {
                            new StringBuilder();
                            String strC2 = O.C(strC, Md5Utils.hexDigest(str), ".jpg");
                            C540660L2f.LJII(100, Bitmap.CompressFormat.JPEG, bitmap, new File(strC2));
                            C540660L2f.LJI(bitmap);
                            callback.invoke(obj, strC2);
                        } else {
                            callback.invoke(obj, str);
                        }
                        C540660L2f.LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                    }
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.rec1.aic.qu.aic12", "resizeImages", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
