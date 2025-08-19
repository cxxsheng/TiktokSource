package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOH, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AOH {

    @SerializedName("nickname")
    public final String LIZ;

    @SerializedName("avatar_thumb")
    public final ImageModel LIZIZ;

    @SerializedName("open_id")
    public final String LIZJ;

    @SerializedName("follow_info")
    public final FollowInfo LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AOH)) {
            return false;
        }
        C0AOH c0aoh = (C0AOH) obj;
        return Intrinsics.areEqual(this.LIZ, c0aoh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0aoh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0aoh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0aoh.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ImageModel imageModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        FollowInfo followInfo = this.LIZLLL;
        return iHashCode3 + (followInfo != null ? followInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenUser(nickname=");
        sb.append(this.LIZ);
        sb.append(", avatarThumb=");
        sb.append(this.LIZIZ);
        sb.append(", openId=");
        sb.append(this.LIZJ);
        sb.append(", followInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0AOH(String str, ImageModel imageModel, String str2, FollowInfo followInfo) {
        this.LIZ = str;
        this.LIZIZ = imageModel;
        this.LIZJ = str2;
        this.LIZLLL = followInfo;
    }
}
