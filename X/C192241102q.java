package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.profile.model.FollowerDetail;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.102q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192241102q {
    public static int LIZIZ(User user) {
        if (user == null) {
            return 0;
        }
        if (LIZJ(user)) {
            return user.getFansCount();
        }
        return user.getFollowerCount();
    }

    public static FollowerDetail LIZ(List<FollowerDetail> list) {
        if (CollectionUtils.isEmpty(list)) {
            return null;
        }
        for (FollowerDetail followerDetail : list) {
            if (followerDetail != null && TextUtils.equals(followerDetail.getPackageName(), "com.ss.android.ugc.aweme")) {
                return followerDetail;
            }
        }
        return null;
    }

    public static boolean LIZJ(User user) {
        if (user == null || CollectionUtils.isEmpty(user.getFollowerDetailList())) {
            return false;
        }
        List<FollowerDetail> followerDetailList = user.getFollowerDetailList();
        ArrayList arrayList = new ArrayList();
        if (!CollectionUtils.isEmpty(followerDetailList)) {
            arrayList.clear();
            arrayList.addAll(followerDetailList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                FollowerDetail followerDetail = (FollowerDetail) it.next();
                if (followerDetail != null && followerDetail.getFansCount() <= 0) {
                    it.remove();
                }
            }
        }
        if (CollectionUtils.isEmpty(arrayList)) {
            return false;
        }
        if (arrayList.size() <= 1 && (arrayList.size() != 1 || arrayList.get(0) == null || TextUtils.isEmpty(((FollowerDetail) arrayList.get(0)).getPackageName()) || TextUtils.equals(((FollowerDetail) arrayList.get(0)).getPackageName(), "com.ss.android.ugc.aweme"))) {
            return false;
        }
        return true;
    }
}
