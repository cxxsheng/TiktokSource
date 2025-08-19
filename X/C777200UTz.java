package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777200UTz implements State {
    public final Boolean a;

    public C777200UTz() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C777200UTz) && Intrinsics.areEqual(this.a, ((C777200UTz) obj).a);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeaturePanelState(show=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C777200UTz(int i) {
        this(Boolean.FALSE);
    }

    public C777200UTz(Boolean bool) {
        this.a = bool;
    }
}
