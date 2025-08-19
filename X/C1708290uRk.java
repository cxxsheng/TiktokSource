package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uRk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708290uRk implements State {
    public final boolean a;
    public final Integer b;

    public C1708290uRk() {
        this(false, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1708290uRk)) {
            return false;
        }
        C1708290uRk c1708290uRk = (C1708290uRk) obj;
        return this.a == c1708290uRk.a && Intrinsics.areEqual(this.b, c1708290uRk.b);
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        Integer num = this.b;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatBottomRipsState(hasWallPaper=");
        sb.append(this.a);
        sb.append(", curBottomState=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1708290uRk(boolean z, int i) {
        this((i & 1) != 0 ? false : z, (Integer) null);
    }

    public C1708290uRk(boolean z, Integer num) {
        this.a = z;
        this.b = num;
    }
}
