package X;

import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tvr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766840Tvr {
    public static PreviewFrameConfig LIZ(int i, float f, int i2, Pair pair, PreviewFrameConfig.TaskFrom taskFrom, boolean z, int i3) {
        float f2 = f;
        boolean z2 = z;
        Pair pair2 = pair;
        int i4 = i2;
        if ((i3 & 4) != 0) {
            i4 = 0;
        }
        if ((i3 & 8) != 0) {
            pair2 = null;
        }
        if ((i3 & 32) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(taskFrom, "taskFrom");
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        return new PreviewFrameConfig(f2, i4, i, pair2, taskFrom, z2);
    }
}
