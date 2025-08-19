package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("upload_video_size_category")
/* renamed from: X.017K, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017K {
    @JvmStatic
    public static final List<String> LIZ() {
        List<String> list = null;
        try {
            String[] strArr = (String[]) SettingsManager.getInstance().getValueSafely("upload_video_size_category", String[].class, null);
            if (strArr == null) {
                return null;
            }
            list = ArraysKt___ArraysKt.toList(strArr);
            return list;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.imp21", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            return list;
        }
    }
}
