package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("permission_panel_option_config_moment")
/* renamed from: X.1DAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255791DAw {

    @Group
    public static final C01MP LIZ = new C01MP(CollectionsKt__CollectionsKt.listOf((Object[]) new List[]{CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(PermissionItemType.PUBLIC.getValue()), Integer.valueOf(PermissionItemType.FRIEND.getValue()), Integer.valueOf(PermissionItemType.CLOSE_FRIENDS.getValue()), Integer.valueOf(PermissionItemType.PRIVATE.getValue())}), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(PermissionItemType.PART_SEE.getValue()), Integer.valueOf(PermissionItemType.EXCLUDE.getValue())}), CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(PermissionItemType.ADVANCE_SETTINGS.getValue()))}));

    @JvmStatic
    public static final C01MP LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C01MP c01mp = LIZ;
        C01MP c01mp2 = (C01MP) settingsManager.getValueSafely("permission_panel_option_config_moment", C01MP.class, c01mp);
        if (c01mp2 != null) {
            return c01mp2;
        }
        return c01mp;
    }
}
