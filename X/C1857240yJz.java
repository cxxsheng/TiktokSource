package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yJz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857240yJz extends AbstractC1857300yK5 implements InterfaceC1857390yKE {
    public String LJ;
    public int LJFF;
    public IMUser LJI;
    public IMConversation LJII;
    public Conversation LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public int LJIIJJI;

    @Override // X.InterfaceC1857390yKE
    public final long getSort() {
        return this.LJIIIZ;
    }

    public final int hashCode() {
        String str = this.LJ;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // X.InterfaceC1857390yKE
    public final int LIZ() {
        IMUser iMUser = this.LJI;
        if (iMUser != null) {
            String initialLetter = iMUser.getInitialLetter();
            if (initialLetter == null || initialLetter.length() <= 0) {
                return 48;
            }
            return initialLetter.charAt(0);
        }
        AbstractC1859050yMu abstractC1859050yMu = this.LIZJ;
        String title = null;
        if (abstractC1859050yMu != null) {
            String strLJFF = C194978119x.LJFF(abstractC1859050yMu.LJIIIZ());
            Intrinsics.checkNotNull(strLJFF);
            if (strLJFF.length() <= 0) {
                return 48;
            }
            return strLJFF.charAt(0);
        }
        SessionInteract sessionInteract = this.LIZLLL;
        if (sessionInteract == null) {
            return 0;
        }
        InterfaceC1857730yKm interfaceC1857730yKmLJIIJ = sessionInteract.LJIIJ();
        if (interfaceC1857730yKmLJIIJ != null) {
            title = interfaceC1857730yKmLJIIJ.getTitle();
        }
        String strLJFF2 = C194978119x.LJFF(title);
        Intrinsics.checkNotNull(strLJFF2);
        if (strLJFF2.length() <= 0) {
            return 48;
        }
        return strLJFF2.charAt(0);
    }

    public final String toString() {
        String simpleString;
        String strLJIIIZ;
        String strLJIIZILJ;
        String title;
        InterfaceC1857730yKm interfaceC1857730yKmLJIIJ;
        InterfaceC1857730yKm interfaceC1857730yKmLJIIJ2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactResult(uid=");
        sb.append(this.LJ);
        sb.append(", hitType=");
        sb.append(this.LJFF);
        sb.append(", imUser=");
        IMUser iMUser = this.LJI;
        String id = null;
        if (iMUser != null) {
            simpleString = iMUser.toSimpleString();
        } else {
            simpleString = null;
        }
        sb.append(simpleString);
        sb.append(", noticeSession=(");
        AbstractC1859050yMu abstractC1859050yMu = this.LIZJ;
        if (abstractC1859050yMu != null) {
            strLJIIIZ = abstractC1859050yMu.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        sb.append(strLJIIIZ);
        sb.append(", ");
        AbstractC1859050yMu abstractC1859050yMu2 = this.LIZJ;
        if (abstractC1859050yMu2 != null) {
            strLJIIZILJ = abstractC1859050yMu2.LJIIZILJ();
        } else {
            strLJIIZILJ = null;
        }
        sb.append(strLJIIZILJ);
        sb.append(")) noticeInteract=(");
        SessionInteract sessionInteract = this.LIZLLL;
        if (sessionInteract != null && (interfaceC1857730yKmLJIIJ2 = sessionInteract.LJIIJ()) != null) {
            title = interfaceC1857730yKmLJIIJ2.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        sb.append(", ");
        SessionInteract sessionInteract2 = this.LIZLLL;
        if (sessionInteract2 != null && (interfaceC1857730yKmLJIIJ = sessionInteract2.LJIIJ()) != null) {
            id = interfaceC1857730yKmLJIIJ.getId();
        }
        sb.append(id);
        sb.append("))");
        return StringBuilderCache.release(sb);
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
        if (!Intrinsics.areEqual(C1857240yJz.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.search.contacts.ContactResult");
        if (Intrinsics.areEqual(this.LJ, ((C1857240yJz) obj).LJ)) {
            return true;
        }
        return false;
    }
}
