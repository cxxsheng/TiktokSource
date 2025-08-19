package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("groot_placeholder_image_url")
/* renamed from: X.010L, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010L {

    @Group(isDefault = true)
    public static final C01KX LIZ = new C01KX(null, null);

    @JvmStatic
    public static final C01KX LIZ() {
        try {
            return (C01KX) SettingsManager.getInstance().getValueSafely("groot_placeholder_image_url", C01KX.class, LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.inf3.int3.so.gro1.set1.gro75", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
