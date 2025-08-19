package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.EliteCenter;
import com.ss.android.ugc.aweme.commerce.EliteCenterCandidate;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.114k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194835114k {
    public static final /* synthetic */ int LIZ = 0;

    public static C1919040zvf LIZ(User user) {
        EnterpriseUserInfo enterpriseUserInfo;
        EliteCenter eliteCenter;
        List<EliteCenterCandidate> candidates;
        Object next;
        if (user != null && (enterpriseUserInfo = user.getEnterpriseUserInfo()) != null && (eliteCenter = enterpriseUserInfo.getEliteCenter()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(user.getUid());
            sb.append("_mb_user_choice");
            String strLIZ = C807920Vfv.LIZ.LIZ(StringBuilderCache.release(sb), "");
            if (((strLIZ != null && strLIZ.length() != 0) || (strLIZ = eliteCenter.getRecommendTarget()) != null) && (candidates = eliteCenter.getCandidates()) != null) {
                Iterator<T> it = candidates.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((EliteCenterCandidate) next).getKey(), strLIZ)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                EliteCenterCandidate eliteCenterCandidate = (EliteCenterCandidate) next;
                if (eliteCenterCandidate != null && eliteCenterCandidate.getTitle() != null && eliteCenterCandidate.getSchema() != null) {
                    return new C1919040zvf(eliteCenterCandidate.getTitle(), eliteCenterCandidate.getSchema());
                }
            }
        }
        return null;
    }
}
