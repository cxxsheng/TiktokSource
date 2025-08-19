package com.bytedance.android.livesdk.chatroom.viewmodule.welfare.utils;

import X.C2359291HGy;
import X.C274780Aj3;
import X.C633650OmW;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS13S0000100_5;
import kotlin.jvm.internal.ALambdaS16S0010000_5;
import kotlin.jvm.internal.ALambdaS1S1010100_30;
import kotlin.jvm.internal.ALambdaS38S0010000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class WelfareAppLogger {
    @JvmStatic
    public static final void LJII() {
        LJIIJ("livesdk_anchor_welfare_click", new ALambdaS38S0010000_30(true, 11));
    }

    @JvmStatic
    public static final void LJIIIIZZ() {
        LJIIJ("livesdk_anchor_welfare_show", new ALambdaS38S0010000_30(true, 12));
    }

    public static String LIZJ() {
        boolean z;
        JSONObject jSONObject;
        String logExtra = LiveAdLog.inst().getLogExtra();
        if (logExtra == null) {
            return null;
        }
        if (logExtra.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            logExtra = null;
        }
        if (logExtra == null) {
            return null;
        }
        try {
            jSONObject = new JSONObject(logExtra);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.wel.ut.wel6", "getLiveAdClickId", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e, "parse LiveAd extra fail by welfareAppLog");
            jSONObject = null;
        }
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optString("clickid");
    }

    @JvmStatic
    public static final void LJFF(long j) {
        LJIIJ("livesdk_anchor_welfare_delete", new ALambdaS13S0000100_5(j, 5));
    }

    @JvmStatic
    public static final void LJI(long j) {
        LJIIJ("livesdk_anchor_welfare_frequency", new ALambdaS13S0000100_5(j, 6));
    }

    @JvmStatic
    public static final void LJIIIZ(boolean z) {
        LJIIJ("livesdk_user_welfare_click", new ALambdaS16S0010000_5(z, 5));
    }

    @JvmStatic
    public static final void LJIIJJI(long j) {
        LJIIJ("livesdk_user_welfare_card_show", new ALambdaS13S0000100_5(j, 7));
    }

    public static void LIZ(Map map) {
        String str;
        if (C633650OmW.LIZ.getValue().booleanValue()) {
            if (!LiveAdLog.inst().isDouplusAd() && !LiveAdLog.inst().isEffectiveAd()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            HashMap map2 = (HashMap) map;
            map2.put("is_live_ad", str);
            map2.put("ad_id", LiveAdLog.inst().getAdId());
            String strLIZJ = LIZJ();
            if (strLIZJ != null) {
                map2.put("clickid", strLIZJ);
            }
        }
    }

    @JvmStatic
    public static final String LIZIZ(String schema) {
        Uri.Builder builderBuildUpon;
        String str;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri uriLIZLLL = Uri.parse(schema);
        String queryParameter = uriLIZLLL.getQueryParameter("url");
        boolean zIsEmpty = TextUtils.isEmpty(queryParameter);
        if (C633650OmW.LIZ.getValue().booleanValue()) {
            try {
                if (zIsEmpty) {
                    builderBuildUpon = uriLIZLLL.buildUpon();
                } else {
                    builderBuildUpon = Uri.parse(queryParameter).buildUpon();
                }
                if (!LiveAdLog.inst().isDouplusAd() && !LiveAdLog.inst().isEffectiveAd()) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("is_live_ad", str);
                String adId = LiveAdLog.inst().getAdId();
                String str2 = "";
                if (adId == null) {
                    adId = "";
                }
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("ad_id", adId);
                String strLIZJ = LIZJ();
                if (strLIZJ != null) {
                    str2 = strLIZJ;
                }
                Uri uriBuild = builderAppendQueryParameter2.appendQueryParameter("click_id", str2).build();
                if (zIsEmpty) {
                    uriLIZLLL = uriBuild;
                } else {
                    Intrinsics.checkNotNull(uriLIZLLL);
                    String string = uriBuild.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    uriLIZLLL = LIZLLL(uriLIZLLL, string);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.wel.ut.wel6", "appendLiveAdInfo", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e.getMessage());
            }
        }
        String string2 = uriLIZLLL.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    @JvmStatic
    public static final void LJ(long j, String listPage) {
        Intrinsics.checkNotNullParameter(listPage, "listPage");
        LJIIJ("livesdk_anchor_welfare_confirm", new ALambdaS1S1010100_30(j, true, listPage, 1));
    }

    public static Uri LIZLLL(Uri uri, String str) {
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str2 : queryParameterNames) {
            if (!Intrinsics.areEqual(str2, "url")) {
                builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
            }
        }
        builderClearQuery.appendQueryParameter("url", str);
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static void LJIIJ(String str, Function1 function1) {
        try {
            HashMap map = new HashMap();
            function1.invoke(map);
            LIZ(map);
            C2359291HGy.LIZLLL().sendLog(str, map, new C274780Aj3(), Room.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.wel.ut.wel6", "sene", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
