package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.view.ParticipantType;
import com.ss.android.ugc.aweme.im.service.service.IExternalSTService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569830MGk {
    public final ParticipantType LIZ;
    public final Long LIZIZ;
    public final Boolean LIZJ;
    public final IExternalSTService.AIPhotoUserInfoModel LIZLLL;
    public final UrlModel LJ;
    public final Integer LJFF;
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C569830MGk)) {
            return false;
        }
        C569830MGk c569830MGk = (C569830MGk) obj;
        return this.LIZ == c569830MGk.LIZ && Intrinsics.areEqual(this.LIZIZ, c569830MGk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c569830MGk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c569830MGk.LIZLLL) && Intrinsics.areEqual(this.LJ, c569830MGk.LJ) && Intrinsics.areEqual(this.LJFF, c569830MGk.LJFF) && Intrinsics.areEqual(this.LJI, c569830MGk.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        IExternalSTService.AIPhotoUserInfoModel aIPhotoUserInfoModel = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (aIPhotoUserInfoModel == null ? 0 : aIPhotoUserInfoModel.hashCode())) * 31;
        UrlModel urlModel = this.LJ;
        int iHashCode5 = (iHashCode4 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJI;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParticipantUserModel(type=");
        sb.append(this.LIZ);
        sb.append(", conversationShortId=");
        sb.append(this.LIZIZ);
        sb.append(", isLoraTemplate=");
        sb.append(this.LIZJ);
        sb.append(", userInfoModel=");
        sb.append(this.LIZLLL);
        sb.append(", aiPortraitCoverUrl=");
        sb.append(this.LJ);
        sb.append(", defaultAvatarDrawable=");
        sb.append(this.LJFF);
        sb.append(", lackUserNum=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C569830MGk(ParticipantType type, Long l, Boolean bool, IExternalSTService.AIPhotoUserInfoModel aIPhotoUserInfoModel, UrlModel urlModel, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = l;
        this.LIZJ = bool;
        this.LIZLLL = aIPhotoUserInfoModel;
        this.LJ = urlModel;
        this.LJFF = num;
        this.LJI = num2;
    }
}
