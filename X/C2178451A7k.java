package X;

import com.squareup.okhttp.ResponseBody;
import okio.BufferedSource;

/* renamed from: X.1A7k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178451A7k extends ResponseBody {
    public final C1A7S a;
    public final BufferedSource b;

    @Override // com.squareup.okhttp.ResponseBody
    public final BufferedSource source() {
        return this.b;
    }

    @Override // com.squareup.okhttp.ResponseBody
    public final long contentLength() {
        return C1A7C.LIZ(this.a);
    }

    @Override // com.squareup.okhttp.ResponseBody
    public final C1250300iX3 contentType() {
        String strLIZ = this.a.LIZ("Content-Type");
        if (strLIZ != null) {
            return C1250300iX3.LIZ(strLIZ);
        }
        return null;
    }

    public C2178451A7k(C1A7S c1a7s, BufferedSource bufferedSource) {
        this.a = c1a7s;
        this.b = bufferedSource;
    }
}
