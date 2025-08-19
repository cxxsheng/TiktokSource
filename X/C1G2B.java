package X;

import androidx.core.view.ViewCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentPublishMateDowngradeSetting;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G2B, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G2B extends C1G2C implements IMomentPost {
    public final IMomentPublishModel LIZ;
    public int LIZIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String LJFF() {
        return "";
    }

    @Override // X.InterfaceC1401270mSY
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final int LJIJJ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String LJIILIIL() {
        return this.LIZ.getPublishId();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState
    public final long LJIJJLI() {
        return this.LIZ.getUpdateTime();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String id() {
        return this.LIZ.getPublishId();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final User author() {
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        return curUser;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final String authorId() {
        return author().getUid();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final IMomentPost.UPLOAD_SOURCE LJIL() {
        String sourceType = this.LIZ.getSourceType();
        if (Intrinsics.areEqual(sourceType, "upload")) {
            return IMomentPost.UPLOAD_SOURCE.FROM_ALBUM;
        }
        if (Intrinsics.areEqual(sourceType, "shoot")) {
            return IMomentPost.UPLOAD_SOURCE.SHOOT;
        }
        return IMomentPost.UPLOAD_SOURCE.OTHER;
    }

    @Override // X.InterfaceC1402750mUw
    public final String LJIIZILJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publishId");
        sb.append(this.LIZ.getPublishId());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(strRelease);
        return StringBuilderCache.release(sb2);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState
    public final String LIZIZ() {
        IMomentPublishState.SCOPE scopeLJIIL = LJIIL();
        if (C19362310iI.LIZIZ.LJIIIIZZ() && C118W.LIZIZ.LJFF() && ((Boolean) MomentPublishMateDowngradeSetting.LIZ.getValue()).booleanValue() && LJIIL() == IMomentPublishState.SCOPE.MOMENT_FRIEND_SEE) {
            return C817760Vvn.LJFF(R.string.__res_0x7f1171e9);
        }
        if (C2306581FAf.LIZ(scopeLJIIL)) {
            return C817760Vvn.LJFF(R.string.__res_0x7f112dcc);
        }
        if (scopeLJIIL == IMomentPublishState.SCOPE.MOMENT_CLOSE_FRIEND) {
            return C817760Vvn.LJFF(R.string.__res_0x7f112d8b);
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState
    public final IMomentPublishState.SCOPE LJIIL() {
        Integer numValueOf = Integer.valueOf(this.LIZ.getPermissionType());
        if (numValueOf != null) {
            if (numValueOf.intValue() == 163) {
                return IMomentPublishState.SCOPE.MOMENT_MATE_SEE;
            }
            if (numValueOf.intValue() == 2) {
                return IMomentPublishState.SCOPE.MOMENT_FRIEND_SEE;
            }
            if (numValueOf.intValue() == 5) {
                return IMomentPublishState.SCOPE.MOMENT_CLOSE_FRIEND;
            }
            if (numValueOf.intValue() == 0) {
                return IMomentPublishState.SCOPE.MOMENT_PUBLIC;
            }
            if (numValueOf.intValue() == 4) {
                return IMomentPublishState.SCOPE.MOMENT_PART_SEE;
            }
        }
        return IMomentPublishState.SCOPE.UNKNOWN;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost
    public final void LJIIIZ(int i) {
        this.LIZIZ = i;
    }

    public C1G2B(IMomentPublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        this.LIZ = publishModel;
        this.LIZIZ = ViewCompat.MEASURED_STATE_MASK;
    }
}
