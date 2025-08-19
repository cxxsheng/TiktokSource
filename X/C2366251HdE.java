package X;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.lottie.LottieDrawable;
import com.bytedance.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1HdE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366251HdE implements InterfaceC2366351HdO, InterfaceC2366281HdH, InterfaceC2366311HdK {
    public final Path LIZ = new Path();
    public final String LIZIZ;
    public final LottieDrawable LIZJ;
    public final C2366841HeB LIZLLL;
    public final AbstractC2367101Heb<?, PointF> LJ;
    public final C2366161Hd5 LJFF;
    public C2366271HdG LJI;
    public boolean LJII;

    @Override // X.InterfaceC2366391HdS
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2366281HdH
    public final void onValueChanged() {
        this.LJII = false;
        this.LIZJ.invalidateSelf();
    }

    @Override // X.InterfaceC2366351HdO
    public final Path getPath() {
        if (this.LJII) {
            return this.LIZ;
        }
        this.LIZ.reset();
        PointF pointFLJ = this.LIZLLL.LJ();
        float f = pointFLJ.x / 2.0f;
        float f2 = pointFLJ.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.LIZ.reset();
        if (this.LJFF.LIZLLL) {
            float f5 = -f2;
            this.LIZ.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.LIZ.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.LIZ.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.LIZ.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.LIZ.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.LIZ.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.LIZ.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.LIZ.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.LIZ.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.LIZ.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointFLJ2 = this.LJ.LJ();
        this.LIZ.offset(pointFLJ2.x, pointFLJ2.y);
        this.LIZ.close();
        C2367381Hf3.LIZIZ(this.LIZ, this.LJI);
        this.LJII = true;
        return this.LIZ;
    }

    @Override // X.InterfaceC2366301HdJ
    public final <T> void LIZ(T t2, C2367701HfZ<T> c2367701HfZ) {
        if (t2 == InterfaceC2366421HdV.LJI) {
            this.LIZLLL.LJIIIIZZ(c2367701HfZ);
        } else {
            if (t2 != InterfaceC2366421HdV.LJII) {
                return;
            }
            this.LJ.LJIIIIZZ(c2367701HfZ);
        }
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
                        this.LJI = c2366271HdG;
                        c2366271HdG.LIZ(this);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public C2366251HdE(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq, C2366161Hd5 c2366161Hd5) {
        this.LIZIZ = c2366161Hd5.LIZ;
        this.LIZJ = lottieDrawable;
        AbstractC2367101Heb<?, ?> abstractC2367101HebLIZ = c2366161Hd5.LIZJ.LIZ();
        this.LIZLLL = (C2366841HeB) abstractC2367101HebLIZ;
        AbstractC2367101Heb<PointF, PointF> abstractC2367101HebLIZ2 = c2366161Hd5.LIZIZ.LIZ();
        this.LJ = abstractC2367101HebLIZ2;
        this.LJFF = c2366161Hd5;
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ);
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ2);
        abstractC2367101HebLIZ.LIZ(this);
        abstractC2367101HebLIZ2.LIZ(this);
    }

    @Override // X.InterfaceC2366301HdJ
    public final void LIZIZ(C2366641Hdr c2366641Hdr, int i, List<C2366641Hdr> list, C2366641Hdr c2366641Hdr2) {
        C2366531Hdg.LIZLLL(c2366641Hdr, i, list, c2366641Hdr2, this);
    }
}
