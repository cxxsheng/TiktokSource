package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T26, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T26 {
    public final String LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public boolean LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C0T26() {
        this((String) null, 0, (boolean) (0 == true ? 1 : 0), 15);
    }

    public C0T26(String text, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0T26(String str, int i, boolean z, int i2) {
        str = (i2 & 1) != 0 ? "" : str;
        this(str, (i2 & 2) != 0 ? str.length() : i, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0);
    }
}
