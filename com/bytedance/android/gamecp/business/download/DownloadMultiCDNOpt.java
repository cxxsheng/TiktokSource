package com.bytedance.android.gamecp.business.download;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.api.response.AndroidDownloadInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.multicdn.GDownloadMultiCDNConfig;
import com.bytedance.gamecenter.base.multicdn.GDownloadMultiCDNHostConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class DownloadMultiCDNOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(1));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(2));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(0));

    public static JSONObject LIZIZ(GDownloadMultiCDNConfig gDownloadMultiCDNConfig) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("strategy", Integer.valueOf(gDownloadMultiCDNConfig.getStrategy()));
            List<GDownloadMultiCDNHostConfig> cdnHostList = gDownloadMultiCDNConfig.getCdnHostList();
            if (cdnHostList != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator<T> it = cdnHostList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(LIZJ((GDownloadMultiCDNHostConfig) it.next()));
                }
                jSONObject.put("cdn_array", jSONArray);
                return jSONObject;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.dow18", "tjobj", "java/lang/Exception", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public static JSONObject LIZJ(GDownloadMultiCDNHostConfig gDownloadMultiCDNHostConfig) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            String mainHost = gDownloadMultiCDNHostConfig.getMainHost();
            if (mainHost != null) {
                jSONObject.putOpt("main_host", mainHost);
            }
            JSONArray jSONArray = new JSONArray();
            List<String> supCDNList = gDownloadMultiCDNHostConfig.getSupCDNList();
            if (supCDNList != null) {
                Iterator<T> it = supCDNList.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
            }
            jSONObject.put("cdn_list", jSONArray);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.dow18", "tjobj", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public static void LIZ(AndroidDownloadInfo downloadInfo, JSONObject extraObj) {
        Intrinsics.checkNotNullParameter(extraObj, "extraObj");
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        Lazy lazy = LIZJ;
        Integer num = (Integer) lazy.getValue();
        if (num != null && num.intValue() == 1) {
            try {
                JSONArray jSONArray = new JSONArray();
                List<String> list = downloadInfo.f5370m;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) it.next());
                    }
                }
                Result.m1866constructorimpl(extraObj.put("backup_urls", jSONArray));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.dow18", "bumulcdnj", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            Integer num2 = (Integer) lazy.getValue();
            if (num2 != null && num2.intValue() == 2) {
                try {
                    Result.m1866constructorimpl(extraObj.put("backup_urls", new JSONArray()));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.do.dow18", "bumulcdnj", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
        GameCPLogger.LIZ("DownloadMultiCDNOpt", "build backup_urls:" + extraObj.optJSONArray("backup_urls"));
    }
}
