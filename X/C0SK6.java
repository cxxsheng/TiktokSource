package X;

import android.app.Application;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SK6, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SK6 {
    public static AudioEffectManager LIZ() {
        return AudioEffectManager.LIZ.getValue();
    }

    public static C0GU1 LIZIZ() {
        if (AudioEffectManager.LIZIZ == null) {
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
            C0GU1 c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
            C2268221DjV.LIZ().LJJJJZ().initDownloadableModel();
            AudioEffectManager.LIZIZ = c0gu1LIZIZ;
        }
        return AudioEffectManager.LIZIZ;
    }
}
