package X;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.RepeaterContent;

/* renamed from: X.1HXT, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1HXT implements C1HXO {
    public final String LIZ;
    public final C2366901HeH LIZIZ;
    public final C2366901HeH LIZJ;
    public final C2366021Hcr LIZLLL;

    @Override // X.C1HXO
    public final Content LIZ(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp) {
        return new RepeaterContent(lottieDrawable, abstractC2366621Hdp, this);
    }

    public C1HXT(String str, C2366901HeH c2366901HeH, C2366901HeH c2366901HeH2, C2366021Hcr c2366021Hcr) {
        this.LIZ = str;
        this.LIZIZ = c2366901HeH;
        this.LIZJ = c2366901HeH2;
        this.LIZLLL = c2366021Hcr;
    }
}
