package Y;

import X.C0H1Z;
import X.C438440H1b;
import X.InterfaceC438430H1a;
import android.app.job.JobParameters;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.aweme.storage.CompatJobService;
import com.aweme.storage.EnlargeCompatJobService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.sandbox_ext.net.SandboxUrlResponse;
import com.ss.android.ugc.aweme.sandbox_ext.net.data.SandboxUrlData;

/* loaded from: classes3.dex */
public class AContinuationS299S0200000_10 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS299S0200000_10 aContinuationS299S0200000_10, Task task) {
        ((CompatJobService) aContinuationS299S0200000_10.l1).jobFinished((JobParameters) aContinuationS299S0200000_10.l0, false);
        CompatJobService.a = false;
        return null;
    }

    public static final Object then$1(AContinuationS299S0200000_10 aContinuationS299S0200000_10, Task task) {
        ((EnlargeCompatJobService) aContinuationS299S0200000_10.l1).jobFinished((JobParameters) aContinuationS299S0200000_10.l0, false);
        EnlargeCompatJobService.a = false;
        return null;
    }

    public static final Object then$2(AContinuationS299S0200000_10 aContinuationS299S0200000_10, Task task) {
        C0H1Z c0h1z = (C0H1Z) aContinuationS299S0200000_10.l0;
        InterfaceC438430H1a interfaceC438430H1a = (InterfaceC438430H1a) aContinuationS299S0200000_10.l1;
        c0h1z.getClass();
        if (task != null && task.getResult() != null) {
            SandboxUrlResponse sandboxUrlResponse = (SandboxUrlResponse) task.getResult();
            if (sandboxUrlResponse.getErrNo() == 0) {
                SandboxUrlData data = sandboxUrlResponse.getData();
                if (data != null) {
                    c0h1z.LIZ = System.currentTimeMillis();
                    KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "com.tt.miniapp.shared_prefs_prefix_new_sandbox_ext_net", 4).edit().putString("sandbox_apk_url_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data.toJSONObject())).apply();
                }
                c0h1z.LIZIZ = data.getUrlForAndroid();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get dySandboxDownloadUri failed ");
                sb.append(sandboxUrlResponse.getErrMsg());
                BdpLogger.e("SandboxExtNetCache", StringBuilderCache.release(sb));
            }
        } else {
            BdpLogger.e("SandboxExtNetCache", "request failed, check internet");
        }
        if (interfaceC438430H1a != null) {
            ((C438440H1b) interfaceC438430H1a).LIZ.onResult(c0h1z.LIZIZ);
            return null;
        }
        return null;
    }

    public AContinuationS299S0200000_10(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l0 = obj2;
    }
}
