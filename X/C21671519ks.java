package X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.19ks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21671519ks {
    public final CopyOnWriteArraySet<InterfaceC21664519jk> LIZ = new CopyOnWriteArraySet<>();

    public final void LIZ(String str, String str2) {
        Iterator<InterfaceC21664519jk> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJJJJ();
        }
    }
}
