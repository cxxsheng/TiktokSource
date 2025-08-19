package com.bytedance.android.livesdk.livebuild;

import X.AbstractC2240091CfE;
import X.C1775590wCI;
import X.C2240071CfC;
import X.C2240101CfF;
import X.InterfaceC1451880nmB;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.OnCompositionLoadedListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class LottiePlayService implements InterfaceC1451880nmB {
    public C2240071CfC lottieHelper;

    @Override // X.InterfaceC1451880nmB, X.InterfaceC1451840nm7
    public void startLotteryAnimation(JSONObject jSONObject, final LottieAnimationView lottieAnimationView) {
        if (this.lottieHelper == null) {
            this.lottieHelper = new C2240071CfC();
        }
        this.lottieHelper.getClass();
        if (jSONObject != null && lottieAnimationView != null) {
            UIUtils.setViewVisibility(lottieAnimationView, 0);
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setProgress(0.0f);
            try {
                ((AbstractC2240091CfE) C2240101CfF.LIZ(AbstractC2240091CfE.class)).fromJson(lottieAnimationView.getContext(), jSONObject, new OnCompositionLoadedListener() { // from class: X.0zXg
                    @Override // com.airbnb.lottie.OnCompositionLoadedListener
                    public final void onCompositionLoaded(LottieComposition lottieComposition) {
                        LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                        if (lottieComposition != null) {
                            try {
                                lottieAnimationView2.setComposition(lottieComposition);
                                lottieAnimationView2.loop(true);
                                lottieAnimationView2.playAnimation();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.liv62.liv156", "lam8lot1fuani7", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv62.liv156", "stlot1fuani", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC1451880nmB
    public void startLotteryFullAnimation(C1775590wCI c1775590wCI, LottieAnimationView lottieAnimationView, boolean z) {
        if (this.lottieHelper == null) {
            this.lottieHelper = new C2240071CfC();
        }
        this.lottieHelper.LIZ(c1775590wCI, lottieAnimationView, z);
    }
}
