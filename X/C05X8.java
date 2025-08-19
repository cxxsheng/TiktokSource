package X;

import Y.ACListenerS40S0100000_2;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05X8, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05X8 {
    public static void LIZIZ(LottieAnimationView ivLandscapeBlock) {
        Intrinsics.checkNotNullParameter(ivLandscapeBlock, "ivLandscapeBlock");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ivLandscapeBlock, new ACListenerS40S0100000_2((Object) ivLandscapeBlock, 662));
        Boolean boolLIZ = InterfaceC1584170rDY.LJI.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        LIZ(ivLandscapeBlock, boolLIZ.booleanValue(), false);
        MiddlewareLiveLogger.inst().sendLog("livesdk_landscape_mute_gift_barrage_show", new HashMap(), new C274780Aj3(), IRoom.class);
    }

    public static void LIZ(LottieAnimationView lottieAnimationView, boolean z, boolean z2) {
        if (z) {
            lottieAnimationView.setImageResource(R.drawable.__res_0x7f086e4d);
            LiveAccessibilityHelper.LIZIZ(lottieAnimationView, C1621630sBy.LJJIII(R.string.__res_0x7f118dc6), true);
        } else {
            lottieAnimationView.setImageResource(R.drawable.__res_0x7f086e4e);
            LiveAccessibilityHelper.LIZIZ(lottieAnimationView, C1621630sBy.LJJIII(R.string.__res_0x7f118dc7), true);
        }
        if (z2) {
            if (z) {
                lottieAnimationView.setAnimation("spilt_public_screen/barrage_media_off.json");
            } else {
                lottieAnimationView.setAnimation("spilt_public_screen/barrage_media_on.json");
            }
            lottieAnimationView.playAnimation();
        }
        PluginProperty<Boolean> pluginProperty = InterfaceC1584170rDY.LJI;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        RxBus.LIZJ().LIZ(new C1722006hz(z, "interaction_fragment", 2));
    }
}
