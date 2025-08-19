package X;

import com.bytedance.lottie.LottieDrawable;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hd1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366121Hd1 implements InterfaceC2366131Hd2 {
    public final String LIZ;
    public final int LIZIZ;
    public final C2366771He4 LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShapePath{name=");
        sb.append(this.LIZ);
        sb.append(", index=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC2366131Hd2
    public final InterfaceC2366391HdS LIZ(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq) {
        return new C2366261HdF(lottieDrawable, abstractC2366631Hdq, this);
    }

    public C2366121Hd1(String str, int i, C2366771He4 c2366771He4) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = c2366771He4;
    }
}
