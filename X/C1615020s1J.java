package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.ActivityTopBannerViewIntent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s1J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615020s1J extends ActivityTopBannerViewIntent {
    public final C1485580oeX LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1615020s1J) && Intrinsics.areEqual(this.LIZ, ((C1615020s1J) obj).LIZ);
    }

    public final int hashCode() {
        C1485580oeX c1485580oeX = this.LIZ;
        if (c1485580oeX == null) {
            return 0;
        }
        return c1485580oeX.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsBannerUserEventViewIntent(userEvent=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1615020s1J(C1485580oeX c1485580oeX) {
        this.LIZ = c1485580oeX;
    }
}
