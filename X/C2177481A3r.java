package X;

import sun.misc.Unsafe;

/* renamed from: X.1A3r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final /* synthetic */ class C2177481A3r {
    public static /* synthetic */ boolean LIZ(Unsafe unsafe, Object obj, long j, Object obj2, Object obj3) {
        while (!unsafe.compareAndSwapObject(obj, j, obj2, obj3)) {
            if (unsafe.getObject(obj, j) != obj2) {
                return false;
            }
        }
        return true;
    }
}
