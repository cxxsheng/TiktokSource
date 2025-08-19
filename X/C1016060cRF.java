package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cRF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016060cRF {
    public boolean LIZ;

    public final void LIZ(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.LIZ = true;
        CrashlyticsWrapper.log(6, "ErrorHandler", desc);
    }
}
