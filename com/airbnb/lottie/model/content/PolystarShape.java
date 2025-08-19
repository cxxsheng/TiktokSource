package com.airbnb.lottie.model.content;

import X.AbstractC2366621Hdp;
import X.C1HXO;
import X.C2366901HeH;
import X.InterfaceC2367221Hen;
import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.PolystarContent;

/* loaded from: classes49.dex */
public final class PolystarShape implements C1HXO {
    public final String LIZ;
    public final Type LIZIZ;
    public final C2366901HeH LIZJ;
    public final InterfaceC2367221Hen<PointF, PointF> LIZLLL;
    public final C2366901HeH LJ;
    public final C2366901HeH LJFF;
    public final C2366901HeH LJI;
    public final C2366901HeH LJII;
    public final C2366901HeH LJIIIIZZ;

    public enum Type {
        Star(1),
        Polygon(2);

        public final int value;

        public static Type forValue(int i) {
            for (Type type : values()) {
                if (type.value == i) {
                    return type;
                }
            }
            return null;
        }

        Type(int i) {
            this.value = i;
        }
    }

    @Override // X.C1HXO
    public final Content LIZ(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp) {
        return new PolystarContent(lottieDrawable, abstractC2366621Hdp, this);
    }

    public PolystarShape(String str, Type type, C2366901HeH c2366901HeH, InterfaceC2367221Hen<PointF, PointF> interfaceC2367221Hen, C2366901HeH c2366901HeH2, C2366901HeH c2366901HeH3, C2366901HeH c2366901HeH4, C2366901HeH c2366901HeH5, C2366901HeH c2366901HeH6) {
        this.LIZ = str;
        this.LIZIZ = type;
        this.LIZJ = c2366901HeH;
        this.LIZLLL = interfaceC2367221Hen;
        this.LJ = c2366901HeH2;
        this.LJFF = c2366901HeH3;
        this.LJI = c2366901HeH4;
        this.LJII = c2366901HeH5;
        this.LJIIIIZZ = c2366901HeH6;
    }
}
