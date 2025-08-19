package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUI, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UUI implements State {
    public List<C1034140cuP> a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0UUI) && Intrinsics.areEqual(this.a, ((C0UUI) obj).a);
    }

    public final int hashCode() {
        List<C1034140cuP> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralNoticeTypeListState(mutableList=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UUI() {
        this(null);
    }

    public C0UUI(List<C1034140cuP> list) {
        this.a = list;
    }
}
