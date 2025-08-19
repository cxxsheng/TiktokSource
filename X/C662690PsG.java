package X;

import com.bytedance.android.live.ui.LiveThemeController;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C662690PsG extends LiveThemeController.Builder {
    @Override // com.bytedance.android.live.ui.LiveThemeController.Builder
    public final LiveThemeController LIZ() {
        return new LiveThemeController() { // from class: X.0Pz8
            @Override // com.bytedance.android.live.ui.LiveThemeController
            public final IVoiceLiveTheme LIZ() {
                IVoiceLiveTheme iVoiceLiveThemeLIZLLL = C666940Pz7.LIZLLL();
                Intrinsics.checkNotNullExpressionValue(iVoiceLiveThemeLIZLLL, "videoTalkRoomDefaultTheme(...)");
                return iVoiceLiveThemeLIZLLL;
            }
        };
    }
}
