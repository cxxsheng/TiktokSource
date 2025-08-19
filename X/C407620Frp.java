package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Frp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407620Frp {

    @SerializedName("aweme")
    public Aweme LIZ;

    @SerializedName("user")
    public User LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407620Frp)) {
            return false;
        }
        C407620Frp c407620Frp = (C407620Frp) obj;
        return Intrinsics.areEqual(this.LIZ, c407620Frp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c407620Frp.LIZIZ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        User user = this.LIZIZ;
        return iHashCode + (user != null ? user.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionListStruct(aweme=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.LIZ;
    }

    public final User LIZIZ() {
        return this.LIZIZ;
    }

    public C407620Frp() {
        this(null, null);
    }

    public C407620Frp(Aweme aweme, User user) {
        this.LIZ = aweme;
        this.LIZIZ = user;
    }
}
