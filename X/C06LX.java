package X;

import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06LX, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06LX {
    public final Element<?> LIZ;
    public final List<ElementConstraint.Rule> LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Dependency(element=");
        sb.append(this.LIZ);
        sb.append(", rules=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        C06LX c06lx;
        if ((obj instanceof C06LX) && (c06lx = (C06LX) obj) != null) {
            return Intrinsics.areEqual(c06lx.LIZ, this.LIZ);
        }
        return false;
    }

    public C06LX(Element<?> element, List<ElementConstraint.Rule> rules) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(rules, "rules");
        this.LIZ = element;
        this.LIZIZ = rules;
    }
}
