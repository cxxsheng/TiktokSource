package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1G9R, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G9R {
    public static C1G9R LJ;
    public C815930Vsq LIZ;
    public boolean LIZIZ;
    public C1G9P LIZJ;
    public C1G9Q LIZLLL;

    public static C1G9R LIZLLL() {
        if (LJ == null) {
            synchronized (C1G9R.class) {
                if (LJ == null) {
                    LJ = new C1G9R();
                }
            }
        }
        return LJ;
    }

    public final C1G9S LIZ() {
        C815930Vsq c815930Vsq;
        if (!C0VKM.LIZIZ() || (c815930Vsq = this.LIZ) == null || c815930Vsq.LIZ() == null) {
            return null;
        }
        return LIZIZ(this.LIZ.LIZ());
    }

    public final C1G9S LIZJ() {
        C815930Vsq c815930Vsq;
        if (!C0VKM.LIZIZ() || (c815930Vsq = this.LIZ) == null || c815930Vsq.LIZJ() == null) {
            return null;
        }
        return LIZIZ(this.LIZ.LIZJ());
    }

    public static C1G9S LIZIZ(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1G9S c1g9s = (C1G9S) it.next();
            if (c1g9s.LIZLLL() == AccountProxyService.userService().getCurUser().getLoginPlatform() && c1g9s.LJFF()) {
                return c1g9s;
            }
        }
        return null;
    }
}
