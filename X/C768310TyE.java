package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("social_camera_edit_sidebar_config")
/* renamed from: X.0TyE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768310TyE {
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;

    @Group(isDefault = true)
    public static final C0REC LIZJ;

    public static C0REC LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0REC c0rec = LIZJ;
        C0REC c0rec2 = (C0REC) settingsManager.getValueSafely("social_camera_edit_sidebar_config", C0REC.class, c0rec);
        if (c0rec2 != null) {
            return c0rec2;
        }
        return c0rec;
    }

    static {
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"share", "text", "sticker", "live_photo", "clip", "flash_mob", "effect", "tag_sticker", "tags", "filter", "crop", "crop_image", "ai_image_expand", "erase", "ai_eraser", "video_enhance", "auto_caption", "smart_beauty", "brush", "beauty", "beauty_effect", "generic_template"});
        LIZ = listListOf;
        List<String> listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"share", "decoration"});
        LIZIZ = listListOf2;
        LIZJ = new C0REC(listListOf, 3, listListOf2);
    }
}
