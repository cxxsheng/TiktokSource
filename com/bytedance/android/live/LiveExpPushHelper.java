package com.bytedance.android.live;

import X.C1911507Ty;
import X.C289910BHu;
import X.C918490Zts;
import com.bytedance.android.live.base.model.push.LiveCommonPushMessage;
import com.bytedance.android.live.base.model.push.LivePushInfo;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.experience.log.ExpOptLog;
import com.bytedance.android.live.room.api.playopt.base.LivePlayOptUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS83S1000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public final class LiveExpPushHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(0));
    public static final PluginProperty<Map<String, String>> LIZIZ = new PluginProperty<>("key_exp_push", new LinkedHashMap());
    public static final String LIZJ = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
    public static final HashMap<String, Boolean> LIZLLL = new HashMap<>();

    public static boolean LIZ() {
        List listSplit$default;
        Object second;
        if (LivePlayOptUtils.LIZ().LIZ()) {
            return false;
        }
        String str = LIZIZ.LIZ().get(LIZJ);
        ExpOptLog expOptLog = ExpOptLog.LIZ;
        SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL((String) LIZ.getValue());
        simpleAlogArgsBuilder.LIZJ("判断push是否处于频控");
        Pair pair = TuplesKt.to("info", str);
        if (pair != null && (second = pair.getSecond()) != null) {
            simpleAlogArgsBuilder.LIZ(second, (String) pair.getFirst());
        }
        ExpOptLog.LIZLLL(simpleAlogArgsBuilder.LIZIZ());
        if (str == null || str.length() <= 0 || 1 == 0 || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null || listSplit$default.size() < 2) {
            return false;
        }
        long jLJFF = C918490Zts.LJFF((String) listSplit$default.get(1));
        long jLJFF2 = C918490Zts.LJFF((String) listSplit$default.get(0));
        boolean zLIZ = C1911507Ty.LIZ(jLJFF);
        long jLIZJ = LivePlayOptUtils.LIZ().LIZJ() * 1000;
        if (!zLIZ) {
            return false;
        }
        if (jLJFF2 < LivePlayOptUtils.LIZ().LIZLLL() && Math.abs(System.currentTimeMillis() - jLJFF) > jLIZJ) {
            return false;
        }
        return true;
    }

    public static void LIZIZ() {
        List listSplit$default;
        PluginProperty<Map<String, String>> pluginProperty = LIZIZ;
        Map<String, String> mapLIZ = pluginProperty.LIZ();
        String str = LIZJ;
        String str2 = mapLIZ.get(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLJFF = 1;
        if (str2 != null && str2.length() > 0 && 1 != 0 && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && listSplit$default.size() >= 2) {
            SimpleDateFormat simpleDateFormat = C1911507Ty.LIZ;
            if (C1911507Ty.LIZ(C918490Zts.LJFF((String) listSplit$default.get(1)))) {
                jLJFF = 1 + C918490Zts.LJFF((String) listSplit$default.get(0));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(jLJFF);
        sb.append(',');
        sb.append(jCurrentTimeMillis);
        String strRelease = StringBuilderCache.release(sb);
        ExpOptLog expOptLog = ExpOptLog.LIZ;
        SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL((String) LIZ.getValue());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("保存push频控信息:");
        sb2.append(strRelease);
        simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb2));
        ExpOptLog.LIZLLL(simpleAlogArgsBuilder.LIZIZ());
        Map<String, String> mapLIZ2 = pluginProperty.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ2, "getValue(...)");
        mapLIZ2.put(str, strRelease);
        C289910BHu.LJ(pluginProperty, pluginProperty.LIZ());
    }

    public static void LIZJ(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        boolean zLIZ = LIZ();
        if (!zLIZ && !Intrinsics.areEqual(LIZLLL.get(roomId), Boolean.TRUE)) {
            IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
            if (iHostAction != null) {
                LivePushInfo.Companion companion = LivePushInfo.Companion;
                LiveCommonPushMessage liveCommonPushMessage = new LiveCommonPushMessage();
                liveCommonPushMessage.setTitle("建议开启移动流量加速");
                liveCommonPushMessage.setContent("当前 WIFI 网络不佳，开启移动流量加速");
                liveCommonPushMessage.setButtonText("去开启");
                liveCommonPushMessage.setScene("wifi_switch_4g");
                liveCommonPushMessage.setDuration(LivePlayOptUtils.LIZIZ());
                LivePushInfo.Builder builder = companion.builder(liveCommonPushMessage);
                builder.callback(new ALambdaS83S1000000_32(roomId, 1));
                iHostAction.showLiveCommonInnerPush(builder.build());
            }
            LIZIZ();
            return;
        }
        ExpOptLog expOptLog = ExpOptLog.LIZ;
        SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL((String) LIZ.getValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wifi切4G的Push被频控了, inInterval：");
        sb.append(zLIZ);
        simpleAlogArgsBuilder.LIZJ(StringBuilderCache.release(sb));
        ExpOptLog.LIZLLL(simpleAlogArgsBuilder.LIZIZ());
    }
}
