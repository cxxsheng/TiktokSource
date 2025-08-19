package X;

import com.bytedance.im.core.model.metrics.DbMetricStatics;
import com.bytedance.im.core.model.metrics.NetworkMetricStatics;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14rw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20441314rw {
    public final NetworkMetricStatics LIZ;
    public final DbMetricStatics LIZIZ;

    public C20441314rw(NetworkMetricStatics net2, DbMetricStatics db) {
        Intrinsics.checkNotNullParameter(net2, "net");
        Intrinsics.checkNotNullParameter(db, "db");
        this.LIZ = net2;
        this.LIZIZ = db;
    }
}
