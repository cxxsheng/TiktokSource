package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.services.composer.feature.settings.CameraSettingsPage;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage;
import com.ss.android.ugc.aweme.utils.AdvanceSettingsUtils;
import com.ss.android.ugc.aweme.utils.RecordSettingPanelOption;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FUc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2311751FUc implements ISettingsItem<Integer, Integer> {
    public final ISettingsStorage LIZ;
    public final Keva LIZIZ;

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final ISettingsStorage getStorage() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final CameraSettingsKey key() {
        return CameraSettingsKey.RecordMaxDuration;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final CameraSettingsPage page() {
        return CameraSettingsPage.RECORD;
    }

    public C2311751FUc(ISettingsStorage storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.LIZ = storage;
        this.LIZIZ = AdvanceSettingsUtils.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final Integer getValue(Integer num) {
        int iIntValue;
        Integer num2 = num;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 15;
        }
        return Integer.valueOf(this.LIZIZ.getInt(RecordSettingPanelOption.MaxRecordDuration.toString(), iIntValue));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final void saveValue(Integer num, Integer num2) {
        this.LIZIZ.storeInt(RecordSettingPanelOption.MaxRecordDuration.toString(), num.intValue());
    }
}
