package X;

import com.bytedance.android.xr.fusion.XrAvCallManager;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xJC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1818310xJC implements InterfaceC1818900xK9 {
    public final /* synthetic */ XrAvCallManager a;

    public C1818310xJC(XrAvCallManager xrAvCallManager) {
        this.a = xrAvCallManager;
    }

    @Override // X.InterfaceC1818900xK9
    public final void setRuntimeParameters(String sceneId) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        IXRLiveCore iXRLiveCore = this.a.e;
        if (iXRLiveCore != null) {
            iXRLiveCore.setRuntimeParameters(sceneId);
        }
    }

    @Override // X.InterfaceC1818900xK9
    public final void setAudioScenario(int i, boolean z) {
        IXRLiveCore iXRLiveCore = this.a.e;
        if (iXRLiveCore != null) {
            iXRLiveCore.setAudioScenario(i, z);
        }
    }
}
