package X;

import Y.AObjectS463S0200000_28;
import com.ss.android.ugc.aweme.notification.UrgeDetailActivity;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0kUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class RunnableC1325870kUw implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IExternalService a;
    public final /* synthetic */ AObjectS463S0200000_28 b;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.asyncService("UrgeDetailGoLive", new SimpleServiceLoadCallback() { // from class: X.0kci
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j) {
                IRecordService iRecordServiceRecordService = asyncAVService.uiService().recordService();
                AObjectS463S0200000_28 aObjectS463S0200000_28 = this.LIZ.b;
                iRecordServiceRecordService.startRecord((UrgeDetailActivity) aObjectS463S0200000_28.l1, ((RecordConfig.Builder) aObjectS463S0200000_28.l0).build());
            }
        });
    }

    public RunnableC1325870kUw(AObjectS463S0200000_28 aObjectS463S0200000_28, IExternalService iExternalService) {
        this.b = aObjectS463S0200000_28;
        this.a = iExternalService;
    }
}
