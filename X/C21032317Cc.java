package X;

import android.content.res.Configuration;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Cc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21032317Cc {
    public static final C0QFA LIZ(Configuration configuration) {
        boolean z;
        Intrinsics.checkNotNullParameter(configuration, "<this>");
        int i = configuration.orientation;
        boolean z2 = true;
        if (i != -1 ? !OrientationUtils.LJIILIIL(i) : !OrientationUtils.LJIIL()) {
            z = true;
        } else {
            z = false;
        }
        if (!FoldScreenUtils.LJFF() || FoldScreenUtils.LIZJ(configuration) != 0) {
            z2 = false;
        }
        return new C0QFA(z, z2);
    }
}
