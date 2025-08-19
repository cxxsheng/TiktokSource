package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.VideoQuality;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AvD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199041AvD {
    public static final Quality LIZ(VideoQuality videoQuality) {
        Intrinsics.checkNotNullParameter(videoQuality, "<this>");
        int i = C2199031AvC.LIZ[videoQuality.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            return Quality.MEDIUM;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return Quality.HIGHER;
                }
                return Quality.HIGHERER;
            }
            return Quality.HIGHEST;
        }
        return Quality.ORIGINAL;
    }
}
