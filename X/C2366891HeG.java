package X;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.L;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1HeG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366891HeG extends AbstractC2367251Heq<C2219721BnT, Path> {
    @Override // X.InterfaceC2367221Hen
    public final AbstractC2367111Hec<C2219721BnT, Path> LIZ() {
        final List<C2367121Hed<V>> list = this.LIZ;
        return new AbstractC2367111Hec<C2219721BnT, Path>(list) { // from class: X.1HeF
            public final C2219721BnT LJIIJ = new C2219721BnT();
            public final Path LJIIJJI = new Path();

            @Override // X.AbstractC2367111Hec
            public final Path LJII(C2367121Hed<C2219721BnT> c2367121Hed, float f) {
                boolean z;
                PointF pointF;
                C2219721BnT c2219721BnT = c2367121Hed.LIZIZ;
                C2219721BnT c2219721BnT2 = c2367121Hed.LIZJ;
                C2219721BnT c2219721BnT3 = this.LJIIJ;
                if (c2219721BnT3.LIZIZ == null) {
                    c2219721BnT3.LIZIZ = new PointF();
                }
                if (!c2219721BnT.LIZJ && !c2219721BnT2.LIZJ) {
                    z = false;
                } else {
                    z = true;
                }
                c2219721BnT3.LIZJ = z;
                if (((ArrayList) c2219721BnT.LIZ).size() != ((ArrayList) c2219721BnT2.LIZ).size()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Curves must have the same number of control points. Shape 1: ");
                    sb.append(((ArrayList) c2219721BnT.LIZ).size());
                    sb.append("\tShape 2: ");
                    sb.append(((ArrayList) c2219721BnT2.LIZ).size());
                    L.warn(StringBuilderCache.release(sb));
                }
                if (((ArrayList) c2219721BnT3.LIZ).isEmpty()) {
                    int iMin = Math.min(((ArrayList) c2219721BnT.LIZ).size(), ((ArrayList) c2219721BnT2.LIZ).size());
                    for (int i = 0; i < iMin; i++) {
                        ((ArrayList) c2219721BnT3.LIZ).add(new C2366941HeL());
                    }
                }
                PointF pointF2 = c2219721BnT.LIZIZ;
                PointF pointF3 = c2219721BnT2.LIZIZ;
                float f2 = pointF2.x;
                float f3 = f2 + ((pointF3.x - f2) * f);
                float f4 = pointF2.y;
                float f5 = f4 + ((pointF3.y - f4) * f);
                if (c2219721BnT3.LIZIZ == null) {
                    c2219721BnT3.LIZIZ = new PointF();
                }
                c2219721BnT3.LIZIZ.set(f3, f5);
                for (int size = ((ArrayList) c2219721BnT3.LIZ).size() - 1; size >= 0; size--) {
                    C2366941HeL c2366941HeL = (C2366941HeL) ((ArrayList) c2219721BnT.LIZ).get(size);
                    C2366941HeL c2366941HeL2 = (C2366941HeL) ((ArrayList) c2219721BnT2.LIZ).get(size);
                    PointF pointF4 = c2366941HeL.LIZ;
                    PointF pointF5 = c2366941HeL.LIZIZ;
                    PointF pointF6 = c2366941HeL.LIZJ;
                    PointF pointF7 = c2366941HeL2.LIZ;
                    PointF pointF8 = c2366941HeL2.LIZIZ;
                    PointF pointF9 = c2366941HeL2.LIZJ;
                    C2366941HeL c2366941HeL3 = (C2366941HeL) ((ArrayList) c2219721BnT3.LIZ).get(size);
                    float f6 = pointF4.x;
                    float f7 = f6 + ((pointF7.x - f6) * f);
                    float f8 = pointF4.y;
                    c2366941HeL3.LIZ.set(f7, f8 + ((pointF7.y - f8) * f));
                    C2366941HeL c2366941HeL4 = (C2366941HeL) ((ArrayList) c2219721BnT3.LIZ).get(size);
                    float f9 = pointF5.x;
                    float f10 = f9 + ((pointF8.x - f9) * f);
                    float f11 = pointF5.y;
                    c2366941HeL4.LIZIZ.set(f10, f11 + ((pointF8.y - f11) * f));
                    C2366941HeL c2366941HeL5 = (C2366941HeL) ((ArrayList) c2219721BnT3.LIZ).get(size);
                    float f12 = pointF6.x;
                    float f13 = f12 + ((pointF9.x - f12) * f);
                    float f14 = pointF6.y;
                    c2366941HeL5.LIZJ.set(f13, f14 + ((pointF9.y - f14) * f));
                }
                C2219721BnT c2219721BnT4 = this.LJIIJ;
                Path path = this.LJIIJJI;
                path.reset();
                PointF pointF10 = c2219721BnT4.LIZIZ;
                path.moveTo(pointF10.x, pointF10.y);
                if (C2368421Hgj.LIZJ.LIZ) {
                    pointF = C2366561Hdj.LIZ.get();
                    pointF.set(pointF10.x, pointF10.y);
                } else {
                    pointF = new PointF(pointF10.x, pointF10.y);
                }
                for (int i2 = 0; i2 < ((ArrayList) c2219721BnT4.LIZ).size(); i2++) {
                    C2366941HeL c2366941HeL6 = (C2366941HeL) ((ArrayList) c2219721BnT4.LIZ).get(i2);
                    PointF pointF11 = c2366941HeL6.LIZ;
                    PointF pointF12 = c2366941HeL6.LIZIZ;
                    PointF pointF13 = c2366941HeL6.LIZJ;
                    if (pointF11.equals(pointF) && pointF12.equals(pointF13)) {
                        path.lineTo(pointF13.x, pointF13.y);
                    } else {
                        path.cubicTo(pointF11.x, pointF11.y, pointF12.x, pointF12.y, pointF13.x, pointF13.y);
                    }
                    pointF.set(pointF13.x, pointF13.y);
                }
                if (c2219721BnT4.LIZJ) {
                    path.close();
                }
                return this.LJIIJJI;
            }
        };
    }

    public C2366891HeG(List<C2367121Hed<C2219721BnT>> list) {
        super((List) list);
    }
}
