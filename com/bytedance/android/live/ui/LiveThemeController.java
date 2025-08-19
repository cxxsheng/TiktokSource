package com.bytedance.android.live.ui;

import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class LiveThemeController {
    public IVoiceLiveTheme LIZ;
    public IThemeElement LIZIZ;
    public IThemeElement LIZJ;
    public LiveThemeCallback LIZLLL;

    public static class Builder {
        public IThemeElement LIZ;
        public IThemeElement LIZIZ;
        public LiveThemeCallback LIZJ;

        public LiveThemeController LIZ() {
            return new LiveThemeController();
        }

        public final LiveThemeController create() {
            LiveThemeController liveThemeControllerLIZ = LIZ();
            liveThemeControllerLIZ.LIZIZ = this.LIZ;
            liveThemeControllerLIZ.LIZJ = this.LIZIZ;
            liveThemeControllerLIZ.LIZLLL = this.LIZJ;
            return liveThemeControllerLIZ;
        }

        public final Builder setAvatarEffect(IThemeElement element) {
            Intrinsics.checkNotNullParameter(element, "element");
            this.LIZIZ = element;
            return this;
        }

        public final Builder setBackground(IThemeElement element) {
            Intrinsics.checkNotNullParameter(element, "element");
            this.LIZ = element;
            return this;
        }

        public final Builder setCallback(LiveThemeCallback callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.LIZJ = callback;
            return this;
        }
    }

    public IVoiceLiveTheme LIZ() {
        IVoiceLiveTheme iVoiceLiveThemeDefaultVoiceLiveTheme = LiveAudioBgConfig.defaultVoiceLiveTheme();
        Intrinsics.checkNotNullExpressionValue(iVoiceLiveThemeDefaultVoiceLiveTheme, "defaultVoiceLiveTheme(...)");
        return iVoiceLiveThemeDefaultVoiceLiveTheme;
    }

    public final void unload(IVoiceLiveTheme iVoiceLiveTheme) {
        IThemeElement iThemeElement = this.LIZIZ;
        if (iThemeElement != null) {
            iThemeElement.onUnload(iVoiceLiveTheme);
        }
        IThemeElement iThemeElement2 = this.LIZJ;
        if (iThemeElement2 != null) {
            iThemeElement2.onUnload(iVoiceLiveTheme);
        }
        LiveThemeCallback liveThemeCallback = this.LIZLLL;
        if (liveThemeCallback != null) {
            liveThemeCallback.onThemeEnd(this.LIZ);
        }
        this.LIZ = null;
    }

    public final void changeTheme(IVoiceLiveTheme iVoiceLiveTheme) {
        LiveThemeCallback liveThemeCallback = this.LIZLLL;
        if (liveThemeCallback != null) {
            liveThemeCallback.onThemeChanged(iVoiceLiveTheme);
        }
        if (Intrinsics.areEqual(iVoiceLiveTheme, this.LIZ)) {
            return;
        }
        this.LIZ = iVoiceLiveTheme;
        IThemeElement iThemeElement = this.LIZIZ;
        if (iThemeElement != null) {
            iThemeElement.onThemeChanged(iVoiceLiveTheme);
        }
        IThemeElement iThemeElement2 = this.LIZJ;
        if (iThemeElement2 != null) {
            iThemeElement2.onThemeChanged(iVoiceLiveTheme);
        }
    }

    public final void load(IVoiceLiveTheme iVoiceLiveTheme) {
        IVoiceLiveTheme iVoiceLiveThemeLIZ;
        if (iVoiceLiveTheme == null) {
            iVoiceLiveThemeLIZ = LIZ();
            if (iVoiceLiveThemeLIZ == null) {
                return;
            }
        } else {
            iVoiceLiveThemeLIZ = iVoiceLiveTheme;
        }
        this.LIZ = iVoiceLiveThemeLIZ;
        IThemeElement iThemeElement = this.LIZIZ;
        if (iThemeElement != null) {
            iThemeElement.onLoad(iVoiceLiveThemeLIZ);
        }
        IThemeElement iThemeElement2 = this.LIZJ;
        if (iThemeElement2 != null) {
            iThemeElement2.onLoad(iVoiceLiveThemeLIZ);
        }
        LiveThemeCallback liveThemeCallback = this.LIZLLL;
        if (liveThemeCallback != null) {
            liveThemeCallback.onThemeStart(iVoiceLiveTheme);
        }
    }
}
