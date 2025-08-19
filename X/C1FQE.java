package X;

import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.1FQE, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FQE implements InterfaceC2266361DgV {
    public static volatile C1FQE LIZLLL;
    public final Set<String> LIZ = new HashSet();
    public boolean LIZIZ;
    public Aweme LIZJ;

    public static C1FQE LIZ() {
        if (LIZLLL == null) {
            synchronized (C1FQE.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C1FQE();
                }
            }
        }
        return LIZLLL;
    }

    public static boolean LIZJ(int i) {
        if ((i != 1 && i != 0) || !AccountProxyService.userService().isLogin() || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (aweme.getCommerceVideoAuthInfo() != null && aweme.getCommerceVideoAuthInfo().isAvoidGlobalPendant()) {
            return true;
        }
        if (!C1975207hj.LIZ(aweme)) {
            return false;
        }
        if (CommonAdDataBaseUtils.LJJJJL(aweme) && !CommonAdDataBaseUtils.LJJJJLI(aweme)) {
            return false;
        }
        return true;
    }

    public final void LIZLLL(int i, Aweme aweme) {
        if (LIZJ(i)) {
            return;
        }
        this.LIZJ = aweme;
        this.LIZIZ = true;
        if (aweme != null) {
            if (((HashSet) this.LIZ).contains(aweme.getAid())) {
                C1FQF.LJFF().LJIIIIZZ();
                C1FQF c1fqfLJFF = C1FQF.LJFF();
                c1fqfLJFF.getClass();
                ALog.d(C1FQF.h, "onRepeatPlay");
                List<WeakReference<C1FQT>> list = c1fqfLJFF.e;
                if (list != null) {
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        C1FQT c1fqt = (C1FQT) ((Reference) it.next()).get();
                        if (c1fqt != null) {
                            c1fqt.LIZLLL(aweme);
                        }
                    }
                    return;
                }
                return;
            }
            if (!LIZIZ(aweme)) {
                C1FQF.LJFF().LJIILJJIL();
                C1FQF.LJFF().LJIIL();
                return;
            }
        }
        C1FQF.LJFF().LJIIIIZZ();
    }
}
