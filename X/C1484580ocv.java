package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;

/* renamed from: X.0ocv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484580ocv extends C1449260nhx<IKtvService> implements InterfaceC957670av4 {
    public C1484580ocv() {
        super(ServiceManager.LJIIJ(IKtvService.class));
    }

    @Override // X.InterfaceC957670av4
    public final boolean isInKtvState(int i) {
        return ((IKtvService) this.LIZ).isInKtvState(i);
    }
}
