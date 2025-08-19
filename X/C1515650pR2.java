package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pR2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515650pR2 extends AbstractC1513890pOC {
    public final String b = "get_download_pause_task";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) throws JSONException {
        List<DownloadModel> downloadPauseTask;
        C11WY c11wy = (C11WY) provideContext(C11WY.class);
        if (c11wy == null) {
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "download mgr missing", null, 8, null);
            return;
        }
        C11UU c11uu = c11wy.LIZ;
        if (c11uu.LIZ != null) {
            C1515360pQZ c1515360pQZ = C1515360pQZ.LIZ;
            Context context = c11uu.LJ;
            c1515360pQZ.getClass();
            if (context == null) {
                downloadPauseTask = new ArrayList<>();
            } else {
                TTDownloader tTDownloaderInst = TTDownloader.inst(context);
                Intrinsics.checkExpressionValueIsNotNull(tTDownloaderInst, "TTDownloader.inst(context)");
                downloadPauseTask = tTDownloaderInst.getDownloadPauseTask();
            }
            try {
                JSONArray jSONArrayLIZIZ = c11uu.LIZIZ(downloadPauseTask);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("task_list", jSONArrayLIZIZ);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message", "success");
                jSONObject2.put("method", "get_download_pause_task");
                jSONObject2.put("data", jSONObject);
                c11uu.LIZ.LIZ(jSONObject2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.rif.do.add3", "gdowpauta", "java/lang/Exception", ProfileManager.VERSION);
                e.getStackTrace();
            }
        }
        XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
    }
}
