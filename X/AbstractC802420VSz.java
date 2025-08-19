package X;

import Y.ARunnableS355S0100000_19;
import android.content.Context;
import com.ss.android.ugc.aweme.account.ui.dialog.AwemeLoadingDialog;

/* renamed from: X.0VSz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC802420VSz {
    public AwemeLoadingDialog a;
    public final Context b;
    public InterfaceC802200VSd c;

    public final void LIZIZ() {
        C0VO9.LIZJ(new ARunnableS355S0100000_19(this, 25));
    }

    public final void LIZJ() {
        C0VO9.LIZJ(new ARunnableS355S0100000_19(this, 26));
    }

    public AbstractC802420VSz(Context context) {
        this.b = context;
    }

    public void LIZ(InterfaceC802200VSd interfaceC802200VSd) {
        if (this.b == null) {
            return;
        }
        if (interfaceC802200VSd == null) {
            interfaceC802200VSd = new C0VT0();
        }
        this.c = interfaceC802200VSd;
    }

    public void LIZLLL(InterfaceC802200VSd interfaceC802200VSd) {
        if (interfaceC802200VSd == null) {
            interfaceC802200VSd = new C0VT0();
        }
        this.c = interfaceC802200VSd;
    }
}
