package com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast;

import X.AnonymousClass0701;
import X.C1704406f9;
import X.C1721806hx;
import X.C18354070r;
import android.content.Context;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastOptionResolutionStrategyInfo;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class ReplayByteCastEventHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(95));

    public static void LIZ(DataCenter dataCenter, JSONObject params) {
        String string;
        String strAppName;
        String serverDeviceId;
        String str;
        Integer numValueOf;
        Context context;
        Map<String, String> map;
        Map<String, String> map2;
        Intrinsics.checkNotNullParameter(params, "params");
        if (dataCenter != null) {
            ReplayDataContext.Q.getClass();
            C1704406f9.LIZIZ(dataCenter);
            ILiveLogFilter iLiveLogFilterLIZJ = C1721806hx.LIZ(dataCenter).LIZJ(ReplayEpisodeLog.class);
            int i = 1;
            if (iLiveLogFilterLIZJ != null && (map2 = iLiveLogFilterLIZJ.getMap()) != null) {
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    String key = entry.getKey();
                    if (key != null && key.length() > 0) {
                        if (Intrinsics.areEqual(entry.getKey(), "enter_from_merge")) {
                            params.put("aweme_enter_from", entry.getValue());
                        }
                        params.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            ILiveLogFilter iLiveLogFilterLIZJ2 = C1721806hx.LIZ(dataCenter).LIZJ(C18354070r.class);
            if (iLiveLogFilterLIZJ2 != null && (map = iLiveLogFilterLIZJ2.getMap()) != null) {
                for (Map.Entry<String, String> entry2 : map.entrySet()) {
                    String key2 = entry2.getKey();
                    if (key2 != null && key2.length() > 0 && Intrinsics.areEqual(entry2.getKey(), "enter_from_merge")) {
                        params.put("aweme_enter_from", entry2.getValue());
                    }
                }
            }
            IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
            if (iMiddleWareHostContext == null || (string = Integer.valueOf(iMiddleWareHostContext.appId()).toString()) == null) {
                string = "";
            }
            params.put(Constants.APP_ID, string);
            IMiddleWareHostContext iMiddleWareHostContext2 = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
            if (iMiddleWareHostContext2 == null || (strAppName = iMiddleWareHostContext2.appName()) == null) {
                strAppName = "";
            }
            params.put("app_name", strAppName);
            IMiddleWareHostContext iMiddleWareHostContext3 = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
            if (iMiddleWareHostContext3 == null || (serverDeviceId = iMiddleWareHostContext3.getServerDeviceId()) == null) {
                serverDeviceId = "";
            }
            params.put("did", serverDeviceId);
            IMiddleWareHostContext iMiddleWareHostContext4 = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
            if (iMiddleWareHostContext4 != null && (context = iMiddleWareHostContext4.context()) != null) {
                params.put("access", NetworkUtils.getNetworkAccessType(context));
            }
            params.put("scene_id", 107);
            if (ReplayByteCastHelper.LJFF(dataCenter)) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            params.put("is_landscape", str);
            LiveCastOptionResolutionStrategyInfo liveCastOptionResolutionStrategyInfoLiveClarityStrategy = AnonymousClass0701.LIZIZ().liveClarityStrategy();
            if (liveCastOptionResolutionStrategyInfoLiveClarityStrategy == null || !liveCastOptionResolutionStrategyInfoLiveClarityStrategy.getResolutionStrategyEnabled()) {
                i = 0;
            }
            params.put("has_xsg_resolution", i);
            if (Intrinsics.areEqual(dataCenter.get("data_enter_room_pop_type", ""), "screen_cast")) {
                params.put("cast_source", "sjb_ug");
            } else {
                params.put("cast_source", LiveAudienceAvatarConfig.DEFAULT);
            }
            Integer numValueOf2 = null;
            VideoViewParams videoViewParams = (VideoViewParams) dataCenter.get("live_render_view_params", (String) null);
            if (videoViewParams != null) {
                numValueOf = Integer.valueOf(videoViewParams.b);
            } else {
                numValueOf = null;
            }
            params.put("item_height", numValueOf);
            if (videoViewParams != null) {
                numValueOf2 = Integer.valueOf(videoViewParams.a);
            }
            params.put("item_width", numValueOf2);
            params.put("group_type", "live_replay");
        }
    }
}
