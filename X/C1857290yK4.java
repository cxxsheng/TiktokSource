package X;

import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yK4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857290yK4 extends AbstractC1857300yK5 implements InterfaceC1857390yKE {
    @Override // X.InterfaceC1857390yKE
    public final long getSort() {
        return 0L;
    }

    public final int hashCode() {
        SessionInteract sessionInteract = this.LIZLLL;
        if (sessionInteract != null) {
            return sessionInteract.hashCode();
        }
        AbstractC1859050yMu abstractC1859050yMu = this.LIZJ;
        if (abstractC1859050yMu == null) {
            return 0;
        }
        return abstractC1859050yMu.hashCode();
    }

    @Override // X.InterfaceC1857390yKE
    public final int LIZ() {
        SessionInteract sessionInteract = this.LIZLLL;
        String title = null;
        if (sessionInteract != null) {
            InterfaceC1857730yKm interfaceC1857730yKmLJIIJ = sessionInteract.LJIIJ();
            if (interfaceC1857730yKmLJIIJ != null) {
                title = interfaceC1857730yKmLJIIJ.getTitle();
            }
            String strLJFF = C194978119x.LJFF(title);
            Intrinsics.checkNotNull(strLJFF);
            if (strLJFF.length() <= 0) {
                return 48;
            }
            return strLJFF.charAt(0);
        }
        AbstractC1859050yMu abstractC1859050yMu = this.LIZJ;
        if (abstractC1859050yMu == null) {
            return 0;
        }
        String strLJFF2 = C194978119x.LJFF(abstractC1859050yMu.LJIIIZ());
        Intrinsics.checkNotNull(strLJFF2);
        if (strLJFF2.length() <= 0) {
            return 48;
        }
        return strLJFF2.charAt(0);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1857290yK4.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.search.contacts.NoticeResult");
        AbstractC1857300yK5 abstractC1857300yK5 = (AbstractC1857300yK5) obj;
        SessionInteract sessionInteract = this.LIZLLL;
        if (sessionInteract != null) {
            return Intrinsics.areEqual(sessionInteract, abstractC1857300yK5.LIZLLL);
        }
        return Intrinsics.areEqual(this.LIZJ, abstractC1857300yK5.LIZJ);
    }
}
