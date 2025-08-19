package X;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1CAF, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CAF {
    public final List<C1IUE> LIZ = new ArrayList();
    public final List<Bundle> LIZIZ = new ArrayList();

    public final void LIZ(Bundle bundle) {
        for (int i = 0; i < ((ArrayList) this.LIZIZ).size(); i++) {
            if (C1CAM.LIZ((Bundle) ((ArrayList) this.LIZIZ).get(i), bundle)) {
                ((ArrayList) this.LIZ).get(i);
                return;
            }
        }
    }
}
