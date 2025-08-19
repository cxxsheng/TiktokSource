package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361721HQh {
    public static final /* synthetic */ int LJII = 0;
    public boolean LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;
    public C2361721HQh LJI;

    public final void LIZ() {
        Intrinsics.checkNotNullParameter(this, "event");
        synchronized (C2361901HQz.LIZ) {
            int i = C2361901HQz.LIZIZ;
            if (i < 10) {
                C2361901HQz.LIZIZ = i + 1;
                this.LJI = C2361901HQz.LIZJ;
                C2361901HQz.LIZJ = this;
            }
        }
    }
}
