package X;

import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dzx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361700Dzx {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final DownLinkDataResponse LIZLLL;

    public C361700Dzx(String uid, String schema, long j, DownLinkDataResponse downLinkDataResponse) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = uid;
        this.LIZIZ = schema;
        this.LIZJ = j;
        this.LIZLLL = downLinkDataResponse;
    }
}
