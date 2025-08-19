package com.airbnb.lottie.animation.content;

import X.AbstractC2366621Hdp;
import X.AbstractC2367111Hec;
import X.C1HXM;
import X.C1HXT;
import X.C2366021Hcr;
import X.C2366411HdU;
import X.C2366561Hdj;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes49.dex */
public class RepeaterContent implements DrawingContent, PathContent, GreedyContent, C1HXM, KeyPathElementContent {
    public ContentGroup contentGroup;
    public final AbstractC2367111Hec<Float, Float> copies;
    public final AbstractC2366621Hdp layer;
    public final LottieDrawable lottieDrawable;
    public final String name;
    public final AbstractC2367111Hec<Float, Float> offset;
    public final C2366411HdU transform;
    public final Matrix matrix = new Matrix();
    public final Path path = new Path();

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }

    @Override // X.C1HXM
    public void onValueChanged() {
        this.lottieDrawable.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
        Path path = this.contentGroup.getPath();
        this.path.reset();
        float fFloatValue = this.copies.LJI().floatValue();
        float fFloatValue2 = this.offset.LJI().floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.matrix.set(this.transform.LJ(i + fFloatValue2));
            this.path.addPath(path, this.matrix);
        }
        return this.path;
    }

    @Override // com.airbnb.lottie.animation.content.GreedyContent
    public void absorbContent(ListIterator<Content> listIterator) {
        if (this.contentGroup != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.contentGroup = new ContentGroup(this.lottieDrawable, this.layer, "Repeater", arrayList, null);
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix) {
        this.contentGroup.getBounds(rectF, matrix);
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        this.contentGroup.setContents(list, list2);
    }

    @Override // com.airbnb.lottie.animation.content.KeyPathElementContent, X.InterfaceC2366191Hd8
    public <T> void addValueCallback(T t2, LottieValueCallback<T> lottieValueCallback) {
        if (this.transform.LIZJ(t2, lottieValueCallback)) {
            return;
        }
        if (t2 == LottieProperty.LJIIL) {
            this.copies.LJIIJ(lottieValueCallback);
        } else {
            if (t2 != LottieProperty.LJIILIIL) {
                return;
            }
            this.offset.LJIIJ(lottieValueCallback);
        }
    }

    public RepeaterContent(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp, C1HXT c1hxt) {
        this.lottieDrawable = lottieDrawable;
        this.layer = abstractC2366621Hdp;
        this.name = c1hxt.LIZ;
        AbstractC2367111Hec<Float, Float> abstractC2367111HecLIZ = c1hxt.LIZIZ.LIZ();
        this.copies = abstractC2367111HecLIZ;
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ);
        abstractC2367111HecLIZ.LIZ(this);
        AbstractC2367111Hec<Float, Float> abstractC2367111HecLIZ2 = c1hxt.LIZJ.LIZ();
        this.offset = abstractC2367111HecLIZ2;
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ2);
        abstractC2367111HecLIZ2.LIZ(this);
        C2366021Hcr c2366021Hcr = c1hxt.LIZLLL;
        c2366021Hcr.getClass();
        C2366411HdU c2366411HdU = new C2366411HdU(c2366021Hcr);
        this.transform = c2366411HdU;
        c2366411HdU.LIZ(abstractC2366621Hdp);
        c2366411HdU.LIZIZ(this);
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void draw(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = this.copies.LJI().floatValue();
        float fFloatValue2 = this.offset.LJI().floatValue();
        float fFloatValue3 = this.transform.LJI.LJI().floatValue() / 100.0f;
        float fFloatValue4 = this.transform.LJII.LJI().floatValue() / 100.0f;
        int i2 = (int) fFloatValue;
        while (true) {
            i2--;
            if (i2 >= 0) {
                this.matrix.set(matrix);
                float f = i2;
                this.matrix.preConcat(this.transform.LJ(f + fFloatValue2));
                this.contentGroup.draw(canvas, this.matrix, (int) (i * (((f / fFloatValue) * (fFloatValue4 - fFloatValue3)) + fFloatValue3)));
            } else {
                return;
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.KeyPathElementContent, X.InterfaceC2366191Hd8
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        C2366561Hdj.LIZLLL(keyPath, i, list, keyPath2, this);
    }
}
