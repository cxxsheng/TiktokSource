package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Iqc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400031Iqc {
    public final String LIZ;
    public final C1GTG LIZIZ;
    public final String LIZJ;
    public final C2400041Iqd LIZLLL;
    public final C2400051Iqe LJ;

    public final C2400041Iqd LIZ() {
        return this.LIZLLL;
    }

    public final C1GTG LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final C2400051Iqe LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Iqd] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1Iqe] */
    public C2400031Iqc(String mServiceName, C1GTG mContext) {
        Intrinsics.checkNotNullParameter(mServiceName, "mServiceName");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.LIZ = mServiceName;
        this.LIZIZ = mContext;
        this.LIZJ = "ProxyInvoker";
        this.LIZLLL = new Object() { // from class: X.1Iqd
        };
        this.LJ = new Object() { // from class: X.1Iqe
        };
    }
}
