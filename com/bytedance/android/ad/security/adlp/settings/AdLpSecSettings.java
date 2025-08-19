package com.bytedance.android.ad.security.adlp.settings;

import X.C822940W9x;
import com.bytedance.news.common.settings.api.annotation.ISettings;
import com.bytedance.news.common.settings.api.annotation.Settings;

@Settings(settingsId = "bytedanceadsdk", storageKey = "adlp_sec_settings")
/* loaded from: classes26.dex */
public interface AdLpSecSettings extends ISettings {
    C822940W9x getAdLpResUploadSettings();
}
