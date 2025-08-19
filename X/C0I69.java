package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kite_device.worker.loader.utils.MiDetectHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.security.xsof.IMiSafetyDetectServer;
import java.util.AbstractMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I69, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I69 extends C0I4U {
    public final CountDownLatch f;

    @Override // X.C0I4U
    public final String LIZJ() {
        return "d_xm_risk0";
    }

    @Override // X.C0I4U
    public final String LIZ() {
        return this.d;
    }

    @Override // X.C0I4U
    public final String LIZLLL() throws InterruptedException {
        final JSONObject jSONObject = new JSONObject();
        if (MiDetectHelper.LIZJ(this.a)) {
            C0I6F c0i6f = new C0I6F() { // from class: X.0I6D
                @Override // X.C0I6F
                public final void onFailure(Throwable th) {
                    C0I69 c0i69 = this.LIZIZ;
                    JSONObject jSONObject2 = jSONObject;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getRiskApps# onFailure");
                    sb.append(th.getMessage());
                    c0i69.LJFF("", -1, jSONObject2, StringBuilderCache.release(sb));
                    this.LIZIZ.f.countDown();
                }

                @Override // X.C0I6F
                public final void onResult(String str, int i) throws JSONException {
                    this.LIZIZ.LJFF(str, i, jSONObject, "");
                    this.LIZIZ.f.countDown();
                }
            };
            if (MiDetectHelper.LIZJ != null) {
                C0HQY.LIZ("MiDetectHelper# ", "getRiskApps: ");
                if (MiDetectHelper.LIZLLL(c0i6f)) {
                    if (MiDetectHelper.LJII != null) {
                        try {
                            IMiSafetyDetectServer iMiSafetyDetectServer = MiDetectHelper.LJII;
                            String strLIZIZ = MiDetectHelper.LIZIZ();
                            C0I6C c0i6c = new C0I6C(c0i6f);
                            MiDetectHelper.LJIIIZ.add(new AbstractMap.SimpleImmutableEntry(c0i6f, c0i6c));
                            iMiSafetyDetectServer.getRiskAppList(strLIZIZ, c0i6c);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.kite_device.wo.loa.ut.MiDetectHelper", "getRiskApps", "java/lang/Throwable", ProfileManager.VERSION);
                            C0HQY.LIZJ("MiDetectHelper# ", th);
                            c0i6f.onFailure(th);
                        }
                    } else {
                        c0i6f.onFailure(new MiDetectHelper.BindServiceException("service is null", MiDetectHelper.LIZLLL));
                    }
                }
            }
        }
        try {
            this.f.await(15L, TimeUnit.SECONDS);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.loa.im.DXMRiskInfoLoader", "lo", "java/lang/Exception", ProfileManager.VERSION);
            this.d = e.getMessage();
            C0HQY.LIZJ("[loader] ", e);
            ThreadMethodProxy.currentThread().interrupt();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public C0I69(Context context, C0I4Q c0i4q) {
        super(context, c0i4q);
        this.f = new CountDownLatch(1);
    }

    public final void LJFF(String str, int i, JSONObject jSONObject, String str2) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            jSONObject2.putOpt("result", str);
            jSONObject2.putOpt("code", Integer.valueOf(i));
            jSONObject2.putOpt("error", str2);
            jSONObject.putOpt("risk_info", jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.loa.im.DXMRiskInfoLoader", "pares", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
