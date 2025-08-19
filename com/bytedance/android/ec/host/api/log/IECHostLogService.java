package com.bytedance.android.ec.host.api.log;

import android.content.Context;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface IECHostLogService {

    public static final class DefaultImpls {
        public static String addCommonParams(IECHostLogService iECHostLogService, String url, boolean z) {
            Intrinsics.checkNotNullParameter(url, "url");
            return null;
        }

        public static void logAdTrack(IECHostLogService iECHostLogService, String trackLabel, List<String> list, Long l, String str) {
            Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        }

        public static void setAbSDKVersion(IECHostLogService iECHostLogService, String abSDKVersion) {
            Intrinsics.checkNotNullParameter(abSDKVersion, "abSDKVersion");
        }
    }

    String addCommonParams(String str, boolean z);

    void logAdTrack(String str, List<String> list, Long l, String str2);

    void logV1(Context context, String str, String str2, String str3, long j, JSONObject jSONObject);

    void logV3(String str, JSONObject jSONObject);

    @Deprecated(message = "use ECLogService instead.")
    void monitorALog(Exception exc);

    void monitorCommonLog(String str, String str2, JSONObject jSONObject);

    void setAbSDKVersion(String str);

    void uploadExceptionInfo(long j, long j2, String str);
}
