package X;

import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;

/* renamed from: X.14xo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20477714xo implements InterfaceC1153620g17, InterfaceC204970152f {
    @Override // X.InterfaceC204970152f
    public final void onAccountBindUpdate() {
    }

    public C20477714xo() {
        C20476014xX.LIZ(this);
    }

    @Override // X.InterfaceC1153620g17
    public final boolean LJ() {
        return LuckyDogApiConfigManager.INSTANCE.isLogin();
    }

    @Override // X.InterfaceC204970152f
    public final void onAccountRefresh(boolean z) {
        if (z) {
            InterfaceC20477614xn interfaceC20477614xn = (InterfaceC20477614xn) C1127650fLE.LIZ(InterfaceC20477614xn.class);
            if (interfaceC20477614xn != null) {
                interfaceC20477614xn.LIZLLL("login");
                return;
            }
            return;
        }
        InterfaceC20477614xn interfaceC20477614xn2 = (InterfaceC20477614xn) C1127650fLE.LIZ(InterfaceC20477614xn.class);
        if (interfaceC20477614xn2 == null) {
            return;
        }
        interfaceC20477614xn2.LJ("login");
    }
}
