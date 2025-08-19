package com.airbnb.lottie.animation.content;

import X.AbstractC2366621Hdp;
import X.AbstractC2367111Hec;
import X.C1HXM;
import X.C2366031Hcs;
import X.C2366561Hdj;
import X.C2367371Hf2;
import X.C2368421Hgj;
import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* loaded from: classes49.dex */
public class EllipseContent implements PathContent, C1HXM, KeyPathElementContent {
    public final C2366031Hcs circleShape;
    public boolean isPathValid;
    public final LottieDrawable lottieDrawable;
    public final String name;
    public final Path path = new Path();
    public final AbstractC2367111Hec<?, PointF> positionAnimation;
    public final AbstractC2367111Hec<?, PointF> sizeAnimation;
    public TrimPathContent trimPath;
    public CompoundTrimPathContent trimPaths;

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
        CompoundTrimPathContent compoundTrimPathContent;
        if (this.isPathValid) {
            return this.path;
        }
        this.path.reset();
        PointF pointFLJI = this.sizeAnimation.LJI();
        float f = pointFLJI.x / 2.0f;
        float f2 = pointFLJI.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.path.reset();
        if (this.circleShape.LIZLLL) {
            float f5 = -f2;
            this.path.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.path.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.path.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.path.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.path.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.path.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.path.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.path.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.path.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.path.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointFLJI2 = this.positionAnimation.LJI();
        this.path.offset(pointFLJI2.x, pointFLJI2.y);
        this.path.close();
        if (C2368421Hgj.LIZJ.LIZ && (compoundTrimPathContent = this.trimPaths) != null) {
            compoundTrimPathContent.apply(this.path);
        } else {
            C2367371Hf2.LIZIZ(this.path, this.trimPath);
        }
        this.isPathValid = true;
        return this.path;
    }

    @Override // com.airbnb.lottie.animation.content.KeyPathElementContent, X.InterfaceC2366191Hd8
    public <T> void addValueCallback(T t2, LottieValueCallback<T> lottieValueCallback) {
        if (t2 == LottieProperty.LJI) {
            this.sizeAnimation.LJIIJ(lottieValueCallback);
        } else {
            if (t2 != LottieProperty.LJII) {
                return;
            }
            this.positionAnimation.LJIIJ(lottieValueCallback);
        }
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

    public EllipseContent(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp, C2366031Hcs c2366031Hcs) {
        if (C2368421Hgj.LIZJ.LIZ) {
            this.trimPaths = new CompoundTrimPathContent();
        }
        this.name = c2366031Hcs.LIZ;
        this.lottieDrawable = lottieDrawable;
        AbstractC2367111Hec<PointF, PointF> abstractC2367111HecLIZ = c2366031Hcs.LIZJ.LIZ();
        this.sizeAnimation = abstractC2367111HecLIZ;
        AbstractC2367111Hec<PointF, PointF> abstractC2367111HecLIZ2 = c2366031Hcs.LIZIZ.LIZ();
        this.positionAnimation = abstractC2367111HecLIZ2;
        this.circleShape = c2366031Hcs;
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ);
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ2);
        abstractC2367111HecLIZ.LIZ(this);
        abstractC2367111HecLIZ2.LIZ(this);
    }

    @Override // com.airbnb.lottie.animation.content.KeyPathElementContent, X.InterfaceC2366191Hd8
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        C2366561Hdj.LIZLLL(keyPath, i, list, keyPath2, this);
    }
}
