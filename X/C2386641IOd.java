package X;

import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.1IOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2386641IOd extends AbstractC2386651IOe {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public Set<Set<Object>> LIZLLL;
    public final Set<ComposerImpl> LJ = new LinkedHashSet();
    public final ParcelableSnapshotMutableState LJFF;
    public final /* synthetic */ ComposerImpl LJI;

    @Override // X.AbstractC2386651IOe
    public final void LJIIIIZZ() {
    }

    @Override // X.AbstractC2386651IOe
    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC2386651IOe
    public final boolean LJ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC2386651IOe
    public final int LJI() {
        return this.LIZ;
    }

    @Override // X.AbstractC2386651IOe
    public final void LIZJ() {
        ComposerImpl composerImpl = this.LJI;
        composerImpl.LJJII--;
    }

    @Override // X.AbstractC2386651IOe
    public final C0FRQ LJFF() {
        return (C0FRQ) this.LJFF.getValue();
    }

    @Override // X.AbstractC2386651IOe
    public final CoroutineContext LJII() {
        return this.LJI.LIZJ.LJII();
    }

    @Override // X.AbstractC2386651IOe
    public final void LJIILL() {
        this.LJI.LJJII++;
    }

    public final void LJIJ() {
        if (!this.LJ.isEmpty()) {
            Set<Set<Object>> set = this.LIZLLL;
            if (set != null) {
                for (ComposerImpl composerImpl : this.LJ) {
                    Iterator it = ((HashSet) set).iterator();
                    while (it.hasNext()) {
                        ((Set) it.next()).remove(composerImpl.LIZLLL);
                    }
                }
            }
            this.LJ.clear();
        }
    }

    @Override // X.AbstractC2386651IOe
    public final void LIZIZ(C2386831IOw c2386831IOw) {
        this.LJI.LIZJ.LIZIZ(c2386831IOw);
    }

    @Override // X.AbstractC2386651IOe
    public final void LJIILJJIL(C0FQQ c0fqq) {
        this.LJI.LIZJ.LJIILJJIL(c0fqq);
    }

    @Override // X.AbstractC2386651IOe
    public final void LJIIZILJ(C0FQQ c0fqq) {
        this.LJI.LIZJ.LJIIZILJ(c0fqq);
    }

    @Override // X.AbstractC2386651IOe
    public final C2386631IOc LJIIJJI(C2386831IOw c2386831IOw) {
        return this.LJI.LIZJ.LJIIJJI(c2386831IOw);
    }

    @Override // X.AbstractC2386651IOe
    public final void LJIIL(Set<Object> set) {
        Set hashSet = this.LIZLLL;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.LIZLLL = hashSet;
        }
        hashSet.add(set);
    }

    @Override // X.AbstractC2386651IOe
    public final void LJIILIIL(ComposerImpl composerImpl) {
        Intrinsics.checkNotNull(composerImpl, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
        this.LJ.add(composerImpl);
    }

    @Override // X.AbstractC2386651IOe
    public final void LJIIIZ(C0FQQ c0fqq) {
        ComposerImpl composerImpl = this.LJI;
        composerImpl.LIZJ.LJIIIZ(composerImpl.LJII);
        this.LJI.LIZJ.LJIIIZ(c0fqq);
    }

    @Override // X.AbstractC2386651IOe
    public final void LJIILLIIL(ComposerImpl composerImpl) {
        Set<Set<Object>> set = this.LIZLLL;
        if (set != null) {
            Iterator it = ((HashSet) set).iterator();
            while (it.hasNext()) {
                Set set2 = (Set) it.next();
                Intrinsics.checkNotNull(composerImpl, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                set2.remove(composerImpl.LIZLLL);
            }
        }
        TypeIntrinsics.asMutableCollection(this.LJ).remove(composerImpl);
    }

    @Override // X.AbstractC2386651IOe
    public final void LIZ(C0FQQ c0fqq, ComposableLambdaImpl composableLambdaImpl) {
        this.LJI.LIZJ.LIZ(c0fqq, composableLambdaImpl);
    }

    @Override // X.AbstractC2386651IOe
    public final void LJIIJ(C2386831IOw c2386831IOw, C2386631IOc c2386631IOc) {
        this.LJI.LIZJ.LJIIJ(c2386831IOw, c2386631IOc);
    }

    public C2386641IOd(ComposerImpl composerImpl, int i, boolean z, boolean z2, C1IOZ c1ioz) {
        this.LJI = composerImpl;
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        C181X c181x = C181X.d;
        C388910F6o.LJIIJ();
        this.LJFF = C388910F6o.LJ(c181x, C0F7U.LIZ);
    }
}
