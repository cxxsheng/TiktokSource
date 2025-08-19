package X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.location.IHostLocationService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DV2, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DV2 extends ECBaseBridgeMethod implements IECActivityResultListener {
    public boolean b;
    public final String a = "ecGetCurrentGCJLocation";
    public final IHostLocationService c = ECBaseHostService.INSTANCE.getLocationService();

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener
    public final void setFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    static {
        new Object() { // from class: X.0CPf
        };
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final void release() {
        IHostLocationService iHostLocationService = this.c;
        if (iHostLocationService != null) {
            iHostLocationService.release();
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        IHostLocationService iHostLocationService = this.c;
        if (iHostLocationService == null) {
            return;
        }
        try {
            iHostLocationService.initInvokeStatus();
            boolean z2 = false;
            if (params.optInt("silent") == 1) {
                z = true;
            } else {
                z = false;
            }
            if (params.optInt("forceLocate") == 1) {
                z2 = true;
            }
            this.b = z2;
            if (!z) {
                IHostLocationService iHostLocationService2 = this.c;
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                iHostLocationService2.getLocationWithDialog(context, iReturn, this.b);
                return;
            }
            IHostLocationService iHostLocationService3 = this.c;
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            iHostLocationService3.getLocationWithoutDialog(context2, iReturn, this.b);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.bri.get58", "h", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener
    public final void onActivityResult(int i, int i2, Intent intent) {
        IHostLocationService iHostLocationService = this.c;
        if (iHostLocationService != null) {
            iHostLocationService.onActivityResult(i, i2, intent, this.b);
        }
    }
}
