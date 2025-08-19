package com.bytedance.android.gamecp.base.core.service;

import X.C0PEI;
import android.content.Context;
import com.google.gson.JsonObject;
import com.ss.android.download.api.model.DownloadShortInfo;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IDownloadOuterService extends C0PEI {
    void LJI(DownloadShortInfo downloadShortInfo, int i);

    Pair<String, Integer> LJIIIZ(String str, String str2, String str3);

    void LJIILLIIL(DownloadShortInfo downloadShortInfo);

    boolean LJIL(String str);

    boolean LJJ(String str, String str2, Double d);

    void LJJIFFI(String str);

    Pair<Boolean, String> LJLJJI(Context context, JSONObject jSONObject, boolean z);

    void LJLJLLL(Context context, Integer num, String str, String str2);

    int LJLLLL(int i, long j);

    boolean LL(String str);

    void LLIFFJFJJ(JSONObject jSONObject);

    void LLII(Context context, JsonObject jsonObject, JsonObject jsonObject2);

    Map<String, String> getInstallState(String str);

    void handleDownloadTask(String str, JSONObject jSONObject);

    void openInstalledApp(Context context, JSONObject jSONObject);

    void startThrottle(Context context, String[] strArr, long j);

    void stopThrottle(Context context, String[] strArr);

    void updateDownloadStatus(JSONObject jSONObject);

    /* loaded from: classes8.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void downloadGameAction$default(IDownloadOuterService iDownloadOuterService, Context context, JsonObject jsonObject, JsonObject jsonObject2, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    jsonObject2 = null;
                }
                iDownloadOuterService.LLII(context, jsonObject, jsonObject2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadGameAction");
        }

        public static /* synthetic */ void downloadGameAction$default(IDownloadOuterService iDownloadOuterService, Context context, String str, String str2, Integer num, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    str2 = "";
                }
                if ((i & 8) != 0) {
                    num = 1;
                }
                iDownloadOuterService.LJLJLLL(context, num, str, str2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadGameAction");
        }
    }
}
