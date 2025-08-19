package X;

import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RDS, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RDS {
    public final List<AbsToolbarItemConfiguration> LIZ = new ArrayList();

    public final void LIZJ(AbsToolbarItemConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ((ArrayList) this.LIZ).add(config);
    }

    public final void LIZ(List list) {
        if (list == null || list.isEmpty() || list.isEmpty()) {
            return;
        }
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            if (!list.contains(((AbsToolbarItemConfiguration) it.next()).LJJIJIL().getConfName())) {
                it.remove();
            }
        }
    }

    public final void LIZIZ(List list) {
        if (list != null) {
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                if (list.contains(((AbsToolbarItemConfiguration) it.next()).LJJIJIL().getConfName())) {
                    it.remove();
                }
            }
        }
    }
}
