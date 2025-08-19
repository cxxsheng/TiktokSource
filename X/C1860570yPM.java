package X;

import com.bytedance.ies.im.core.sdk.SDKManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;

/* renamed from: X.0yPM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860570yPM extends AbstractC20457614uZ {
    @Override // X.InterfaceC1114010ezE
    public final int LIZ() {
        return 41;
    }

    @Override // X.AbstractC20457614uZ
    public final int LIZJ() {
        return 120;
    }

    @Override // X.InterfaceC1114010ezE
    public final void doWork() {
        IMLog2.LJIIJ(IMModuleTag.IM_LAUNCH_TASK, "call PreloadConversationTask", null);
        C1730050v0q.LIZ().getClass();
        SDKManager sDKManager = SDKManager.a;
        SDKManager.LJIILL();
    }
}
