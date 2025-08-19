package X;

import java.util.Iterator;
import java.util.List;
import kotlin.Result;

/* renamed from: X.0oKC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472970oKC {
    public static final C0A66 LIZ(long j, Object obj) {
        List<C0A66> list;
        Object obj2 = null;
        if (Result.m1872isFailureimpl(obj)) {
            obj = null;
        }
        C1472930oK8 c1472930oK8 = (C1472930oK8) obj;
        if (c1472930oK8 == null || (list = c1472930oK8.LIZJ) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C0A66) next).c == j) {
                obj2 = next;
                break;
            }
        }
        return (C0A66) obj2;
    }
}
