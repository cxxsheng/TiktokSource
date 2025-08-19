package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xsi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840330xsi extends AbstractC1838680xq3 {
    public final boolean LIZIZ;
    public final SharePackage LIZJ;
    public final IImShareCallback LIZLLL;
    public final InterfaceC1840010xsC LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final MutableLiveData<List<IMContact>> LJII;
    public final MutableLiveData<Boolean> LJIIIIZZ;
    public C1840300xsf LJIIIZ;

    @Override // X.AbstractC1838680xq3
    public final View LIZ(Context context) {
        Context context2;
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LJIIIZ == null && this.LIZ != null) {
            InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
            if (interfaceC1838040xp1 != null) {
                context2 = interfaceC1838040xp1.context();
            } else {
                context2 = null;
            }
            InterfaceC1838040xp1 interfaceC1838040xp12 = this.LIZ;
            if (interfaceC1838040xp12 != null) {
                lifecycleOwner = interfaceC1838040xp12.lifecycleOwner();
            } else {
                lifecycleOwner = null;
            }
            C1840320xsh c1840320xsh = new C1840320xsh(context2, lifecycleOwner, null);
            c1840320xsh.LIZLLL = this.LIZJ;
            c1840320xsh.LJ = this.LIZLLL;
            c1840320xsh.LJFF = new InterfaceC1838940xqT() { // from class: X.0xsk
                @Override // X.InterfaceC1838940xqT
                public final LiveData<C961410b16> LIZ() {
                    return null;
                }

                @Override // X.InterfaceC1838940xqT
                public final LiveData<List<IMContact>> LIZIZ() {
                    return this.LIZ.LJII;
                }

                @Override // X.InterfaceC1838940xqT
                public final MutableLiveData LIZJ() {
                    return this.LIZ.LJIIIIZZ;
                }
            };
            c1840320xsh.LJIIJ = this.LIZIZ;
            c1840320xsh.LJI = false;
            c1840320xsh.LJII = this.LJI;
            c1840320xsh.LJIIIIZZ = new InterfaceC1840010xsC() { // from class: X.0xsV
                @Override // X.InterfaceC1840010xsC
                public final void onDialogShow() {
                }

                @Override // X.InterfaceC1840010xsC
                public final void onDialogDismiss() {
                    InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
                    InterfaceC1840010xsC interfaceC1840010xsC = this.LIZ.LJ;
                    if (interfaceC1840010xsC != null) {
                        interfaceC1840010xsC.onDialogDismiss();
                    }
                    InterfaceC1838040xp1 interfaceC1838040xp13 = this.LIZ.LIZ;
                    if (interfaceC1838040xp13 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp13.LIZIZ()) != null) {
                        interfaceC1838030xp0LIZIZ.finish();
                    }
                }

                @Override // X.InterfaceC1840010xsC
                public final void LIZJ(Bundle data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    InterfaceC1840010xsC interfaceC1840010xsC = this.LIZ.LJ;
                    if (interfaceC1840010xsC != null) {
                        interfaceC1840010xsC.LIZJ(data);
                    }
                }
            };
            c1840320xsh.LJIIIZ = this.LJFF;
            this.LJIIIZ = new C1840300xsf(c1840320xsh.LIZ());
        }
        C1840300xsf c1840300xsf = this.LJIIIZ;
        if (c1840300xsf == null) {
            return null;
        }
        return c1840300xsf.LJFF;
    }

    public C1840330xsi(boolean z, SharePackage sharePackage, IImShareCallback iImShareCallback, InterfaceC1840010xsC interfaceC1840010xsC, boolean z2, boolean z3, MutableLiveData<List<IMContact>> mutableLiveData, MutableLiveData<Boolean> mutableLiveData2) {
        this.LIZIZ = z;
        this.LIZJ = sharePackage;
        this.LIZLLL = iImShareCallback;
        this.LJ = interfaceC1840010xsC;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = mutableLiveData;
        this.LJIIIIZZ = mutableLiveData2;
    }
}
