package X;

import android.app.Activity;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;

/* renamed from: X.14y5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20479414y5 extends EmptyLifecycleCallback implements InterfaceC1153620g17 {
    public boolean a;

    public C20479414y5() {
        LifecycleSDK.registerAppLifecycleCallback(this);
    }

    @Override // X.InterfaceC1153620g17
    public final boolean LJ() {
        return !this.a;
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        super.onEnterBackground(activity);
        this.a = true;
        InterfaceC20477614xn interfaceC20477614xn = (InterfaceC20477614xn) C1127650fLE.LIZ(InterfaceC20477614xn.class);
        if (interfaceC20477614xn != null) {
            interfaceC20477614xn.LJ("background");
        }
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterForeground(Activity activity) {
        super.onEnterForeground(activity);
        this.a = false;
        InterfaceC20477614xn interfaceC20477614xn = (InterfaceC20477614xn) C1127650fLE.LIZ(InterfaceC20477614xn.class);
        if (interfaceC20477614xn != null) {
            interfaceC20477614xn.LIZLLL("background");
        }
    }
}
