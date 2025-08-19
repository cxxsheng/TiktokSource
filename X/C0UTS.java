package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.ShareType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTS, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTS {
    public final ShareType LIZ;
    public final Map<String, String> LIZIZ;

    public C0UTS() {
        this((ShareType) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTS)) {
            return false;
        }
        C0UTS c0uts = (C0UTS) obj;
        return this.LIZ == c0uts.LIZ && Intrinsics.areEqual(this.LIZIZ, c0uts.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, String> map = this.LIZIZ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareOperationHandleExtra(shareType=");
        sb.append(this.LIZ);
        sb.append(", reqExtra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0UTS(ShareType shareType, int i) {
        this((i & 1) != 0 ? ShareType.SHARE_CAN_SCROLL : shareType, (Map<String, String>) null);
    }

    public C0UTS(ShareType shareType, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        this.LIZ = shareType;
        this.LIZIZ = map;
    }
}
