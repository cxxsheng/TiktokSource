package X;

import com.bytedance.android.anya.MVIState;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21111317ci<STATE extends MVIState<?>> {
    public final Map<? extends InterfaceC21117017dd<?, ?>, Object> LIZ;
    public final Map<? extends InterfaceC21118617dt<?, ?>, C21111317ci<?>> LIZIZ;
    public final STATE LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final MVIState<?> LJFF;

    public final <T> T LIZ(InterfaceC21117017dd<?, T> interfaceC21117017dd) {
        T next;
        if (this.LJ) {
            T t2 = (T) this.LIZ.get(interfaceC21117017dd);
            if (t2 == null) {
                Iterator<T> it = this.LIZ.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((InterfaceC21117017dd) ((Map.Entry) next).getKey()).getName(), interfaceC21117017dd.getName())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) next;
                if (entry != null) {
                    t2 = (T) entry.getValue();
                } else {
                    t2 = null;
                }
            }
            if (t2 instanceof Object) {
                return t2;
            }
        } else if (this.LIZLLL || CollectionsKt___CollectionsKt.contains(this.LIZJ.modifiedProperties, interfaceC21117017dd)) {
            return (T) ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0198 A[LOOP:5: B:72:0x0166->B:81:0x0198, LOOP_END] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Map<? extends X.17dt<?, ?>, X.17ci<?>>] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C21111317ci(STATE r10, boolean r11, boolean r12, com.bytedance.android.anya.MVIState<?> r13) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21111317ci.<init>(com.bytedance.android.anya.MVIState, boolean, boolean, com.bytedance.android.anya.MVIState):void");
    }
}
