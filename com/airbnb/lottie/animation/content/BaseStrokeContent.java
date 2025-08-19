package com.airbnb.lottie.animation.content;

import X.AbstractC2366621Hdp;
import X.AbstractC2367111Hec;
import X.C1HXM;
import X.C2366561Hdj;
import X.C2366661Hdt;
import X.C2366901HeH;
import X.C2366921HeJ;
import X.C2366971HeO;
import X.C2367121Hed;
import X.C2367161Heh;
import X.C2367371Hf2;
import X.C2368421Hgj;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes49.dex */
public abstract class BaseStrokeContent implements C1HXM, KeyPathElementContent, DrawingContent {
    public AbstractC2367111Hec<ColorFilter, ColorFilter> colorFilterAnimation;
    public final List<AbstractC2367111Hec<?, Float>> dashPatternAnimations;
    public final AbstractC2367111Hec<?, Float> dashPatternOffsetAnimation;
    public final float[] dashPatternValues;
    public final AbstractC2366621Hdp layer;
    public final LottieDrawable lottieDrawable;
    public final AbstractC2367111Hec<?, Integer> opacityAnimation;
    public final Paint paint;
    public final AbstractC2367111Hec<?, Float> widthAnimation;
    public final PathMeasure pm = new PathMeasure();
    public final Path path = new Path();
    public final Path trimPathPath = new Path();
    public final RectF rect = new RectF();
    public final List<PathGroup> pathGroups = new ArrayList();

    @Override // X.C1HXM
    public void onValueChanged() {
        this.lottieDrawable.invalidateSelf();
    }

    public static final class PathGroup {
        public final List<PathContent> paths;
        public final TrimPathContent trimPath;

        public PathGroup(TrimPathContent trimPathContent) {
            this.paths = new ArrayList();
            this.trimPath = trimPathContent;
        }
    }

    private void applyDashPatternIfNeeded(Matrix matrix) {
        L.beginSection("StrokeContent#applyDashPattern");
        if (this.dashPatternAnimations.isEmpty()) {
            L.endSection("StrokeContent#applyDashPattern");
            return;
        }
        float fLJ = C2367371Hf2.LJ(matrix);
        for (int i = 0; i < this.dashPatternAnimations.size(); i++) {
            this.dashPatternValues[i] = this.dashPatternAnimations.get(i).LJI().floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.dashPatternValues;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.dashPatternValues;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.dashPatternValues;
            fArr3[i] = fArr3[i] * fLJ;
        }
        float fFloatValue = 0.0f;
        if (C2368421Hgj.LIZJ.LIZ) {
            AbstractC2367111Hec<?, Float> abstractC2367111Hec = this.dashPatternOffsetAnimation;
            if (abstractC2367111Hec != null) {
                fFloatValue = abstractC2367111Hec.LJI().floatValue() * fLJ;
            }
        } else {
            AbstractC2367111Hec<?, Float> abstractC2367111Hec2 = this.dashPatternOffsetAnimation;
            if (abstractC2367111Hec2 != null) {
                fFloatValue = abstractC2367111Hec2.LJI().floatValue();
            }
        }
        this.paint.setPathEffect(new DashPathEffect(this.dashPatternValues, fFloatValue));
        L.endSection("StrokeContent#applyDashPattern");
    }

    @Override // com.airbnb.lottie.animation.content.KeyPathElementContent, X.InterfaceC2366191Hd8
    public <T> void addValueCallback(T t2, LottieValueCallback<T> lottieValueCallback) {
        AbstractC2367111Hec<ColorFilter, ColorFilter> abstractC2367111Hec;
        if (t2 == LottieProperty.LIZLLL) {
            this.opacityAnimation.LJIIJ(lottieValueCallback);
            return;
        }
        if (t2 == LottieProperty.LJIIJ) {
            this.widthAnimation.LJIIJ(lottieValueCallback);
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
        this.layer.LIZ(this.colorFilterAnimation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    @Override // com.airbnb.lottie.animation.content.Content
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setContents(java.util.List<com.airbnb.lottie.animation.content.Content> r9, java.util.List<com.airbnb.lottie.animation.content.Content> r10) {
        /*
            r8 = this;
            int r0 = r9.size()
            int r3 = r0 + (-1)
            r7 = 0
            r6 = r7
        L8:
            if (r3 < 0) goto L22
            java.lang.Object r2 = r9.get(r3)
            com.airbnb.lottie.animation.content.Content r2 = (com.airbnb.lottie.animation.content.Content) r2
            boolean r0 = r2 instanceof com.airbnb.lottie.animation.content.TrimPathContent
            if (r0 == 0) goto L1f
            com.airbnb.lottie.animation.content.TrimPathContent r2 = (com.airbnb.lottie.animation.content.TrimPathContent) r2
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r1 = r2.getType()
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r0 = com.airbnb.lottie.model.content.ShapeTrimPath.Type.Individually
            if (r1 != r0) goto L1f
            r6 = r2
        L1f:
            int r3 = r3 + (-1)
            goto L8
        L22:
            if (r6 == 0) goto L27
            r6.addListener(r8)
        L27:
            int r0 = r10.size()
            int r5 = r0 + (-1)
            r4 = r7
        L2e:
            if (r5 < 0) goto L68
            java.lang.Object r3 = r10.get(r5)
            com.airbnb.lottie.animation.content.Content r3 = (com.airbnb.lottie.animation.content.Content) r3
            boolean r0 = r3 instanceof com.airbnb.lottie.animation.content.TrimPathContent
            if (r0 == 0) goto L57
            r2 = r3
            com.airbnb.lottie.animation.content.TrimPathContent r2 = (com.airbnb.lottie.animation.content.TrimPathContent) r2
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r1 = r2.getType()
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r0 = com.airbnb.lottie.model.content.ShapeTrimPath.Type.Individually
            if (r1 != r0) goto L57
            if (r4 == 0) goto L4c
            java.util.List<com.airbnb.lottie.animation.content.BaseStrokeContent$PathGroup> r0 = r8.pathGroups
            r0.add(r4)
        L4c:
            com.airbnb.lottie.animation.content.BaseStrokeContent$PathGroup r4 = new com.airbnb.lottie.animation.content.BaseStrokeContent$PathGroup
            r4.<init>(r2)
            r2.addListener(r8)
        L54:
            int r5 = r5 + (-1)
            goto L2e
        L57:
            boolean r0 = r3 instanceof com.airbnb.lottie.animation.content.PathContent
            if (r0 == 0) goto L54
            if (r4 != 0) goto L62
            com.airbnb.lottie.animation.content.BaseStrokeContent$PathGroup r4 = new com.airbnb.lottie.animation.content.BaseStrokeContent$PathGroup
            r4.<init>(r6)
        L62:
            java.util.List<com.airbnb.lottie.animation.content.PathContent> r0 = r4.paths
            r0.add(r3)
            goto L54
        L68:
            if (r4 == 0) goto L6f
            java.util.List<com.airbnb.lottie.animation.content.BaseStrokeContent$PathGroup> r0 = r8.pathGroups
            r0.add(r4)
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.animation.content.BaseStrokeContent.setContents(java.util.List, java.util.List):void");
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix) {
        float fFloatValue;
        L.beginSection("StrokeContent#getBounds");
        this.path.reset();
        for (int i = 0; i < this.pathGroups.size(); i++) {
            PathGroup pathGroup = this.pathGroups.get(i);
            for (int i2 = 0; i2 < pathGroup.paths.size(); i2++) {
                this.path.addPath(pathGroup.paths.get(i2).getPath(), matrix);
            }
        }
        this.path.computeBounds(this.rect, false);
        if (C2368421Hgj.LIZJ.LIZ) {
            fFloatValue = ((C2366971HeO) this.widthAnimation).LJIIJJI();
        } else {
            fFloatValue = this.widthAnimation.LJI().floatValue();
        }
        RectF rectF2 = this.rect;
        float f = fFloatValue / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.rect);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        L.endSection("StrokeContent#getBounds");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void applyTrimPath(android.graphics.Canvas r18, com.airbnb.lottie.animation.content.BaseStrokeContent.PathGroup r19, android.graphics.Matrix r20) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.animation.content.BaseStrokeContent.applyTrimPath(android.graphics.Canvas, com.airbnb.lottie.animation.content.BaseStrokeContent$PathGroup, android.graphics.Matrix):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void draw(Canvas canvas, Matrix matrix, int i) {
        int iIntValue;
        Integer valueInternal;
        L.beginSection("StrokeContent#draw");
        if (C2368421Hgj.LIZJ.LIZ) {
            float[] fArr = C2367371Hf2.LJ.get();
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = 37394.73f;
            fArr[3] = 39575.234f;
            matrix.mapPoints(fArr);
            if (fArr[0] != fArr[2] && fArr[1] != fArr[3]) {
                float f = i / 255.0f;
                AbstractC2367111Hec<?, Integer> abstractC2367111Hec = this.opacityAnimation;
                C2367121Hed<?> c2367121HedLIZIZ = abstractC2367111Hec.LIZIZ();
                float fLIZLLL = abstractC2367111Hec.LIZLLL();
                if (c2367121HedLIZIZ.LIZIZ != 0 && c2367121HedLIZIZ.LIZJ != 0) {
                    LottieValueCallback<Integer> lottieValueCallback = abstractC2367111Hec.LJFF;
                    if (lottieValueCallback != null && (valueInternal = lottieValueCallback.getValueInternal(c2367121HedLIZIZ.LJ, c2367121HedLIZIZ.LJFF.floatValue(), c2367121HedLIZIZ.LIZIZ, c2367121HedLIZIZ.LIZJ, fLIZLLL, abstractC2367111Hec.LJ(), abstractC2367111Hec.LJ)) != null) {
                        iIntValue = valueInternal.intValue();
                    } else {
                        if (c2367121HedLIZIZ.LJIIIIZZ == 784923401) {
                            c2367121HedLIZIZ.LJIIIIZZ = ((Integer) c2367121HedLIZIZ.LIZIZ).intValue();
                        }
                        int i2 = c2367121HedLIZIZ.LJIIIIZZ;
                        if (c2367121HedLIZIZ.LJIIIZ == 784923401) {
                            c2367121HedLIZIZ.LJIIIZ = ((Integer) c2367121HedLIZIZ.LIZJ).intValue();
                        }
                        iIntValue = (int) (i2 + (fLIZLLL * (c2367121HedLIZIZ.LJIIIZ - i2)));
                    }
                    this.paint.setAlpha(Math.max(0, Math.min(255, (int) (((f * iIntValue) / 100.0f) * 255.0f))));
                    this.paint.setStrokeWidth(((C2366971HeO) this.widthAnimation).LJIIJJI() * C2367371Hf2.LJ(matrix));
                } else {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
            } else {
                L.endSection("StrokeContent#draw");
                return;
            }
        } else {
            this.paint.setAlpha(Math.max(0, Math.min(255, (int) ((((i / 255.0f) * this.opacityAnimation.LJI().intValue()) / 100.0f) * 255.0f))));
            this.paint.setStrokeWidth(this.widthAnimation.LJI().floatValue() * C2367371Hf2.LJ(matrix));
        }
        if (this.paint.getStrokeWidth() <= 0.0f) {
            L.endSection("StrokeContent#draw");
            return;
        }
        applyDashPatternIfNeeded(matrix);
        AbstractC2367111Hec<ColorFilter, ColorFilter> abstractC2367111Hec2 = this.colorFilterAnimation;
        if (abstractC2367111Hec2 != null) {
            this.paint.setColorFilter(abstractC2367111Hec2.LJI());
        }
        for (int i3 = 0; i3 < this.pathGroups.size(); i3++) {
            PathGroup pathGroup = this.pathGroups.get(i3);
            if (pathGroup.trimPath != null) {
                applyTrimPath(canvas, pathGroup, matrix);
            } else {
                L.beginSection("StrokeContent#buildPath");
                this.path.reset();
                for (int size = pathGroup.paths.size() - 1; size >= 0; size--) {
                    this.path.addPath(pathGroup.paths.get(size).getPath(), matrix);
                }
                L.endSection("StrokeContent#buildPath");
                L.beginSection("StrokeContent#drawPath");
                canvas.drawPath(this.path, this.paint);
                L.endSection("StrokeContent#drawPath");
            }
        }
        L.endSection("StrokeContent#draw");
    }

    @Override // com.airbnb.lottie.animation.content.KeyPathElementContent, X.InterfaceC2366191Hd8
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        C2366561Hdj.LIZLLL(keyPath, i, list, keyPath2, this);
    }

    public BaseStrokeContent(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp, Paint.Cap cap, Paint.Join join, float f, C2366921HeJ c2366921HeJ, C2366901HeH c2366901HeH, List<C2366901HeH> list, C2366901HeH c2366901HeH2) {
        if (C2368421Hgj.LIZJ.LIZ) {
            this.paint = new C2366661Hdt(1);
        } else {
            this.paint = new Paint(1);
        }
        this.lottieDrawable = lottieDrawable;
        this.layer = abstractC2366621Hdp;
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeCap(cap);
        this.paint.setStrokeJoin(join);
        this.paint.setStrokeMiter(f);
        this.opacityAnimation = c2366921HeJ.LIZ();
        this.widthAnimation = c2366901HeH.LIZ();
        if (c2366901HeH2 == null) {
            this.dashPatternOffsetAnimation = null;
        } else {
            this.dashPatternOffsetAnimation = c2366901HeH2.LIZ();
        }
        this.dashPatternAnimations = new ArrayList(list.size());
        this.dashPatternValues = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.dashPatternAnimations.add(list.get(i).LIZ());
        }
        abstractC2366621Hdp.LIZ(this.opacityAnimation);
        abstractC2366621Hdp.LIZ(this.widthAnimation);
        for (int i2 = 0; i2 < this.dashPatternAnimations.size(); i2++) {
            abstractC2366621Hdp.LIZ(this.dashPatternAnimations.get(i2));
        }
        AbstractC2367111Hec<?, Float> abstractC2367111Hec = this.dashPatternOffsetAnimation;
        if (abstractC2367111Hec != null) {
            abstractC2366621Hdp.LIZ(abstractC2367111Hec);
        }
        this.opacityAnimation.LIZ(this);
        this.widthAnimation.LIZ(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.dashPatternAnimations.get(i3).LIZ(this);
        }
        AbstractC2367111Hec<?, Float> abstractC2367111Hec2 = this.dashPatternOffsetAnimation;
        if (abstractC2367111Hec2 != null) {
            abstractC2367111Hec2.LIZ(this);
        }
    }
}
