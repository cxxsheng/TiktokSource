package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;

/* renamed from: X.03V4, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03V4<T> implements Observer {
    public static final C03V4<T> a = new C03V4<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        FollowStatus followStatus = (FollowStatus) obj;
        if (followStatus != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isFollowSuccess ");
            sb.append(followStatus.isFollowSuccess());
            CrashlyticsWrapper.log("ContactDialogComponent", StringBuilderCache.release(sb));
        }
    }
}
