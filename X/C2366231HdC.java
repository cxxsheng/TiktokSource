package X;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.lottie.LottieDrawable;
import com.bytedance.lottie.model.content.PolystarShape;
import com.bytedance.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1HdC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366231HdC implements InterfaceC2366351HdO, InterfaceC2366281HdH, InterfaceC2366311HdK {
    public final Path LIZ = new Path();
    public final String LIZIZ;
    public final LottieDrawable LIZJ;
    public final PolystarShape.Type LIZLLL;
    public final C2366831HeA LJ;
    public final AbstractC2367101Heb<?, PointF> LJFF;
    public final C2366831HeA LJI;
    public final C2366831HeA LJII;
    public final C2366831HeA LJIIIIZZ;
    public final C2366831HeA LJIIIZ;
    public final C2366831HeA LJIIJ;
    public C2366271HdG LJIIJJI;
    public boolean LJIIL;

    @Override // X.InterfaceC2366391HdS
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2366281HdH
    public final void onValueChanged() {
        this.LJIIL = false;
        this.LIZJ.invalidateSelf();
    }

    @Override // X.InterfaceC2366351HdO
    public final Path getPath() {
        float fFloatValue;
        float fFloatValue2;
        float fCos;
        float fSin;
        double d;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        if (this.LJIIL) {
            return this.LIZ;
        }
        this.LIZ.reset();
        int i = C2366221HdB.LIZ[this.LIZLLL.ordinal()];
        double dFloatValue = 0.0d;
        if (i != 1) {
            if (i == 2) {
                int iFloor = (int) Math.floor(this.LJ.LJ().floatValue());
                C2366831HeA c2366831HeA = this.LJI;
                if (c2366831HeA != null) {
                    dFloatValue = c2366831HeA.LJ().floatValue();
                }
                double radians = Math.toRadians(dFloatValue - 90.0d);
                double d2 = iFloor;
                float fFloatValue3 = this.LJIIJ.LJ().floatValue() / 100.0f;
                float fFloatValue4 = this.LJIIIIZZ.LJ().floatValue();
                double d3 = fFloatValue4;
                float fCos2 = (float) (Math.cos(radians) * d3);
                float fSin2 = (float) (Math.sin(radians) * d3);
                this.LIZ.moveTo(fCos2, fSin2);
                double d4 = (float) (6.283185307179586d / d2);
                double d5 = radians + d4;
                double dCeil = Math.ceil(d2);
                int i2 = 0;
                while (i2 < dCeil) {
                    float fCos3 = (float) (Math.cos(d5) * d3);
                    float fSin3 = (float) (Math.sin(d5) * d3);
                    if (fFloatValue3 != 0.0f) {
                        double dAtan2 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                        float fCos4 = (float) Math.cos(dAtan2);
                        float fSin4 = (float) Math.sin(dAtan2);
                        double dAtan22 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                        float f8 = fFloatValue4 * fFloatValue3 * 0.25f;
                        this.LIZ.cubicTo(fCos2 - (fCos4 * f8), fSin2 - (fSin4 * f8), fCos3 + (((float) Math.cos(dAtan22)) * f8), fSin3 + (f8 * ((float) Math.sin(dAtan22))), fCos3, fSin3);
                    } else {
                        this.LIZ.lineTo(fCos3, fSin3);
                    }
                    d5 += d4;
                    i2++;
                    fCos2 = fCos3;
                    fSin2 = fSin3;
                }
                PointF pointFLJ = this.LJFF.LJ();
                this.LIZ.offset(pointFLJ.x, pointFLJ.y);
                this.LIZ.close();
            }
        } else {
            float fFloatValue5 = this.LJ.LJ().floatValue();
            C2366831HeA c2366831HeA2 = this.LJI;
            if (c2366831HeA2 != null) {
                dFloatValue = c2366831HeA2.LJ().floatValue();
            }
            double radians2 = Math.toRadians(dFloatValue - 90.0d);
            double d6 = fFloatValue5;
            float f9 = (float) (6.283185307179586d / d6);
            float f10 = f9 / 2.0f;
            float f11 = fFloatValue5 - ((int) fFloatValue5);
            if (f11 != 0.0f) {
                radians2 += (1.0f - f11) * f10;
            }
            float fFloatValue6 = this.LJIIIIZZ.LJ().floatValue();
            float fFloatValue7 = this.LJII.LJ().floatValue();
            C2366831HeA c2366831HeA3 = this.LJIIIZ;
            if (c2366831HeA3 != null) {
                fFloatValue = c2366831HeA3.LJ().floatValue() / 100.0f;
            } else {
                fFloatValue = 0.0f;
            }
            C2366831HeA c2366831HeA4 = this.LJIIJ;
            if (c2366831HeA4 != null) {
                fFloatValue2 = c2366831HeA4.LJ().floatValue() / 100.0f;
            } else {
                fFloatValue2 = 0.0f;
            }
            if (f11 != 0.0f) {
                f = ((fFloatValue6 - fFloatValue7) * f11) + fFloatValue7;
                double d7 = f;
                fCos = (float) (d7 * Math.cos(radians2));
                fSin = (float) (d7 * Math.sin(radians2));
                this.LIZ.moveTo(fCos, fSin);
                d = radians2 + ((f9 * f11) / 2.0f);
            } else {
                double d8 = fFloatValue6;
                fCos = (float) (Math.cos(radians2) * d8);
                fSin = (float) (d8 * Math.sin(radians2));
                this.LIZ.moveTo(fCos, fSin);
                d = radians2 + f10;
                f = 0.0f;
            }
            double dCeil2 = Math.ceil(d6) * 2.0d;
            boolean z = false;
            int i3 = 0;
            while (true) {
                double d9 = i3;
                if (d9 >= dCeil2) {
                    break;
                }
                if (z) {
                    f2 = fFloatValue6;
                } else {
                    f2 = fFloatValue7;
                }
                if (f != 0.0f && d9 == dCeil2 - 2.0d) {
                    f3 = (f9 * f11) / 2.0f;
                } else {
                    f3 = f10;
                }
                if (f != 0.0f && d9 == dCeil2 - 1.0d) {
                    f2 = f;
                }
                double d10 = f2;
                float fCos5 = (float) (d10 * Math.cos(d));
                float fSin5 = (float) (d10 * Math.sin(d));
                if (fFloatValue == 0.0f && fFloatValue2 == 0.0f) {
                    this.LIZ.lineTo(fCos5, fSin5);
                } else {
                    double dAtan23 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                    float fCos6 = (float) Math.cos(dAtan23);
                    float fSin6 = (float) Math.sin(dAtan23);
                    double dAtan24 = (float) (Math.atan2(fSin5, fCos5) - 1.5707963267948966d);
                    float fCos7 = (float) Math.cos(dAtan24);
                    float fSin7 = (float) Math.sin(dAtan24);
                    if (z) {
                        f4 = fFloatValue;
                        f5 = fFloatValue2;
                        f6 = fFloatValue7;
                        f7 = fFloatValue6;
                    } else {
                        f4 = fFloatValue2;
                        f5 = fFloatValue;
                        f6 = fFloatValue6;
                        f7 = fFloatValue7;
                    }
                    float f12 = f6 * f4 * 0.47829f;
                    float f13 = fCos6 * f12;
                    float f14 = f12 * fSin6;
                    float f15 = f7 * f5 * 0.47829f;
                    float f16 = fCos7 * f15;
                    float f17 = f15 * fSin7;
                    if (f11 != 0.0f) {
                        if (i3 == 0) {
                            f13 *= f11;
                            f14 *= f11;
                        } else if (d9 == dCeil2 - 1.0d) {
                            f16 *= f11;
                            f17 *= f11;
                        }
                    }
                    this.LIZ.cubicTo(fCos - f13, fSin - f14, fCos5 + f16, fSin5 + f17, fCos5, fSin5);
                }
                d += f3;
                z = !z;
                i3++;
                fCos = fCos5;
                fSin = fSin5;
            }
            PointF pointFLJ2 = this.LJFF.LJ();
            this.LIZ.offset(pointFLJ2.x, pointFLJ2.y);
            this.LIZ.close();
        }
        this.LIZ.close();
        C2367381Hf3.LIZIZ(this.LIZ, this.LJIIJJI);
        this.LJIIL = true;
        return this.LIZ;
    }

    @Override // X.InterfaceC2366391HdS
    public final void setContents(List<InterfaceC2366391HdS> list, List<InterfaceC2366391HdS> list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i < arrayList.size()) {
                InterfaceC2366391HdS interfaceC2366391HdS = (InterfaceC2366391HdS) arrayList.get(i);
                if (interfaceC2366391HdS instanceof C2366271HdG) {
                    C2366271HdG c2366271HdG = (C2366271HdG) interfaceC2366391HdS;
                    if (c2366271HdG.LIZIZ == ShapeTrimPath.Type.Simultaneously) {
                        this.LJIIJJI = c2366271HdG;
                        c2366271HdG.LIZ(this);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override // X.InterfaceC2366301HdJ
    public final <T> void LIZ(T t2, C2367701HfZ<T> c2367701HfZ) {
        C2366831HeA c2366831HeA;
        C2366831HeA c2366831HeA2;
        if (t2 == InterfaceC2366421HdV.LJIILJJIL) {
            this.LJ.LJIIIIZZ(c2367701HfZ);
            return;
        }
        if (t2 == InterfaceC2366421HdV.LJIILL) {
            this.LJI.LJIIIIZZ(c2367701HfZ);
            return;
        }
        if (t2 == InterfaceC2366421HdV.LJII) {
            this.LJFF.LJIIIIZZ(c2367701HfZ);
            return;
        }
        if (t2 == InterfaceC2366421HdV.LJIILLIIL && (c2366831HeA2 = this.LJII) != null) {
            c2366831HeA2.LJIIIIZZ(c2367701HfZ);
            return;
        }
        if (t2 == InterfaceC2366421HdV.LJIIZILJ) {
            this.LJIIIIZZ.LJIIIIZZ(c2367701HfZ);
            return;
        }
        if (t2 == InterfaceC2366421HdV.LJIJ && (c2366831HeA = this.LJIIIZ) != null) {
            c2366831HeA.LJIIIIZZ(c2367701HfZ);
        } else {
            if (t2 != InterfaceC2366421HdV.LJIJI) {
                return;
            }
            this.LJIIJ.LJIIIIZZ(c2367701HfZ);
        }
    }

    public C2366231HdC(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq, PolystarShape polystarShape) {
        this.LIZJ = lottieDrawable;
        this.LIZIZ = polystarShape.LIZ;
        PolystarShape.Type type = polystarShape.LIZIZ;
        this.LIZLLL = type;
        AbstractC2367101Heb<?, ?> abstractC2367101HebLIZ = polystarShape.LIZJ.LIZ();
        this.LJ = (C2366831HeA) abstractC2367101HebLIZ;
        AbstractC2367101Heb<PointF, PointF> abstractC2367101HebLIZ2 = polystarShape.LIZLLL.LIZ();
        this.LJFF = abstractC2367101HebLIZ2;
        AbstractC2367101Heb<?, ?> abstractC2367101HebLIZ3 = polystarShape.LJ.LIZ();
        this.LJI = (C2366831HeA) abstractC2367101HebLIZ3;
        AbstractC2367101Heb<?, ?> abstractC2367101HebLIZ4 = polystarShape.LJI.LIZ();
        this.LJIIIIZZ = (C2366831HeA) abstractC2367101HebLIZ4;
        AbstractC2367101Heb<?, ?> abstractC2367101HebLIZ5 = polystarShape.LJIIIIZZ.LIZ();
        this.LJIIJ = (C2366831HeA) abstractC2367101HebLIZ5;
        PolystarShape.Type type2 = PolystarShape.Type.Star;
        if (type == type2) {
            this.LJII = (C2366831HeA) polystarShape.LJFF.LIZ();
            this.LJIIIZ = (C2366831HeA) polystarShape.LJII.LIZ();
        } else {
            this.LJII = null;
            this.LJIIIZ = null;
        }
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ);
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ2);
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ3);
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ4);
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ5);
        if (type == type2) {
            abstractC2366631Hdq.LIZJ(this.LJII);
            abstractC2366631Hdq.LIZJ(this.LJIIIZ);
        }
        abstractC2367101HebLIZ.LIZ(this);
        abstractC2367101HebLIZ2.LIZ(this);
        abstractC2367101HebLIZ3.LIZ(this);
        abstractC2367101HebLIZ4.LIZ(this);
        abstractC2367101HebLIZ5.LIZ(this);
        if (type == type2) {
            this.LJII.LIZ(this);
            this.LJIIIZ.LIZ(this);
        }
    }

    @Override // X.InterfaceC2366301HdJ
    public final void LIZIZ(C2366641Hdr c2366641Hdr, int i, List<C2366641Hdr> list, C2366641Hdr c2366641Hdr2) {
        C2366531Hdg.LIZLLL(c2366641Hdr, i, list, c2366641Hdr2, this);
    }
}
