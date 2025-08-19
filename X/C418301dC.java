package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("video_bitrate_category")
/* renamed from: X.01dC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C418301dC {
    @JvmStatic
    public static final List<Float> LIZ() {
        List<Float> list = null;
        try {
            float[] fArr = (float[]) SettingsManager.getInstance().getValueSafely("video_bitrate_category", float[].class, null);
            if (fArr == null) {
                return null;
            }
            list = ArraysKt___ArraysKt.toList(fArr);
            return list;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.rec136", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            return list;
        }
    }
}
