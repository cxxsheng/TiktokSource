package X;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.GradientStrokeContent;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke;
import java.util.List;

/* renamed from: X.1Hf5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367401Hf5 implements C1HXO {
    public final String LIZ;
    public final GradientType LIZIZ;
    public final C2367311Hew LIZJ;
    public final C2366921HeJ LIZLLL;
    public final C2366991HeQ LJ;
    public final C2366991HeQ LJFF;
    public final C2366901HeH LJI;
    public final ShapeStroke.LineCapType LJII;
    public final ShapeStroke.LineJoinType LJIIIIZZ;
    public final float LJIIIZ;
    public final List<C2366901HeH> LJIIJ;
    public final C2366901HeH LJIIJJI;

    @Override // X.C1HXO
    public final Content LIZ(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp) {
        return new GradientStrokeContent(lottieDrawable, abstractC2366621Hdp, this);
    }

    public C2367401Hf5(String str, GradientType gradientType, C2367311Hew c2367311Hew, C2366921HeJ c2366921HeJ, C2366991HeQ c2366991HeQ, C2366991HeQ c2366991HeQ2, C2366901HeH c2366901HeH, ShapeStroke.LineCapType lineCapType, ShapeStroke.LineJoinType lineJoinType, float f, List<C2366901HeH> list, C2366901HeH c2366901HeH2) {
        this.LIZ = str;
        this.LIZIZ = gradientType;
        this.LIZJ = c2367311Hew;
        this.LIZLLL = c2366921HeJ;
        this.LJ = c2366991HeQ;
        this.LJFF = c2366991HeQ2;
        this.LJI = c2366901HeH;
        this.LJII = lineCapType;
        this.LJIIIIZZ = lineJoinType;
        this.LJIIIZ = f;
        this.LJIIJ = list;
        this.LJIIJJI = c2366901HeH2;
    }
}
