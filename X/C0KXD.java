package X;

import Y.ARunnableS151S0200000_12;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.sif.feature.XFileSelectionMethodHelper;
import com.bytedance.ies.xbridge.base.runtime.depend.IChooseMediaResultCallback;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0KXD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KXD extends XFileSelectionMethodHelper {
    public final /* synthetic */ Activity LIZJ;
    public final /* synthetic */ IChooseMediaResultCallback LIZLLL;

    @Override // X.C0KWE
    public final void LIZ(C502210Jg0 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Activity activity = this.LIZJ;
        if (activity != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(activity, new ARunnableS151S0200000_12(this.LIZLLL, data, 0));
        }
    }

    @Override // X.C0KWE
    public final void onFailed(final int i, final String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Activity activity = this.LIZJ;
        if (activity != null) {
            final IChooseMediaResultCallback iChooseMediaResultCallback = this.LIZLLL;
            TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0KXE
                @Override // java.lang.Runnable
                public final void run() {
                    IChooseMediaResultCallback callback = iChooseMediaResultCallback;
                    int i2 = i;
                    String msg2 = msg;
                    Intrinsics.checkNotNullParameter(callback, "$callback");
                    Intrinsics.checkNotNullParameter(msg2, "$msg");
                    callback.onFailure(i2, msg2);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0KXD(Activity activity, IChooseMediaResultCallback iChooseMediaResultCallback, WeakReference<Context> weakReference) {
        super(weakReference);
        this.LIZJ = activity;
        this.LIZLLL = iChooseMediaResultCallback;
    }
}
