package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IKu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385771IKu {
    public static final /* synthetic */ int LIZLLL = 0;
    public final Map<String, Long> LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, Long> LIZJ;

    static {
        new C2385781IKv();
    }

    public C2385771IKu(Map<String, Long> stepTimeInfo, Map<String, String> pathEndPoint, Map<String, Long> pointTimeInfo) {
        Intrinsics.checkNotNullParameter(stepTimeInfo, "stepTimeInfo");
        Intrinsics.checkNotNullParameter(pathEndPoint, "pathEndPoint");
        Intrinsics.checkNotNullParameter(pointTimeInfo, "pointTimeInfo");
        this.LIZ = stepTimeInfo;
        this.LIZIZ = pathEndPoint;
        this.LIZJ = pointTimeInfo;
    }
}
