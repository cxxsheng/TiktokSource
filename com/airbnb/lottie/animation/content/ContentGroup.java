package com.airbnb.lottie.animation.content;

import X.AbstractC2366621Hdp;
import X.C1HXM;
import X.C1HXO;
import X.C2366021Hcr;
import X.C2366411HdU;
import X.C2366581Hdl;
import X.C2368421Hgj;
import X.InterfaceC2366191Hd8;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes49.dex */
public class ContentGroup implements DrawingContent, PathContent, C1HXM, InterfaceC2366191Hd8 {
    public final List<Content> contents;
    public final LottieDrawable lottieDrawable;
    public final Matrix matrix;
    public final String name;
    public final Path path;
    public List<PathContent> pathContents;
    public final RectF rect;
    public C2366411HdU transformAnimation;

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }

    @Override // X.C1HXM
    public void onValueChanged() {
        this.lottieDrawable.invalidateSelf();
    }

    public Matrix getTransformationMatrix() {
        C2366411HdU c2366411HdU = this.transformAnimation;
        if (c2366411HdU != null) {
            return c2366411HdU.LIZLLL();
        }
        this.matrix.reset();
        return this.matrix;
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
        this.matrix.reset();
        C2366411HdU c2366411HdU = this.transformAnimation;
        if (c2366411HdU != null) {
            this.matrix.set(c2366411HdU.LIZLLL());
        }
        this.path.reset();
        for (int size = this.contents.size() - 1; size >= 0; size--) {
            Content content = this.contents.get(size);
            if (content instanceof PathContent) {
                this.path.addPath(((PathContent) content).getPath(), this.matrix);
            }
        }
        return this.path;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<PathContent> getPathList() {
        if (this.pathContents == null) {
            this.pathContents = new ArrayList();
            for (int i = 0; i < this.contents.size(); i++) {
                Content content = this.contents.get(i);
                if (content instanceof PathContent) {
                    this.pathContents.add(content);
                }
            }
        }
        return this.pathContents;
    }

    public static C2366021Hcr findTransform(List<C1HXO> list) {
        for (int i = 0; i < list.size(); i++) {
            C1HXO c1hxo = list.get(i);
            if (c1hxo instanceof C2366021Hcr) {
                return (C2366021Hcr) c1hxo;
            }
        }
        return null;
    }

    @Override // X.InterfaceC2366191Hd8
    public <T> void addValueCallback(T t2, LottieValueCallback<T> lottieValueCallback) {
        C2366411HdU c2366411HdU = this.transformAnimation;
        if (c2366411HdU != null) {
            c2366411HdU.LIZJ(t2, lottieValueCallback);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.contents.size());
        arrayList.addAll(list);
        for (int size = this.contents.size() - 1; size >= 0; size--) {
            Content content = this.contents.get(size);
            content.setContents(arrayList, this.contents.subList(0, size));
            arrayList.add(content);
        }
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix) {
        this.matrix.set(matrix);
        C2366411HdU c2366411HdU = this.transformAnimation;
        if (c2366411HdU != null) {
            this.matrix.preConcat(c2366411HdU.LIZLLL());
        }
        this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.contents.size() - 1; size >= 0; size--) {
            Content content = this.contents.get(size);
            if (content instanceof DrawingContent) {
                DrawingContent drawingContent = (DrawingContent) content;
                drawingContent.getBounds(this.rect, this.matrix);
                if (C2368421Hgj.LIZJ.LIZ) {
                    drawingContent.getBounds(this.rect, this.matrix);
                    rectF.union(this.rect);
                } else if (rectF.isEmpty()) {
                    rectF.set(this.rect);
                } else {
                    rectF.set(Math.min(rectF.left, this.rect.left), Math.min(rectF.top, this.rect.top), Math.max(rectF.right, this.rect.right), Math.max(rectF.bottom, this.rect.bottom));
                }
            }
        }
    }

    public ContentGroup(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp, C2366581Hdl c2366581Hdl) {
        this(lottieDrawable, abstractC2366621Hdp, c2366581Hdl.LIZ, contentsFromModels(lottieDrawable, abstractC2366621Hdp, c2366581Hdl.LIZIZ), findTransform(c2366581Hdl.LIZIZ));
    }

    public static List<Content> contentsFromModels(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp, List<C1HXO> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            Content contentLIZ = list.get(i).LIZ(lottieDrawable, abstractC2366621Hdp);
            if (contentLIZ != null) {
                arrayList.add(contentLIZ);
            }
        }
        return arrayList;
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void draw(Canvas canvas, Matrix matrix, int i) {
        this.matrix.set(matrix);
        C2366411HdU c2366411HdU = this.transformAnimation;
        if (c2366411HdU != null) {
            this.matrix.preConcat(c2366411HdU.LIZLLL());
            i = (int) ((((LJI().intValue() / 100.0f) * i) / 255.0f) * 255.0f);
        }
        int size = this.contents.size();
        while (true) {
            size--;
            if (size >= 0) {
                Content content = this.contents.get(size);
                if (content instanceof DrawingContent) {
                    ((DrawingContent) content).draw(canvas, this.matrix, i);
                }
            } else {
                return;
            }
        }
    }

    @Override // X.InterfaceC2366191Hd8
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        if (!keyPath.matches(getName(), i)) {
            return;
        }
        if (!"__container".equals(getName())) {
            keyPath2 = keyPath2.addKey(getName());
            if (keyPath.fullyResolvesTo(getName(), i)) {
                list.add(keyPath2.resolve(this));
            }
        }
        if (keyPath.propagateToChildren(getName(), i)) {
            int iIncrementDepthBy = i + keyPath.incrementDepthBy(getName(), i);
            for (int i2 = 0; i2 < this.contents.size(); i2++) {
                Content content = this.contents.get(i2);
                if (content instanceof InterfaceC2366191Hd8) {
                    ((InterfaceC2366191Hd8) content).resolveKeyPath(keyPath, iIncrementDepthBy, list, keyPath2);
                }
            }
        }
    }

    public ContentGroup(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp, String str, List<Content> list, C2366021Hcr c2366021Hcr) {
        this.matrix = new Matrix();
        this.path = new Path();
        this.rect = new RectF();
        this.name = str;
        this.lottieDrawable = lottieDrawable;
        this.contents = list;
        if (c2366021Hcr != null) {
            C2366411HdU c2366411HdU = new C2366411HdU(c2366021Hcr);
            this.transformAnimation = c2366411HdU;
            c2366411HdU.LIZ(abstractC2366621Hdp);
            this.transformAnimation.LIZIZ(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            Content content = list.get(size);
            if (content instanceof GreedyContent) {
                arrayList.add(content);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((GreedyContent) arrayList.get(size2)).absorbContent(list.listIterator(list.size()));
        }
    }
}
