package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.services.composer.feature.settings.CameraSettingsPage;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FUT, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FUT implements ISettingsItem<Boolean, Unit> {
    public static final C1FUU Companion = new Object() { // from class: X.1FUU
    };
    public final Keva keva;
    public final ISettingsStorage storage;

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public ISettingsStorage getStorage() {
        return this.storage;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public CameraSettingsKey key() {
        return CameraSettingsKey.LivePhotoDefaultOpen;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public CameraSettingsPage page() {
        return CameraSettingsPage.RECORD;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public Boolean getValue(Unit unit) {
        return Boolean.valueOf(this.keva.getBoolean("last_live_photo_status", false));
    }

    public C1FUT(ISettingsStorage storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.storage = storage;
        Keva repo = Keva.getRepo("live_photo_keva");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.keva = repo;
    }

    public final boolean getFistStartValue(boolean z) {
        boolean z2 = this.keva.getBoolean("first_start_live_photo", true);
        if (z2 && z) {
            this.keva.storeBoolean("first_start_live_photo", false);
        }
        return z2;
    }

    public void saveValue(boolean z, Unit unit) {
        this.keva.storeBoolean("last_live_photo_status", z);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public /* bridge */ /* synthetic */ void saveValue(Boolean bool, Unit unit) {
        saveValue(bool.booleanValue(), unit);
    }
}
