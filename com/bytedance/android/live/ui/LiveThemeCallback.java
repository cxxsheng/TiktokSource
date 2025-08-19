package com.bytedance.android.live.ui;

import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;

/* loaded from: classes8.dex */
public interface LiveThemeCallback {
    void onThemeChanged(IVoiceLiveTheme iVoiceLiveTheme);

    void onThemeEnd(IVoiceLiveTheme iVoiceLiveTheme);

    void onThemeStart(IVoiceLiveTheme iVoiceLiveTheme);
}
