package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

@NoCache
@SettingsKey("teen_popupwindow_monitor_config")
/* renamed from: X.0kSg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324470kSg {

    @Group
    public static final C1324460kSf LIZ = new C1324460kSf(true, true, CollectionsKt__CollectionsJVMKt.listOf("KeyboardHeightProvider"), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"[私密作品已发布成功", "[麦克风权限使用说明", "[相机权限使用说明", "[存储空间/照片权限说明", "[设备权限使用说明", "[访问地理位置信息权限说明", "[请先勾选，同意后再进行登录"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"[喜欢TA就关注TA]", "[识别图片, 分享截图", "[免费时长即将用完"}));

    public static C1324460kSf LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1324460kSf c1324460kSf = LIZ;
        C1324460kSf c1324460kSf2 = (C1324460kSf) settingsManager.getValueSafely("teen_popupwindow_monitor_config", C1324460kSf.class, c1324460kSf);
        if (c1324460kSf2 != null) {
            return c1324460kSf2;
        }
        return c1324460kSf;
    }
}
