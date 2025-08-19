package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fxr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411360Fxr implements C039G {
    public final User LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C411360Fxr) && Intrinsics.areEqual(this.LIZ, ((C411360Fxr) obj).LIZ);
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
        sb.append("OnLoadFullUserPayload(user=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C411360Fxr() {
        this(null);
    }

    public C411360Fxr(User user) {
        this.LIZ = user;
    }
}
