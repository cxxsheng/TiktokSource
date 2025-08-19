package X;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1He4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366771He4 extends AbstractC2367241Hep<C2219731BnU, Path> {
    @Override // X.InterfaceC2367231Heo
    public final AbstractC2367101Heb<C2219731BnU, Path> LIZ() {
        final List<C2367131Hee<V>> list = this.LIZ;
        return new AbstractC2367101Heb<C2219731BnU, Path>(list) { // from class: X.1He2
            public final C2219731BnU LJI = new C2219731BnU();
            public final Path LJII = new Path();

            @Override // X.AbstractC2367101Heb
            public final Path LJFF(C2367131Hee<C2219731BnU> c2367131Hee, float f) {
                boolean z;
                C2219731BnU c2219731BnU = c2367131Hee.LIZIZ;
                C2219731BnU c2219731BnU2 = c2367131Hee.LIZJ;
                C2219731BnU c2219731BnU3 = this.LJI;
                if (c2219731BnU3.LIZIZ == null) {
                    c2219731BnU3.LIZIZ = new PointF();
                }
                if (!c2219731BnU.LIZJ && !c2219731BnU2.LIZJ) {
                    z = false;
                } else {
                    z = true;
                }
                c2219731BnU3.LIZJ = z;
                if (((ArrayList) c2219731BnU.LIZ).size() != ((ArrayList) c2219731BnU2.LIZ).size()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Curves must have the same number of control points. Shape 1: ");
                    sb.append(((ArrayList) c2219731BnU.LIZ).size());
                    sb.append("\tShape 2: ");
                    sb.append(((ArrayList) c2219731BnU2.LIZ).size());
                    C1900160zRD.LIZIZ(StringBuilderCache.release(sb));
                }
                if (((ArrayList) c2219731BnU3.LIZ).isEmpty()) {
                    int iMin = Math.min(((ArrayList) c2219731BnU.LIZ).size(), ((ArrayList) c2219731BnU2.LIZ).size());
                    for (int i = 0; i < iMin; i++) {
                        ((ArrayList) c2219731BnU3.LIZ).add(new C2366761He3());
                    }
                }
                PointF pointF = c2219731BnU.LIZIZ;
                PointF pointF2 = c2219731BnU2.LIZIZ;
                float f2 = pointF.x;
                float f3 = f2 + ((pointF2.x - f2) * f);
                float f4 = pointF.y;
                float f5 = f4 + ((pointF2.y - f4) * f);
                if (c2219731BnU3.LIZIZ == null) {
                    c2219731BnU3.LIZIZ = new PointF();
                }
                c2219731BnU3.LIZIZ.set(f3, f5);
                for (int size = ((ArrayList) c2219731BnU3.LIZ).size() - 1; size >= 0; size--) {
                    C2366761He3 c2366761He3 = (C2366761He3) ((ArrayList) c2219731BnU.LIZ).get(size);
                    C2366761He3 c2366761He32 = (C2366761He3) ((ArrayList) c2219731BnU2.LIZ).get(size);
                    PointF pointF3 = c2366761He3.LIZ;
                    PointF pointF4 = c2366761He3.LIZIZ;
                    PointF pointF5 = c2366761He3.LIZJ;
                    PointF pointF6 = c2366761He32.LIZ;
                    PointF pointF7 = c2366761He32.LIZIZ;
                    PointF pointF8 = c2366761He32.LIZJ;
                    C2366761He3 c2366761He33 = (C2366761He3) ((ArrayList) c2219731BnU3.LIZ).get(size);
                    float f6 = pointF3.x;
                    float f7 = f6 + ((pointF6.x - f6) * f);
                    float f8 = pointF3.y;
                    c2366761He33.LIZ.set(f7, f8 + ((pointF6.y - f8) * f));
                    C2366761He3 c2366761He34 = (C2366761He3) ((ArrayList) c2219731BnU3.LIZ).get(size);
                    float f9 = pointF4.x;
                    float f10 = f9 + ((pointF7.x - f9) * f);
                    float f11 = pointF4.y;
                    c2366761He34.LIZIZ.set(f10, f11 + ((pointF7.y - f11) * f));
                    C2366761He3 c2366761He35 = (C2366761He3) ((ArrayList) c2219731BnU3.LIZ).get(size);
                    float f12 = pointF5.x;
                    float f13 = f12 + ((pointF8.x - f12) * f);
                    float f14 = pointF5.y;
                    c2366761He35.LIZJ.set(f13, f14 + ((pointF8.y - f14) * f));
                }
                C2219731BnU c2219731BnU4 = this.LJI;
                Path path = this.LJII;
                path.reset();
                PointF pointF9 = c2219731BnU4.LIZIZ;
                path.moveTo(pointF9.x, pointF9.y);
                float f15 = pointF9.x;
                float f16 = pointF9.y;
                Object[] objArr = new AbstractC2366511Hde<PointF>() { // from class: X.1Hdd
                    @Override // X.AbstractC2366511Hde
                    public final Object[] LIZ() {
                        return new PointF[3];
                    }
                }.LIZ;
                Object obj = objArr[0];
                if (obj != null) {
                    objArr[0] = null;
                } else {
                    obj = objArr[1];
                    if (obj != null) {
                        objArr[1] = null;
                    } else {
                        obj = objArr[2];
                        if (obj != null) {
                            objArr[2] = null;
                        } else {
                            obj = null;
                        }
                    }
                }
                PointF pointF10 = (PointF) obj;
                if (pointF10 == null) {
                    pointF10 = new PointF(f15, f16);
                } else {
                    pointF10.x = f15;
                    pointF10.y = f16;
                }
                for (int i2 = 0; i2 < ((ArrayList) c2219731BnU4.LIZ).size(); i2++) {
                    C2366761He3 c2366761He36 = (C2366761He3) ((ArrayList) c2219731BnU4.LIZ).get(i2);
                    PointF pointF11 = c2366761He36.LIZ;
                    PointF pointF12 = c2366761He36.LIZIZ;
                    PointF pointF13 = c2366761He36.LIZJ;
                    if (pointF11.equals(pointF10) && pointF12.equals(pointF13)) {
                        path.lineTo(pointF13.x, pointF13.y);
                    } else {
                        path.cubicTo(pointF11.x, pointF11.y, pointF12.x, pointF12.y, pointF13.x, pointF13.y);
                    }
                    pointF10.set(pointF13.x, pointF13.y);
                }
                Object[] objArr2 = new AbstractC2366511Hde<PointF>() { // from class: X.1Hdd
                    @Override // X.AbstractC2366511Hde
                    public final Object[] LIZ() {
                        return new PointF[3];
                    }
                }.LIZ;
                if (objArr2[0] == null) {
                    objArr2[0] = pointF10;
                } else if (objArr2[1] == null) {
                    objArr2[1] = pointF10;
                } else if (objArr2[2] == null) {
                    objArr2[2] = pointF10;
                }
                if (c2219731BnU4.LIZJ) {
                    path.close();
                }
                return this.LJII;
            }
        };
    }

    public C2366771He4(List<C2367131Hee<C2219731BnU>> list) {
        super((List) list);
    }
}
