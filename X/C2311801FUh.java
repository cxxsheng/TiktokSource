package X;

import com.ss.android.ugc.aweme.services.composer.feature.settings.DefaultSettingsProvider;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2311801FUh implements DefaultSettingsProvider {
    public final Map<CameraSettingsKey, ISettingsItem<? extends Object, ? extends Object>> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C2311801FUh(Map<CameraSettingsKey, ? extends ISettingsItem<? extends Object, ? extends Object>> map) {
        this.LIZ = map;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.DefaultSettingsProvider
    public final <T extends ISettingsItem<?, ?>> T getSettingItem(CameraSettingsKey key) {
        ISettingsItem<? extends Object, ? extends Object> iSettingsItem;
        Intrinsics.checkNotNullParameter(key, "key");
        Map<CameraSettingsKey, ISettingsItem<? extends Object, ? extends Object>> map = this.LIZ;
        if (map != null) {
            iSettingsItem = map.get(key);
        } else {
            iSettingsItem = null;
        }
        if (!(iSettingsItem instanceof ISettingsItem)) {
            return null;
        }
        return iSettingsItem;
    }
}
