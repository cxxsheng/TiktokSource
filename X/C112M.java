package X;

import com.ss.android.ugc.aweme.framework.services.IFollowService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;

/* renamed from: X.112M, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C112M implements IFollowService.IFollowCallback, C112N {
    public final /* synthetic */ C112N LIZ;

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowService.IFollowCallback
    public final void onFollowFailed(Exception exc) {
        this.LIZ.onFollowFailed(exc);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowService.IFollowCallback
    public final void onFollowSuccess(FollowStatus followStatus) {
        this.LIZ.onFollowSuccess(followStatus);
    }

    public C112M(C112N c112n) {
        this.LIZ = c112n;
    }
}
