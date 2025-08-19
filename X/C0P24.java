package X;

import com.bytedance.live.livelink.kmp.impl.extend.ExtendContext;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P24, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P24 implements C0P4R {
    public final ExtendContext LIZ;
    public final C642650P2m LIZIZ;
    public final C642650P2m LIZJ;
    public final C0P2W LIZLLL;
    public final C0P2W LJ;
    public final C0P2U LJFF;
    public boolean LJI;
    public boolean LJII;
    public List<C642430P1q> LJIIIIZZ;

    @Override // X.C0P4R
    public final ExtendContext LIZJ() {
        return this.LIZ;
    }

    public C0P24(ExtendContext extendContext) {
        Intrinsics.checkNotNullParameter(extendContext, "extendContext");
        this.LIZ = extendContext;
        C642650P2m c642650P2m = new C642650P2m(0, 0, 0);
        this.LIZIZ = c642650P2m;
        this.LIZJ = new C642650P2m(0, 0, 0);
        C0P2W c0p2w = new C0P2W(new C642530P2a(0.0f, 0.0f, 0.0f), new C642530P2a(0.0f, 0.0f, 0.0f), new C642530P2a(0.0f, 0.0f, 0.0f));
        this.LIZLLL = c0p2w;
        this.LJ = new C0P2W(new C642530P2a(0.0f, 0.0f, 0.0f), new C642530P2a(0.0f, 0.0f, 0.0f), new C642530P2a(0.0f, 0.0f, 0.0f));
        this.LJFF = new C0P2U(c642650P2m, c0p2w);
        this.LJIIIIZZ = CollectionsKt__CollectionsKt.emptyList();
    }
}
