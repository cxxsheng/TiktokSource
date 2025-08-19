package X;

import android.graphics.Rect;
import com.bytedance.android.ec.store.utils.playable.PlayAbleType;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NN6, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0NN6 {
    public abstract void LIZLLL(List<C0NN9> list, AbstractC596810NMe abstractC596810NMe, Rect rect);

    public static C0NN9 LIZ(List items) {
        Object next;
        Intrinsics.checkNotNullParameter(items, "items");
        Iterator it = items.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C0NN9 c0nn9 = (C0NN9) next;
                if (c0nn9.LJLJJLL() == PlayAbleType.VIDEO && c0nn9.isPlaying()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C0NN9) next;
    }

    public static C0NN9 LIZIZ(List items) {
        Object next;
        Intrinsics.checkNotNullParameter(items, "items");
        Iterator it = items.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C0NN9) next).LJLJJLL() == PlayAbleType.VIDEO) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C0NN9) next;
    }

    public static C0NN9 LIZJ(Rect area, AbstractC596810NMe mgr) {
        Rect rectLJJLIIIIJ;
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(mgr, "mgr");
        C0NN9 c0nn9LIZIZ = LIZIZ(mgr.LIZ());
        if (c0nn9LIZIZ != null && c0nn9LIZIZ.isPlaying() && c0nn9LIZIZ.LJLJJLL() == PlayAbleType.VIDEO && (rectLJJLIIIIJ = c0nn9LIZIZ.LJJLIIIIJ()) != null && rectLJJLIIIIJ.intersect(area)) {
            return c0nn9LIZIZ;
        }
        return null;
    }
}
