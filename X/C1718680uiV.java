package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uiV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718680uiV implements State {
    public final boolean a;
    public final String b;

    public C1718680uiV() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1718680uiV)) {
            return false;
        }
        C1718680uiV c1718680uiV = (C1718680uiV) obj;
        return this.a == c1718680uiV.a && Intrinsics.areEqual(this.b, c1718680uiV.b);
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        String str = this.b;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SilentBarState(isSilent=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1718680uiV(int i) {
        this(false, null);
    }

    public C1718680uiV(boolean z, String str) {
        this.a = z;
        this.b = str;
    }
}
