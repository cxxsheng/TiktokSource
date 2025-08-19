package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ljw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555610Ljw {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ(int i, int i2, Aweme info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (C21629519e6.LJJJIL(info)) {
            if (i > i2) {
                return 1.3333334f;
            }
            if (i < i2) {
                return 0.75f;
            }
            return 1.0f;
        }
        if (i > i2) {
            return 1.3333334f;
        }
        return 0.75f;
    }
}
