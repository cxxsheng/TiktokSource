package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("poi_comment_settings")
/* renamed from: X.0KNc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C520610KNc {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        C520620KNd c520620KNd = (C520620KNd) SettingsManager.getInstance().getValueSafely("poi_comment_settings", C520620KNd.class, null);
        if (c520620KNd != null && c520620KNd.LIZJ() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        C520620KNd c520620KNd = (C520620KNd) SettingsManager.getInstance().getValueSafely("poi_comment_settings", C520620KNd.class, null);
        if (c520620KNd != null && c520620KNd.LJ() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        C520620KNd c520620KNd = (C520620KNd) SettingsManager.getInstance().getValueSafely("poi_comment_settings", C520620KNd.class, null);
        if (c520620KNd != null && c520620KNd.LJII() == 1) {
            return true;
        }
        return false;
    }

    public static C428260Gk1 LIZLLL() {
        C520620KNd c520620KNd = (C520620KNd) SettingsManager.getInstance().getValueSafely("poi_comment_settings", C520620KNd.class, null);
        if (c520620KNd == null) {
            return null;
        }
        return c520620KNd.LIZ();
    }

    public static C520630KNe LJ() {
        C520620KNd c520620KNd = (C520620KNd) SettingsManager.getInstance().getValueSafely("poi_comment_settings", C520620KNd.class, null);
        if (c520620KNd == null) {
            return null;
        }
        return c520620KNd.LJIIL();
    }

    public static C520640KNf LJFF() {
        C520620KNd c520620KNd = (C520620KNd) SettingsManager.getInstance().getValueSafely("poi_comment_settings", C520620KNd.class, null);
        if (c520620KNd == null) {
            return null;
        }
        return c520620KNd.LJIIJJI();
    }

    public static C0KOP LJI() {
        C520620KNd c520620KNd = (C520620KNd) SettingsManager.getInstance().getValueSafely("poi_comment_settings", C520620KNd.class, null);
        if (c520620KNd == null) {
            return null;
        }
        return c520620KNd.LJIILIIL();
    }
}
