package com.bytedance.android.live.ui;

import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;

/* loaded from: classes8.dex */
public interface IThemeElement {
    void LIZ(boolean z);

    void onLoad(IVoiceLiveTheme iVoiceLiveTheme);

    void onThemeChanged(IVoiceLiveTheme iVoiceLiveTheme);

    void onUnload(IVoiceLiveTheme iVoiceLiveTheme);
}
