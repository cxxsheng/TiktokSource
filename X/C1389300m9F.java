package X;

import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.GeckoLottieLoader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0m9F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389300m9F {
    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(final LottieAnimationView lottieAnimationView, final boolean z) {
        String str;
        T t2;
        if (TiktokSkinHelper.isNightMode()) {
            if (z) {
                str = "night";
            } else {
                str = "night_v2";
            }
        } else {
            str = "light";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/data.json");
        String strRelease = StringBuilderCache.release(sb);
        boolean z2 = !C1532150pre.LJII();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (z2) {
                t2 = "1325/gecko/resource/";
            } else {
                t2 = "1324/gecko/resource/";
            }
            callResult.value = t2;
        }
        GeckoLottieLoader.LIZLLL(lottieAnimationView, new C1363790lU6(strRelease, (String) callScope.getCallResult().value, str, 16), new InterfaceC1363800lU7() { // from class: X.0lHa
            @Override // X.InterfaceC1363800lU7
            public final void LIZ(GeckoLottieLoader.FailCode failCode, String str2) {
                Intrinsics.checkNotNullParameter(failCode, "failCode");
            }

            @Override // X.InterfaceC1363800lU7
            public final void onSuccess() {
                long j;
                final LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                Runnable runnable = new Runnable() { // from class: X.0lHZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        lottieAnimationView2.playAnimation();
                    }
                };
                if (z) {
                    j = 100;
                } else {
                    j = 300;
                }
                TimonTransmit.android_view_View_postDelayed(lottieAnimationView2, runnable, j);
            }
        });
    }
}
