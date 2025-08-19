package X;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import ho.n;

/* renamed from: X.1DiE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2267431DiE implements InterfaceC2267531DiO {
    public String LIZ;
    public C0IU5 LIZIZ;
    public final BinderC2267441DiF LIZJ = new BinderC2267441DiF(this);
    public final C2267421DiD LIZLLL = new C2267421DiD(this);

    @Override // X.InterfaceC2267531DiO
    public final void LIZ(Context context, C0IU5 c0iu5) {
        this.LIZIZ = c0iu5;
    }

    @Override // X.InterfaceC2267531DiO
    /* renamed from: a, reason: collision with other method in class */
    public final void mo28a(Context context) {
        this.LIZIZ = null;
    }

    @Override // X.InterfaceC2267531DiO
    public final int a(Context context) {
        InterfaceC2267351Di6 interfaceC2267351Di6;
        n.b bVar = n.b.APP_INTENT;
        C2267481DiJ c2267481DiJLIZ = C2267481DiJ.LIZ();
        if (c2267481DiJLIZ.LIZ && (interfaceC2267351Di6 = c2267481DiJLIZ.LIZIZ) != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("relay_package_name", this.LIZ);
                bundle.putInt("relay_data_type", n.LIZ(bVar));
                interfaceC2267351Di6.LL(bundle);
                return 0;
            } catch (RemoteException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return -1;
            }
        }
        return -1;
    }

    @Override // X.InterfaceC2267531DiO
    public final int LIZIZ(Context context, n.b bVar, Bundle bundle) {
        InterfaceC2267351Di6 interfaceC2267351Di6;
        C2267481DiJ c2267481DiJLIZ = C2267481DiJ.LIZ();
        if (c2267481DiJLIZ.LIZ && (interfaceC2267351Di6 = c2267481DiJLIZ.LIZIZ) != null) {
            try {
                bundle.putString("relay_package_name", this.LIZ);
                bundle.putInt("relay_data_type", n.LIZ(bVar));
                interfaceC2267351Di6.LJIIIZ(bundle);
                return 0;
            } catch (RemoteException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return -1;
            }
        }
        return -1;
    }

    @Override // X.InterfaceC2267531DiO
    public final int LIZJ(Context context, n.b bVar, Bundle bundle) {
        InterfaceC2267351Di6 interfaceC2267351Di6;
        C2267481DiJ c2267481DiJLIZ = C2267481DiJ.LIZ();
        if (c2267481DiJLIZ.LIZ && (interfaceC2267351Di6 = c2267481DiJLIZ.LIZIZ) != null) {
            try {
                bundle.putString("relay_package_name", this.LIZ);
                bundle.putInt("relay_data_type", n.LIZ(bVar));
                interfaceC2267351Di6.LJIIIIZZ(bundle);
                return 0;
            } catch (RemoteException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return -1;
            }
        }
        return -1;
    }
}
