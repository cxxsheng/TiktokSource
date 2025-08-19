package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fnb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321721Fnb {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final AbstractC395670FWo LIZLLL;
    public final C0GH9 LJ;

    public C2321721Fnb(String url, String method, Map<String, String> headers, AbstractC395670FWo abstractC395670FWo, C0GH9 reqContext) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(reqContext, "reqContext");
        this.LIZ = url;
        this.LIZIZ = method;
        this.LIZJ = headers;
        this.LIZLLL = abstractC395670FWo;
        this.LJ = reqContext;
    }
}
