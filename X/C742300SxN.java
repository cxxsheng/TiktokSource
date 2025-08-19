package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("poi_def_style_info_list")
/* renamed from: X.0SxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C742300SxN {

    @Group(isDefault = true, value = "POI贴纸样式配置默认值")
    public static final C742310SxO[] LIZ = {new C742310SxO("943416", "1014300", "1193304"), new C742310SxO("1231970", "1231968", "1231966")};

    public static C742310SxO[] LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C742310SxO[] c742310SxOArr = LIZ;
        C742310SxO[] c742310SxOArr2 = (C742310SxO[]) settingsManager.getValueSafely("poi_def_style_info_list", C742310SxO[].class, c742310SxOArr);
        if (c742310SxOArr2 != null && c742310SxOArr2.length != 0) {
            return c742310SxOArr2;
        }
        return c742310SxOArr;
    }
}
