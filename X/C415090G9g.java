package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.event.WeakPostRefreshType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415090G9g {
    public final List<C407650Frs> LIZ;
    public final WeakPostRefreshType LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C415090G9g)) {
            return false;
        }
        C415090G9g c415090G9g = (C415090G9g) obj;
        return Intrinsics.areEqual(this.LIZ, c415090G9g.LIZ) && this.LIZIZ == c415090G9g.LIZIZ;
    }

    public final int hashCode() {
        List<C407650Frs> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WeakPostRefreshEvent(infoList=");
        sb.append(this.LIZ);
        sb.append(", refreshType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C415090G9g(List<C407650Frs> list, WeakPostRefreshType refreshType) {
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        this.LIZ = list;
        this.LIZIZ = refreshType;
    }
}
