package X;

import android.content.Intent;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpScanCodeCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1HMM, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HMM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BdpActivityResultRequest a;
    public final /* synthetic */ Intent b;
    public final /* synthetic */ BdpScanCodeCallback c;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.startForResult(this.b, new BdpActivityResultRequest.Callback() { // from class: X.1HML
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i, int i2, Intent intent) {
                BdpScanCodeCallback bdpScanCodeCallback = this.LIZ.c;
                if (bdpScanCodeCallback != null) {
                    if (i2 == -1) {
                        this.LIZ.c.onSuccess(intent.getStringExtra("scan_code_result"), intent.getStringExtra("scan_code_type"));
                        return;
                    }
                    bdpScanCodeCallback.onFail("");
                }
            }
        });
    }

    public C1HMM(BdpActivityResultRequest bdpActivityResultRequest, Intent intent, BdpScanCodeCallback bdpScanCodeCallback) {
        this.a = bdpActivityResultRequest;
        this.b = intent;
        this.c = bdpScanCodeCallback;
    }
}
