package X;

import java.util.HashMap;
import java.util.HashSet;

/* renamed from: X.19kt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21671619kt extends AbstractC21666219k1 {
    @Override // X.InterfaceC21673419lB
    public final boolean LIZ() {
        return false;
    }

    @Override // X.AbstractC21666219k1
    public final boolean LIZLLL(String str) {
        return !this.LIZ.contains(str);
    }

    public C21671619kt(HashSet hashSet, HashMap map) {
        super(hashSet, map);
    }

    @Override // X.AbstractC21666219k1
    public final boolean LJ(HashSet<String> hashSet, String str) {
        return !hashSet.contains(str);
    }
}
