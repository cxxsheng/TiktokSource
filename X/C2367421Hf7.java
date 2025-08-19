package X;

import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.GradientFillContent;
import com.airbnb.lottie.model.content.GradientType;

/* renamed from: X.1Hf7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367421Hf7 implements C1HXO {
    public final GradientType LIZ;
    public final Path.FillType LIZIZ;
    public final C2367311Hew LIZJ;
    public final C2366921HeJ LIZLLL;
    public final C2366991HeQ LJ;
    public final C2366991HeQ LJFF;
    public final String LJI;

    @Override // X.C1HXO
    public final Content LIZ(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp) {
        return new GradientFillContent(lottieDrawable, abstractC2366621Hdp, this);
    }

    public C2367421Hf7(String str, GradientType gradientType, Path.FillType fillType, C2367311Hew c2367311Hew, C2366921HeJ c2366921HeJ, C2366991HeQ c2366991HeQ, C2366991HeQ c2366991HeQ2) {
        this.LIZ = gradientType;
        this.LIZIZ = fillType;
        this.LIZJ = c2367311Hew;
        this.LIZLLL = c2366921HeJ;
        this.LJ = c2366991HeQ;
        this.LJFF = c2366991HeQ2;
        this.LJI = str;
    }
}
