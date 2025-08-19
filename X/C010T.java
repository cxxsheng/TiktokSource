package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("bullet_aweme_with_media_ref_show_cover")
/* renamed from: X.010T, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010T {

    @Group(isDefault = true)
    public static final int[] LIZ = {11054, 11055, 11063};

    public static int[] LIZ() {
        int[] iArr = LIZ;
        try {
            int[] iArr2 = (int[]) SettingsManager.getInstance().getValueSafely("bullet_aweme_with_media_ref_show_cover", int[].class, iArr);
            if (iArr2 != null) {
                return iArr2;
            }
            return iArr;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.set.bul43", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            return iArr;
        }
    }
}
