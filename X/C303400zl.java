package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;

@SettingsKey("feed_share_float_window_block_mic_show_brand")
/* renamed from: X.00zl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C303400zl {

    @Group(isDefault = true)
    public static final ArrayList<String> LIZ = new ArrayList<>();

    public static ArrayList LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ArrayList<String> arrayList = LIZ;
            ArrayList arrayList2 = (ArrayList) settingsManager.getValueSafely("feed_share_float_window_block_mic_show_brand", ArrayList.class, arrayList);
            if (arrayList2 != null) {
                return arrayList2;
            }
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.im.set1.fee291", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
