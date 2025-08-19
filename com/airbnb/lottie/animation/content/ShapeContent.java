package com.airbnb.lottie.animation.content;

import X.AbstractC2366621Hdp;
import X.AbstractC2367111Hec;
import X.C1HXM;
import X.C2219721BnT;
import X.C2366051Hcu;
import X.C2367371Hf2;
import X.C2368421Hgj;
import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.List;

/* loaded from: classes49.dex */
public class ShapeContent implements PathContent, C1HXM {
    public boolean isPathValid;
    public final LottieDrawable lottieDrawable;
    public final String name;
    public final Path path = new Path();
    public final AbstractC2367111Hec<?, Path> shapeAnimation;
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
        this.path.set(this.shapeAnimation.LJI());
        this.path.setFillType(Path.FillType.EVEN_ODD);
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

    public ShapeContent(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp, C2366051Hcu c2366051Hcu) {
        if (C2368421Hgj.LIZJ.LIZ) {
            this.trimPaths = new CompoundTrimPathContent();
        }
        this.name = c2366051Hcu.LIZ;
        this.lottieDrawable = lottieDrawable;
        AbstractC2367111Hec<C2219721BnT, Path> abstractC2367111HecLIZ = c2366051Hcu.LIZJ.LIZ();
        this.shapeAnimation = abstractC2367111HecLIZ;
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ);
        abstractC2367111HecLIZ.LIZ(this);
    }
}
