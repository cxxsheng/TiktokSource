package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.HashSet;

/* renamed from: X.08Fd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public class C2127808Fd {
    public final DeleteParams LIZ = new DeleteParams();

    public final DeleteParams LIZ() {
        HashSet<String> hashSet;
        HashSet<String> hashSet2;
        if (this.LIZ.LIZJ < 0) {
            DeleteParams.LIZ("deleteParams.currentPosition <= 0");
        }
        if (TextUtils.isEmpty(this.LIZ.LIZLLL)) {
            DeleteParams.LIZ("deleteParams.currentAid is empty");
        }
        if (this.LIZ.LIZ == 0) {
            DeleteParams.LIZ("deleteParams.deleteType == DELETE_TYPE_DEFAULT");
        }
        if (this.LIZ.LIZIZ == 0) {
            DeleteParams.LIZ("deleteParams.deleteLimit == DELETE_LIMIT_DEFAULT");
        }
        DeleteParams deleteParams = this.LIZ;
        int i = deleteParams.LIZ;
        if ((i == 1 || i == 3) && ((hashSet = deleteParams.LJFF) == null || hashSet.size() <= 0)) {
            DeleteParams.LIZ("deleteParams.deleteType == DELETE_TYPE_BY_AID && deleteParams.aidSet is empty");
        }
        DeleteParams deleteParams2 = this.LIZ;
        if (deleteParams2.LIZ == 2 && ((hashSet2 = deleteParams2.LJI) == null || hashSet2.size() <= 0)) {
            DeleteParams.LIZ("deleteParams.deleteType == DELETE_TYPE_BY_UID && deleteParams.uidSet is empty");
        }
        DeleteParams deleteParams3 = this.LIZ;
        if (deleteParams3.LIZ == 4 && deleteParams3.LJ < 0) {
            DeleteParams.LIZ("deleteParams.deleteType == DELETE_TYPE_UNTIL_POSITION && deleteParams.untilPosition < 0");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteParams: currentPosition = ");
        sb.append(this.LIZ.LIZJ);
        sb.append(", delete");
        CrashlyticsWrapper.log(4, "DeleteParams", StringBuilderCache.release(sb));
        return this.LIZ;
    }

    public final void LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add(str);
        this.LIZ.LJFF = hashSet;
    }

    public final void LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add(str);
        this.LIZ.LJI = hashSet;
    }
}
