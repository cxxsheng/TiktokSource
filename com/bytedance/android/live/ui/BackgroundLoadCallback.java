package com.bytedance.android.live.ui;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public interface BackgroundLoadCallback {

    public static final class DefaultImpls {
        public static void onStart(BackgroundLoadCallback backgroundLoadCallback, IVoiceLiveTheme theme, IImageModel iImageModel) {
            Intrinsics.checkNotNullParameter(theme, "theme");
        }
    }

    void onComplete(boolean z, IVoiceLiveTheme iVoiceLiveTheme, IImageModel iImageModel);

    void onStart(IVoiceLiveTheme iVoiceLiveTheme, IImageModel iImageModel);
}
