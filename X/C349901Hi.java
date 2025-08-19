package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_privacy_pop_view_title_subtitle")
/* renamed from: X.01Hi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C349901Hi {
    public static final C1848290y5Y LIZ() {
        try {
            return (C1848290y5Y) SettingsManager.getInstance().getValue("im_privacy_pop_view_title_subtitle", C1848290y5Y.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.se.ex.cha66", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
