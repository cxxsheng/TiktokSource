package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.MethodTrace;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.method_trace.MethodTraceLauncher;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.HashMap;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* renamed from: X.0ikD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1258460ikD implements InterfaceC1258270iju {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ C0I25 LIZIZ;
    public final /* synthetic */ int LIZJ;
    public final /* synthetic */ Gson LIZLLL;

    public final void LIZ(int i, int[] iArr) {
        if (MethodTrace.sStartUpId != -1) {
            return;
        }
        if (MethodTraceLauncher.LIZIZ >= 2) {
            MethodTrace.disableTrace();
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            return;
        }
        MethodTraceLauncher.MethodTraceApi methodTraceApi = (MethodTraceLauncher.MethodTraceApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://boe-rig.bytedance.net").create(MethodTraceLauncher.MethodTraceApi.class);
        try {
            HashMap map = new HashMap();
            map.put("build_uuid", MethodTrace.sBuildUUID);
            map.put("session_id", MethodTraceLauncher.LIZ);
            map.put("device_id", this.LIZ);
            map.put("method_trace", iArr);
            this.LIZIZ.getClass();
            map.put("version_name", "35.5.0");
            map.put("segment_index", Integer.valueOf(i));
            map.put("segment_size", 30);
            map.put("method_sum", Integer.valueOf(this.LIZJ));
            map.put("interest_type", -1);
            methodTraceApi.postMethodTrace(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), this.LIZLLL.toJson(map)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.met15.MethodTraceLauncher$1", "onUpload", "java/lang/Throwable", ProfileManager.VERSION);
            MethodTraceLauncher.LIZIZ++;
        }
    }

    public C1258460ikD(String str, C0I25 c0i25, int i, Gson gson) {
        this.LIZ = str;
        this.LIZIZ = c0i25;
        this.LIZJ = i;
        this.LIZLLL = gson;
    }
}
