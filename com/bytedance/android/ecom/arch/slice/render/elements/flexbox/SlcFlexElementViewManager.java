package com.bytedance.android.ecom.arch.slice.render.elements.flexbox;

import X.C0DZ4;
import X.C1870860yfx;
import X.C283300Awn;
import android.content.Context;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaMeasureOutput;
import com.facebook.yoga.YogaNode;
import java.util.List;
import java.util.Map;

/* loaded from: classes53.dex */
public class SlcFlexElementViewManager extends BaseSlcViewGroupManager<C283300Awn> {
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public void onUpdateProp(Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final YogaNode onCreateYogaNode() {
        return C1870860yfx.LJ(this, false);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void setSlcPadding(List<Float> list) {
        SlcViewExtensionsKt.LJIIIIZZ(this, list);
    }

    public SlcFlexElementViewManager(SlcTemplateContext slcTemplateContext) {
        super(slcTemplateContext);
        this.L = "row";
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    /* renamed from: LJIL, reason: merged with bridge method [inline-methods] */
    public void onAfterCreateView(C283300Awn c283300Awn) {
        super.onAfterCreateView(c283300Awn);
        c283300Awn.a = this.f;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public C283300Awn onCreateView(Context context) {
        return new C283300Awn(context);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void setSlcPaddingAndBorder$slice_render_release(List<?> list, float f) {
        this.f.setBorder(YogaEdge.ALL, SlcDimensExtensionsKt.slcDp(Float.valueOf(f), getTemplateContext().getTemplateDisplayMetrics()));
        SlcViewExtensionsKt.LJIIIIZZ(this, C0DZ4.LIZLLL(list));
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final long measure(float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2) {
        return YogaMeasureOutput.make(0, 0);
    }
}
