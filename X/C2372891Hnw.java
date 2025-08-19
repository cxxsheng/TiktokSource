package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1Hnw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2372891Hnw {
    public int LIZ;
    public InterfaceC2372871Hnu LIZIZ;

    public final int hashCode() {
        int i = this.LIZ;
        InterfaceC2372871Hnu interfaceC2372871Hnu = this.LIZIZ;
        ConcurrentHashMap<Object, C2372881Hnv> concurrentHashMap = C2372881Hnv.c;
        return (interfaceC2372871Hnu.hashCode() * 31) + i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2372881Hnv)) {
            return false;
        }
        C2372881Hnv c2372881Hnv = (C2372881Hnv) obj;
        int i = this.LIZ;
        InterfaceC2372871Hnu interfaceC2372871Hnu = this.LIZIZ;
        if (c2372881Hnv.a != i || !c2372881Hnv.b.equals(interfaceC2372871Hnu)) {
            return false;
        }
        return true;
    }
}
