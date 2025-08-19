package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("activity_effect_download_monitor")
/* renamed from: X.01Ev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C343401Ev {
    @JvmStatic
    public static final boolean LIZ(int i) {
        boolean zContains = false;
        try {
            int[] iArr = (int[]) SettingsManager.getInstance().getValueSafely("activity_effect_download_monitor", int[].class, null);
            if (iArr != null) {
                zContains = ArraysKt___ArraysKt.contains(iArr, i);
                return zContains;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.act.act65", "enamo", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return zContains;
    }
}
