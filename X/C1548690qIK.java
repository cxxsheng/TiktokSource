package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.thread.ThreadUtils;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qIK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1548690qIK implements INetworkExecutor {
    public static final C1548690qIK LIZIZ = new C1548690qIK();
    public static final String LIZ = C1548690qIK.class.getSimpleName();

    public final String LIZ(String str) {
        C602802Gp c602802Gp = new C602802Gp(str);
        c602802Gp.LIZ("request_tag_from", "h5");
        String TAG = LIZ;
        Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("build url is ");
        sb.append(c602802Gp.LIZIZ());
        StringBuilderCache.release(sb);
        C0KZV.LIZ(TAG);
        return c602802Gp.LIZIZ();
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    @Deprecated(message = "Please implement the other 'get' method.")
    public final void get(String str, Map<String, String> map, INetworkExecutor.Callback callback) {
        INetworkExecutor.DefaultImpls.get(this, str, map, callback);
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    @Deprecated(message = "Please implement the other 'post' method.")
    public final void post(String str, Map<String, String> map, String str2, JSONObject jSONObject, INetworkExecutor.Callback callback) {
        INetworkExecutor.DefaultImpls.post(this, str, map, str2, jSONObject, callback);
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    public final void get(final String str, final Map<String, String> map, boolean z, Map<String, String> map2, final INetworkExecutor.Callback callback) {
        ThreadUtils.LIZIZ().execute(new Runnable() { // from class: X.0qIJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZ = C1548690qIK.LIZIZ.LIZ(str);
                try {
                    LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
                    linkedHashMap.putAll(map);
                    C1561650qdE c1561650qdE = new C1561650qdE(strLIZ);
                    c1561650qdE.LIZIZ = linkedHashMap;
                    c1561650qdE.LIZJ = true;
                    AbstractC1518490pVc abstractC1518490pVcLIZ = c1561650qdE.LIZ();
                    C1518530pVg c1518530pVg = C1518530pVg.LIZIZ;
                    C457350Hpq c457350Hpq = new C457350Hpq(callback);
                    c1518530pVg.getClass();
                    C1518530pVg.LIZ(abstractC1518490pVcLIZ, c457350Hpq);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ini2.web.H5NetworkExecutor$get$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    String TAG = C1548690qIK.LIZ;
                    Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
                    C0KZV.LIZIZ(TAG);
                }
            }
        });
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    public final void post(final String str, final Map<String, String> map, final String str2, final JSONObject jSONObject, boolean z, Map<String, String> map2, final INetworkExecutor.Callback callback) {
        ThreadUtils.LIZIZ().execute(new Runnable() { // from class: X.0qIL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZ = C1548690qIK.LIZIZ.LIZ(str);
                C1518530pVg c1518530pVg = C1518530pVg.LIZIZ;
                Map map3 = map;
                String str3 = str2;
                JSONObject jSONObject2 = jSONObject;
                C457350Hpq c457350Hpq = new C457350Hpq(callback);
                c1518530pVg.getClass();
                C1518530pVg.LIZJ(strLIZ, map3, str3, jSONObject2, c457350Hpq, true);
            }
        });
    }
}
