package Y;

import X.C1391630mD0;
import X.C1391640mD1;
import X.C1391960mDX;
import X.C701020RUz;
import X.InterfaceC1391570mCu;
import android.content.DialogInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes24.dex */
public class ACListenerS19S0210000_29 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS19S0210000_29 aCListenerS19S0210000_29, DialogInterface dialogInterface, int i) {
        List listY = super/*com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl*/.Y((C1391640mD1) aCListenerS19S0210000_29.l1, aCListenerS19S0210000_29.z2);
        C1391960mDX c1391960mDX = (C1391960mDX) aCListenerS19S0210000_29.l0;
        Iterator it = listY.iterator();
        while (it.hasNext()) {
            c1391960mDX.LJIIJ.LIZLLL(((C701020RUz) it.next()).LIZ);
        }
        C1391960mDX c1391960mDX2 = (C1391960mDX) aCListenerS19S0210000_29.l0;
        InterfaceC1391570mCu interfaceC1391570mCu = c1391960mDX2.LJIIL.LIZIZ.LJFF;
        if (interfaceC1391570mCu != null) {
            interfaceC1391570mCu.LJIIJ(C1391630mD0.LJ(c1391960mDX2.getData()), "delete");
        }
    }

    public static final void onClick$1(ACListenerS19S0210000_29 aCListenerS19S0210000_29, DialogInterface dialogInterface, int i) {
        List listN0 = super/*com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl*/.n0((C1391640mD1) aCListenerS19S0210000_29.l1, aCListenerS19S0210000_29.z2);
        C1391960mDX c1391960mDX = (C1391960mDX) aCListenerS19S0210000_29.l0;
        Iterator it = listN0.iterator();
        while (it.hasNext()) {
            c1391960mDX.LJIIJ.LIZLLL(((C701020RUz) it.next()).LIZ);
        }
        C1391960mDX c1391960mDX2 = (C1391960mDX) aCListenerS19S0210000_29.l0;
        InterfaceC1391570mCu interfaceC1391570mCu = c1391960mDX2.LJIIL.LIZIZ.LJFF;
        if (interfaceC1391570mCu != null) {
            interfaceC1391570mCu.LJIIIIZZ(c1391960mDX2.getData(), (C1391640mD1) aCListenerS19S0210000_29.l1, "2", "confirm");
        }
    }

    public static final void onClick$2(ACListenerS19S0210000_29 aCListenerS19S0210000_29, DialogInterface dialogInterface, int i) {
        List listN0 = super/*com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl*/.n0((C1391640mD1) aCListenerS19S0210000_29.l1, aCListenerS19S0210000_29.z2);
        C1391960mDX c1391960mDX = (C1391960mDX) aCListenerS19S0210000_29.l0;
        Iterator it = listN0.iterator();
        while (it.hasNext()) {
            c1391960mDX.LJIIJ.LIZLLL(((C701020RUz) it.next()).LIZ);
        }
        C1391960mDX c1391960mDX2 = (C1391960mDX) aCListenerS19S0210000_29.l0;
        InterfaceC1391570mCu interfaceC1391570mCu = c1391960mDX2.LJIIL.LIZIZ.LJFF;
        if (interfaceC1391570mCu != null) {
            interfaceC1391570mCu.LJIIIIZZ(c1391960mDX2.getData(), (C1391640mD1) aCListenerS19S0210000_29.l1, ProfileManager.VERSION, "confirm");
        }
    }

    public ACListenerS19S0210000_29(C1391960mDX c1391960mDX, C1391640mD1 c1391640mD1, boolean z, int i) {
        this.$t = i;
        this.l0 = c1391960mDX;
        this.l1 = c1391640mD1;
        this.z2 = z;
    }
}
