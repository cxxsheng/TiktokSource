package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("video_size_category")
/* renamed from: X.017L, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017L {
    @JvmStatic
    public static final List<String> LIZ() {
        List<String> list = null;
        try {
            String[] strArr = (String[]) SettingsManager.getInstance().getValueSafely("video_size_category", String[].class, null);
            if (strArr == null) {
                return null;
            }
            list = ArraysKt___ArraysKt.toList(strArr);
            return list;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.vid132", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            return list;
        }
    }
}
