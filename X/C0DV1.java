package X;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.android.ec.host.api.media.IUploadMultiFileWithProgressAbility;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DV1, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DV1 extends ECBaseBridgeMethod implements IECActivityResultListener {
    public Fragment a;
    public IUploadMultiFileWithProgressAbility c;
    public final C0DV0 b = new IECSendJsEventCallBack() { // from class: X.0DV0
        @Override // com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack
        public final void sendJsEvent(String name, JSONObject params) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(params, "params");
            this.LIZ.sendEvent(name, params);
        }
    };
    public final String d = "ecUploadMultiFileWithProgress";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.d;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final void release() {
        this.a = null;
        IUploadMultiFileWithProgressAbility iUploadMultiFileWithProgressAbility = this.c;
        if (iUploadMultiFileWithProgressAbility != null) {
            iUploadMultiFileWithProgressAbility.release();
        }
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
        IUploadMultiFileWithProgressAbility iECUploadMultiFileWithProgressAbility = ECBaseHostService.INSTANCE.getIECUploadMultiFileWithProgressAbility(this.b);
        this.c = iECUploadMultiFileWithProgressAbility;
        Fragment fragment = this.a;
        if (fragment != null) {
            if (iECUploadMultiFileWithProgressAbility != null) {
                iECUploadMultiFileWithProgressAbility.setFragment(fragment);
            }
            IUploadMultiFileWithProgressAbility iUploadMultiFileWithProgressAbility = this.c;
            if (iUploadMultiFileWithProgressAbility != null) {
                iUploadMultiFileWithProgressAbility.invoke(params, iReturn);
            }
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener
    public final void onActivityResult(int i, int i2, Intent intent) {
        IUploadMultiFileWithProgressAbility iUploadMultiFileWithProgressAbility = this.c;
        if (iUploadMultiFileWithProgressAbility != null) {
            iUploadMultiFileWithProgressAbility.onActivityResult(i, i2, intent);
        }
    }
}
