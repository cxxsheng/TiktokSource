package X;

import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Wg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C898303Wg implements InterfaceC898203Wf {
    public final List<InterfaceC898203Wf> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C898303Wg(List<? extends InterfaceC898203Wf> subSelector) {
        Intrinsics.checkNotNullParameter(subSelector, "subSelector");
        this.LIZ = subSelector;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC898203Wf
    public final List<SessionInteract> LIZ(List<? extends SessionInteract> sessionList) {
        Intrinsics.checkNotNullParameter(sessionList, "sessionList");
        Iterator<T> it = this.LIZ.iterator();
        List listLIZ = sessionList;
        while (it.hasNext()) {
            listLIZ = ((InterfaceC898203Wf) it.next()).LIZ(listLIZ);
        }
        return listLIZ;
    }
}
