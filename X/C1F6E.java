package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1F6E, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F6E {
    public final String LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final JSONObject LIZLLL;
    public final JSONObject LJ;
    public final int LJFF;
    public final JSONObject LJI;
    public final JSONObject LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final Map<String, Object> LJIIJ;
    public final String LJIIJJI;

    public C1F6E(String eventName, JSONObject category, JSONObject metric, JSONObject extra, int i) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = "Annie";
        this.LIZIZ = eventName;
        this.LIZJ = category;
        this.LIZLLL = metric;
        this.LJ = extra;
        this.LJFF = i;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
    }
}
