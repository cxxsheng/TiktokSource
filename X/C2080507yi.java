package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07yi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2080507yi {

    @SerializedName("user_info")
    public User LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2080507yi) && Intrinsics.areEqual(this.LIZ, ((C2080507yi) obj).LIZ);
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
        sb.append("UserListItem(userInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final User LIZ() {
        return this.LIZ;
    }

    public C2080507yi() {
        this(null);
    }

    public C2080507yi(User user) {
        this.LIZ = user;
    }
}
