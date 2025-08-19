package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597710NPq extends AbstractC597750NPu {
    public final int LIZLLL;
    public final long LJ;
    public final Long LJFF;

    @Override // X.AbstractC597700NPp
    public final Map<String, Object> LIZIZ() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("response_size", Integer.valueOf(this.LIZLLL)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C597710NPq(int i, long j, Long l, String uniqueId) {
        super("t_request_loadmore_end", uniqueId);
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.LIZLLL = i;
        this.LJ = j;
        this.LJFF = l;
    }
}
