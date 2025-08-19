package X;

import com.bytedance.android.ec.window.base.common.taskgraph.context.NodeType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G3X, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G3X {
    public final String LIZ;
    public final List<C1G3Z> LIZIZ;

    public C1G3X(String graphName) {
        Intrinsics.checkNotNullParameter(graphName, "graphName");
        this.LIZ = graphName;
        this.LIZIZ = Collections.synchronizedList(new ArrayList());
    }

    public static boolean LIZIZ(NodeType nodeType, NodeType nodeType2) {
        if (nodeType.compareTo(nodeType2) <= 0) {
            return true;
        }
        return false;
    }

    public final synchronized List<C1G3Z> LIZLLL(NodeType nodeType, List<C1G3Z> list) {
        LinkedHashSet linkedHashSet;
        linkedHashSet = new LinkedHashSet();
        for (C1G3Z c1g3z : list) {
            if (!LIZIZ(c1g3z.LIZ.LIZJ(), nodeType)) {
                if (LIZIZ(c1g3z.LIZIZ.LIZJ(), nodeType)) {
                    C1G3F<?, ?> c1g3fLIZ = LIZ(c1g3z.LIZIZ, list, nodeType);
                    if (c1g3fLIZ != null) {
                        linkedHashSet.add(new C1G3Z(c1g3z.LIZ, c1g3fLIZ));
                    }
                } else {
                    linkedHashSet.add(c1g3z);
                }
            }
        }
        return CollectionsKt___CollectionsKt.toList(linkedHashSet);
    }

    public final synchronized C1G3F<?, ?> LIZ(C1G3F<?, ?> c1g3f, List<C1G3Z> list, NodeType nodeType) {
        Object next;
        while (true) {
            if (c1g3f == null) {
                break;
            }
            if (!LIZIZ(c1g3f.LIZJ(), nodeType)) {
                break;
            }
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C1G3Z) next).LIZ, c1g3f)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1G3Z c1g3z = (C1G3Z) next;
            if (c1g3z != null) {
                c1g3f = c1g3z.LIZIZ;
            } else {
                c1g3f = null;
                break;
            }
        }
        return c1g3f;
    }

    public final synchronized String LIZJ(C1G3F<?, ?> c1g3f, C1G3F<?, ?> c1g3f2, NodeType nodeType, Function1<? super C1G3F<?, ?>, String> function1) {
        if (!LIZIZ(c1g3f.LIZJ(), nodeType) && !LIZIZ(c1g3f2.LIZJ(), nodeType)) {
            if (c1g3f2.LIZJ() == NodeType.COLLECTOR) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('\"');
                sb.append(function1.invoke(c1g3f));
                sb.append("\" -> \"");
                sb.append(function1.invoke(c1g3f2));
                sb.append("\" [style = dashed]");
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('\"');
            sb2.append(function1.invoke(c1g3f));
            sb2.append("\" -> \"");
            sb2.append(function1.invoke(c1g3f2));
            sb2.append('\"');
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append('\"');
        sb3.append(function1.invoke(c1g3f));
        sb3.append("\" -> \"");
        sb3.append(function1.invoke(c1g3f2));
        sb3.append("\" [style = dotted, label = \"link\"]");
        return StringBuilderCache.release(sb3);
    }
}
