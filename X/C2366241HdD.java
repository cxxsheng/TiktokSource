package X;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.lottie.LottieDrawable;
import com.bytedance.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1HdD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366241HdD implements InterfaceC2366281HdH, InterfaceC2366311HdK, InterfaceC2366351HdO {
    public final Path LIZ = new Path();
    public final RectF LIZIZ = new RectF();
    public final String LIZJ;
    public final LottieDrawable LIZLLL;
    public final AbstractC2367101Heb<?, PointF> LJ;
    public final C2366841HeB LJFF;
    public final C2366831HeA LJI;
    public C2366271HdG LJII;
    public boolean LJIIIIZZ;

    @Override // X.InterfaceC2366301HdJ
    public final <T> void LIZ(T t2, C2367701HfZ<T> c2367701HfZ) {
    }

    @Override // X.InterfaceC2366391HdS
    public final String getName() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2366281HdH
    public final void onValueChanged() {
        this.LJIIIIZZ = false;
        this.LIZLLL.invalidateSelf();
    }

    @Override // X.InterfaceC2366351HdO
    public final Path getPath() {
        float fFloatValue;
        if (this.LJIIIIZZ) {
            return this.LIZ;
        }
        this.LIZ.reset();
        PointF pointFLJ = this.LJFF.LJ();
        float f = pointFLJ.x / 2.0f;
        float f2 = pointFLJ.y / 2.0f;
        C2366831HeA c2366831HeA = this.LJI;
        if (c2366831HeA == null) {
            fFloatValue = 0.0f;
        } else {
            fFloatValue = c2366831HeA.LJ().floatValue();
        }
        float fMin = Math.min(f, f2);
        if (fFloatValue > fMin) {
            fFloatValue = fMin;
        }
        PointF pointFLJ2 = this.LJ.LJ();
        this.LIZ.moveTo(pointFLJ2.x + f, (pointFLJ2.y - f2) + fFloatValue);
        this.LIZ.lineTo(pointFLJ2.x + f, (pointFLJ2.y + f2) - fFloatValue);
        if (fFloatValue > 0.0f) {
            RectF rectF = this.LIZIZ;
            float f3 = pointFLJ2.x + f;
            float f4 = fFloatValue * 2.0f;
            float f5 = pointFLJ2.y + f2;
            rectF.set(f3 - f4, f5 - f4, f3, f5);
            this.LIZ.arcTo(this.LIZIZ, 0.0f, 90.0f, false);
        }
        this.LIZ.lineTo((pointFLJ2.x - f) + fFloatValue, pointFLJ2.y + f2);
        if (fFloatValue > 0.0f) {
            RectF rectF2 = this.LIZIZ;
            float f6 = pointFLJ2.x - f;
            float f7 = pointFLJ2.y + f2;
            float f8 = fFloatValue * 2.0f;
            rectF2.set(f6, f7 - f8, f8 + f6, f7);
            this.LIZ.arcTo(this.LIZIZ, 90.0f, 90.0f, false);
        }
        this.LIZ.lineTo(pointFLJ2.x - f, (pointFLJ2.y - f2) + fFloatValue);
        if (fFloatValue > 0.0f) {
            RectF rectF3 = this.LIZIZ;
            float f9 = pointFLJ2.x - f;
            float f10 = pointFLJ2.y - f2;
            float f11 = fFloatValue * 2.0f;
            rectF3.set(f9, f10, f9 + f11, f11 + f10);
            this.LIZ.arcTo(this.LIZIZ, 180.0f, 90.0f, false);
        }
        this.LIZ.lineTo((pointFLJ2.x + f) - fFloatValue, pointFLJ2.y - f2);
        if (fFloatValue > 0.0f) {
            RectF rectF4 = this.LIZIZ;
            float f12 = pointFLJ2.x + f;
            float f13 = fFloatValue * 2.0f;
            float f14 = pointFLJ2.y - f2;
            rectF4.set(f12 - f13, f14, f12, f13 + f14);
            this.LIZ.arcTo(this.LIZIZ, 270.0f, 90.0f, false);
        }
        this.LIZ.close();
        C2367381Hf3.LIZIZ(this.LIZ, this.LJII);
        this.LJIIIIZZ = true;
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
                        this.LJII = c2366271HdG;
                        c2366271HdG.LIZ(this);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public C2366241HdD(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq, C2366151Hd4 c2366151Hd4) {
        this.LIZJ = c2366151Hd4.LIZ;
        this.LIZLLL = lottieDrawable;
        AbstractC2367101Heb<PointF, PointF> abstractC2367101HebLIZ = c2366151Hd4.LIZIZ.LIZ();
        this.LJ = abstractC2367101HebLIZ;
        AbstractC2367101Heb<?, ?> abstractC2367101HebLIZ2 = c2366151Hd4.LIZJ.LIZ();
        this.LJFF = (C2366841HeB) abstractC2367101HebLIZ2;
        AbstractC2367101Heb<?, ?> abstractC2367101HebLIZ3 = c2366151Hd4.LIZLLL.LIZ();
        this.LJI = (C2366831HeA) abstractC2367101HebLIZ3;
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ);
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ2);
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ3);
        abstractC2367101HebLIZ.LIZ(this);
        abstractC2367101HebLIZ2.LIZ(this);
        abstractC2367101HebLIZ3.LIZ(this);
    }

    @Override // X.InterfaceC2366301HdJ
    public final void LIZIZ(C2366641Hdr c2366641Hdr, int i, List<C2366641Hdr> list, C2366641Hdr c2366641Hdr2) {
        C2366531Hdg.LIZLLL(c2366641Hdr, i, list, c2366641Hdr2, this);
    }
}
