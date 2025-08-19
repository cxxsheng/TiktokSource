package X;

import com.ss.android.ugc.aweme.services.composer.feature.settings.CameraSettingsPage;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FUW, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FUW implements ISettingsItem<Integer, Unit> {
    public final ISettingsStorage LIZ;

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final ISettingsStorage getStorage() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final CameraSettingsKey key() {
        return CameraSettingsKey.RecordCameraPosition;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final CameraSettingsPage page() {
        return CameraSettingsPage.RECORD;
    }

    public C1FUW(ISettingsStorage storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.LIZ = storage;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final Integer getValue(Unit unit) {
        return Integer.valueOf(C2268221DjV.LIZ().LJIJJLI().getCameraPosition(1));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final void saveValue(Integer num, Unit unit) {
        C2268221DjV.LIZ().LJIJJLI().setCameraPosition(num.intValue());
    }
}
