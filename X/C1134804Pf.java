package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1134804Pf {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        int i = C1134704Pe.LIZ[liveMode.ordinal()];
        if (i != 1) {
            int i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                    }
                }
            }
            return i2;
        }
        return 1;
    }

    public static LiveMode LIZIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                return LiveMode.VIDEO;
            }
            if (num.intValue() == 2) {
                return LiveMode.AUDIO;
            }
            if (num.intValue() == 3) {
                return LiveMode.SCREEN_RECORD;
            }
            if (num.intValue() == 4) {
                return LiveMode.THIRD_PARTY;
            }
        }
        return LiveMode.VIDEO;
    }
}
