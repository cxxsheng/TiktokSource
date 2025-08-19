package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0qb4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560310qb4 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Context LIZ;

    public C1560310qb4() {
        AtomicBoolean atomicBoolean = C1560200qat.LIZ;
        this.LIZ = C1560200qat.LIZIZ();
    }

    public final GlobalConfigSettings LIZ() {
        String strLIZ = C1560840qbv.LIZ.LIZ(this.LIZ, "gecko_settings", null);
        if (strLIZ != null) {
            try {
                C345870DaQ c345870DaQ = C345870DaQ.LIZIZ;
                return (GlobalConfigSettings) C345870DaQ.LIZIZ.LIZ.fromJson(strLIZ, GlobalConfigSettings.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.iesgurd.set1.GlobalSettingsStoreManager", "gset1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
