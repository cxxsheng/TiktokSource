package X;

import android.graphics.Path;
import com.bytedance.lottie.LottieDrawable;
import com.bytedance.lottie.model.content.GradientType;

/* renamed from: X.1Hf8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367431Hf8 implements InterfaceC2366131Hd2 {
    public final GradientType LIZ;
    public final Path.FillType LIZIZ;
    public final C2367281Het LIZJ;
    public final C2366811He8 LIZLLL;
    public final C2366871HeE LJ;
    public final C2366871HeE LJFF;
    public final String LJI;

    @Override // X.InterfaceC2366131Hd2
    public final InterfaceC2366391HdS LIZ(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq) {
        return new C2367321Hex(lottieDrawable, abstractC2366631Hdq, this);
    }

    public C2367431Hf8(String str, GradientType gradientType, Path.FillType fillType, C2367281Het c2367281Het, C2366811He8 c2366811He8, C2366871HeE c2366871HeE, C2366871HeE c2366871HeE2) {
        this.LIZ = gradientType;
        this.LIZIZ = fillType;
        this.LIZJ = c2367281Het;
        this.LIZLLL = c2366811He8;
        this.LJ = c2366871HeE;
        this.LJFF = c2366871HeE2;
        this.LJI = str;
    }
}
