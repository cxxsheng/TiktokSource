package X;

import com.bytedance.kmp.network.Header;
import com.bytedance.kmp.network.NetError;
import com.bytedance.kmp.network.Protocol;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321751Fne {
    public final C2321721Fnb LIZ;
    public final Protocol LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final List<Header> LJ;
    public final C1GFP LJFF;
    public final NetError LJI;
    public final C2321761Fnf<C2321731Fnc> LJII;

    public C2321751Fne(C2321721Fnb request, Protocol protocol, String message, int i, List<Header> headers, C1GFP c1gfp, NetError netError, C2321731Fnc c2321731Fnc) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.LIZ = request;
        this.LIZIZ = protocol;
        this.LIZJ = message;
        this.LIZLLL = i;
        this.LJ = headers;
        this.LJFF = c1gfp;
        this.LJI = netError;
        C2321781Fnh trace = C2321781Fnh.LIZ;
        Intrinsics.checkNotNullParameter(trace, "trace");
        this.LJII = new C2321761Fnf<>(c2321731Fnc, trace);
    }
}
