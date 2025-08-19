package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835710Wje {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        CrashlyticsWrapper.log(4, "nearby-DOP", msg);
    }
}
