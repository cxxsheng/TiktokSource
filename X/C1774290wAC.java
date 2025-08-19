package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commerce.EnterpriseLimiter;
import com.ss.android.ugc.aweme.commerce.EnterpriseLimiterCondition;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0wAC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774290wAC {
    public static final Set<Integer> LIZ = new LinkedHashSet();

    public static boolean LIZ(EnterpriseLimiter enterpriseLimiter, boolean z) {
        List<EnterpriseLimiter> limiters;
        Object next;
        EnterpriseUserInfo enterpriseUserInfo;
        EnterpriseLimiterCondition[] conditions = enterpriseLimiter.getConditions();
        if (conditions != null) {
            for (EnterpriseLimiterCondition enterpriseLimiterCondition : conditions) {
                if (TimeUnit.MILLISECONDS.toSeconds(Calendar.getInstance().getTimeInMillis()) - Keva.getRepo("repo_enterprise_limiter").getLong(C1774300wAD.LIZIZ(enterpriseLimiter.getLimiterId(), enterpriseLimiterCondition.getActionType()), 0L) <= enterpriseLimiterCondition.getEffectDuration()) {
                    return true;
                }
            }
        }
        if (z) {
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser != null && (enterpriseUserInfo = curUser.getEnterpriseUserInfo()) != null) {
                limiters = enterpriseUserInfo.getLimiters();
            } else {
                limiters = null;
            }
            List<Integer> relyId = enterpriseLimiter.getRelyId();
            if (relyId != null) {
                Iterator<T> it = relyId.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    if (limiters != null) {
                        Iterator<T> it2 = limiters.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (((EnterpriseLimiter) next).getLimiterId() == iIntValue) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        EnterpriseLimiter enterpriseLimiter2 = (EnterpriseLimiter) next;
                        if (enterpriseLimiter2 != null && LIZ(enterpriseLimiter2, false)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
