package X;

import android.graphics.Path;
import com.bytedance.lottie.LottieDrawable;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hd3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366141Hd3 implements InterfaceC2366131Hd2 {
    public final boolean LIZ;
    public final Path.FillType LIZIZ;
    public final String LIZJ;
    public final C2366861HeD LIZLLL;
    public final C2366811He8 LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShapeFill{color=, fillEnabled=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC2366131Hd2
    public final InterfaceC2366391HdS LIZ(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq) {
        return new C2366611Hdo(lottieDrawable, abstractC2366631Hdq, this);
    }

    public C2366141Hd3(String str, boolean z, Path.FillType fillType, C2366861HeD c2366861HeD, C2366811He8 c2366811He8) {
        this.LIZJ = str;
        this.LIZ = z;
        this.LIZIZ = fillType;
        this.LIZLLL = c2366861HeD;
        this.LJ = c2366811He8;
    }
}
