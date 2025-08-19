package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.191W, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C191W {
    public final C146D LIZ;

    public C191W(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
    }

    public final void LIZ(C191Z c191z) {
        C191Y c191yLIZ = C1569790qqM.LIZ(this.LIZ.getFragment());
        if (c191yLIZ != null && !c191yLIZ.g) {
            C191X c191x = c191yLIZ.e;
            int i = c191yLIZ.c;
            if (c191yLIZ.Yk1() && C191S.LIZLLL(c191x, i, c191z)) {
                c191yLIZ.g = true;
            }
        }
    }
}
