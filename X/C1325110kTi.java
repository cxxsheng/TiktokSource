package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1325110kTi {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public C1325110kTi() {
        this(null, false, 15);
    }

    public /* synthetic */ C1325110kTi(String str, boolean z, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? true : z, 0, 0);
    }

    public C1325110kTi(String cutSameSdkVersion, boolean z, int i, int i2) {
        Intrinsics.checkNotNullParameter(cutSameSdkVersion, "cutSameSdkVersion");
        this.LIZ = cutSameSdkVersion;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
