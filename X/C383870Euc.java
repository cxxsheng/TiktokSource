package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Euc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383870Euc implements InterfaceC390660FDh {
    public final String LIZ;
    public final C375970Ehs LIZIZ;
    public final InterfaceC375460Eh3 LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C383870Euc)) {
            return false;
        }
        C383870Euc c383870Euc = (C383870Euc) obj;
        return Intrinsics.areEqual(this.LIZ, c383870Euc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c383870Euc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c383870Euc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c383870Euc.LIZLLL);
    }

    public final int hashCode() {
        return (((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    @Override // X.InterfaceC390660FDh
    public final String getPageName() {
        return this.LIZ;
    }

    public final String toString() {
        return this.LIZ;
    }

    public C383870Euc(String pageName, C375970Ehs listConfig, InterfaceC375460Eh3 repository, String listEmptyHint) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(listConfig, "listConfig");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(listEmptyHint, "listEmptyHint");
        this.LIZ = pageName;
        this.LIZIZ = listConfig;
        this.LIZJ = repository;
        this.LIZLLL = listEmptyHint;
    }
}
