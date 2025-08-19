package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.feed.experiment.CollectExposeUISizeSetting;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0ISz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471180ISz {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new C471180ISz();
    }

    @JvmStatic
    public static final int LIZIZ() {
        return ABManager.getInstance().getIntValue(true, "collect_expose_ui_size_type", 31744, 0);
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if (LIZIZ() == 0 || LIZIZ() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final CollectExposeUISizeSetting.ScreenSize LIZ(int i) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C471170ISy c471170ISy = CollectExposeUISizeSetting.LIZ;
        C471170ISy c471170ISy2 = (C471170ISy) settingsManager.getValueSafely("collect_expose_screen_size_settings", C471170ISy.class, c471170ISy);
        if (c471170ISy2 != null) {
            c471170ISy = c471170ISy2;
        }
        if (i < c471170ISy.LIZJ()) {
            return CollectExposeUISizeSetting.ScreenSize.SMALL;
        }
        if (i > c471170ISy.LIZ()) {
            return CollectExposeUISizeSetting.ScreenSize.LARGE;
        }
        return CollectExposeUISizeSetting.ScreenSize.MID;
    }
}
