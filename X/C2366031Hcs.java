package X;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.EllipseContent;

/* renamed from: X.1Hcs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366031Hcs implements C1HXO {
    public final String LIZ;
    public final InterfaceC2367221Hen<PointF, PointF> LIZIZ;
    public final C2366991HeQ LIZJ;
    public final boolean LIZLLL;

    @Override // X.C1HXO
    public final Content LIZ(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp) {
        return new EllipseContent(lottieDrawable, abstractC2366621Hdp, this);
    }

    public C2366031Hcs(String str, InterfaceC2367221Hen<PointF, PointF> interfaceC2367221Hen, C2366991HeQ c2366991HeQ, boolean z) {
        this.LIZ = str;
        this.LIZIZ = interfaceC2367221Hen;
        this.LIZJ = c2366991HeQ;
        this.LIZLLL = z;
    }
}
