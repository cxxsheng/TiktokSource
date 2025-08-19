package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.airbnb.lottie.Cancellable;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.OnCompositionLoadedListener;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.1CfE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2240091CfE {
    public abstract void addColorFilterToLottieView(LottieAnimationView lottieAnimationView, int i);

    public abstract Cancellable fromJson(Context context, String str, OnCompositionLoadedListener onCompositionLoadedListener);

    public abstract Cancellable fromJson(Context context, JSONObject jSONObject, OnCompositionLoadedListener onCompositionLoadedListener);

    public static void load() {
        InterfaceC2240111CfG<AbstractC2240091CfE> interfaceC2240111CfG = new InterfaceC2240111CfG<AbstractC2240091CfE>() { // from class: X.1CfH
            @Override // X.InterfaceC2240111CfG
            public final AbstractC2240091CfE LIZ() {
                try {
                    if (LiveFlavorUtils.isDouyin) {
                        return (AbstractC2240091CfE) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.livebuild.Lottie261DiffManager").newInstance();
                    }
                    return null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.liv62.ILottieDiff$1", "getImpl", "java/lang/Throwable", ProfileManager.VERSION);
                    return null;
                }
            }
        };
        if (C2240101CfF.LIZ == null) {
            C2240101CfF.LIZ = new HashMap();
        }
        ((HashMap) C2240101CfF.LIZ).put(AbstractC2240091CfE.class, interfaceC2240111CfG);
    }
}
