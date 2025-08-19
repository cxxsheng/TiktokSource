package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.services.IExternalService;

/* renamed from: X.19Tf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21586419Tf {
    public static volatile C21586419Tf LJ;
    public final boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final boolean LIZLLL;

    public static C21586419Tf LIZ() {
        if (LJ == null) {
            synchronized (C21586419Tf.class) {
                if (LJ == null) {
                    LJ = new C21586419Tf();
                }
            }
        }
        return LJ;
    }

    public C21586419Tf() {
        boolean z;
        if (ABManager.getInstance().getBooleanValue(true, "feed_launch_opt_widget", 31744, false)) {
            z = true;
        } else {
            z = false;
        }
        this.LIZ = z;
        ABManager.getInstance().getBooleanValue(true, "feed_launch_opt_measure", 31744, false);
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            this.LIZLLL = orNull.configService().avsettingsConfig().duetSupportChangeLayout();
        } else {
            this.LIZLLL = false;
        }
    }
}
