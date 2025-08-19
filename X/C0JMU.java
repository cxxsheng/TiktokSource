package X;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0JMU, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JMU implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ IpcBaseCallback d;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        if (i == 1) {
            BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
            if (bdpAwemeService == null) {
                return;
            }
            bdpAwemeService.checkFollowAwemeState(this.b, this.c, new FollowAwemeCallback() { // from class: X.0JMT
                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback
                public final void onFollowAwemeResult(Boolean bool) {
                    boolean zBooleanValue;
                    if (this.LIZ.d != null) {
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("followAwemeState", zBooleanValue);
                        this.LIZ.d.onResponse(100, null, bundle);
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback
                public final void onFailure(int i2, String str) {
                    if (this.LIZ.d != null) {
                        Bundle bundle = new Bundle();
                        bundle.putInt("followAwemeCode", i2);
                        bundle.putString("followAwemeMSG", str);
                        this.LIZ.d.onResponse(103, str, bundle);
                    }
                }
            });
            return;
        }
        if (i == 2) {
            C0JMW.LIZ.LIZ = this.d;
        } else {
            Bundle bundle = new Bundle();
            bundle.putInt("followAwemeCode", -1);
            bundle.putString("followAwemeMSG", "unknown action");
            this.d.onResponse(103, null, bundle);
        }
    }

    public C0JMU(int i, String str, String str2, IpcBaseCallback ipcBaseCallback) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = ipcBaseCallback;
    }
}
