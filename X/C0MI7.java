package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MI7, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MI7 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        CrashlyticsWrapper.log(4, "ProfileVisitorLogger", msg);
    }
}
