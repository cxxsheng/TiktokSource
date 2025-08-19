package X;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.RectangleContent;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366041Hct implements C1HXO {
    public final String LIZ;
    public final InterfaceC2367221Hen<PointF, PointF> LIZIZ;
    public final C2366991HeQ LIZJ;
    public final C2366901HeH LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RectangleShape{position=");
        sb.append(this.LIZIZ);
        sb.append(", size=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1HXO
    public final Content LIZ(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp) {
        return new RectangleContent(lottieDrawable, abstractC2366621Hdp, this);
    }

    public C2366041Hct(String str, InterfaceC2367221Hen<PointF, PointF> interfaceC2367221Hen, C2366991HeQ c2366991HeQ, C2366901HeH c2366901HeH) {
        this.LIZ = str;
        this.LIZIZ = interfaceC2367221Hen;
        this.LIZJ = c2366991HeQ;
        this.LIZLLL = c2366901HeH;
    }
}
