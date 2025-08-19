package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.sequences.Sequence;

/* loaded from: classes32.dex */
public final class ViewGroupKt {
    public static final Sequence<View> getChildren(final ViewGroup viewGroup) {
        return new Sequence<View>() { // from class: X.0zPJ
            @Override // kotlin.sequences.Sequence
            public final Iterator<View> iterator() {
                return new C1898990zPK(viewGroup);
            }
        };
    }

    public static final View get(ViewGroup viewGroup, int i) {
        View childAt = viewGroup.getChildAt(i);
        if (childAt != null) {
            return childAt;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Index: ");
        sb.append(i);
        sb.append(", Size: ");
        sb.append(viewGroup.getChildCount());
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }
}
