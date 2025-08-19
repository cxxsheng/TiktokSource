package X;

import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;

/* renamed from: X.14yI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20480714yI implements InterfaceC470180IPd, InterfaceC204970152f {
    @Override // X.InterfaceC470180IPd
    public final String LJFF() {
        return "login";
    }

    @Override // X.InterfaceC204970152f
    public final void onAccountBindUpdate() {
    }

    public C20480714yI() {
        C20476014xX.LIZ(this);
    }

    @Override // X.InterfaceC470180IPd
    public final boolean LJ() {
        return LuckyDogApiConfigManager.INSTANCE.isLogin();
    }

    @Override // X.InterfaceC204970152f
    public final void onAccountRefresh(boolean z) {
        InterfaceC470200IPf interfaceC470200IPf = (InterfaceC470200IPf) C1127650fLE.LIZ(InterfaceC470200IPf.class);
        if (interfaceC470200IPf != null) {
            interfaceC470200IPf.LIZ("login");
        }
    }
}
