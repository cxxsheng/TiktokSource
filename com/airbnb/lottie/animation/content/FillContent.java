package com.airbnb.lottie.animation.content;

import X.AbstractC2366621Hdp;
import X.AbstractC2367111Hec;
import X.C1HXM;
import X.C2366061Hcv;
import X.C2366561Hdj;
import X.C2367161Heh;
import X.C2368421Hgj;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes49.dex */
public class FillContent implements DrawingContent, C1HXM, KeyPathElementContent {
    public final AbstractC2367111Hec<Integer, Integer> colorAnimation;
    public AbstractC2367111Hec<ColorFilter, ColorFilter> colorFilterAnimation;
    public final AbstractC2366621Hdp layer;
    public final LottieDrawable lottieDrawable;
    public final String name;
    public final AbstractC2367111Hec<Integer, Integer> opacityAnimation;
    public final Paint paint;
    public final Path path;
    public final List<PathContent> paths;

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }

    @Override // X.C1HXM
    public void onValueChanged() {
        this.lottieDrawable.invalidateSelf();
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

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix) {
        this.path.reset();
        for (int i = 0; i < this.paths.size(); i++) {
            this.path.addPath(this.paths.get(i).getPath(), matrix);
        }
        this.path.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.airbnb.lottie.animation.content.KeyPathElementContent, X.InterfaceC2366191Hd8
    public <T> void addValueCallback(T t2, LottieValueCallback<T> lottieValueCallback) {
        AbstractC2367111Hec<ColorFilter, ColorFilter> abstractC2367111Hec;
        if (t2 == LottieProperty.LIZ) {
            this.colorAnimation.LJIIJ(lottieValueCallback);
            return;
        }
        if (t2 == LottieProperty.LIZLLL) {
            this.opacityAnimation.LJIIJ(lottieValueCallback);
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

    public FillContent(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp, C2366061Hcv c2366061Hcv) {
        Path path = new Path();
        this.path = path;
        this.paint = new Paint(1);
        this.paths = new ArrayList();
        this.layer = abstractC2366621Hdp;
        this.name = c2366061Hcv.LIZJ;
        this.lottieDrawable = lottieDrawable;
        if (c2366061Hcv.LIZLLL != null && c2366061Hcv.LJ != null) {
            path.setFillType(c2366061Hcv.LIZIZ);
            AbstractC2367111Hec<Integer, Integer> abstractC2367111HecLIZ = c2366061Hcv.LIZLLL.LIZ();
            this.colorAnimation = abstractC2367111HecLIZ;
            abstractC2367111HecLIZ.LIZ(this);
            abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ);
            AbstractC2367111Hec<Integer, Integer> abstractC2367111HecLIZ2 = c2366061Hcv.LJ.LIZ();
            this.opacityAnimation = abstractC2367111HecLIZ2;
            abstractC2367111HecLIZ2.LIZ(this);
            abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ2);
            return;
        }
        this.colorAnimation = null;
        this.opacityAnimation = null;
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void draw(Canvas canvas, Matrix matrix, int i) {
        L.beginSection("FillContent#draw");
        this.paint.setColor(this.colorAnimation.LJI().intValue());
        Paint paint = this.paint;
        int iMin = Math.min(255, (int) ((((i / 255.0f) * this.opacityAnimation.LJI().intValue()) / 100.0f) * 255.0f));
        paint.setAlpha(Math.max(0, iMin));
        AbstractC2367111Hec<ColorFilter, ColorFilter> abstractC2367111Hec = this.colorFilterAnimation;
        if (abstractC2367111Hec != null) {
            this.paint.setColorFilter(abstractC2367111Hec.LJI());
        }
        this.path.reset();
        for (int i2 = 0; i2 < this.paths.size(); i2++) {
            this.path.addPath(this.paths.get(i2).getPath(), matrix);
        }
        canvas.drawPath(this.path, this.paint);
        L.endSection("FillContent#draw");
    }

    @Override // com.airbnb.lottie.animation.content.KeyPathElementContent, X.InterfaceC2366191Hd8
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        C2366561Hdj.LIZLLL(keyPath, i, list, keyPath2, this);
    }
}
