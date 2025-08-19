package X;

import android.animation.AnimatorSet;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.utils.GeckoLottieLoader;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lT2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1363130lT2 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final LottieAnimationView lottieAnimationView, final AnimatorSet animatorSet) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadAnimation called, view: ");
        sb.append(lottieAnimationView);
        sb.append(", outerAnimationAction: ");
        sb.append(animatorSet);
        RelationLog.i("Social_Friends_AddMateGeckoLoader", StringBuilderCache.release(sb));
        GeckoLottieLoader.LIZLLL(lottieAnimationView, new C1363790lU6("mate_celebrate.json", "1324/gecko/resource", null, 24), new InterfaceC1363800lU7() { // from class: X.0lT1
            @Override // X.InterfaceC1363800lU7
            public final void onSuccess() {
                RelationLog.i("Social_Friends_AddMateGeckoLoader", "loadAnimation onSuccess");
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AddMateGeckoLoader$loadAnimation$1_onSuccess");
                final LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                final AnimatorSet animatorSet2 = animatorSet;
                transmitHandler.post(new Runnable() { // from class: X.07sN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        lottieAnimationView2.playAnimation();
                        AnimatorSet animatorSet3 = animatorSet2;
                        if (animatorSet3 != null) {
                            animatorSet3.start();
                        }
                    }
                });
            }

            @Override // X.InterfaceC1363800lU7
            public final void LIZ(GeckoLottieLoader.FailCode failCode, String str) {
                Intrinsics.checkNotNullParameter(failCode, "failCode");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadAnimation onFailure, failCode: ");
                sb2.append(failCode);
                sb2.append(", errMsg: ");
                sb2.append(str);
                RelationLog.LIZ("Social_Friends_AddMateGeckoLoader", StringBuilderCache.release(sb2));
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AddMateGeckoLoader$loadAnimation$1_onFailure");
                final AnimatorSet animatorSet2 = animatorSet;
                transmitHandler.post(new Runnable() { // from class: X.0lB0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnimatorSet animatorSet3 = animatorSet2;
                        if (animatorSet3 != null) {
                            animatorSet3.start();
                        }
                    }
                });
            }
        });
    }
}
