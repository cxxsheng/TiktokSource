package com.airbnb.lottie.animation.content;

import X.AbstractC2366621Hdp;
import X.AbstractC2367111Hec;
import X.C2367401Hf5;
import X.C2367591HfO;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.RenamedLongSparseArray;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.GradientType;

/* loaded from: classes49.dex */
public class GradientStrokeContent extends BaseStrokeContent {
    public final RectF boundsRect;
    public final int cacheSteps;
    public final AbstractC2367111Hec<C2367591HfO, C2367591HfO> colorAnimation;
    public final AbstractC2367111Hec<PointF, PointF> endPointAnimation;
    public final RenamedLongSparseArray<LinearGradient> linearGradientCache;
    public final String name;
    public final RenamedLongSparseArray<RadialGradient> radialGradientCache;
    public final AbstractC2367111Hec<PointF, PointF> startPointAnimation;
    public final GradientType type;

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }

    private int getGradientHash() {
        int i;
        int iRound = Math.round(this.startPointAnimation.LJ * this.cacheSteps);
        int iRound2 = Math.round(this.endPointAnimation.LJ * this.cacheSteps);
        int iRound3 = Math.round(this.colorAnimation.LJ * this.cacheSteps);
        if (iRound != 0) {
            i = 527 * iRound;
        } else {
            i = 17;
        }
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        if (iRound3 != 0) {
            return i * 31 * iRound3;
        }
        return i;
    }

    private LinearGradient getLinearGradient() {
        long gradientHash = getGradientHash();
        LinearGradient linearGradient = this.linearGradientCache.get(gradientHash);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFLJI = this.startPointAnimation.LJI();
        PointF pointFLJI2 = this.endPointAnimation.LJI();
        C2367591HfO c2367591HfOLJI = this.colorAnimation.LJI();
        int[] iArr = c2367591HfOLJI.LIZIZ;
        float[] fArr = c2367591HfOLJI.LIZ;
        RectF rectF = this.boundsRect;
        int iWidth = (int) (rectF.left + (rectF.width() / 2.0f) + pointFLJI.x);
        RectF rectF2 = this.boundsRect;
        int iHeight = (int) (rectF2.top + (rectF2.height() / 2.0f) + pointFLJI.y);
        RectF rectF3 = this.boundsRect;
        int iWidth2 = (int) (rectF3.left + (rectF3.width() / 2.0f) + pointFLJI2.x);
        RectF rectF4 = this.boundsRect;
        LinearGradient linearGradient2 = new LinearGradient(iWidth, iHeight, iWidth2, (int) (rectF4.top + (rectF4.height() / 2.0f) + pointFLJI2.y), iArr, fArr, Shader.TileMode.CLAMP);
        this.linearGradientCache.put(gradientHash, linearGradient2);
        return linearGradient2;
    }

    private RadialGradient getRadialGradient() {
        long gradientHash = getGradientHash();
        RadialGradient radialGradient = this.radialGradientCache.get(gradientHash);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFLJI = this.startPointAnimation.LJI();
        PointF pointFLJI2 = this.endPointAnimation.LJI();
        C2367591HfO c2367591HfOLJI = this.colorAnimation.LJI();
        int[] iArr = c2367591HfOLJI.LIZIZ;
        float[] fArr = c2367591HfOLJI.LIZ;
        RectF rectF = this.boundsRect;
        int iWidth = (int) (rectF.left + (rectF.width() / 2.0f) + pointFLJI.x);
        RectF rectF2 = this.boundsRect;
        int iHeight = (int) (rectF2.top + (rectF2.height() / 2.0f) + pointFLJI.y);
        RectF rectF3 = this.boundsRect;
        int iWidth2 = (int) (rectF3.left + (rectF3.width() / 2.0f) + pointFLJI2.x);
        RectF rectF4 = this.boundsRect;
        RadialGradient radialGradient2 = new RadialGradient(iWidth, iHeight, (float) Math.hypot(iWidth2 - iWidth, ((int) ((rectF4.top + (rectF4.height() / 2.0f)) + pointFLJI2.y)) - iHeight), iArr, fArr, Shader.TileMode.CLAMP);
        this.radialGradientCache.put(gradientHash, radialGradient2);
        return radialGradient2;
    }

    @Override // com.airbnb.lottie.animation.content.BaseStrokeContent, com.airbnb.lottie.animation.content.DrawingContent
    public void draw(Canvas canvas, Matrix matrix, int i) {
        getBounds(this.boundsRect, matrix);
        if (this.type == GradientType.Linear) {
            this.paint.setShader(getLinearGradient());
        } else {
            this.paint.setShader(getRadialGradient());
        }
        super.draw(canvas, matrix, i);
    }

    public GradientStrokeContent(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp, C2367401Hf5 c2367401Hf5) {
        super(lottieDrawable, abstractC2366621Hdp, c2367401Hf5.LJII.toPaintCap(), c2367401Hf5.LJIIIIZZ.toPaintJoin(), c2367401Hf5.LJIIIZ, c2367401Hf5.LIZLLL, c2367401Hf5.LJI, c2367401Hf5.LJIIJ, c2367401Hf5.LJIIJJI);
        this.linearGradientCache = new RenamedLongSparseArray<>();
        this.radialGradientCache = new RenamedLongSparseArray<>();
        this.boundsRect = new RectF();
        this.name = c2367401Hf5.LIZ;
        this.type = c2367401Hf5.LIZIZ;
        this.cacheSteps = (int) (lottieDrawable.getComposition().getDuration() / 32.0f);
        AbstractC2367111Hec<C2367591HfO, C2367591HfO> abstractC2367111HecLIZ = c2367401Hf5.LIZJ.LIZ();
        this.colorAnimation = abstractC2367111HecLIZ;
        abstractC2367111HecLIZ.LIZ(this);
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ);
        AbstractC2367111Hec<PointF, PointF> abstractC2367111HecLIZ2 = c2367401Hf5.LJ.LIZ();
        this.startPointAnimation = abstractC2367111HecLIZ2;
        abstractC2367111HecLIZ2.LIZ(this);
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ2);
        AbstractC2367111Hec<PointF, PointF> abstractC2367111HecLIZ3 = c2367401Hf5.LJFF.LIZ();
        this.endPointAnimation = abstractC2367111HecLIZ3;
        abstractC2367111HecLIZ3.LIZ(this);
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ3);
    }
}
