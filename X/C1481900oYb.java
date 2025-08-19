package X;

import android.content.DialogInterface;
import com.bytedance.android.live.core.log.ALogger;
import java.util.HashMap;

/* renamed from: X.0oYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1481900oYb implements InterfaceDialogInterfaceOnDismissListenerC1481950oYg {
    public final /* synthetic */ InterfaceC1481910oYc a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ DialogInterface.OnDismissListener c;
    public final /* synthetic */ AbstractC1481890oYa d;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        ALogger.i("BaseHybridHandler", "handlePopupSchemaEnqueue---IPanelCallBack---onDismiss");
        this.d.reportTaskTrace(this.a, "hybrid_dismiss", this.b);
        DialogInterface.OnDismissListener onDismissListener = this.c;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public C1481900oYb(AbstractC1481890oYa abstractC1481890oYa, InterfaceC1481910oYc interfaceC1481910oYc, HashMap map, DialogInterface.OnDismissListener onDismissListener) {
        this.d = abstractC1481890oYa;
        this.a = interfaceC1481910oYc;
        this.b = map;
        this.c = onDismissListener;
    }
}
