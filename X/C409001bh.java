package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.01bh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C409001bh {
    public static final <T> ArrayList<T> LIZ(List<? extends T> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList<T> arrayList = new ArrayList<>();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            return arrayList;
        }
        return new ArrayList<>();
    }
}
