package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C421601dj {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C421501di LIZIZ;

    @SerializedName("data")
    public final AvatarUri LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C421601dj)) {
            return false;
        }
        C421601dj c421601dj = (C421601dj) obj;
        return Intrinsics.areEqual(this.LIZ, c421601dj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c421601dj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c421601dj.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C421501di c421501di = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c421501di == null ? 0 : c421501di.hashCode())) * 31;
        AvatarUri avatarUri = this.LIZJ;
        return iHashCode2 + (avatarUri != null ? avatarUri.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageUploadResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AvatarUri LIZ() {
        return this.LIZJ;
    }

    public C421601dj() {
        this(null, null, null);
    }

    public C421601dj(Integer num, C421501di c421501di, AvatarUri avatarUri) {
        this.LIZ = num;
        this.LIZIZ = c421501di;
        this.LIZJ = avatarUri;
    }
}
