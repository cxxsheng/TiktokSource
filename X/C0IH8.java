package X;

import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: X.0IH8, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IH8 implements C0IGS {
    public final Response LIZ;
    public String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;

    @Override // X.C0IGS
    public final int b() {
        return this.LJ;
    }

    @Override // X.C0IGS
    public final int c() {
        return this.LIZLLL;
    }

    @Override // X.C0IGS
    public final int d() {
        return this.LIZJ;
    }

    @Override // X.C0IGS
    public final String a() {
        if (this.LIZIZ == null) {
            ResponseBody responseBodyBody = this.LIZ.body();
            if (responseBodyBody != null) {
                this.LIZIZ = responseBodyBody.string();
            }
            if (this.LIZIZ == null) {
                this.LIZIZ = "";
            }
        }
        return this.LIZIZ;
    }

    public final String toString() {
        return C0IH8.class.getSimpleName() + '@' + hashCode() + this.LIZIZ + this.LIZJ + this.LIZLLL + this.LJ;
    }

    public C0IH8(Response response, int i) {
        this.LIZ = response;
        this.LIZLLL = i;
        this.LIZJ = response.code();
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody != null) {
            this.LJ = (int) responseBodyBody.contentLength();
        } else {
            this.LJ = 0;
        }
    }
}
