package X;

import org.json.JSONObject;

/* renamed from: X.1GY9, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GY9 extends AbstractC2338401GYp {
    public String LIZ;
    public final C2338031GXe LIZIZ;
    public final C1GYK LIZJ;
    public final C1549030qIs LIZLLL;
    public final C1549040qIt LJ;

    @Override // X.C1GY6
    public final JSONObject getJsBase() {
        return null;
    }

    @Override // X.C1GY6
    public final JSONObject getJsInfo() {
        return null;
    }

    @Override // X.C1GY6
    public final String getBiz() {
        return this.LIZ;
    }

    @Override // X.C1GY6
    public final C1549030qIs getContainerBase() {
        return this.LIZLLL;
    }

    @Override // X.C1GY6
    public final InterfaceC2338381GYn getContainerInfo() {
        return this.LJ;
    }

    @Override // X.C1GY6
    public final InterfaceC2338381GYn getNativeBase() {
        return this.LIZIZ;
    }

    @Override // X.C1GY6
    public final C1GYK getNativeInfo() {
        return this.LIZJ;
    }

    @Override // X.C1GY6
    public final String getContainerType() {
        return this.LIZIZ.LIZJ;
    }

    @Override // X.C1GY6
    public final String getEventType() {
        C1GYK c1gyk = this.LIZJ;
        if (c1gyk != null) {
            return c1gyk.LIZ;
        }
        return "";
    }

    public C1GY9(C2338031GXe c2338031GXe, C1GYK c1gyk, C1549030qIs c1549030qIs, C1549040qIt c1549040qIt) {
        this.LIZIZ = c2338031GXe;
        this.LIZJ = c1gyk;
        this.LIZLLL = c1549030qIs;
        this.LJ = c1549040qIt;
    }
}
