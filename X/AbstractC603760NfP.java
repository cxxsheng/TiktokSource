package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;

/* renamed from: X.0NfP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC603760NfP extends ECBaseBridgeMethod {
    public final C603390Neo a;

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public AbstractC603760NfP() {
        this(null);
    }

    public AbstractC603760NfP(C603390Neo c603390Neo) {
        this.a = c603390Neo;
    }
}
