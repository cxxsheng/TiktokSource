package X;

import android.content.Context;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PXH, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PXH implements C0PWO {
    public Long LIZ;
    public InterfaceC639450Ovs LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public HashMap<Integer, Integer> LJ;

    @Override // X.C0PXQ
    public final C0PXH LIZIZ(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LJ = map;
        return this;
    }

    @Override // X.C0PXQ
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final C0PXZ LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0PXZ c0pxz = new C0PXZ(this.LIZ, context, this.LJ, this.LIZIZ);
        c0pxz.f1953m = this.LIZJ;
        c0pxz.n = this.LIZLLL;
        return c0pxz;
    }
}
