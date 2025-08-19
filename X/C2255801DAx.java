package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("permission_panel_option_config_story")
/* renamed from: X.1DAx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255801DAx {

    @Group
    public static final C503970Jiq LIZ;

    @JvmStatic
    public static final C503970Jiq LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C503970Jiq c503970Jiq = LIZ;
        C503970Jiq c503970Jiq2 = (C503970Jiq) settingsManager.getValueSafely("permission_panel_option_config_story", C503970Jiq.class, c503970Jiq);
        if (c503970Jiq2 != null) {
            return c503970Jiq2;
        }
        return c503970Jiq;
    }

    static {
        PermissionItemType permissionItemType = PermissionItemType.FRIEND;
        PermissionItemType permissionItemType2 = PermissionItemType.MATE;
        PermissionItemType permissionItemType3 = PermissionItemType.CLOSE_FRIENDS;
        PermissionItemType permissionItemType4 = PermissionItemType.FRIEND_AND_MUTUAL_CLOSE_FRIENDS;
        PermissionItemType permissionItemType5 = PermissionItemType.FRIEND_AND_ONE_WAY_CLOSE_FRIENDS;
        PermissionItemType permissionItemType6 = PermissionItemType.PRIVATE;
        Integer[] numArr = {Integer.valueOf(permissionItemType.getValue()), Integer.valueOf(permissionItemType2.getValue()), Integer.valueOf(permissionItemType3.getValue()), Integer.valueOf(permissionItemType4.getValue()), Integer.valueOf(permissionItemType5.getValue()), Integer.valueOf(permissionItemType6.getValue())};
        PermissionItemType permissionItemType7 = PermissionItemType.FRIEND_AND_DONT_SHARE;
        PermissionItemType permissionItemType8 = PermissionItemType.MATE_AND_DONT_SHARE;
        LIZ = new C503970Jiq(CollectionsKt__CollectionsKt.listOf((Object[]) new List[]{CollectionsKt__CollectionsKt.listOf((Object[]) numArr), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(permissionItemType7.getValue()), Integer.valueOf(permissionItemType8.getValue())})}), CollectionsKt__CollectionsKt.listOf((Object[]) new List[]{CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(permissionItemType.getValue()), Integer.valueOf(permissionItemType2.getValue()), Integer.valueOf(permissionItemType3.getValue()), Integer.valueOf(permissionItemType4.getValue()), Integer.valueOf(permissionItemType5.getValue()), Integer.valueOf(permissionItemType6.getValue()), Integer.valueOf(permissionItemType7.getValue()), Integer.valueOf(permissionItemType8.getValue())}), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(PermissionItemType.ADVANCE_SETTINGS.getValue()), Integer.valueOf(PermissionItemType.STORY_SETTINGS.getValue())})}));
    }
}
