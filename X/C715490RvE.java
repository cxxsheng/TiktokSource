package X;

import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715490RvE {
    public static final boolean LIZ(ClipTrimDecoration clipTrimDecoration, long j) {
        Intrinsics.checkNotNullParameter(clipTrimDecoration, "<this>");
        if (j == clipTrimDecoration.getTrimDuration() && j == clipTrimDecoration.getPlayTimeInTrack().getSecond().longValue() - clipTrimDecoration.getPlayTimeInTrack().getFirst().longValue()) {
            return false;
        }
        return true;
    }
}
