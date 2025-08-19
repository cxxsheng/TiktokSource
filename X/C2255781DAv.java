package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("permission_panel_option_config_aweme")
/* renamed from: X.1DAv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255781DAv {

    @Group
    public static final C01MO LIZ = new C01MO(CollectionsKt__CollectionsKt.listOf((Object[]) new List[]{CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(PermissionItemType.PUBLIC.getValue()), Integer.valueOf(PermissionItemType.FRIEND.getValue()), Integer.valueOf(PermissionItemType.CLOSE_FRIENDS.getValue()), Integer.valueOf(PermissionItemType.PRIVATE.getValue())}), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(PermissionItemType.PART_SEE.getValue()), Integer.valueOf(PermissionItemType.EXCLUDE.getValue())}), CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(PermissionItemType.ADVANCE_SETTINGS.getValue()))}));

    @JvmStatic
    public static final C01MO LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C01MO c01mo = LIZ;
        C01MO c01mo2 = (C01MO) settingsManager.getValueSafely("permission_panel_option_config_aweme", C01MO.class, c01mo);
        if (c01mo2 != null) {
            return c01mo2;
        }
        return c01mo;
    }
}
