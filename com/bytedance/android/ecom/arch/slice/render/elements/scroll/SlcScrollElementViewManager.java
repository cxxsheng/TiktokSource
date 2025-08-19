package com.bytedance.android.ecom.arch.slice.render.elements.scroll;

import X.C0DZ4;
import X.C0E3P;
import X.C1870860yfx;
import X.C359560DwV;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.IActionKt;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaMeasureOutput;
import com.facebook.yoga.YogaNode;
import com.facebook.yoga.YogaOverflow;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class SlcScrollElementViewManager extends BaseSlcViewGroupManager<SlcScrollElementView> {
    public IAction M4;
    public C359560DwV N4;
    public C0E3P O4;

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public void onUpdateProp(Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager
    public final int getChildOffsetX() {
        return -Math.round(this.f.getLayoutBorder(YogaEdge.LEFT));
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager
    public final int getChildOffsetY() {
        return -Math.round(this.f.getLayoutBorder(YogaEdge.TOP));
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final YogaNode onCreateYogaNode() {
        YogaNode yogaNodeLJ = C1870860yfx.LJ(this, false);
        yogaNodeLJ.setOverflow(YogaOverflow.SCROLL);
        return yogaNodeLJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager
    public final ViewGroup onGetRealContainer() {
        return ((SlcScrollElementView) getView()).getContentView();
    }

    public SlcScrollElementViewManager(SlcTemplateContext slcTemplateContext) {
        super(slcTemplateContext);
        setEnableMeasureOnLayout(true);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager
    public final void LJIJI(BaseSlcViewManager<?> baseSlcViewManager) {
        baseSlcViewManager.f.setFlexShrink(0.0f);
        SlcViewExtensionsKt.LJII(baseSlcViewManager);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public SlcScrollElementView onCreateView(Context context) {
        return new SlcScrollElementView(context, null, 0, 6, null);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onAfterCreateView(View view) {
        SlcScrollElementView slcScrollElementView = (SlcScrollElementView) view;
        super.onAfterCreateView(slcScrollElementView);
        slcScrollElementView.setYogaNode$slice_render_release(this.f);
        slcScrollElementView.setFixScrollClick$slice_render_release(getTemplateContext().getRenderContext().fixScrollClick);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onAfterBindSelf(Map<String, ? extends Object> map) {
        BaseSlcViewGroupManager<?> parent;
        SlcElement element;
        SlcBindInfo slcBindInfo;
        Map<String, String> map2;
        super.onAfterBindSelf(map);
        if (SlcDebug.LIZIZ() && (parent = getParent()) != null && (element = parent.getElement()) != null) {
            Map<String, Object> style = element.getStyle();
            if ((style != null && style.containsKey("overflow")) || ((slcBindInfo = element.bindInfo) != null && (map2 = slcBindInfo.LIZIZ) != null && map2.containsKey("overflow"))) {
                SlcDebug.ensureNotReachHere(null, "Scroll的parent节点不能设置overflow:visible");
                SlcDebug.LIZJ(getContext(), "Scroll的parent节点不能设置overflow:visible");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateAction(Map<String, ? extends Object> map) {
        C0E3P c0e3p;
        ArrayList<Function4<Integer, Integer, Integer, Integer, Unit>> arrayList;
        super.onUpdateAction(map);
        IAction iActionAsSlcAction = IActionKt.asSlcAction(map.get("on_scroll"));
        if (!Intrinsics.areEqual(iActionAsSlcAction, this.M4)) {
            if (this.M4 != null && (c0e3p = this.O4) != null && (arrayList = ((SlcScrollElementView) getView()).d) != null) {
                arrayList.remove(c0e3p);
            }
            if (iActionAsSlcAction != null) {
                C359560DwV c359560DwV = this.N4;
                if (c359560DwV == null) {
                    c359560DwV = new C359560DwV();
                    this.N4 = c359560DwV;
                }
                c359560DwV.LIZ = 0L;
                C0E3P c0e3p2 = this.O4;
                if (c0e3p2 == null) {
                    c0e3p2 = new C0E3P(this);
                    this.O4 = c0e3p2;
                }
                SlcScrollElementView slcScrollElementView = (SlcScrollElementView) getView();
                ArrayList<Function4<Integer, Integer, Integer, Integer, Unit>> arrayList2 = slcScrollElementView.d;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    slcScrollElementView.d = arrayList2;
                }
                if (!arrayList2.contains(c0e3p2)) {
                    arrayList2.add(c0e3p2);
                }
            }
        }
        this.M4 = iActionAsSlcAction;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View] */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void setSlcPaddingAndBorder$slice_render_release(List<?> list, float f) {
        int iSlcDp = SlcDimensExtensionsKt.slcDp(Float.valueOf(f), getTemplateContext().getTemplateDisplayMetrics());
        getView().setPadding(iSlcDp, iSlcDp, iSlcDp, iSlcDp);
        this.f.setBorder(YogaEdge.ALL, iSlcDp);
        SlcViewExtensionsKt.LJIIIIZZ(this, C0DZ4.LIZLLL(list));
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final long measure(float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2) {
        return YogaMeasureOutput.make(0, 0);
    }
}
