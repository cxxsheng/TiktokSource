package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("video_quality_category")
/* renamed from: X.017M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017M {
    @JvmStatic
    public static final List<Integer> LIZ() {
        List<Integer> list = null;
        try {
            int[] iArr = (int[]) SettingsManager.getInstance().getValueSafely("video_quality_category", int[].class, null);
            if (iArr == null) {
                return null;
            }
            list = ArraysKt___ArraysKt.toList(iArr);
            return list;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.rec105", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            return list;
        }
    }
}
