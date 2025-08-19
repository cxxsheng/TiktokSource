package com.airbnb.lottie.animation.content;

import X.AbstractC2366621Hdp;
import X.AbstractC2367111Hec;
import X.C2367161Heh;
import X.C2368421Hgj;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;

/* loaded from: classes49.dex */
public class StrokeContent extends BaseStrokeContent {
    public final AbstractC2367111Hec<Integer, Integer> colorAnimation;
    public AbstractC2367111Hec<ColorFilter, ColorFilter> colorFilterAnimation;
    public final AbstractC2366621Hdp layer;
    public final String name;

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }

    @Override // com.airbnb.lottie.animation.content.BaseStrokeContent, com.airbnb.lottie.animation.content.KeyPathElementContent, X.InterfaceC2366191Hd8
    public <T> void addValueCallback(T t2, LottieValueCallback<T> lottieValueCallback) {
        AbstractC2367111Hec<ColorFilter, ColorFilter> abstractC2367111Hec;
        super.addValueCallback(t2, lottieValueCallback);
        if (t2 == LottieProperty.LIZIZ) {
            this.colorAnimation.LJIIJ(lottieValueCallback);
            return;
        }
        if (t2 != LottieProperty.COLOR_FILTER) {
            return;
        }
        if (C2368421Hgj.LIZJ.LIZ && (abstractC2367111Hec = this.colorFilterAnimation) != null) {
            ((ArrayList) this.layer.LJIJJ).remove(abstractC2367111Hec);
        }
        if (lottieValueCallback == null) {
            this.colorFilterAnimation = null;
            return;
        }
        C2367161Heh c2367161Heh = new C2367161Heh(lottieValueCallback);
        this.colorFilterAnimation = c2367161Heh;
        c2367161Heh.LIZ(this);
        this.layer.LIZ(this.colorAnimation);
    }

    public StrokeContent(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp, ShapeStroke shapeStroke) {
        super(lottieDrawable, abstractC2366621Hdp, shapeStroke.LJI.toPaintCap(), shapeStroke.LJII.toPaintJoin(), shapeStroke.LJIIIIZZ, shapeStroke.LJ, shapeStroke.LJFF, shapeStroke.LIZJ, shapeStroke.LIZIZ);
        this.layer = abstractC2366621Hdp;
        this.name = shapeStroke.LIZ;
        AbstractC2367111Hec<Integer, Integer> abstractC2367111HecLIZ = shapeStroke.LIZLLL.LIZ();
        this.colorAnimation = abstractC2367111HecLIZ;
        abstractC2367111HecLIZ.LIZ(this);
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ);
    }

    @Override // com.airbnb.lottie.animation.content.BaseStrokeContent, com.airbnb.lottie.animation.content.DrawingContent
    public void draw(Canvas canvas, Matrix matrix, int i) {
        this.paint.setColor(this.colorAnimation.LJI().intValue());
        AbstractC2367111Hec<ColorFilter, ColorFilter> abstractC2367111Hec = this.colorFilterAnimation;
        if (abstractC2367111Hec != null) {
            this.paint.setColorFilter(abstractC2367111Hec.LJI());
        }
        super.draw(canvas, matrix, i);
    }
}
