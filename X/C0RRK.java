package X;

import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;

/* renamed from: X.0RRK, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RRK implements C0RSK {
    @Override // X.C0RSK
    public final Integer getDefaultCameraFacing() {
        ISettingsItem settingItem;
        C2311801FUh c2311801FUhLIZIZ = C2311791FUg.LIZIZ();
        if (c2311801FUhLIZIZ == null || (settingItem = c2311801FUhLIZIZ.getSettingItem(CameraSettingsKey.RecordCameraPosition)) == null) {
            return null;
        }
        return (Integer) ISettingsItem.DefaultImpls.getValue$default(settingItem, null, 1, null);
    }

    @Override // X.C0RSK
    public final void LIZ(int i) {
        ISettingsItem settingItem;
        C2311801FUh c2311801FUhLIZIZ = C2311791FUg.LIZIZ();
        if (c2311801FUhLIZIZ != null && (settingItem = c2311801FUhLIZIZ.getSettingItem(CameraSettingsKey.RecordCameraPosition)) != null) {
            ISettingsItem.DefaultImpls.saveValue$default(settingItem, Integer.valueOf(i), null, 2, null);
        }
    }
}
