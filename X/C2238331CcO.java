package X;

import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.CombineStatus;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorFirstListResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import java.util.Map;

/* renamed from: X.1CcO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2238331CcO {
    public final ProfileVisitorFirstListResponse LIZ;
    public Map<String, C2008207n3> LIZIZ;
    public Map<String, C2008207n3> LIZJ;

    public final CombineStatus LIZ() {
        ProfileVisitorFirstListResponse profileVisitorFirstListResponse;
        ProfileVisitorFirstListResponse profileVisitorFirstListResponse2 = this.LIZ;
        if (profileVisitorFirstListResponse2 != null && !profileVisitorFirstListResponse2.isFailed()) {
            if (LIZIZ()) {
                ProfileVisitorFirstListResponse profileVisitorFirstListResponse3 = this.LIZ;
                if ((profileVisitorFirstListResponse3 != null && profileVisitorFirstListResponse3.getHasMoreNew()) || ((profileVisitorFirstListResponse = this.LIZ) != null && profileVisitorFirstListResponse.getHasMoreOld())) {
                    return CombineStatus.VISITOR_HAS_MORE_RECOMMEND_EMPTY;
                }
                return CombineStatus.VISITOR_NO_MORE_RECOMMEND_EMPTY;
            }
            return CombineStatus.VISITOR_EMPTY_RECOMMEND_EMPTY;
        }
        return CombineStatus.VISITOR_FAILED;
    }

    public final boolean LIZIZ() {
        ProfileVisitorFirstListResponse profileVisitorFirstListResponse;
        List<User> newVisitorList;
        List<User> oldVisitorList;
        ProfileVisitorFirstListResponse profileVisitorFirstListResponse2 = this.LIZ;
        if ((profileVisitorFirstListResponse2 == null || (oldVisitorList = profileVisitorFirstListResponse2.getOldVisitorList()) == null || !(!oldVisitorList.isEmpty())) && ((profileVisitorFirstListResponse = this.LIZ) == null || (newVisitorList = profileVisitorFirstListResponse.getNewVisitorList()) == null || !(!newVisitorList.isEmpty()))) {
            return false;
        }
        return true;
    }

    public C2238331CcO(ProfileVisitorFirstListResponse profileVisitorFirstListResponse) {
        this.LIZ = profileVisitorFirstListResponse;
    }
}
