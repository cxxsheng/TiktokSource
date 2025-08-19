package com.airbnb.lottie.animation.content;

import X.AbstractC2366621Hdp;
import X.AbstractC2367111Hec;
import X.C1HXM;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes49.dex */
public class TrimPathContent implements Content, C1HXM {
    public final AbstractC2367111Hec<?, Float> endAnimation;
    public final List<C1HXM> listeners = new ArrayList();
    public final String name;
    public final AbstractC2367111Hec<?, Float> offsetAnimation;
    public final AbstractC2367111Hec<?, Float> startAnimation;
    public final ShapeTrimPath.Type type;

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
    }

    public AbstractC2367111Hec<?, Float> getEnd() {
        return this.endAnimation;
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }

    public AbstractC2367111Hec<?, Float> getOffset() {
        return this.offsetAnimation;
    }

    public AbstractC2367111Hec<?, Float> getStart() {
        return this.startAnimation;
    }

    public ShapeTrimPath.Type getType() {
        return this.type;
    }

    @Override // X.C1HXM
    public void onValueChanged() {
        for (int i = 0; i < this.listeners.size(); i++) {
            this.listeners.get(i).onValueChanged();
        }
    }

    public void addListener(C1HXM c1hxm) {
        this.listeners.add(c1hxm);
    }

    public TrimPathContent(AbstractC2366621Hdp abstractC2366621Hdp, ShapeTrimPath shapeTrimPath) {
        this.name = shapeTrimPath.LIZ;
        this.type = shapeTrimPath.LIZIZ;
        AbstractC2367111Hec<Float, Float> abstractC2367111HecLIZ = shapeTrimPath.LIZJ.LIZ();
        this.startAnimation = abstractC2367111HecLIZ;
        AbstractC2367111Hec<Float, Float> abstractC2367111HecLIZ2 = shapeTrimPath.LIZLLL.LIZ();
        this.endAnimation = abstractC2367111HecLIZ2;
        AbstractC2367111Hec<Float, Float> abstractC2367111HecLIZ3 = shapeTrimPath.LJ.LIZ();
        this.offsetAnimation = abstractC2367111HecLIZ3;
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ);
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ2);
        abstractC2366621Hdp.LIZ(abstractC2367111HecLIZ3);
        abstractC2367111HecLIZ.LIZ(this);
        abstractC2367111HecLIZ2.LIZ(this);
        abstractC2367111HecLIZ3.LIZ(this);
    }
}
