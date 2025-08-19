package X;

import android.app.Activity;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowActionSheetCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1IXK, reason: invalid class name */
/* loaded from: classes50.dex */
public class C1IXK implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Activity a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ BdpShowActionSheetCallback e;

    @Override // java.lang.Runnable
    public final void run() {
        String[] strArr;
        Activity activity = this.a;
        if (activity != null && (strArr = this.b) != null) {
            C828540WVl.LIZ(activity, strArr, this.c, this.d, new InterfaceC828610WVs() { // from class: X.1IXM
                @Override // X.InterfaceC828610WVs
                public final void onCancel() {
                    this.LIZ.e.onItemClick(-1);
                }

                @Override // X.InterfaceC828610WVs
                public final void LIZ(int i) {
                    this.LIZ.e.onItemClick(i);
                }
            });
        }
    }

    public C1IXK(Activity activity, String[] strArr, String str, String str2, BdpShowActionSheetCallback bdpShowActionSheetCallback) {
        this.a = activity;
        this.b = strArr;
        this.c = str;
        this.d = str2;
        this.e = bdpShowActionSheetCallback;
    }
}
