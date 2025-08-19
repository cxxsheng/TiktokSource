package X;

import com.ss.android.ugc.aweme.ad.feed.detailfeed.ui.TimerController;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Om, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21574119Om {
    public static TimerController.STRATEGY LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual(name, "forceProgress")) {
            return TimerController.STRATEGY.FORCE_PROGRESS;
        }
        if (Intrinsics.areEqual(name, "forcePause")) {
            return TimerController.STRATEGY.FORCE_PAUSE;
        }
        return TimerController.STRATEGY.DEFAULT;
    }
}
