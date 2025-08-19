package X;

import com.ss.android.ugc.aweme.metrics.CommonMetricsEvent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16LW, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16LW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(CommonMetricsEvent commonMetricsEvent, List list) {
        Intrinsics.checkNotNullParameter(commonMetricsEvent, "<this>");
        if (list != null && !list.isEmpty()) {
            commonMetricsEvent.LIZ(new C032N(list));
        }
    }
}
