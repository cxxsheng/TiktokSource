package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uWO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711170uWO implements State {
    public final String a;
    public final int b;
    public final String c;

    public C1711170uWO() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1711170uWO)) {
            return false;
        }
        C1711170uWO c1711170uWO = (C1711170uWO) obj;
        return Intrinsics.areEqual(this.a, c1711170uWO.a) && this.b == c1711170uWO.b && Intrinsics.areEqual(this.c, c1711170uWO.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.b) * 31;
        String str2 = this.c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadTitleState(title=");
        sb.append(this.a);
        sb.append(", titleFinalKeepCount=");
        sb.append(this.b);
        sb.append(", subTitle=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1711170uWO(int i) {
        this(null, 0, null);
    }

    public C1711170uWO(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }
}
