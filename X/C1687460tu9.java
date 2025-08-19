package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuParams;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuStyle;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0tu9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687460tu9 {
    public static final ILargeFontModeService LIZ = LargeFontModeService.LIZ();

    public static int LIZIZ() {
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        if (iDanmakuServiceLIZ.g0() && IPadCommonServiceDelegate.INSTANCE.LIZIZ()) {
            if (LIZ.isLargeFontMode()) {
                return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 66, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 108, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - UIUtils.getStatusBarHeight(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static QUIModule LIZ(int i, String eventType, String configKey) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        DanmakuParams.Builder builder = new DanmakuParams.Builder(i, eventType, configKey);
        Intrinsics.checkNotNullParameter(DanmakuStyle.Emoji, "<set-?>");
        if (Intrinsics.areEqual(configKey, "pad")) {
            builder.LJ = LIZIZ();
            builder.LJFF = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            builder.LJ = 0;
            builder.LJFF = 0;
        }
        builder.LIZJ = new InterfaceC848430X9y() { // from class: X.0tuB
        };
        AFLambdaS385S0000000_27 aFLambdaS385S0000000_27 = AFLambdaS385S0000000_27.get$arr$(70);
        Intrinsics.checkNotNullParameter(aFLambdaS385S0000000_27, "<set-?>");
        builder.LIZLLL = aFLambdaS385S0000000_27;
        return DanmakuService.LIZ().e0(builder.LIZ());
    }
}
