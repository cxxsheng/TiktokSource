package com.bytedance.android.livesdk.livebuild;

import X.AbstractC2240091CfE;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import com.GlobalProxyLancet;
import com.airbnb.lottie.Cancellable;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.OnCompositionLoadedListener;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieValueCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class Lottie261DiffManager extends AbstractC2240091CfE {
    @Override // X.AbstractC2240091CfE
    public void addColorFilterToLottieView(LottieAnimationView lottieAnimationView, int i) {
        try {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            lottieAnimationView.addValueCallback(new KeyPath("**"), (KeyPath) LottieProperty.COLOR_FILTER, (LottieValueCallback<KeyPath>) new LottieValueCallback(porterDuffColorFilter));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv62.lot5", "acolfiltlotv", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC2240091CfE
    public Cancellable fromJson(Context context, String str, OnCompositionLoadedListener onCompositionLoadedListener) {
        try {
            return LottieComposition.Factory.fromJsonString(str, onCompositionLoadedListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv62.lot5", "fj", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.AbstractC2240091CfE
    public Cancellable fromJson(Context context, JSONObject jSONObject, OnCompositionLoadedListener onCompositionLoadedListener) {
        try {
            return LottieComposition.Factory.fromJsonString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), onCompositionLoadedListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv62.lot5", "fj", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
