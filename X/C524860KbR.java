package X;

import android.app.Activity;
import com.bytedance.ies.android.rifle.xbridge.utils.XFileSelectionMethodHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import t.TimonTransmit;

/* renamed from: X.0KbR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524860KbR extends XFileSelectionMethodHelper {
    public final /* synthetic */ Activity LIZIZ;
    public final /* synthetic */ InterfaceC524960Kbb LIZJ;

    @Override // X.InterfaceC524770KbI
    public final void LIZ(final C524760KbH c524760KbH) {
        Activity activity = this.LIZIZ;
        if (activity != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0KbY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ.LIZ(c524760KbH, "");
                }
            });
        }
    }

    @Override // X.InterfaceC524770KbI
    public final void onFailed(final int i, final String str) {
        Activity activity = this.LIZIZ;
        if (activity != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0Kba
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ.onFailure(i, str);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C524860KbR(Activity activity, C524830KbO c524830KbO, WeakReference weakReference) {
        super(weakReference);
        this.LIZIZ = activity;
        this.LIZJ = c524830KbO;
    }
}
