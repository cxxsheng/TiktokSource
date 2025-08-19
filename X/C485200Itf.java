package X;

import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Itf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C485200Itf implements MpTimeLineReporterService.Callback<String> {
    public final /* synthetic */ ViewOnClickListenerC485180Itd LIZ;

    public C485200Itf(ViewOnClickListenerC485180Itd viewOnClickListenerC485180Itd) {
        this.LIZ = viewOnClickListenerC485180Itd;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService.Callback
    public final void onError(String str) {
        C0J9U.LIZLLL(new Runnable() { // from class: X.0Itg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((BasicUiService) this.a.LIZ.c.getService(BasicUiService.class)).showToast("Copied to Clipboard fail");
            }
        }, true);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService.Callback
    public final void onSuccess(String str) {
        C1792680wdr.LIZ(str, this.LIZ.b);
        C0J9U.LIZLLL(new Runnable() { // from class: X.0Ite
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((BasicUiService) this.a.LIZ.c.getService(BasicUiService.class)).showToast("Copied to Clipboard success");
            }
        }, true);
    }
}
