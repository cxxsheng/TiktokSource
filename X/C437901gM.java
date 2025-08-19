package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C437901gM {

    @SerializedName("user")
    public final User LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C437901gM) && Intrinsics.areEqual(this.LIZ, ((C437901gM) obj).LIZ);
    }

    public final int hashCode() {
        User user = this.LIZ;
        if (user == null) {
            return 0;
        }
        return user.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserProfileInfo(userInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final User LIZ() {
        return this.LIZ;
    }

    public C437901gM() {
        this(null);
    }

    public C437901gM(User user) {
        this.LIZ = user;
    }
}
