package X;

import android.content.Context;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.download.GameCenterDownloader;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11NQ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11NQ {
    public static void LIZJ(Context context) {
        if (!GameCenterDownloader.LJ) {
            C11NS c11ns = new C11NS();
            c11ns.LIZIZ = String.valueOf(HostProxy.getHostService().getHostContext().hostAppId());
            c11ns.LIZ = HostProxy.getHostService().getHostContext().getAppName();
            c11ns.LIZLLL = GameCenterDownloader.LIZ;
            c11ns.LJ = GameCenterDownloader.LIZIZ;
            C11NR c11nr = new C11NR(c11ns);
            HostProxy.getHostService().getHostDownloadService().LJJJLL();
            if (GameCpTargetUtils.isSaaS()) {
                GameCenterBase.LJIIIIZZ().LJIIIZ(context, C826920WPf.LIZ.LIZ(), c11nr);
            } else {
                HostProxy.getHostService().getHostDownloadService().initGameCenterConfig(context);
                C11NP c11npLJIIIIZZ = HostProxy.getHostService().getLiveService().LJIIIIZZ();
                if (c11npLJIIIIZZ != null) {
                    c11npLJIIIIZZ.LIZIZ(GameCenterDownloader.LIZJ, GameCenterDownloader.LIZLLL);
                }
            }
            GameCenterDownloader.LJ = true;
        }
        C19529611Md.LIZ(context);
    }

    public static void LIZIZ(JSONObject params) {
        Integer value;
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            if (C406330Fpk.LIZ.getValue().getStrategy() == 0 || ((value = C406340Fpl.LIZ.getValue()) != null && value.intValue() == 1)) {
                GameCPLogger.LIZ("GameCenterServiceImpl", "cdn 竞速，对照组 return");
                return;
            }
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("download_info");
            if (jSONObjectOptJSONObject != null) {
                GameCPLogger.LIZ("GameCenterServiceImpl", "downloadInfo " + jSONObjectOptJSONObject);
                String strOptString = jSONObjectOptJSONObject.optString("download_url");
                if (strOptString != null && strOptString.length() != 0) {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("backup_urls");
                    if (jSONArrayOptJSONArray != null) {
                        GameCPLogger.LIZ("GameCenterServiceImpl", "backup_urls before " + jSONArrayOptJSONArray);
                        if (jSONArrayOptJSONArray.length() > 0) {
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                String strOptString2 = jSONArrayOptJSONArray.optString(i);
                                if (strOptString2 != null && UtilsKt.LIZIZ(strOptString2)) {
                                    arrayList.add(strOptString2);
                                }
                            }
                        }
                    }
                    GameCenterBase.LJIIIIZZ().getClass();
                    GameCenterBase.LIZJ(strOptString, arrayList, jSONObjectOptJSONObject);
                    JSONArray jSONArray = new JSONArray(C1753206n1.LIZ(arrayList));
                    if (jSONArray.length() > 0) {
                        jSONObjectOptJSONObject.putOpt("backup_urls", jSONArray);
                    }
                    GameCPLogger.LIZ("GameCenterServiceImpl", "backup_urls after: " + jSONObjectOptJSONObject.optJSONArray("backup_urls"));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return;
                }
                GameCPLogger.LIZ("GameCenterServiceImpl", "download_url 为空");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.do.GameCenterDownloader$Companion", "bubacupurlli", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZ(Context context, JSONObject jSONObject) throws JSONException {
        if (context != null && jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("download_info").optJSONObject("download_settings");
            if (jSONObjectOptJSONObject == null) {
                GameCenterBase.LJIIIIZZ().LJII();
            } else {
                GameCenterBase.LJIIIIZZ().LJIIJ(jSONObjectOptJSONObject);
            }
        }
    }
}
