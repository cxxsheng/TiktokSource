package X;

import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.vision.model.data.Status;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hAE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197710hAE<T> {
    public final T LIZ;
    public final Exception LIZIZ;
    public Status LIZJ;
    public final CommodityResultParam LIZLLL;

    public final void LIZ(Status status) {
        Intrinsics.checkNotNullParameter(status, "<set-?>");
        this.LIZJ = status;
    }

    public C1197710hAE(T t2, Exception exc, Status status, CommodityResultParam commodityResultParam) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = t2;
        this.LIZIZ = exc;
        this.LIZJ = status;
        this.LIZLLL = commodityResultParam;
    }
}
