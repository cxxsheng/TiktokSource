package X;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.monitor.BdpExceptionMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.constant.CpApiConstant;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0JMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC495040JMt implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BdpAppContext a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ String c;

    public RunnableC495040JMt(BdpAppContext bdpAppContext, Throwable th, String str) {
        this.a = bdpAppContext;
        this.b = th;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IAppInfo appInfo = this.a.getAppInfo();
        String str = CpApiConstant.CustomException.API_INVOKE_EXCEPTION;
        Throwable th = this.b;
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("api", this.c);
        BdpExceptionMonitor.reportCustomException(appInfo, str, th, sandboxJsonObject.toJson(), null, null);
    }
}
