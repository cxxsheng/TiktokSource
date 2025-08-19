package X;

import android.app.Application;
import com.bytedance.platform.godzilla.GodzillaCore;
import com.bytedance.platform.godzilla.plugin.StartType;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.0IHL, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IHL {
    public static volatile C0IHL LIZJ;
    public final Application LIZ;
    public final HashMap<String, C0IHK> LIZIZ;

    public C0IHL() {
        throw null;
    }

    public final void LIZ(StartType startType) {
        C0IHN c0ihn = null;
        for (C0IHK c0ihk : this.LIZIZ.values()) {
            if (c0ihk instanceof C0IHM) {
                C0IHM c0ihm = (C0IHM) c0ihk;
                for (C0IHK c0ihk2 : c0ihm.LIZ) {
                    if (c0ihk2.LJ() == startType) {
                        c0ihk2.LIZLLL();
                        if (c0ihk2 instanceof C0IHN) {
                            c0ihm.LIZIZ = (C0IHN) c0ihk2;
                        }
                    }
                }
                C0IHN c0ihn2 = c0ihm.LIZIZ;
                if (c0ihn2 != null) {
                    c0ihm.LIZIZ = null;
                    c0ihn = c0ihn2;
                }
            } else if (c0ihk.LJ() == startType) {
                c0ihk.LIZLLL();
                if (c0ihk instanceof C0IHN) {
                    c0ihn = (C0IHN) c0ihk;
                }
            }
        }
        if (c0ihn != null) {
            c0ihn.LJFF();
        }
    }

    public C0IHL(Application application, HashMap map) {
        this.LIZ = application;
        this.LIZIZ = map;
        GodzillaCore.INSTANCE.init(application, null, null);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((C0IHK) it.next()).LIZJ(this.LIZ);
        }
    }
}
