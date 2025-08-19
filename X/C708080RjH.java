package X;

import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RjH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708080RjH {
    public static final void LIZ(MvCreateVideoData mvCreateVideoData, Effect effect) {
        Intrinsics.checkNotNullParameter(mvCreateVideoData, "<this>");
        Intrinsics.checkNotNullParameter(effect, "effect");
        mvCreateVideoData.musicIds = effect.getMusic();
        mvCreateVideoData.mvResUnzipPath = effect.getUnzipPath();
        mvCreateVideoData.mvId = effect.getEffectId();
        boolean zLIZIZ = C708070RjG.LIZIZ(effect);
        mvCreateVideoData.isBeatMv = zLIZIZ;
        if (zLIZIZ) {
            mvCreateVideoData.beatMvInfo = C708070RjG.LIZ(effect);
        }
    }
}
