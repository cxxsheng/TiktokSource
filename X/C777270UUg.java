package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777270UUg {
    public final Aweme LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777270UUg)) {
            return false;
        }
        C777270UUg c777270UUg = (C777270UUg) obj;
        return Intrinsics.areEqual(this.LIZ, c777270UUg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777270UUg.LIZIZ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermissionSource(aweme=");
        sb.append(this.LIZ);
        sb.append(", permissionValue=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777270UUg(Aweme aweme, Integer num) {
        this.LIZ = aweme;
        this.LIZIZ = num;
    }
}
