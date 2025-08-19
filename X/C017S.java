package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("activity_poi_task_shoot_way")
/* renamed from: X.017S, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017S {
    @JvmStatic
    public static final boolean LIZ(String str) {
        boolean zContains = false;
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            String[] strArr = (String[]) SettingsManager.getInstance().getValueSafely("activity_poi_task_shoot_way", String[].class, null);
            if (strArr != null) {
                zContains = ArraysKt___ArraysKt.contains(strArr, str);
                return zContains;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.act.act54", "ispoita", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return zContains;
    }
}
