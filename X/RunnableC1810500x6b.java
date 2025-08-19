package X;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0x6b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class RunnableC1810500x6b implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ IpcBaseCallback b;
    public final /* synthetic */ JSONObject c;

    @Override // java.lang.Runnable
    public final void run() {
        BdpIpcHostMethod bdpIpcHostMethod;
        try {
            BdpHostMethod hostMethod = BdpHostMethodManager.getInstance().getHostMethod(this.a);
            if ((hostMethod instanceof BdpIpcHostMethod) && (bdpIpcHostMethod = (BdpIpcHostMethod) hostMethod) != null) {
                bdpIpcHostMethod.callAsync(this.c, new BdpHostMethodCallback() { // from class: X.0x6d
                    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback
                    public final void onResponse(BdpHostMethodResult bdpHostMethodResult) {
                        this.LIZ.b.onResponse(100, null, bdpHostMethodResult);
                    }
                });
            } else {
                this.b.onResponse(100, null, BdpHostMethodResult.Builder.createFail("host method not found in main process").build());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.min1.hos4.BdpHostMethodIpcProviderImpl$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            this.b.onResponse(100, null, C1810510x6c.LIZ(th));
        }
    }

    public RunnableC1810500x6b(String str, IpcBaseCallback ipcBaseCallback, JSONObject jSONObject) {
        this.a = str;
        this.b = ipcBaseCallback;
        this.c = jSONObject;
    }
}
