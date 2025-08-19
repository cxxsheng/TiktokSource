package X;

import android.app.Activity;

/* renamed from: X.0Vyu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC819690Vyu {
    public final C12HN LIZ;
    public final Activity LIZIZ;

    public abstract void LIZ();

    public abstract void LIZIZ();

    public abstract void LIZJ();

    public AbstractC819690Vyu(Activity activity) {
        C12HN uIConfig;
        this.LIZIZ = activity;
        InterfaceC19768712Gc interfaceC19768712GcLIZ = C19769512Gk.LIZ();
        if (interfaceC19768712GcLIZ != null) {
            uIConfig = interfaceC19768712GcLIZ.getUIConfig();
        } else {
            uIConfig = null;
        }
        this.LIZ = uIConfig;
    }
}
