package X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener;
import com.bytedance.android.ec.host.api.contact.IECContactService;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NfE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603650NfE extends ECBaseBridgeMethod implements IECActivityResultListener {
    public Fragment a;
    public final IECContactService b = ECBaseHostService.INSTANCE.getIECContactService();
    public final String c = "ecChooseContact";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final void release() {
        this.a = null;
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.c;
    }

    @Override // com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener
    public final void setFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Fragment fragment = this.a;
        if (fragment != null) {
            boolean z = true;
            if (params.optInt("skipPermissionRequest") != 1) {
                z = false;
            }
            IECContactService iECContactService = this.b;
            if (iECContactService != null) {
                iECContactService.requestPermission(fragment, z, iReturn);
            }
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener
    public final void onActivityResult(int i, int i2, Intent intent) {
        IECContactService iECContactService;
        Context context = getContext();
        if (context != null && (iECContactService = this.b) != null) {
            iECContactService.onActivityResult(i, i2, intent, context);
        }
    }
}
