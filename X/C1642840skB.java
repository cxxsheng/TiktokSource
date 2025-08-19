package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0skB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642840skB {
    public final C1642910skI LIZ;
    public final JSONObject LIZIZ;
    public final JSONObject LIZJ;
    public final JSONObject LIZLLL;

    public C1642840skB(C1642910skI metaBuilder, JSONObject category, JSONObject metric, JSONObject extra) {
        Intrinsics.checkNotNullParameter(metaBuilder, "metaBuilder");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = metaBuilder;
        this.LIZIZ = category;
        this.LIZJ = metric;
        this.LIZLLL = extra;
    }
}
