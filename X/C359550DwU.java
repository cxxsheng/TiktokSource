package X;

import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.IActionKt;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.list.SlcLinearLayoutManager;
import com.bytedance.android.ecom.arch.slice.render.elements.list.SlcListElementAdapter;
import com.bytedance.android.ecom.arch.slice.render.elements.list.SlcListElementView;
import com.bytedance.android.ecom.arch.slice.render.elements.list.SlcListElementViewManager$onScrollListener$1;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcItemView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0DwU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C359550DwU extends BaseSlcViewManager<SlcListElementView> {
    public String H4;
    public Object I4;
    public Object J4;
    public Object K4;
    public Object L4;
    public Object M4;
    public Object N4;
    public boolean O4;
    public C359580DwX P4;
    public IAction Q4;
    public C359560DwV R4;
    public SlcListElementViewManager$onScrollListener$1 S4;
    public ASListenerS3S0100000_7 T4;

    public final boolean LJIILLIIL() {
        String key = getKey();
        if (key != null && key.length() != 0) {
            String uniqueNodeId = getTemplateContext().getUniqueNodeId();
            if (uniqueNodeId != null && uniqueNodeId.length() != 0) {
                Object service = getTemplateContext().getRenderContext().getService("_SLC_initial_scroll");
                if (!TypeIntrinsics.isMutableSet(service)) {
                    service = null;
                }
                Set hashSet = (Set) service;
                if (hashSet == null) {
                    hashSet = new HashSet();
                    getTemplateContext().getRenderContext().registerService("_SLC_initial_scroll", hashSet);
                }
                String strStringPlus = Intrinsics.stringPlus(getTemplateContext().getUniqueNodeId(), getKey());
                if (!hashSet.contains(strStringPlus)) {
                    hashSet.add(strStringPlus);
                    return true;
                }
            } else {
                Context context = getContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getTemplateContext().getTemplateName());
                sb.append(":配置了initial-scroll-index，但是没有配置uniqueNodeId");
                SlcDebug.LIZJ(context, StringBuilderCache.release(sb));
                return false;
            }
        } else {
            Context context2 = getContext();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getTemplateContext().getTemplateName());
            sb2.append(":配置了initial-scroll-index，但是没有配置slice-key");
            SlcDebug.LIZJ(context2, StringBuilderCache.release(sb2));
        }
        return false;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final View onCreateView(Context context) {
        return new SlcListElementView(context, null, 0);
    }

    public C359550DwU(SlcTemplateContext slcTemplateContext) {
        super(slcTemplateContext);
        this.N4 = 0;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final C1885230z38 LIZIZ(MotionEvent motionEvent) {
        if (getView().dispatchHoverEvent(motionEvent)) {
            return new C1885230z38(this, true);
        }
        return null;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onAfterInitView(SlcElement slcElement) {
        super.onAfterInitView(slcElement);
        if (slcElement == null) {
            return;
        }
        getView().setAdapter(new SlcListElementAdapter(getTemplateContext(), slcElement.getElements()));
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    /* renamed from: LJIIZILJ, reason: merged with bridge method [inline-methods] */
    public void onAfterCreateView(SlcListElementView slcListElementView) {
        super.onAfterCreateView(slcListElementView);
        slcListElementView.setLayoutManager(new SlcLinearLayoutManager(getContext(), 0, getTemplateContext().getRenderContext().getFixListItemWidthPercent100()));
        slcListElementView.setOverScrollMode(1);
        slcListElementView.setClipToPadding(false);
        slcListElementView.setItemAnimator(null);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final BaseSlcViewManager<?> findViewManagerBySliceKey$slice_render_release(String str) {
        BaseSlcViewManager<?> rootViewManager;
        BaseSlcViewManager<?> baseSlcViewManagerFindViewManagerBySliceKey$slice_render_release;
        BaseSlcViewManager<?> baseSlcViewManagerFindViewManagerBySliceKey$slice_render_release2 = super.findViewManagerBySliceKey$slice_render_release(str);
        if (baseSlcViewManagerFindViewManagerBySliceKey$slice_render_release2 != null) {
            return baseSlcViewManagerFindViewManagerBySliceKey$slice_render_release2;
        }
        SlcListElementView view = getView();
        int childCount = view.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = view.getChildAt(i);
            if (!(childAt instanceof SlcItemView)) {
                childAt = null;
            }
            SlcItemView slcItemView = (SlcItemView) childAt;
            if (slcItemView != null && (rootViewManager = slcItemView.getRootViewManager()) != null && (baseSlcViewManagerFindViewManagerBySliceKey$slice_render_release = rootViewManager.findViewManagerBySliceKey$slice_render_release(str)) != null) {
                return baseSlcViewManagerFindViewManagerBySliceKey$slice_render_release;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateAction(Map<String, ? extends Object> map) {
        super.onUpdateAction(map);
        IAction iActionAsSlcAction = IActionKt.asSlcAction(map.get("on_scroll"));
        if (!Intrinsics.areEqual(iActionAsSlcAction, this.Q4)) {
            if (this.Q4 != null) {
                SlcListElementView view = getView();
                SlcListElementViewManager$onScrollListener$1 slcListElementViewManager$onScrollListener$1 = this.S4;
                if (slcListElementViewManager$onScrollListener$1 == null) {
                    slcListElementViewManager$onScrollListener$1 = new SlcListElementViewManager$onScrollListener$1(this);
                    this.S4 = slcListElementViewManager$onScrollListener$1;
                }
                view.removeOnScrollListener(slcListElementViewManager$onScrollListener$1);
            }
            if (iActionAsSlcAction != null) {
                C359560DwV c359560DwV = this.R4;
                if (c359560DwV == null) {
                    c359560DwV = new C359560DwV();
                    this.R4 = c359560DwV;
                }
                c359560DwV.LIZ = 0L;
                SlcListElementView view2 = getView();
                SlcListElementViewManager$onScrollListener$1 slcListElementViewManager$onScrollListener$12 = this.S4;
                if (slcListElementViewManager$onScrollListener$12 == null) {
                    slcListElementViewManager$onScrollListener$12 = new SlcListElementViewManager$onScrollListener$1(this);
                    this.S4 = slcListElementViewManager$onScrollListener$12;
                }
                view2.addOnScrollListener(slcListElementViewManager$onScrollListener$12);
            }
        }
        this.Q4 = iActionAsSlcAction;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onAfterBindSelf(Map<String, ? extends Object> map) {
        BaseSlcViewGroupManager<?> parent;
        SlcElement element;
        SlcBindInfo slcBindInfo;
        Map<String, String> map2;
        int paddingLeft;
        C359580DwX c359580DwX;
        RecyclerView.Adapter adapter = getView().getAdapter();
        if (!(adapter instanceof SlcListElementAdapter)) {
            adapter = null;
        }
        SlcListElementAdapter slcListElementAdapter = (SlcListElementAdapter) adapter;
        if (slcListElementAdapter != null) {
            slcListElementAdapter.updateRawData(map);
            if (this.O4) {
                int i = 0;
                this.O4 = false;
                int iLJFF = C0DZ4.LJFF(this.M4, -1);
                if (iLJFF >= slcListElementAdapter.getItemCount() && slcListElementAdapter.getItemCount() > 0) {
                    iLJFF = slcListElementAdapter.getItemCount() - 1;
                }
                int iSlcDp = SlcDimensExtensionsKt.slcDp(Float.valueOf(C0DZ4.LIZJ(0.0f, this.N4)), getTemplateContext().getTemplateDisplayMetrics());
                if (iLJFF < 0) {
                    LJIJ(0, iSlcDp);
                } else {
                    boolean zLIZ = C0DZ4.LIZ(this.J4);
                    SlcListElementView view = getView();
                    if (zLIZ) {
                        paddingLeft = view.getPaddingTop();
                    } else {
                        paddingLeft = view.getPaddingLeft();
                    }
                    if (iLJFF > 0 && (c359580DwX = this.P4) != null) {
                        RecyclerView.LayoutManager layoutManager = getView().getLayoutManager();
                        if (!(layoutManager instanceof GridLayoutManager) || iLJFF >= ((GridLayoutManager) layoutManager).getSpanCount()) {
                            i = zLIZ ? c359580DwX.b : c359580DwX.a;
                        }
                    }
                    LJIJ(iLJFF, (iSlcDp - paddingLeft) - i);
                }
            }
            if (SlcDebug.LIZIZ() && (parent = getParent()) != null && (element = parent.getElement()) != null) {
                Map<String, Object> style = element.getStyle();
                if ((style != null && style.containsKey("overflow")) || ((slcBindInfo = element.bindInfo) != null && (map2 = slcBindInfo.LIZIZ) != null && map2.containsKey("overflow"))) {
                    SlcDebug.ensureNotReachHere(null, "List的parent节点不能设置overflow:visible");
                    SlcDebug.LIZJ(getContext(), "List的parent节点不能设置overflow:visible");
                }
            }
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateStyle(Map<String, ? extends Object> map) {
        int i = 0;
        boolean z = false;
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            String key = entry.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -2105149843) {
                if (iHashCode == 1386871537 && key.equals("row_gap") && (!Intrinsics.areEqual(this.L4, value))) {
                    this.L4 = value;
                    z = true;
                }
            } else if (key.equals("column_gap") && (!Intrinsics.areEqual(this.K4, value))) {
                this.K4 = value;
                z = true;
            }
        }
        if (z) {
            int iSlcDp = SlcDimensExtensionsKt.slcDp(Float.valueOf(C0DZ4.LIZJ(0.0f, this.K4)), getTemplateContext().getTemplateDisplayMetrics());
            if (iSlcDp < 0) {
                iSlcDp = 0;
            }
            int iSlcDp2 = SlcDimensExtensionsKt.slcDp(Float.valueOf(C0DZ4.LIZJ(0.0f, this.L4)), getTemplateContext().getTemplateDisplayMetrics());
            if (iSlcDp2 >= 0) {
                i = iSlcDp2;
            }
            C359580DwX c359580DwX = this.P4;
            if (c359580DwX == null) {
                C359580DwX c359580DwX2 = new C359580DwX(iSlcDp, i);
                getView().addItemDecoration(c359580DwX2);
                this.P4 = c359580DwX2;
            } else {
                c359580DwX.a = iSlcDp;
                c359580DwX.b = i;
                SlcViewExtensionsKt.LJII(this);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0164  */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onUpdateProp(java.util.Map<java.lang.String, ? extends java.lang.Object> r8) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C359550DwU.onUpdateProp(java.util.Map):void");
    }

    public final void LJIJ(int i, int i2) {
        RecyclerView.LayoutManager layoutManager = getView().getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, i2);
        } else {
            if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
                return;
            }
            ((StaggeredGridLayoutManager) layoutManager).scrollToPositionWithOffset(i, i2);
        }
    }
}
