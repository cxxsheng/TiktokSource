package com.bytedance.android.ecom.arch.slice.slices.template;

import X.C325850CjE;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import com.bytedance.android.ecom.arch.slice.render.ISlcCreateViewNotify;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewResult;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolderKt;
import com.bytedance.android.ecom.arch.slice.slices.template.SlcTemplateViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;

/* loaded from: classes53.dex */
public final class SlcTemplateViewHolder extends SlcBaseViewHolder<TemplateSlice> {
    public C325850CjE b;
    public boolean c;
    public final SlcContext d;
    public final SlcTemplateView e;

    @Override // com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder
    public final void onRecycleViewHolder() {
        this.b = null;
    }

    @Override // com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder
    public final SlcContext getSlcContext() {
        return this.d;
    }

    @Override // com.bytedance.android.ecom.arch.slice.slices.ISlcViewHolder
    public SlcTemplateView getSlcView() {
        return this.e;
    }

    @Override // com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder, com.bytedance.android.ecom.arch.slice.slices.ISlcViewHolder, com.bytedance.android.ecom.arch.slice.slices.ISlcRootView
    public final View getSlcRootView() {
        return getSlcView().getSlcRootView();
    }

    public final void k2() {
        if (getSlcView().isInLayout()) {
            SlcOsUtils.postOnUIThread(new ALambdaS838S0100000_7(this, 130));
            return;
        }
        ISlice iSlice = this.a;
        if (iSlice == null) {
            return;
        }
        applyStyle(iSlice);
        getSlcView().forceLayout();
    }

    public SlcTemplateViewHolder(SlcContext slcContext) {
        SlcTemplateView slcTemplateView = new SlcTemplateView(slcContext.getContext(), null, 0);
        super(slcTemplateView);
        this.d = slcContext;
        this.e = slcTemplateView;
    }

    public final void j2(TemplateSlice templateSlice) {
        Object map;
        Map<String, Object> data = templateSlice.getData();
        HashMap map2 = null;
        if (!(data instanceof HashMap)) {
            data = null;
        }
        HashMap map3 = (HashMap) data;
        if (map3 == null || (map = map3.clone()) == null) {
            map = new HashMap();
        }
        if (!(map instanceof HashMap)) {
            map = null;
        }
        HashMap map4 = (HashMap) map;
        if (map4 != null) {
            map4.put("global", this.d.getGlobalData());
            map2 = map4;
        }
        getSlcView().bindData(SliceRender.LIZ(map2), templateSlice.getSliceId());
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0CjE] */
    @Override // com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder
    public final void onBindSlice(final ISlice iSlice) {
        if (!(iSlice instanceof TemplateSlice)) {
            SlcDebug.assertNotPossible(null, new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.slices.template.SlcTemplateViewHolder.onBindSlice.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("slice:TemplateSliceVH:cannot bind ");
                    sb.append(iSlice.getClass().getCanonicalName());
                    return StringBuilderCache.release(sb);
                }
            });
            return;
        }
        final TemplateSlice templateSlice = (TemplateSlice) iSlice;
        if (templateSlice.getTemplate() == null) {
            SlcDebug.assertNotPossible(null, new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.slices.template.SlcTemplateViewHolder.onBindSlice.2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TemplateSlice.template is empty, viewType:");
                    sb.append(iSlice.getViewType());
                    return StringBuilderCache.release(sb);
                }
            });
            return;
        }
        if (!getSlcView().isInit()) {
            this.b = new ISlcCreateViewNotify() { // from class: X.0CjE
                @Override // com.bytedance.android.ecom.arch.slice.render.ISlcCreateViewNotify
                public final void notifyCreateView(SlcCreateViewResult slcCreateViewResult) {
                    if (slcCreateViewResult.getSuccess()) {
                        SlcTemplateViewHolder slcTemplateViewHolder = this.LIZ;
                        slcTemplateViewHolder.c = true;
                        slcTemplateViewHolder.k2();
                    }
                }
            };
            getSlcView().initTemplateViewInfo(this.d, this.d.createView(templateSlice.transformToMuiltCreateViewInfo(), this.b));
            getSlcView().setActionHandler(new ISlcActionHandler() { // from class: X.0CW2
                @Override // com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler
                public final void handleAction(IAction iAction, View view) {
                    SlcBaseViewHolderKt.handleAction(this.a.d, templateSlice, iAction, view, null);
                }
            });
            j2(templateSlice);
            return;
        }
        j2(templateSlice);
        if (!this.c) {
            return;
        }
        k2();
    }
}
