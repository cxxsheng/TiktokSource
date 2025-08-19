package X;

import android.graphics.PointF;
import com.bytedance.lottie.LottieDrawable;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hd4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366151Hd4 implements InterfaceC2366131Hd2 {
    public final String LIZ;
    public final InterfaceC2367231Heo<PointF, PointF> LIZIZ;
    public final C2366871HeE LIZJ;
    public final C2366781He5 LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RectangleShape{position=");
        sb.append(this.LIZIZ);
        sb.append(", size=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC2366131Hd2
    public final InterfaceC2366391HdS LIZ(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq) {
        return new C2366241HdD(lottieDrawable, abstractC2366631Hdq, this);
    }

    public C2366151Hd4(String str, InterfaceC2367231Heo<PointF, PointF> interfaceC2367231Heo, C2366871HeE c2366871HeE, C2366781He5 c2366781He5) {
        this.LIZ = str;
        this.LIZIZ = interfaceC2367231Heo;
        this.LIZJ = c2366871HeE;
        this.LIZLLL = c2366781He5;
    }
}
