package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.xbridge.base.runtime.depend.IChooseMediaResultCallback;
import com.ss.android.ugc.aweme.xbridge.utils.XFileSelectionMethodHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0KWS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KWS extends XFileSelectionMethodHelper {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ IChooseMediaResultCallback d;

    @Override // X.InterfaceC502180Jfx
    public final void LIZ(final C502210Jg0 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Activity activity = this.c;
        final IChooseMediaResultCallback iChooseMediaResultCallback = this.d;
        TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0KWb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                iChooseMediaResultCallback.onSuccess(data, "");
            }
        });
    }

    @Override // X.InterfaceC502180Jfx
    public final void onFailed(final int i, final String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Activity activity = this.c;
        final IChooseMediaResultCallback iChooseMediaResultCallback = this.d;
        TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0KWm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                iChooseMediaResultCallback.onFailure(i, msg);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0KWS(Activity activity, IChooseMediaResultCallback iChooseMediaResultCallback, WeakReference<Context> weakReference) {
        super(weakReference);
        this.c = activity;
        this.d = iChooseMediaResultCallback;
    }
}
