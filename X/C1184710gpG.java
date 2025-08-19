package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamSignal;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gpG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184710gpG<RESPONSE_BODY> extends C1184720gpH<RESPONSE_BODY> {
    public final ChunkStreamSignal LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1184710gpG(RequestType requestType, ChunkStreamSignal signal, RESPONSE_BODY response_body, C1184690gpE extra) {
        super(requestType, response_body, extra, ResponseType.CHUNK_STREAM);
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LJ = signal;
    }
}
