package Y;

import X.C07PW;
import X.C1430760nE7;
import X.C1450730nkK;
import X.C2447909bm;
import X.C289910BHu;
import X.C936910aNa;
import X.C941030aUE;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarMoreDialog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import io.reactivex.functions.Consumer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public class AConsumerS174S0000000_3 implements Consumer {
    public final int $t;

    public static final void accept$10(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        ALogger.e("AbsInteractionFragment", (Throwable) obj);
    }

    public static final void accept$11(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        AbsInteractionFragment.lambda$liveComponentLoad$12((Throwable) obj);
    }

    public static final void accept$12(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        AbsInteractionFragment.lambda$onEvent$89((Throwable) obj);
    }

    public static final void accept$13(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        ((AbsInteractionFragment) obj).liveWatchOneMinLog();
    }

    public static final void accept$17(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
    }

    public static final void accept$18(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        LiveToolbarMoreDialog.lambda$renderNetworkIcon$7((Throwable) obj);
    }

    public static final void accept$19(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        LiveToolbarMoreDialog.lambda$renderNetworkIconWithSwitch$9((Throwable) obj);
    }

    public static final void accept$23(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
    }

    public static final void accept$24(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
    }

    public static final void accept$30(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
    }

    public static final void accept$31(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
    }

    public static final void accept$5(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        AbsAudienceInteractionFragment.lambda$checkUserLiveStatus$8((Throwable) obj);
    }

    public static final void accept$6(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        AbsAudienceInteractionFragment.lambda$checkAnchorMemorial$5((C941030aUE) obj);
    }

    public static final void accept$7(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        ALogger.e("GestureDetectEvent", "receive GestureDetectEvent fail.");
    }

    public static final void accept$8(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        ALogger.e("AbsInteractionFragment", (Throwable) obj);
    }

    public static final void accept$9(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        ALogger.e("GestureDetectEvent", "receive GestureDetectEvent fail.");
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                accept$11(this, obj);
                break;
            case 12:
                accept$12(this, obj);
                break;
            case 13:
                accept$13(this, obj);
                break;
            case 14:
                accept$14(this, obj);
                break;
            case 15:
                accept$15(this, obj);
                break;
            case 16:
                accept$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                accept$17(this, obj);
                break;
            case 18:
                accept$18(this, obj);
                break;
            case 19:
                accept$19(this, obj);
                break;
            case 20:
                accept$20(this, obj);
                break;
            case 21:
                accept$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                ALogger.e("ToolbarShareBehavior", "load remote img error");
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                accept$23(this, obj);
                break;
            case 24:
                accept$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                accept$25(this, obj);
                break;
            case 26:
                accept$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                accept$27(this, obj);
                break;
            case 28:
                ALogger.d("EnterVideoController", "syn success");
                break;
            case 29:
                accept$29(this, obj);
                break;
            case 30:
                accept$30(this, obj);
                break;
            case 31:
                accept$31(this, obj);
                break;
            case 32:
                accept$32(this, obj);
                break;
        }
    }

    public AConsumerS174S0000000_3(int i) {
        this.$t = i;
    }

    public static final void accept$14(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        ALogger.e("CommonToastWidget", (Throwable) obj);
    }

    public static final void accept$15(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
    }

    public static final void accept$20(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
    }

    public static final void accept$25(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
    }

    public static final void accept$26(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
    }

    public static final void accept$29(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        ALogger.e("EnterVideoController", (Throwable) obj);
    }

    public static final void accept$4(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        ALogger.e("ProgressDialogMethod", (Throwable) obj);
    }

    public static final void accept$21(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        Throwable th = (Throwable) obj;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        ALogger.e("PortraitToolbarMoreBehavior", "fans_group_icon_anim_error", th);
    }

    public static final void accept$32(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        RxBus.LIZJ().LIZ(new C07PW());
    }

    public static final void accept$0(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        int i = C1450730nkK.x1;
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GIFT_AUDIENCE_SEND_GIFT_HAS_AUTH_SWITCH;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        PluginProperty<Long> pluginProperty2 = LivePluginProperties.LIVE_GIFT_AUDIENCE_SEND_GIFT_ENABLED_ANCHOR_SWITCH;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, 2L);
    }

    public static final void accept$16(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Result: ");
        sb.append(obj);
        ToastUtil.centerToast(StringBuilderCache.release(sb));
    }

    public static final void accept$27(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", ((Throwable) obj).toString());
        C936910aNa.LJIIIIZZ("ttlive_dtask_udpate_official_all", 1, jSONObject);
        Logger.debug();
    }

    public static final void accept$3(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GIFT_AUDIENCE_SEND_GIFT_HAS_AUTH_SWITCH;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        PluginProperty<Long> pluginProperty2 = LivePluginProperties.LIVE_GIFT_AUDIENCE_SEND_GIFT_ENABLED_ANCHOR_SWITCH;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, 2L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$1(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        int i = C1450730nkK.x1;
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GIFT_AUDIENCE_SEND_GIFT_HAS_AUTH_SWITCH;
        Boolean boolValueOf = Boolean.valueOf(((C2447909bm) c1430760nE7.data).a);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        PluginProperty<Long> pluginProperty2 = LivePluginProperties.LIVE_GIFT_AUDIENCE_SEND_GIFT_ENABLED_ANCHOR_SWITCH;
        Long lValueOf = Long.valueOf(((C2447909bm) c1430760nE7.data).b);
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, lValueOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$2(AConsumerS174S0000000_3 aConsumerS174S0000000_3, Object obj) {
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GIFT_AUDIENCE_SEND_GIFT_HAS_AUTH_SWITCH;
        Boolean boolValueOf = Boolean.valueOf(((C2447909bm) c1430760nE7.data).a);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        PluginProperty<Long> pluginProperty2 = LivePluginProperties.LIVE_GIFT_AUDIENCE_SEND_GIFT_ENABLED_ANCHOR_SWITCH;
        Long lValueOf = Long.valueOf(((C2447909bm) c1430760nE7.data).b);
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, lValueOf);
    }
}
