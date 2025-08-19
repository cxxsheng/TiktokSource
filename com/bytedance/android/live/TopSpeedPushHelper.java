package com.bytedance.android.live;

import X.C1621630sBy;
import X.C2359291HGy;
import X.C274780Aj3;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.push.LiveCommonPushMessage;
import com.bytedance.android.live.base.model.push.LivePushInfo;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.playopt.base.LivePlayOptUtils;
import com.bytedance.android.live.room.api.playopt.topspeed.log.TopSpeedTrace;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public final class TopSpeedPushHelper {
    public static final PluginProperty<Boolean> LIZ = new PluginProperty<>("is_show_topSpeed_guide", Boolean.FALSE);
    public static final Function1<LivePushInfo.ReportAction, Unit> LIZIZ = AFLambdaS390S0000000_32.get$arr$(6);

    public static void LIZIZ() {
        TopSpeedTrace topSpeedTrace = TopSpeedTrace.LIZ;
        SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL("LiveTopSpeedLog");
        simpleAlogArgsBuilder.LIZJ("展示自动切换push");
        TopSpeedTrace.LIZJ(simpleAlogArgsBuilder.LIZIZ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("可在 ");
        sb.append("播放优化");
        sb.append(" 中修改设置");
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, "播放优化", 0, false, 6, (Object) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, iIndexOf$default, iIndexOf$default + 4, 33);
        IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
        if (iHostAction != null) {
            LivePushInfo.Companion companion = LivePushInfo.Companion;
            LiveCommonPushMessage liveCommonPushMessage = new LiveCommonPushMessage();
            liveCommonPushMessage.setScene("topspeed_mode");
            liveCommonPushMessage.setTitle("切换成功！");
            liveCommonPushMessage.setDuration(LivePlayOptUtils.LIZIZ());
            liveCommonPushMessage.setShowRightArrow(true);
            Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086b16);
            Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI, "getDrawable(...)");
            liveCommonPushMessage.setLocalIcon(new LiveCommonPushMessage.LocalIcon(24, 24, drawableLJIIJJI));
            liveCommonPushMessage.setSpannableDesc(spannableString);
            LivePushInfo.Builder builder = companion.builder(liveCommonPushMessage);
            builder.callback(AFLambdaS390S0000000_32.get$arr$(8));
            builder.report(LIZIZ);
            builder.appendLogArgs(TuplesKt.to("push_reason", "experienceOpt_change"), TuplesKt.to(MiPushMessage.KEY_CONTENT, spannableString.toString()), TuplesKt.to("button_type", "switch_success"), TuplesKt.to("degrade_level", "2"));
            iHostAction.showLiveCommonInnerPush(builder.build());
        }
    }

    public static void LIZJ() {
        boolean zLIZ = LiveExpPushHelper.LIZ();
        if (zLIZ) {
            TopSpeedTrace topSpeedTrace = TopSpeedTrace.LIZ;
            SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZLLL("LiveTopSpeedLog");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("极速性能模式push被频控了, inInterval：");
            sb.append(zLIZ);
            simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
            TopSpeedTrace.LIZJ(simpleAlogArgsBuilder.LIZIZ());
            return;
        }
        IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
        if (iHostAction != null) {
            LivePushInfo.Companion companion = LivePushInfo.Companion;
            LiveCommonPushMessage liveCommonPushMessage = new LiveCommonPushMessage();
            liveCommonPushMessage.setTitle("即将开启极速性能模式");
            liveCommonPushMessage.setContent("检测到轻微卡顿，开启后流畅看播");
            liveCommonPushMessage.setButtonText("不开启");
            liveCommonPushMessage.setScene("topspeed_mode");
            liveCommonPushMessage.setDuration(LivePlayOptUtils.LIZIZ());
            liveCommonPushMessage.setCountdown(new LiveCommonPushMessage.Countdown(5L));
            LivePushInfo.Builder builder = companion.builder(liveCommonPushMessage);
            builder.callback(AFLambdaS390S0000000_32.get$arr$(10));
            builder.report(LIZIZ);
            builder.appendLogArgs(TuplesKt.to("push_reason", "poor"), TuplesKt.to("btn_text", "not_open"));
            iHostAction.showLiveCommonInnerPush(builder.build());
        }
        TopSpeedTrace.LIZ.LIZ("triggered PrefPoor push");
        LiveExpPushHelper.LIZIZ();
    }

    public static void LIZLLL() {
        boolean zLIZ = LiveExpPushHelper.LIZ();
        if (zLIZ) {
            TopSpeedTrace topSpeedTrace = TopSpeedTrace.LIZ;
            SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZLLL("LiveTopSpeedLog");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("极速性能模式push被频控了, inInterval：");
            sb.append(zLIZ);
            simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
            TopSpeedTrace.LIZJ(simpleAlogArgsBuilder.LIZIZ());
            return;
        }
        IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
        if (iHostAction != null) {
            LivePushInfo.Companion companion = LivePushInfo.Companion;
            LiveCommonPushMessage liveCommonPushMessage = new LiveCommonPushMessage();
            liveCommonPushMessage.setTitle("即将开启极速性能模式");
            liveCommonPushMessage.setContent("检测到轻微卡顿，开启后流畅看播");
            liveCommonPushMessage.setButtonText("不开启");
            liveCommonPushMessage.setScene("topspeed_mode");
            liveCommonPushMessage.setDuration(LivePlayOptUtils.LIZIZ());
            liveCommonPushMessage.setCountdown(new LiveCommonPushMessage.Countdown(5L));
            LivePushInfo.Builder builder = companion.builder(liveCommonPushMessage);
            builder.callback(AFLambdaS390S0000000_32.get$arr$(12));
            builder.report(LIZIZ);
            builder.appendLogArgs(TuplesKt.to("push_reason", "not_good"), TuplesKt.to("btn_text", "not_open"));
            iHostAction.showLiveCommonInnerPush(builder.build());
        }
        TopSpeedTrace.LIZ.LIZ("triggered PrefRatherPoor push");
        LiveExpPushHelper.LIZIZ();
    }

    public static void LJ() {
        boolean zLIZ = LiveExpPushHelper.LIZ();
        if (zLIZ) {
            TopSpeedTrace topSpeedTrace = TopSpeedTrace.LIZ;
            SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZLLL("LiveTopSpeedLog");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("极速性能模式push被频控了, inInterval：");
            sb.append(zLIZ);
            simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
            TopSpeedTrace.LIZJ(simpleAlogArgsBuilder.LIZIZ());
            return;
        }
        IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
        if (iHostAction != null) {
            LivePushInfo.Companion companion = LivePushInfo.Companion;
            LiveCommonPushMessage liveCommonPushMessage = new LiveCommonPushMessage();
            liveCommonPushMessage.setTitle("建议提前开启极速性能模式");
            liveCommonPushMessage.setContent("发热卡顿耗电风险大，可能影响观看");
            liveCommonPushMessage.setButtonText("去开启");
            liveCommonPushMessage.setScene("topspeed_mode");
            liveCommonPushMessage.setDuration(LivePlayOptUtils.LIZIZ());
            LivePushInfo.Builder builder = companion.builder(liveCommonPushMessage);
            builder.callback(AFLambdaS390S0000000_32.get$arr$(14));
            builder.report(LIZIZ);
            builder.appendLogArgs(TuplesKt.to("push_reason", "risk"), TuplesKt.to("btn_text", "go_and_open"));
            iHostAction.showLiveCommonInnerPush(builder.build());
        }
        TopSpeedTrace.LIZ.LIZ("triggered PrefRisk push");
        LiveExpPushHelper.LIZIZ();
    }

    public static void LIZ(LiveCommonPushMessage pushMessage, String actType, Map logExtra) {
        String str;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        Intrinsics.checkNotNullParameter(actType, "actType");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        HashMap map = new HashMap();
        String str2 = pushMessage.l;
        if (str2 == null) {
            str2 = "";
        }
        map.put("business_scene", str2);
        map.put("action_type", actType);
        int audienceDeviceLevel = DeviceScoreHelper.getAudienceDeviceLevel();
        Integer num = DeviceScoreHelper.LIZLLL;
        if (num != null && audienceDeviceLevel == num.intValue()) {
            str = "low_level";
        } else {
            str = "non_low_level";
        }
        map.put("machine_level", str);
        map.put(MiPushMessage.KEY_CONTENT, String.valueOf(pushMessage.getContent()));
        map.putAll(logExtra);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_common_inner_push", map, C274780Aj3.class, Room.class);
    }
}
