package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("im_enable_osp_observe")
/* renamed from: X.0urP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724200urP {
    public static final boolean LIZ;
    public static final List<String> LIZIZ;

    static {
        boolean booleanValue;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("im_enable_osp_observe", true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.ImEnableOspObserver", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            booleanValue = false;
        }
        LIZ = booleanValue;
        LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"actionbar", "enterprise_actionbar", "service_im_action_bar", "im_menu", "plus_panel", "service_im_action_bar_diff", "actionbar_diff", "im_menu_diff", "plus_panel_diff"});
    }
}
