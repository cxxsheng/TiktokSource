package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("prop_video_guide_compat_device_list")
/* renamed from: X.01BL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01BL {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"vivo x7", "vivo x9", "oppo a57"});

    public static boolean LIZ(String device) {
        List<String> list;
        String[] strArrLIZ;
        Intrinsics.checkNotNullParameter(device, "device");
        try {
            C01L1 c01l1 = (C01L1) SettingsManager.getInstance().getValueSafely("prop_video_guide_compat_device_list", C01L1.class, null);
            if (c01l1 != null && (strArrLIZ = c01l1.LIZ()) != null && strArrLIZ.length != 0) {
                list = ArraysKt___ArraysKt.toList(c01l1.LIZ());
            } else {
                list = LIZ;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pa.gu.vid204", "gcom12devli", "java/lang/Exception", ProfileManager.VERSION);
            list = LIZ;
        }
        return list.contains(device);
    }
}
