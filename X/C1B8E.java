package X;

import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B8E, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B8E {
    public final C2Scene LIZ;
    public C0MET LIZIZ;
    public C2179271AAo LIZJ;
    public C569020MDh LIZLLL;
    public List<? extends C1B8J> LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public final C555770LkC LJIIIIZZ;
    public C2204121B8d LJIIIZ;

    public final void LIZ(Function1<? super C569020MDh, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        C569020MDh c569020MDh = new C569020MDh(null);
        builder.invoke(c569020MDh);
        this.LIZLLL = c569020MDh;
    }

    public final void LIZIZ(Function1<? super C1230020i0L, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        C1230020i0L c1230020i0L = new C1230020i0L();
        builder.invoke(c1230020i0L);
        this.LJ = c1230020i0L.LIZIZ;
    }

    public final void LIZLLL(Function1<? super C2204121B8d, Unit> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C2204121B8d c2204121B8d = new C2204121B8d(null);
        config.invoke(c2204121B8d);
        this.LJIIIZ = c2204121B8d;
    }

    public C1B8E(C2Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = new C0MET(0);
        this.LIZJ = new C2179271AAo(null, 0, false, false, 31);
        this.LIZLLL = new C569020MDh(null);
        this.LJ = new ArrayList();
        this.LJFF = true;
        this.LJIIIIZZ = new C555770LkC(false);
        this.LJIIIZ = new C2204121B8d(null);
    }

    public final void LIZJ(Function1<? super C1B8D, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        C1B8D c1b8d = new C1B8D(this.LIZ);
        builder.invoke(c1b8d);
        this.LIZIZ = new C0MET(c1b8d.LIZIZ, c1b8d.LIZJ, c1b8d.LIZLLL, c1b8d.LJ, (C0MEM) C489701oi.LIZIZ(c1b8d.LIZ.getValue(), C0MEM.class, "c2_refresh_recall_config", null));
    }
}
