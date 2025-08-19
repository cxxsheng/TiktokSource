package X;

import android.app.Activity;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;

/* renamed from: X.14yJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20480814yJ extends EmptyLifecycleCallback implements InterfaceC470180IPd {
    public boolean a;

    @Override // X.InterfaceC470180IPd
    public final String LJFF() {
        return "background";
    }

    public C20480814yJ() {
        LifecycleSDK.registerAppLifecycleCallback(this);
    }

    @Override // X.InterfaceC470180IPd
    public final boolean LJ() {
        return !this.a;
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        super.onEnterBackground(activity);
        this.a = true;
        InterfaceC470200IPf interfaceC470200IPf = (InterfaceC470200IPf) C1127650fLE.LIZ(InterfaceC470200IPf.class);
        if (interfaceC470200IPf != null) {
            interfaceC470200IPf.LIZ("background");
        }
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterForeground(Activity activity) {
        super.onEnterForeground(activity);
        this.a = false;
        InterfaceC470200IPf interfaceC470200IPf = (InterfaceC470200IPf) C1127650fLE.LIZ(InterfaceC470200IPf.class);
        if (interfaceC470200IPf != null) {
            interfaceC470200IPf.LIZ("background");
        }
    }
}
