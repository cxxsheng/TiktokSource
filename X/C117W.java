package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.117W, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C117W {
    public final int LIZ;
    public final LifecycleOwner LIZIZ;
    public final MutableLiveData<Integer> LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final View.OnClickListener LJIIIIZZ;
    public final View.OnClickListener LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;

    public C117W(int i, LifecycleOwner lifecycleOwner, MutableLiveData currentPermissionLiveData, int i2, String permissionTitleText, String permissionDescText, boolean z, boolean z2, ACListenerS40S0100000_2 aCListenerS40S0100000_2) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(currentPermissionLiveData, "currentPermissionLiveData");
        Intrinsics.checkNotNullParameter(permissionTitleText, "permissionTitleText");
        Intrinsics.checkNotNullParameter(permissionDescText, "permissionDescText");
        this.LIZ = i;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = currentPermissionLiveData;
        this.LIZLLL = i2;
        this.LJ = permissionTitleText;
        this.LJFF = permissionDescText;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = aCListenerS40S0100000_2;
        this.LJIIIZ = null;
        this.LJIIJ = 40;
        this.LJIIJJI = 12;
    }
}
