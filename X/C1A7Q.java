package X;

import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import java.util.Date;

/* renamed from: X.1A7Q, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A7Q {
    public final Date LIZ;
    public final String LIZIZ;
    public final Date LIZJ;
    public final String LIZLLL;
    public final Date LJ;
    public final long LJFF;
    public final long LJI;
    public final String LJII;
    public final int LJIIIIZZ;

    public C1A7Q(long j, Request request, Response response) {
        this.LJIIIIZZ = -1;
        if (response != null) {
            C1A7S c1a7sHeaders = response.headers();
            int length = c1a7sHeaders.LIZ.length / 2;
            for (int i = 0; i < length; i++) {
                String strLIZIZ = c1a7sHeaders.LIZIZ(i);
                String strLIZLLL = c1a7sHeaders.LIZLLL(i);
                if ("Date".equalsIgnoreCase(strLIZIZ)) {
                    this.LIZ = C1280740jK9.LIZ(strLIZLLL);
                    this.LIZIZ = strLIZLLL;
                } else if ("Expires".equalsIgnoreCase(strLIZIZ)) {
                    this.LJ = C1280740jK9.LIZ(strLIZLLL);
                } else if ("Last-Modified".equalsIgnoreCase(strLIZIZ)) {
                    this.LIZJ = C1280740jK9.LIZ(strLIZLLL);
                    this.LIZLLL = strLIZLLL;
                } else if ("ETag".equalsIgnoreCase(strLIZIZ)) {
                    this.LJII = strLIZLLL;
                } else if ("Age".equalsIgnoreCase(strLIZIZ)) {
                    this.LJIIIIZZ = C2178481A7n.LIZ(strLIZLLL, -1);
                } else if (C1A7C.LIZIZ.equalsIgnoreCase(strLIZIZ)) {
                    this.LJFF = Long.parseLong(strLIZLLL);
                } else if (C1A7C.LIZJ.equalsIgnoreCase(strLIZIZ)) {
                    this.LJI = Long.parseLong(strLIZLLL);
                }
            }
        }
    }
}
