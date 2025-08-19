package X;

import java.lang.reflect.InvocationHandler;
import java.util.List;

/* renamed from: X.0ifU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255530ifU implements InvocationHandler {
    public final Object a;

    public C1255530ifU(Object obj) {
        this.a = obj;
    }

    public static Object[] LIZ(List list) {
        Object[] array = null;
        if (list == null) {
            return null;
        }
        synchronized (list) {
            if (list.size() > 0) {
                array = list.toArray();
            }
        }
        return array;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x009e A[Catch: all -> 0x00cb, TryCatch #4 {all -> 0x00cb, blocks: (B:3:0x000b, B:5:0x0014, B:6:0x0017, B:8:0x0027, B:21:0x003f, B:30:0x0055, B:31:0x0060, B:33:0x006a, B:52:0x009e, B:54:0x00a6, B:63:0x00bb, B:64:0x00c6, B:48:0x008e, B:17:0x0038, B:23:0x0042, B:25:0x0046, B:27:0x004a, B:28:0x0051, B:9:0x0028, B:11:0x002e, B:12:0x0032, B:56:0x00a9, B:58:0x00ac, B:60:0x00b0, B:61:0x00b7), top: B:77:0x000b, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac A[Catch: all -> 0x00ba, TryCatch #3 {all -> 0x00ba, blocks: (B:56:0x00a9, B:58:0x00ac, B:60:0x00b0, B:61:0x00b7), top: B:75:0x00a9, outer: #4 }] */
    @Override // java.lang.reflect.InvocationHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r16, java.lang.reflect.Method r17, java.lang.Object[] r18) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1255530ifU.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
    }
}
