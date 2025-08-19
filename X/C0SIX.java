package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SIX, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SIX {
    public final Set<C0SIY> LIZ = new LinkedHashSet();
    public C0SIY LIZIZ;

    public final void LIZ(C724500SNh funcItem) {
        C0SIY next;
        Intrinsics.checkNotNullParameter(funcItem, "funcItem");
        Iterator<C0SIY> it = this.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZ(funcItem)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0SIY c0siy = next;
        if (c0siy == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("functionHandler for '");
            sb.append(funcItem.LIZIZ);
            sb.append("' is not found");
            C0SU7.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        this.LIZIZ = c0siy;
        c0siy.LIZIZ(funcItem);
    }
}
