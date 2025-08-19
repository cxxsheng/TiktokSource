package X;

import android.content.Context;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D7R, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D7R {
    public static final C1D7R LIZ = new C1D7R();

    public static String LIZ(int i) {
        return i != 38 ? i != 40 ? i != 41 ? "" : "number_dot" : "yellow_dot" : "live";
    }

    public final void LIZJ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_follow_notice_extra", map, "com.ss.android.ugc.aweme.follow.util.RedPointMobHelper", "com.ss.android.ugc.aweme.follow.util.RedPointMobHelper", "mobRedPointEvent", "(Ljava/util/Map;)V", "0");
    }

    public final void LIZIZ(Context context, String msg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msg, "msg");
        CrashlyticsWrapper.log(3, "RedPointMobHelper", msg);
    }
}
