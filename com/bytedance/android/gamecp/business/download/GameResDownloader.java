package com.bytedance.android.gamecp.business.download;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameResDownloader {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(38));

    /* JADX WARN: Removed duplicated region for block: B:30:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZIZ(com.google.gson.JsonObject r22) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.GameResDownloader.LIZIZ(com.google.gson.JsonObject):kotlin.Pair");
    }

    public static String LIZLLL(JsonObject jsonObject, String str) {
        String asString;
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
            return "";
        }
        return asString;
    }

    public static JSONObject LIZ(JSONObject jSONObject, JsonObject downloadInfo) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (jSONObject != null) {
                jSONObject2.put("download_info", jSONObject);
            } else {
                jSONObject2.put("download_info", LIZIZ(downloadInfo).getFirst());
            }
            objCreateFailure = jSONObject2.put("action_type", 3);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.gam72", "budowres4i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GameCPLogger.e("GameResDownloader", "Error building download resource info", thM1869exceptionOrNullimpl);
        }
        GameCPLogger.LIZJ("GameResDownloader", "buildDownloadResInfo result = " + jSONObject2);
        return jSONObject2;
    }

    public static final int LIZJ(JsonObject jsonObject, String str, int i) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null) {
            return jsonElement.getAsInt();
        }
        return i;
    }
}
