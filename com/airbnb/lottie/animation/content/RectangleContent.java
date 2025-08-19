package com.airbnb.lottie.animation.content;

import X.AbstractC2366621Hdp;
import X.AbstractC2367111Hec;
import X.C1HXM;
import X.C2366041Hct;
import X.C2366561Hdj;
import X.C2367371Hf2;
import X.C2368421Hgj;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* loaded from: classes49.dex */
public class RectangleContent implements C1HXM, KeyPathElementContent, PathContent {
    public final AbstractC2367111Hec<?, Float> cornerRadiusAnimation;
    public boolean isPathValid;
    public final LottieDrawable lottieDrawable;
    public final String name;
    public final AbstractC2367111Hec<?, PointF> positionAnimation;
    public final AbstractC2367111Hec<?, PointF> sizeAnimation;
    public TrimPathContent trimPath;
    public CompoundTrimPathContent trimPaths;
    public final Path path = new Path();
    public final RectF rect = new RectF();

    @Override // com.airbnb.lottie.animation.content.KeyPathElementContent, X.InterfaceC2366191Hd8
    public <T> void addValueCallback(T t2, LottieValueCallback<T> lottieValueCallback) {
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }

    @Override // X.C1HXM
    public void onValueChanged() {
        invalidate();
    }

    private void invalidate() {
        this.isPathValid = false;
        this.lottieDrawable.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
        float fFloatValue;
        CompoundTrimPathContent compoundTrimPathContent;
        if (this.isPathValid) {
            return this.path;
        }
        this.path.reset();
        PointF pointFLJI = this.sizeAnimation.LJI();
        float f = pointFLJI.x / 2.0f;
        float f2 = pointFLJI.y / 2.0f;
        AbstractC2367111Hec<?, Float> abstractC2367111Hec = this.cornerRadiusAnimation;
        if (abstractC2367111Hec == null) {
            fFloatValue = 0.0f;
        } else {
            fFloatValue = abstractC2367111Hec.LJI().floatValue();
        }
        float fMin = Math.min(f, f2);
        if (fFloatValue > fMin) {
            fFloatValue = fMin;
        }
        PointF pointFLJI2 = this.positionAnimation.LJI();
        this.path.moveTo(pointFLJI2.x + f, (pointFLJI2.y - f2) + fFloatValue);
        this.path.lineTo(pointFLJI2.x + f, (pointFLJI2.y + f2) - fFloatValue);
        if (fFloatValue > 0.0f) {
            RectF rectF = this.rect;
            float f3 = pointFLJI2.x;
            float f4 = fFloatValue * 2.0f;
            float f5 = pointFLJI2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.path.arcTo(this.rect, 0.0f, 90.0f, false);
        }
        this.path.lineTo((pointFLJI2.x - f) + fFloatValue, pointFLJI2.y + f2);
        if (fFloatValue > 0.0f) {
            RectF rectF2 = this.rect;
            float f6 = pointFLJI2.x;
            float f7 = pointFLJI2.y;
            float f8 = fFloatValue * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.path.arcTo(this.rect, 90.0f, 90.0f, false);
        }
        this.path.lineTo(pointFLJI2.x - f, (pointFLJI2.y - f2) + fFloatValue);
        if (fFloatValue > 0.0f) {
            RectF rectF3 = this.rect;
            float f9 = pointFLJI2.x;
            float f10 = pointFLJI2.y;
            float f11 = fFloatValue * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.path.arcTo(this.rect, 180.0f, 90.0f, false);
        }
        this.path.lineTo((pointFLJI2.x + f) - fFloatValue, pointFLJI2.y - f2);
        if (fFloatValue > 0.0f) {
            RectF rectF4 = this.rect;
            float f12 = pointFLJI2.x;
            float f13 = fFloatValue * 2.0f;
            float f14 = pointFLJI2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.path.arcTo(this.rect, 270.0f, 90.0f, false);
        }
        this.path.close();
        if (C2368421Hgj.LIZJ.LIZ && (compoundTrimPathContent = this.trimPaths) != null) {
            compoundTrimPathContent.apply(this.path);
        } else {
            C2367371Hf2.LIZIZ(this.path, this.trimPath);
        }
        this.isPathValid = true;
        return this.path;
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        CompoundTrimPathContent compoundTrimPathContent;
        for (int i = 0; i < list.size(); i++) {
            Content content = list.get(i);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.getType() == ShapeTrimPath.Type.Simultaneously) {
                    if (C2368421Hgj.LIZJ.LIZ && (compoundTrimPathContent = this.trimPaths) != null) {
                        compoundTrimPathContent.addTrimPath(trimPathContent);
                        trimPathContent.addListener(this);
                    } else {
                        this.trimPath = trimPathContent;
                        trimPathContent.addListener(this);
                    }
                }
            }
        }
    }

    public RectangleContent(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp, C2366041Hct c2366041Hct) {
        if (C2368421Hgj.LIZJ.LIZ) {
            this.trimPaths = new CompoundTrimPathContent();
        }
        this.name = c2366041Hct.LIZ;
        this.lottieDrawable = lottieDrawable;
        AbstractC2367111Hec<PointF, PointF> abstractC2367111HecLIZ = c2366041Hct.LIZIZ.LIZ();
        this.positionAnimation = abstractC2367111HecLIZ;
        AbstractC2367111Hec<PointF, PointF> abstractC2367111HecLIZ2 = c2366041Hct.LIZJ.LIZ();
        this.sizeAnimation = abstractC2367111HecLIZ2;
        AbstractC2367111Hec<Float, Float> abstractC2367111HecLIZ3 = c2366041Hct.LIZLLL.LIZ();
        this.cornerRadiusAnimation = abstractC2367111HecLIZ3;
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ);
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ2);
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ3);
        abstractC2367111HecLIZ.LIZ(this);
        abstractC2367111HecLIZ2.LIZ(this);
        abstractC2367111HecLIZ3.LIZ(this);
    }

    @Override // com.airbnb.lottie.animation.content.KeyPathElementContent, X.InterfaceC2366191Hd8
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        C2366561Hdj.LIZLLL(keyPath, i, list, keyPath2, this);
    }
}
