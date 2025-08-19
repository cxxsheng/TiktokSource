package X;

import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dzr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361640Dzr {
    public final String LIZ;
    public final DownLinkDataResponse LIZIZ;

    public C361640Dzr(String sessionId, DownLinkDataResponse response) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ = sessionId;
        this.LIZIZ = response;
    }
}
