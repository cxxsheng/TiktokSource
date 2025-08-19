package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("toutiao_diversion")
/* renamed from: X.0UdW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780950UdW {
    public static C780960UdX LIZ;

    static {
        new C780950UdW();
        new C780960UdX(0, "去头条了解", "即将打开「今日头条」", false);
    }

    @JvmStatic
    public static final C780960UdX LIZ() {
        try {
            C780960UdX c780960UdX = LIZ;
            if (c780960UdX != null) {
                return c780960UdX;
            }
            C780960UdX c780960UdX2 = (C780960UdX) SettingsManager.getInstance().getValue("toutiao_diversion", C780960UdX.class);
            if (c780960UdX2 != null) {
                LIZ = c780960UdX2;
                return c780960UdX2;
            }
            return new C780960UdX(0, "去头条了解", "即将打开「今日头条」", false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.new83", "gnew7artdivset1d", "java/lang/Throwable", ProfileManager.VERSION);
            return new C780960UdX(0, "去头条了解", "即将打开「今日头条」", false);
        }
    }
}
