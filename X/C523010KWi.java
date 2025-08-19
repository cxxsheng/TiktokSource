package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IChooseMediaResultCallback;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostMediaDepend;
import com.bytedance.sdk.xbridge.cn.runtime.model.XChooseMediaParams;
import com.bytedance.sdk.xbridge.cn.runtime.model.XChooseMediaResults;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.xbridge.utils.BDXFileSelectionMethodHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0KWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C523010KWi implements IHostMediaDepend {
    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostMediaDepend
    public final void handleJsInvoke(Context context, XChooseMediaParams params, final IChooseMediaResultCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Activity activity = ViewUtils.getActivity(context);
        final WeakReference weakReference = new WeakReference(activity);
        new BDXFileSelectionMethodHelper(weakReference) { // from class: X.0KWj
            @Override // X.InterfaceC502160Jfv
            public final void LIZ(final XChooseMediaResults data) {
                Intrinsics.checkNotNullParameter(data, "data");
                Activity activity2 = activity;
                final IChooseMediaResultCallback iChooseMediaResultCallback = callback;
                TimonTransmit.android_app_Activity_runOnUiThread(activity2, new Runnable() { // from class: X.0KWk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        iChooseMediaResultCallback.onSuccess(data, "");
                    }
                });
            }

            @Override // X.InterfaceC502160Jfv
            public final void onFailed(final int i, final String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                Activity activity2 = activity;
                final IChooseMediaResultCallback iChooseMediaResultCallback = callback;
                TimonTransmit.android_app_Activity_runOnUiThread(activity2, new Runnable() { // from class: X.0KWn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        iChooseMediaResultCallback.onFailure(i, msg);
                    }
                });
            }
        }.LIZIZ(params, null);
    }
}
