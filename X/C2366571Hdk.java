package X;

import com.bytedance.lottie.LottieDrawable;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.1Hdk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366571Hdk implements InterfaceC2366131Hd2 {
    public final String LIZ;
    public final List<InterfaceC2366131Hd2> LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShapeGroup{name='");
        sb.append(this.LIZ);
        sb.append("' Shapes: ");
        sb.append(Arrays.toString(this.LIZIZ.toArray()));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2366571Hdk(String str, List<InterfaceC2366131Hd2> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }

    @Override // X.InterfaceC2366131Hd2
    public final InterfaceC2366391HdS LIZ(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq) {
        return new C2366521Hdf(lottieDrawable, abstractC2366631Hdq, this);
    }
}
