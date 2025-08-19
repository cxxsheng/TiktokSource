package com.bytedance.android.ecom.arch.slice.render.elements;

import X.C1885230z38;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import java.util.List;

/* loaded from: classes32.dex */
public abstract class BaseSlcContentViewManager<ContentViewType extends View> extends BaseSlcViewManager<SlcElementContainer> {
    public abstract ContentViewType onCreateContentView(Context context);

    public final ContentViewType getContentView() {
        ContentViewType contentviewtype = (ContentViewType) getView().getContentView();
        if (!(contentviewtype instanceof View)) {
            return null;
        }
        return contentviewtype;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public View onGetMeasureView() {
        View contentView = getContentView();
        if (contentView == null) {
            return getView();
        }
        return contentView;
    }

    public final ContentViewType getContentViewNotNull() {
        ContentViewType contentviewtype = (ContentViewType) getContentView();
        if (contentviewtype != null) {
            return contentviewtype;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public BaseSlcContentViewManager(SlcTemplateContext slcTemplateContext) {
        super(slcTemplateContext);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public void setSlcPadding(List<Float> list) {
        super.setSlcPadding(list);
        SlcViewExtensionsKt.LJIIIIZZ(this, list);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final SlcElementContainer onCreateView(Context context) {
        SlcElementContainer slcElementContainer = new SlcElementContainer(context);
        slcElementContainer.setContentView(onCreateContentView(context));
        return slcElementContainer;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final C1885230z38 LIZIZ(MotionEvent motionEvent) {
        if (getView().dispatchHoverEvent(motionEvent)) {
            return new C1885230z38(this, true);
        }
        return null;
    }
}
