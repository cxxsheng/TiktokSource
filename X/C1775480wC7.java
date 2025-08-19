package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.colorring.StoryPublishStatus;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wC7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775480wC7 {
    public final StoryPublishStatus LIZ;
    public final IMomentPublishModel LIZIZ;
    public final CreateBaseAwemeResponse LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1775480wC7)) {
            return false;
        }
        C1775480wC7 c1775480wC7 = (C1775480wC7) obj;
        return this.LIZ == c1775480wC7.LIZ && Intrinsics.areEqual(this.LIZIZ, c1775480wC7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1775480wC7.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        IMomentPublishModel iMomentPublishModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (iMomentPublishModel == null ? 0 : iMomentPublishModel.hashCode())) * 31;
        CreateBaseAwemeResponse createBaseAwemeResponse = this.LIZJ;
        return iHashCode2 + (createBaseAwemeResponse != null ? createBaseAwemeResponse.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryPublishEvent(status=");
        sb.append(this.LIZ);
        sb.append(", storyPublishModel=");
        sb.append(this.LIZIZ);
        sb.append(", response=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1775480wC7(StoryPublishStatus status, IMomentPublishModel iMomentPublishModel, CreateBaseAwemeResponse createBaseAwemeResponse) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = status;
        this.LIZIZ = iMomentPublishModel;
        this.LIZJ = createBaseAwemeResponse;
    }
}
