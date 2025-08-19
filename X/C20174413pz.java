package X;

import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.api.IReflect;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import java.lang.reflect.Field;

/* renamed from: X.13pz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20174413pz {
    public static Field LIZ;

    public static void LIZ(String str, Surface surface) {
        IReflect iReflect = (IReflect) InjectedConfigManager.getConfig(IReflect.class);
        if (iReflect == null) {
            return;
        }
        try {
            if (LIZ == null) {
                LIZ = iReflect.getField(Surface.class, "mName");
            }
            if (LIZ != null && PlayerSettingCenter.isEnableUpdateSurfaceName()) {
                iReflect.updateField(surface, LIZ, str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.sur14", "una", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
