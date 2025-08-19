package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gpH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1184720gpH<RESPONSE_BODY> {
    public final RequestType LIZ;
    public final RESPONSE_BODY LIZIZ;
    public final C1184690gpE LIZJ;
    public final ResponseType LIZLLL;

    public /* synthetic */ C1184720gpH(RequestType requestType, Object obj, C1184690gpE c1184690gpE) {
        this(requestType, obj, c1184690gpE, ResponseType.COMMON);
    }

    public C1184720gpH(RequestType requestType, RESPONSE_BODY response_body, C1184690gpE extra, ResponseType responseType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        this.LIZ = requestType;
        this.LIZIZ = response_body;
        this.LIZJ = extra;
        this.LIZLLL = responseType;
    }
}
