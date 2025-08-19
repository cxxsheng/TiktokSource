package X;

import com.bytedance.android.format.live.rips.interaction.cleanscreen.actionbar.ActionBarItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUB, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UUB implements State {
    public final List<ActionBarItem> a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0UUB) && Intrinsics.areEqual(this.a, ((C0UUB) obj).a);
    }

    public final int hashCode() {
        List<ActionBarItem> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatLiveActionBarState(actionItems=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UUB() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0UUB(List<? extends ActionBarItem> list) {
        this.a = list;
    }
}
