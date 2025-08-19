package X;

import com.bytedance.android.service.manager.push.settings.ISettingsUpdateListener;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.push.settings.PushOnlineSettings;
import com.ss.android.pushmanager.setting.PushMultiProcessSharedProvider;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0HZB, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HZB {
    public static C0HZB LIZJ;
    public final Set<ISettingsUpdateListener> LIZ = new HashSet();
    public Boolean LIZIZ = null;

    public static LocalSettings LIZJ() {
        return (LocalSettings) C0HTK.LIZ(C0HAY.LIZ, LocalSettings.class);
    }

    public static PushOnlineSettings LIZLLL() {
        return (PushOnlineSettings) C0HTK.LIZ(C0HAY.LIZ, PushOnlineSettings.class);
    }

    public C0HZB() {
        PushMultiProcessSharedProvider.getMultiprocessShared(C0HAY.LIZ);
    }

    public static C0HZB LIZIZ() {
        if (LIZJ == null) {
            synchronized (C0HZB.class) {
                if (LIZJ == null) {
                    LIZJ = new C0HZB();
                }
            }
        }
        return LIZJ;
    }

    public static boolean LJ() {
        if (LIZJ().LLIIIJ() && LIZLLL().LJIILIIL()) {
            return true;
        }
        return false;
    }

    public final boolean LIZ() {
        Boolean bool = this.LIZIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean boolValueOf = Boolean.valueOf(LIZLLL().LJLLILLLL());
        this.LIZIZ = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public final void LJFF(ISettingsUpdateListener iSettingsUpdateListener) {
        synchronized (this.LIZ) {
            ((HashSet) this.LIZ).add(iSettingsUpdateListener);
        }
    }
}
