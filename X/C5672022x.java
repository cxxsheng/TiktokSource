package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* renamed from: X.022x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5672022x {
    public static <T extends User> void LIZ(List<User> list, List<T> list2) {
        if (CollectionUtils.isEmpty(list2)) {
            return;
        }
        for (T t2 : list2) {
            if (list != null && !list.isEmpty()) {
                for (User user : list) {
                    if (user == null || t2 == null || !TextUtils.equals(user.getUid(), t2.getUid())) {
                    }
                }
            }
            list.add(t2);
        }
    }
}
