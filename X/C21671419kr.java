package X;

import java.util.HashMap;
import java.util.HashSet;

/* renamed from: X.19kr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21671419kr extends AbstractC21666219k1 {
    @Override // X.InterfaceC21673419lB
    public final boolean LIZ() {
        HashSet<String> hashSet = this.LIZ;
        if (hashSet == null || hashSet.isEmpty()) {
            HashMap<String, HashSet<String>> map = this.LIZIZ;
            if (map == null || map.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC21666219k1
    public final boolean LIZLLL(String str) {
        HashSet<String> hashSet = this.LIZ;
        if (hashSet != null && hashSet.contains(str)) {
            return true;
        }
        return false;
    }

    public C21671419kr(HashSet hashSet, HashMap map) {
        super(hashSet, map);
    }

    @Override // X.AbstractC21666219k1
    public final boolean LJ(HashSet<String> hashSet, String str) {
        return hashSet.contains(str);
    }
}
