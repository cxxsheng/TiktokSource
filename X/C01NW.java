package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.01NW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NW {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Iterable, java.util.Collection, java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>, java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    public static final List<Aweme> LIZ(List<? extends Aweme> list, boolean z) {
        if (z) {
            if (list != 0) {
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((Aweme) next).getAwemeType() == 68) {
                            if (next != null) {
                                list = new ArrayList<>();
                                for (Aweme aweme : list) {
                                    if (aweme.getAwemeType() != 68) {
                                        list.add(aweme);
                                    }
                                }
                            }
                        }
                    }
                    return list;
                }
                return list;
            }
        } else if (list != 0) {
            return list;
        }
        return new ArrayList();
    }
}
