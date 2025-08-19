package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.services.composer.feature.settings.CameraSettingsPage;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage;
import com.ss.android.ugc.aweme.utils.AdvanceSettingsUtils;
import com.ss.android.ugc.aweme.utils.RecordSettingPanelOption;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FUe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2311771FUe implements ISettingsItem<Boolean, Boolean> {
    public final ISettingsStorage LIZ;
    public final Keva LIZIZ;

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final ISettingsStorage getStorage() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final CameraSettingsKey key() {
        return CameraSettingsKey.RecordVolumeKeyRecord;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final CameraSettingsPage page() {
        return CameraSettingsPage.RECORD;
    }

    public C2311771FUe(ISettingsStorage storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.LIZ = storage;
        this.LIZIZ = AdvanceSettingsUtils.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final Boolean getValue(Boolean bool) {
        boolean zBooleanValue;
        Boolean bool2 = bool;
        if (bool2 != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(this.LIZIZ.getBoolean(RecordSettingPanelOption.VolumeKeyRecord.toString(), zBooleanValue));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final void saveValue(Boolean bool, Boolean bool2) {
        this.LIZIZ.storeBoolean(RecordSettingPanelOption.VolumeKeyRecord.toString(), bool.booleanValue());
    }
}
