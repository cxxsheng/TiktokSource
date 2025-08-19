package X;

import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInnerService;

/* renamed from: X.13MD, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C13MD<T> {
    public T LIZ = LIZ();
    public boolean LIZIZ = true;

    public abstract T LIZ();

    public C13MD() {
        IMInnerService.createIIMInnerServicebyMonsterPlugin(false).addAccountCallback(new InterfaceC20441014rt(this) { // from class: X.13ME
            public final /* synthetic */ C13MD<T> LIZ;

            @Override // X.InterfaceC20441014rt
            public final void onLogin() {
            }

            @Override // X.InterfaceC20441014rt
            public final void onLogout() {
            }

            @Override // X.InterfaceC20441014rt
            public final void LIZ() {
                this.LIZ.LIZIZ = true;
            }

            {
                this.LIZ = this;
            }
        });
    }

    public final T LIZIZ() {
        if (this.LIZIZ) {
            T tLIZ = LIZ();
            this.LIZ = tLIZ;
            this.LIZIZ = false;
            return tLIZ;
        }
        return this.LIZ;
    }
}
