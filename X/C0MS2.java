package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MS2, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MS2 {
    public final String LIZ;
    public final String LIZIZ;
    public final C1832810xga LIZJ;
    public boolean LIZLLL;

    public C0MS2(String source, String creationInfoScene) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(creationInfoScene, "creationInfoScene");
        this.LIZ = source;
        this.LIZIZ = creationInfoScene;
        this.LIZJ = new C1832810xga();
        this.LIZLLL = true;
    }

    public final void LIZ(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZJ.LJIILLIIL().LJI(key, value);
    }
}
