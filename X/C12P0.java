package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.settings.LunaDownloadRetryConfigStruct;

@SettingsKey("luna_download_opt_retry_config")
/* renamed from: X.12P0, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12P0 {
    public static final LunaDownloadRetryConfigStruct LIZ;

    @Group(isDefault = true)
    public static final LunaDownloadRetryConfigStruct LIZIZ;

    static {
        LunaDownloadRetryConfigStruct lunaDownloadRetryConfigStruct = new LunaDownloadRetryConfigStruct();
        LIZ = lunaDownloadRetryConfigStruct;
        LIZIZ = lunaDownloadRetryConfigStruct;
    }

    public static LunaDownloadRetryConfigStruct LIZ() {
        LunaDownloadRetryConfigStruct lunaDownloadRetryConfigStruct = (LunaDownloadRetryConfigStruct) SettingsManager.getInstance().getValueSafely("luna_download_opt_retry_config", LunaDownloadRetryConfigStruct.class, LIZIZ);
        if (lunaDownloadRetryConfigStruct == null) {
            return LIZ;
        }
        return lunaDownloadRetryConfigStruct;
    }
}
