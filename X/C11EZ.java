package X;

import com.ss.android.ugc.aweme.social.relation.userinfo.guide.data.ProfileUserTaskHorizonCardSettings;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11EZ, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C11EZ implements InterfaceC19509611El {
    public final C19508511Ea LIZ = new C19508511Ea();

    @Override // X.InterfaceC19509611El
    public boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC19509611El
    public final C19508511Ea getDisplayConfig() {
        Object next;
        List<C19508511Ea> listLIZLLL = ProfileUserTaskHorizonCardSettings.LIZ().LIZLLL();
        if (listLIZLLL != null) {
            Iterator<T> it = listLIZLLL.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C19508511Ea) next).LJ(), getTaskType())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C19508511Ea c19508511Ea = (C19508511Ea) next;
            if (c19508511Ea != null) {
                return c19508511Ea;
            }
        }
        return this.LIZ;
    }
}
