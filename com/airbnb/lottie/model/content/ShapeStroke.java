package com.airbnb.lottie.model.content;

import X.AbstractC2366621Hdp;
import X.C1HXO;
import X.C2366901HeH;
import X.C2366921HeJ;
import X.C2367011HeS;
import X.C2368131HgG;
import android.graphics.Paint;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.StrokeContent;
import java.util.List;

/* loaded from: classes49.dex */
public final class ShapeStroke implements C1HXO {
    public final String LIZ;
    public final C2366901HeH LIZIZ;
    public final List<C2366901HeH> LIZJ;
    public final C2367011HeS LIZLLL;
    public final C2366921HeJ LJ;
    public final C2366901HeH LJFF;
    public final LineCapType LJI;
    public final LineJoinType LJII;
    public final float LJIIIIZZ;

    public enum LineCapType {
        Butt,
        Round,
        Unknown;

        public Paint.Cap toPaintCap() {
            int i = C2368131HgG.LIZ[ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return Paint.Cap.SQUARE;
                }
                return Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    public enum LineJoinType {
        Miter,
        Round,
        Bevel;

        public Paint.Join toPaintJoin() {
            int i = C2368131HgG.LIZIZ[ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return Paint.Join.ROUND;
                }
                return Paint.Join.MITER;
            }
            return Paint.Join.BEVEL;
        }
    }

    @Override // X.C1HXO
    public final Content LIZ(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp) {
        return new StrokeContent(lottieDrawable, abstractC2366621Hdp, this);
    }

    public ShapeStroke(String str, C2366901HeH c2366901HeH, List<C2366901HeH> list, C2367011HeS c2367011HeS, C2366921HeJ c2366921HeJ, C2366901HeH c2366901HeH2, LineCapType lineCapType, LineJoinType lineJoinType, float f) {
        this.LIZ = str;
        this.LIZIZ = c2366901HeH;
        this.LIZJ = list;
        this.LIZLLL = c2367011HeS;
        this.LJ = c2366921HeJ;
        this.LJFF = c2366901HeH2;
        this.LJI = lineCapType;
        this.LJII = lineJoinType;
        this.LJIIIIZZ = f;
    }
}
