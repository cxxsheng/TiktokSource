package X;

import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0drO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070710drO {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL(Context context) {
        if (context == null || !PadCommonServiceImpl.LIZJ().isPad() || context.getResources().getConfiguration().orientation != 2) {
            return false;
        }
        return true;
    }

    public static int LIZJ(Context context) {
        if (ScreenUtils.getScreenWidth(context) > ScreenUtils.getScreenHeight(context) && (LIZLLL(context) || PadCommonServiceImpl.LIZJ().isPad())) {
            ScreenUtils.clearScreenCache();
        }
        return ScreenUtils.getScreenHeight(context);
    }

    public static int LIZ(Context context) {
        return ((((LIZJ(context) - ScreenUtils.getStatusBarHeight()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - ScreenUtils.getNavigationBarHeight();
    }

    public static Pair LIZIZ(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        int screenWidth2 = ScreenUtils.getScreenWidth2(context);
        int screenHeight = ScreenUtils.getScreenHeight(context);
        int iLIZ = LIZ(context);
        if (PhotosScaleService.INSTANCE.isFlexibleScreen(context) && screenWidth2 > screenHeight) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !LIZLLL(context) && !PadCommonServiceImpl.LIZJ().isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            int i = (int) (screenWidth2 / 0.75f);
            if (i <= iLIZ) {
                return TuplesKt.to(Integer.valueOf(screenWidth2), Integer.valueOf(i));
            }
            return TuplesKt.to(Integer.valueOf((int) (iLIZ * 0.75f)), Integer.valueOf(iLIZ));
        }
        if (screenWidth2 > DimensUtilKt.LIZIZ(480)) {
            screenWidth2 = DimensUtilKt.LIZIZ(480);
        }
        return TuplesKt.to(Integer.valueOf(screenWidth2), Integer.valueOf((int) (screenWidth2 / 0.75f)));
    }
}
