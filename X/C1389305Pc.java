package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Pc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1389305Pc {
    public final String LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;

    public C1389305Pc() {
        this("", false);
    }

    public C1389305Pc(String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = z;
        this.LIZJ = System.currentTimeMillis();
    }
}
