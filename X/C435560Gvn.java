package X;

import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0Gvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435560Gvn {
    public static void LIZ(Class cls, String str, List list) {
        if (cls == null) {
            return;
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            LinkedList linkedList = (LinkedList) list;
            if (!linkedList.contains(cls2)) {
                linkedList.add(new C435570Gvo(cls2, str));
                LIZ(cls2, str, list);
            }
        }
    }
}
