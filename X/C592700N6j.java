package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.FollowTabModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N6j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592700N6j {
    public final FollowTabModel LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C592700N6j)) {
            return false;
        }
        C592700N6j c592700N6j = (C592700N6j) obj;
        return Intrinsics.areEqual(this.LIZ, c592700N6j.LIZ) && Intrinsics.areEqual(this.LIZIZ, c592700N6j.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowTabAPISuccess(response=");
        sb.append(this.LIZ);
        sb.append(", logId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C592700N6j(FollowTabModel response, String str) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ = response;
        this.LIZIZ = str;
    }
}
