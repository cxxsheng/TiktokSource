package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0G5V, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G5V {
    public final List<String> LIZ = new ArrayList();

    public final boolean LIZ(String str) {
        if (str != null && str.length() != 0 && !((ArrayList) this.LIZ).contains(str)) {
            ((ArrayList) this.LIZ).add(str);
            return true;
        }
        return false;
    }
}
