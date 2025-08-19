package X;

import com.bytedance.android.shopping.store.hybridproduct.dto.Position;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gnn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2347321Gnn {
    public static C2347341Gnp LIZ(C2347331Gno dto) {
        Position position;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C2347341Gnp c2347341Gnp = new C2347341Gnp();
        c2347341Gnp.a = dto.LIZJ();
        c2347341Gnp.b = dto.LJIIIZ();
        c2347341Gnp.c = dto.LJIIJ();
        c2347341Gnp.d = dto.LIZIZ();
        c2347341Gnp.e = dto.LIZLLL();
        C0ULL c0ull = Position.Companion;
        Integer numLJFF = dto.LJFF();
        c0ull.getClass();
        if (numLJFF == null || numLJFF.intValue() == 1) {
            position = Position.LEFT;
        } else if (numLJFF.intValue() == 2) {
            position = Position.RIGHT;
        } else if (numLJFF.intValue() == 3) {
            position = Position.TOP;
        } else if (numLJFF.intValue() == 4) {
            position = Position.BOTTOM;
        } else {
            position = Position.LEFT;
        }
        c2347341Gnp.f = position;
        c2347341Gnp.g = dto.LJ();
        c2347341Gnp.k = dto.LIZ();
        if (c2347341Gnp.f == Position.BOTTOM) {
            c2347341Gnp.h = dto.LJI();
            c2347341Gnp.j = dto.LJIIIIZZ();
            c2347341Gnp.i = dto.LJII();
        }
        return c2347341Gnp;
    }
}
