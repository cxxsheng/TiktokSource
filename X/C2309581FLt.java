package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309581FLt {
    public final String LIZ;
    public final InterfaceC2309501FLl LIZIZ;
    public InterfaceC964000b5H LIZJ;
    public List<? extends C1FME> LIZLLL;

    public final C2309591FLu LIZ() {
        C2309591FLu c2309591FLu = new C2309591FLu();
        c2309591FLu.LIZ = this.LIZ;
        c2309591FLu.LIZIZ = this.LIZIZ;
        c2309591FLu.LIZJ = this.LIZJ;
        c2309591FLu.LIZLLL = this.LIZLLL;
        return c2309591FLu;
    }

    public C2309581FLt(String sceneId, InterfaceC2309501FLl errorChecker) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(errorChecker, "errorChecker");
        this.LIZ = sceneId;
        this.LIZIZ = errorChecker;
    }
}
