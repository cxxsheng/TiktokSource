package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hMm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205490hMm {
    public static final /* synthetic */ int LIZJ = 0;
    public final HashMap<String, InterfaceC1205880hNP> LIZ = new HashMap<>();
    public InterfaceC1205880hNP LIZIZ;

    public final void LIZ(C1205500hMn statePool, String str) {
        Intrinsics.checkNotNullParameter(statePool, "statePool");
        if (statePool.LIZIZ && !statePool.LIZJ && statePool.LIZLLL && !statePool.LJ) {
            if (str != null) {
                this.LIZIZ = this.LIZ.get(str);
                return;
            } else if (statePool.LIZ) {
                this.LIZIZ = this.LIZ.get("OPTIONAL");
                return;
            }
        }
        this.LIZIZ = this.LIZ.get("NONE");
    }
}
