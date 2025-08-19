package X;

import com.ss.android.ugc.aweme.shortvideo.performance.monitor.fps.AVFpsMonitor;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385751IKs {
    public final List<C1097050eXs> LIZ;
    public final List<C705910Rfm> LIZIZ;
    public final Map<String, Integer> LIZJ;
    public final List<C705910Rfm> LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final Map<String, C2385791IKw> LJI;
    public AVFpsMonitor LJII;

    public C2385751IKs() {
        this(null, 255);
    }

    public C2385751IKs(String str, int i) {
        ArrayList points;
        ArrayList params;
        LinkedHashMap counters;
        ArrayList errorInfo;
        str = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            points = new ArrayList();
        } else {
            points = null;
        }
        if ((i & 4) != 0) {
            params = new ArrayList();
        } else {
            params = null;
        }
        if ((i & 8) != 0) {
            counters = new LinkedHashMap();
        } else {
            counters = null;
        }
        if ((i & 16) != 0) {
            errorInfo = new ArrayList();
        } else {
            errorInfo = null;
        }
        LinkedHashMap successProbeInfo = (i & 128) != 0 ? new LinkedHashMap() : null;
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(counters, "counters");
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        Intrinsics.checkNotNullParameter(successProbeInfo, "successProbeInfo");
        this.LIZ = points;
        this.LIZIZ = params;
        this.LIZJ = counters;
        this.LIZLLL = errorInfo;
        this.LJ = false;
        this.LJFF = false;
        this.LJI = successProbeInfo;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        params.add(new C705910Rfm("ipm_interaction_id", string));
        if (str != null) {
            params.add(new C705910Rfm("ipm_enable_path_tag", str));
        }
    }
}
