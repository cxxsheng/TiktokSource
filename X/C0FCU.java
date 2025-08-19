package X;

import okio.BufferedSink;

/* renamed from: X.0FCU, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FCU extends AbstractC395670FWo {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ int LIZIZ;
    public final /* synthetic */ byte[] LIZJ;
    public final /* synthetic */ int LIZLLL;

    @Override // X.AbstractC395670FWo
    public final long LIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC395670FWo
    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // X.AbstractC395670FWo
    public final void LIZJ(BufferedSink bufferedSink) {
        if (bufferedSink != null) {
            bufferedSink.write(this.LIZJ, this.LIZLLL, this.LIZIZ);
        }
    }

    public C0FCU(int i, byte[] bArr, String str, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = bArr;
        this.LIZLLL = i2;
    }
}
