package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0DWC, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DWC {
    public final List<Boolean> LIZ = new ArrayList();

    public final void LIZ(int i, boolean z) {
        if (i >= 0 && i <= ((ArrayList) this.LIZ).size()) {
            if (z) {
                if (i < ((ArrayList) this.LIZ).size()) {
                    ((ArrayList) this.LIZ).set(i, Boolean.TRUE);
                    return;
                } else {
                    ((ArrayList) this.LIZ).add(i, Boolean.TRUE);
                    return;
                }
            }
            ((ArrayList) this.LIZ).add(i, Boolean.FALSE);
        }
    }
}
