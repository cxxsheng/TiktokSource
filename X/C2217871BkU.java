package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1BkU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217871BkU {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String scriptName, final String url, final String searchId, final boolean z) {
        Intrinsics.checkNotNullParameter(scriptName, "scriptName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Task.call(new Callable() { // from class: X.0H5E
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                int i;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("script_name", scriptName);
                    jSONObject.put("url", url);
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject.put("is_success", i);
                    jSONObject.put("search_id", searchId);
                    jSONObject.put("os", "android");
                    jSONObject.put("app_name", AppContextManager.INSTANCE.getAppName());
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("transcoding_load_script", jSONObject, "com.ss.android.ugc.aweme.bullet.transcode.TranscodeMobHelper", "com.ss.android.ugc.aweme.bullet.transcode.TranscodeMobHelper$mobTranscodingLoadScript$1", "call", "()V", "0");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.TranscodeMobHelper$mobTranscodingLoadScript$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                }
                return Unit.INSTANCE;
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
    }
}
