package X;

import java.lang.ref.SoftReference;
import java.util.HashMap;

/* renamed from: X.1H1l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355261H1l<K, V> {
    public final int LIZ;
    public final C2355261H1l<K, V>.a LIZIZ;
    public final C2355261H1l<K, V>.a LIZJ;
    public final HashMap<K, C2355261H1l<K, V>.a> LIZLLL = new HashMap<>();

    /* renamed from: X.1H1l$a */
    public class a {
        public C2355261H1l<K, V>.a LIZ;
        public C2355261H1l<K, V>.a LIZIZ;
        public K LIZJ;
        public SoftReference<V> LIZLLL;
    }

    public static void LIZ(a aVar) {
        C2355261H1l<K, V>.a aVar2 = aVar.LIZ;
        aVar2.LIZIZ = aVar.LIZIZ;
        aVar.LIZIZ.LIZ = aVar2;
        aVar.LIZIZ = null;
        aVar.LIZ = null;
    }

    public C2355261H1l(int i) {
        if (i > 1) {
            this.LIZ = i;
            C2355261H1l<K, V>.a aVar = new a();
            this.LIZIZ = aVar;
            C2355261H1l<K, V>.a aVar2 = new a();
            this.LIZJ = aVar2;
            aVar.LIZIZ = aVar2;
            aVar2.LIZ = aVar;
            return;
        }
        throw new IllegalArgumentException("capacity must be great than one");
    }

    public final V LIZIZ(K k) {
        C2355261H1l<K, V>.a aVar = this.LIZLLL.get(k);
        if (aVar == null) {
            return null;
        }
        V v = aVar.LIZLLL.get();
        if (v == null) {
            this.LIZLLL.remove(k);
            if (aVar.LIZ != null && aVar.LIZIZ != null) {
                LIZ(aVar);
            }
            return null;
        }
        C2355261H1l<K, V>.a aVar2 = aVar.LIZ;
        if (aVar2 != null && aVar.LIZIZ != null && aVar2 != this.LIZIZ) {
            LIZ(aVar);
            C2355261H1l<K, V>.a aVar3 = this.LIZIZ;
            aVar.LIZ = aVar3;
            C2355261H1l<K, V>.a aVar4 = aVar3.LIZIZ;
            aVar.LIZIZ = aVar4;
            aVar4.LIZ = aVar;
            aVar3.LIZIZ = aVar;
        }
        return v;
    }

    public final void LIZJ(K k, V v) {
        C2355261H1l<K, V>.a aVar;
        if (k != null && v != null) {
            C2355261H1l<K, V>.a aVar2 = this.LIZLLL.get(k);
            if (aVar2 != null) {
                if (v != aVar2.LIZLLL.get()) {
                    aVar2.LIZLLL = new SoftReference<>(v);
                }
                aVar2.LIZJ = k;
                C2355261H1l<K, V>.a aVar3 = aVar2.LIZ;
                if (aVar3 != null && aVar2.LIZIZ != null && aVar3 != this.LIZIZ) {
                    LIZ(aVar2);
                    C2355261H1l<K, V>.a aVar4 = this.LIZIZ;
                    aVar2.LIZ = aVar4;
                    C2355261H1l<K, V>.a aVar5 = aVar4.LIZIZ;
                    aVar2.LIZIZ = aVar5;
                    aVar5.LIZ = aVar2;
                    aVar4.LIZIZ = aVar2;
                    return;
                }
                return;
            }
            C2355261H1l<K, V>.a aVar6 = new a();
            aVar6.LIZJ = k;
            aVar6.LIZLLL = new SoftReference<>(v);
            this.LIZLLL.put(k, aVar6);
            C2355261H1l<K, V>.a aVar7 = this.LIZIZ;
            aVar6.LIZ = aVar7;
            C2355261H1l<K, V>.a aVar8 = aVar7.LIZIZ;
            aVar6.LIZIZ = aVar8;
            aVar8.LIZ = aVar6;
            aVar7.LIZIZ = aVar6;
            if (this.LIZLLL.size() <= this.LIZ || (aVar = this.LIZJ.LIZ) == this.LIZIZ) {
                return;
            }
            this.LIZLLL.remove(aVar.LIZJ);
            LIZ(this.LIZJ.LIZ);
        }
    }
}
