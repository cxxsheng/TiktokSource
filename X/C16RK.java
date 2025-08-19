package X;

import com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16RK, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16RK implements C16RN {
    public final CopyOnWriteArrayList<C16RW> LIZ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<C16RV> LIZIZ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<InterfaceC20814016Qd> LIZJ = new CopyOnWriteArrayList<>();
    public Boolean LIZLLL;
    public Boolean LJ;
    public Boolean LJFF;

    @Override // X.C16RN
    public final void LIZJ(C16RV callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.remove(callback);
    }

    @Override // X.C16RN
    public final void LIZ(String str) {
        Iterator<InterfaceC20814016Qd> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().onLoadSuccess(str);
        }
    }

    @Override // X.C16RN
    public final void LIZLLL(C16RV callback) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (Intrinsics.areEqual(this.LIZLLL, Boolean.TRUE)) {
            Boolean bool = this.LJ;
            boolean zBooleanValue2 = false;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Boolean bool2 = this.LJFF;
            if (bool2 != null) {
                zBooleanValue2 = bool2.booleanValue();
            }
            callback.LIZ(zBooleanValue, zBooleanValue2);
            return;
        }
        this.LIZIZ.addIfAbsent(callback);
    }

    @Override // X.C16RN
    public final void LJ(boolean z, AbsDitoBaseLynxView<C20807116Nm> absDitoBaseLynxView, Throwable th) {
        Intrinsics.checkNotNullParameter(absDitoBaseLynxView, "absDitoBaseLynxView");
        if (C16GP.LJ(absDitoBaseLynxView)) {
            this.LIZLLL = Boolean.TRUE;
            Iterator<C16RV> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(false, z);
            }
        }
        Iterator<C16RW> it2 = this.LIZ.iterator();
        while (it2.hasNext()) {
            it2.next().LIZ();
        }
    }

    @Override // X.C16RN
    public final void LIZIZ(boolean z, boolean z2, AbsDitoBaseLynxView<C20807116Nm> absDitoBaseLynxView) {
        Intrinsics.checkNotNullParameter(absDitoBaseLynxView, "absDitoBaseLynxView");
        if (C16GP.LJ(absDitoBaseLynxView)) {
            this.LIZLLL = Boolean.TRUE;
            this.LJ = Boolean.valueOf(z);
            this.LJFF = Boolean.valueOf(z2);
            Iterator<C16RV> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(z, z2);
            }
        }
        Iterator<C16RW> it2 = this.LIZ.iterator();
        while (it2.hasNext()) {
            it2.next().LIZ();
        }
    }
}
