package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.social.camera.exp.RecordTabConfig;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;

@SettingsKey("social_camera_record_tab_config")
/* renamed from: X.0zyt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1921040zyt {
    public static final List<String> LIZ;
    public static final Map<String, List<String>> LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;

    @Group(isDefault = true)
    public static final RecordTabConfig LJ;

    public static RecordTabConfig LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        RecordTabConfig recordTabConfig = LJ;
        RecordTabConfig recordTabConfig2 = (RecordTabConfig) settingsManager.getValueSafely("social_camera_record_tab_config", RecordTabConfig.class, recordTabConfig);
        if (recordTabConfig2 != null) {
            return recordTabConfig2;
        }
        return recordTabConfig;
    }

    static {
        CameraShootMode cameraShootMode = CameraShootMode.SHOOT_MODE_STORY;
        List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(cameraShootMode.getLabel());
        LIZ = listListOf;
        String label = cameraShootMode.getLabel();
        CameraShootMode cameraShootMode2 = CameraShootMode.SHOOT_MODE_PHOTO;
        Map<String, List<String>> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(label, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{CameraShootMode.SHOOT_MODE_STORY_TEXT.getLabel(), cameraShootMode2.getLabel(), CameraShootMode.SHOOT_MODE_QUICK.getLabel()})));
        LIZIZ = mapMapOf;
        String label2 = cameraShootMode2.getLabel();
        LIZJ = label2;
        String label3 = cameraShootMode.getLabel();
        LIZLLL = label3;
        LJ = new RecordTabConfig(listListOf, mapMapOf, label2, label3);
    }
}
