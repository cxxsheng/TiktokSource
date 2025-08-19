package X;

import android.app.Activity;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.view.View;
import com.bytedance.scene.navigation.NavigationScene;

/* renamed from: X.1DsF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273641DsF implements InterfaceC703110RbG {
    public final Activity LIZ;
    public final NavigationScene LIZIZ;
    public final FragmentC2273631DsE LIZJ;
    public final FragmentC2273551Ds6 LIZLLL;
    public final Boolean LJ;
    public boolean LJFF;

    @Override // X.InterfaceC703110RbG
    public final NavigationScene LJJIJ() {
        if (this.LJFF) {
            return null;
        }
        return this.LIZIZ;
    }

    @Override // X.InterfaceC703110RbG
    public final boolean onBackPressed() {
        if (!this.LJFF && this.LIZIZ.onBackPressed()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC703110RbG
    public final void LIZ() {
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        View view = this.LIZIZ.getView();
        FragmentManager fragmentManager = this.LIZ.getFragmentManager();
        FragmentTransaction fragmentTransactionRemove = fragmentManager.beginTransaction().remove(this.LIZJ).remove(this.LIZLLL);
        if (this.LJ.booleanValue()) {
            this.LIZJ.a = new C2273671DsI(this, view);
            C2273811DsW.LIZ(fragmentManager, fragmentTransactionRemove, true);
            return;
        }
        C2273811DsW.LIZ(fragmentManager, fragmentTransactionRemove, false);
        Activity activity = this.LIZ;
        C13KM.LIZ.get(activity).remove(this.LIZJ.getTag());
        if (view == null) {
            return;
        }
        C2273811DsW.LJFF(view);
    }

    public C2273641DsF(Activity activity, NavigationScene navigationScene, FragmentC2273631DsE fragmentC2273631DsE, FragmentC2273551Ds6 fragmentC2273551Ds6, boolean z) {
        this.LIZ = activity;
        this.LIZIZ = navigationScene;
        this.LIZJ = fragmentC2273631DsE;
        this.LIZLLL = fragmentC2273551Ds6;
        this.LJ = Boolean.valueOf(z);
    }
}
