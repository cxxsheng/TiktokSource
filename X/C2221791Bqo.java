package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.noties.markwon.MarkwonPlugin;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.1Bqo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221791Bqo implements InterfaceC2221811Bqq {
    public final List<MarkwonPlugin> LIZ;
    public final List<MarkwonPlugin> LIZIZ;
    public final Set<MarkwonPlugin> LIZJ = new HashSet(3);

    public C2221791Bqo(List<MarkwonPlugin> list) {
        this.LIZ = list;
        this.LIZIZ = new ArrayList(list.size());
    }

    public final <P extends MarkwonPlugin> P LIZJ(Class<P> cls) {
        P p = (P) LIZIZ(cls, this.LIZIZ);
        if (p == null) {
            p = (P) LIZIZ(cls, this.LIZ);
            if (p != null) {
                LIZ(p);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Requested plugin is not added: ");
                sb.append(cls.getName());
                sb.append(", plugins: ");
                sb.append(this.LIZ);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
        return p;
    }

    public final void LIZ(MarkwonPlugin markwonPlugin) {
        if (!((ArrayList) this.LIZIZ).contains(markwonPlugin)) {
            if (!((HashSet) this.LIZJ).contains(markwonPlugin)) {
                ((HashSet) this.LIZJ).add(markwonPlugin);
                markwonPlugin.configure(this);
                ((HashSet) this.LIZJ).remove(markwonPlugin);
                if (!((ArrayList) this.LIZIZ).contains(markwonPlugin)) {
                    if (C2299211EsO.class.isAssignableFrom(markwonPlugin.getClass())) {
                        ((ArrayList) this.LIZIZ).add(0, markwonPlugin);
                        return;
                    } else {
                        ((ArrayList) this.LIZIZ).add(markwonPlugin);
                        return;
                    }
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cyclic dependency chain found: ");
            sb.append(this.LIZJ);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }

    public static MarkwonPlugin LIZIZ(Class cls, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MarkwonPlugin markwonPlugin = (MarkwonPlugin) it.next();
            if (cls.isAssignableFrom(markwonPlugin.getClass())) {
                return markwonPlugin;
            }
        }
        return null;
    }
}
