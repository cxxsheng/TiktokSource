package X;

import androidx.compose.ui.node.ForceUpdateElement;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FKO, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FKO {
    public static final C392420FKb LIZ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0FK7, X.0FKb] */
    static {
        ?? r1 = new C0FK7() { // from class: X.0FKb
            public final String toString() {
                return "<Head>";
            }
        };
        r1.d = -1;
        LIZ = r1;
    }

    public static final int LIZ(InterfaceC387150Ezu interfaceC387150Ezu, InterfaceC387150Ezu interfaceC387150Ezu2) {
        if (Intrinsics.areEqual(interfaceC387150Ezu, interfaceC387150Ezu2)) {
            return 2;
        }
        if (!C392540FKn.LIZ(interfaceC387150Ezu, interfaceC387150Ezu2)) {
            if ((interfaceC387150Ezu instanceof ForceUpdateElement) && C392540FKn.LIZ(((ForceUpdateElement) interfaceC387150Ezu).LIZIZ, interfaceC387150Ezu2)) {
                return 1;
            }
            return 0;
        }
        return 1;
    }
}
