package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oY0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481530oY0 implements C07VH, InterfaceC210131174s {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC210131174s
    public final void checkDegradeForNative(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        IFloatWindowDegradeManager iFloatWindowDegradeManager = (IFloatWindowDegradeManager) ServiceManager.getService(IFloatWindowDegradeManager.class);
        if (iFloatWindowDegradeManager != null) {
            iFloatWindowDegradeManager.checkDegradeForNative(page);
        }
    }

    @Override // X.InterfaceC210131174s
    public final void checkRecoverForNative(String page, String str) {
        Intrinsics.checkNotNullParameter(page, "page");
        IFloatWindowDegradeManager iFloatWindowDegradeManager = (IFloatWindowDegradeManager) ServiceManager.getService(IFloatWindowDegradeManager.class);
        if (iFloatWindowDegradeManager != null) {
            iFloatWindowDegradeManager.checkRecoverForNative(page, "dismiss");
        }
    }
}
