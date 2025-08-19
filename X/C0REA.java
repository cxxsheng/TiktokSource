package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("social_camera_record_sidebar_config")
/* renamed from: X.0REA, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0REA {
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;

    @Group(isDefault = true)
    public static final C0REB LIZJ;

    public static C0REB LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0REB c0reb = LIZJ;
        C0REB c0reb2 = (C0REB) settingsManager.getValueSafely("social_camera_record_sidebar_config", C0REB.class, c0reb);
        if (c0reb2 != null) {
            return c0reb2;
        }
        return c0reb;
    }

    static {
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"switching", "flash", "change_ratio", "live_photo", "filter", "beauty", "countdown", "microphone", "record_settings"});
        LIZ = listListOf;
        List<String> listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"switching", "flash", "change_ratio", "decoration"});
        LIZIZ = listListOf2;
        LIZJ = new C0REB(listListOf, 4, listListOf2);
    }
}
