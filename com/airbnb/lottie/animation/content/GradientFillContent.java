package com.airbnb.lottie.animation.content;

import X.AbstractC2366621Hdp;
import X.AbstractC2367111Hec;
import X.C1HXM;
import X.C2366561Hdj;
import X.C2366661Hdt;
import X.C2367161Heh;
import X.C2367421Hf7;
import X.C2367591HfO;
import X.C2368421Hgj;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.RenamedLongSparseArray;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes49.dex */
public class GradientFillContent implements DrawingContent, C1HXM, KeyPathElementContent {
    public final RectF boundsRect;
    public final int cacheSteps;
    public final AbstractC2367111Hec<C2367591HfO, C2367591HfO> colorAnimation;
    public AbstractC2367111Hec<ColorFilter, ColorFilter> colorFilterAnimation;
    public final AbstractC2367111Hec<PointF, PointF> endPointAnimation;
    public final AbstractC2366621Hdp layer;
    public final LottieDrawable lottieDrawable;
    public final String name;
    public final AbstractC2367111Hec<Integer, Integer> opacityAnimation;
    public final Paint paint;
    public final Path path;
    public final List<PathContent> paths;
    public final AbstractC2367111Hec<PointF, PointF> startPointAnimation;
    public final GradientType type;
    public final RenamedLongSparseArray<LinearGradient> linearGradientCache = new RenamedLongSparseArray<>();
    public final RenamedLongSparseArray<RadialGradient> radialGradientCache = new RenamedLongSparseArray<>();
    public final Matrix shaderMatrix = new Matrix();

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }

    @Override // X.C1HXM
    public void onValueChanged() {
        this.lottieDrawable.invalidateSelf();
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
        LinearGradient linearGradient2 = new LinearGradient(pointFLJI.x, pointFLJI.y, pointFLJI2.x, pointFLJI2.y, c2367591HfOLJI.LIZIZ, c2367591HfOLJI.LIZ, Shader.TileMode.CLAMP);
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
        RadialGradient radialGradient2 = new RadialGradient(pointFLJI.x, pointFLJI.y, (float) Math.hypot(pointFLJI2.x - r7, pointFLJI2.y - r8), iArr, fArr, Shader.TileMode.CLAMP);
        this.radialGradientCache.put(gradientHash, radialGradient2);
        return radialGradient2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        for (int i = 0; i < list2.size(); i++) {
            Content content = list2.get(i);
            if (content instanceof PathContent) {
                this.paths.add(content);
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.KeyPathElementContent, X.InterfaceC2366191Hd8
    public <T> void addValueCallback(T t2, LottieValueCallback<T> lottieValueCallback) {
        AbstractC2367111Hec<ColorFilter, ColorFilter> abstractC2367111Hec;
        if (t2 == LottieProperty.COLOR_FILTER) {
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
            this.layer.LIZ(this.colorFilterAnimation);
        }
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix) {
        this.path.reset();
        for (int i = 0; i < this.paths.size(); i++) {
            this.path.addPath(this.paths.get(i).getPath(), matrix);
        }
        this.path.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    public GradientFillContent(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp, C2367421Hf7 c2367421Hf7) {
        Path path = new Path();
        this.path = path;
        this.boundsRect = new RectF();
        this.paths = new ArrayList();
        if (C2368421Hgj.LIZJ.LIZ) {
            this.paint = new C2366661Hdt(1);
        } else {
            this.paint = new Paint(1);
        }
        this.layer = abstractC2366621Hdp;
        this.name = c2367421Hf7.LJI;
        this.lottieDrawable = lottieDrawable;
        this.type = c2367421Hf7.LIZ;
        path.setFillType(c2367421Hf7.LIZIZ);
        this.cacheSteps = (int) (lottieDrawable.getComposition().getDuration() / 32.0f);
        AbstractC2367111Hec<C2367591HfO, C2367591HfO> abstractC2367111HecLIZ = c2367421Hf7.LIZJ.LIZ();
        this.colorAnimation = abstractC2367111HecLIZ;
        abstractC2367111HecLIZ.LIZ(this);
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ);
        AbstractC2367111Hec<Integer, Integer> abstractC2367111HecLIZ2 = c2367421Hf7.LIZLLL.LIZ();
        this.opacityAnimation = abstractC2367111HecLIZ2;
        abstractC2367111HecLIZ2.LIZ(this);
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ2);
        AbstractC2367111Hec<PointF, PointF> abstractC2367111HecLIZ3 = c2367421Hf7.LJ.LIZ();
        this.startPointAnimation = abstractC2367111HecLIZ3;
        abstractC2367111HecLIZ3.LIZ(this);
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ3);
        AbstractC2367111Hec<PointF, PointF> abstractC2367111HecLIZ4 = c2367421Hf7.LJFF.LIZ();
        this.endPointAnimation = abstractC2367111HecLIZ4;
        abstractC2367111HecLIZ4.LIZ(this);
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ4);
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void draw(Canvas canvas, Matrix matrix, int i) {
        Shader radialGradient;
        L.beginSection("GradientFillContent#draw");
        this.path.reset();
        for (int i2 = 0; i2 < this.paths.size(); i2++) {
            this.path.addPath(this.paths.get(i2).getPath(), matrix);
        }
        this.path.computeBounds(this.boundsRect, false);
        if (this.type == GradientType.Linear) {
            radialGradient = getLinearGradient();
        } else {
            radialGradient = getRadialGradient();
        }
        this.shaderMatrix.set(matrix);
        radialGradient.setLocalMatrix(this.shaderMatrix);
        this.paint.setShader(radialGradient);
        AbstractC2367111Hec<ColorFilter, ColorFilter> abstractC2367111Hec = this.colorFilterAnimation;
        if (abstractC2367111Hec != null) {
            this.paint.setColorFilter(abstractC2367111Hec.LJI());
        }
        this.paint.setAlpha(Math.max(0, Math.min(255, (int) ((((i / 255.0f) * this.opacityAnimation.LJI().intValue()) / 100.0f) * 255.0f))));
        canvas.drawPath(this.path, this.paint);
        L.endSection("GradientFillContent#draw");
    }

    @Override // com.airbnb.lottie.animation.content.KeyPathElementContent, X.InterfaceC2366191Hd8
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        C2366561Hdj.LIZLLL(keyPath, i, list, keyPath2, this);
    }
}
