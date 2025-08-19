package X;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.18ZZ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18ZZ {
    public final boolean LIZ;
    public final int LIZIZ;
    public final InterfaceC21346718Za LIZJ;

    public final View LIZ() {
        InterfaceC21346718Za interfaceC21346718Za = this.LIZJ;
        if (interfaceC21346718Za != null) {
            return interfaceC21346718Za.getCustomView();
        }
        return null;
    }

    public final ViewGroup LIZIZ() {
        Object obj = this.LIZJ;
        if (obj instanceof ViewGroup) {
            return (ViewGroup) obj;
        }
        return null;
    }

    public C18ZZ(boolean z, int i, InterfaceC21346718Za interfaceC21346718Za) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = interfaceC21346718Za;
    }
}
