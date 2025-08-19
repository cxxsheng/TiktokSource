package com.bytedance.android.ecom.arch.slice.slices.group;

import X.C324570ChA;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.SliceGroup;
import com.bytedance.android.ecom.arch.slice.adapter.SlcAdapterHelper;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundRecyclerView;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SlcGroupViewHolder extends SlcBaseViewHolder<SliceGroup> {
    public final C324570ChA b;
    public Map<String, ? extends Object> c;
    public final SlcContext d;
    public final SlcRoundRecyclerView e;

    @Override // com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder
    public final SlcContext getSlcContext() {
        return this.d;
    }

    @Override // com.bytedance.android.ecom.arch.slice.slices.ISlcViewHolder
    public SlcRoundRecyclerView getSlcView() {
        return this.e;
    }

    @Override // com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder, com.bytedance.android.ecom.arch.slice.slices.ISlcViewHolder, com.bytedance.android.ecom.arch.slice.slices.ISlcRootView
    public final View getSlcRootView() {
        return getSlcView();
    }

    @Override // com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder
    public final void onRecycleViewHolder() {
        super.onRecycleViewHolder();
        this.d.getClass();
    }

    public SlcGroupViewHolder(SlcContext slcContext) {
        SlcRoundRecyclerView slcRoundRecyclerView = new SlcRoundRecyclerView(slcContext.getContext(), null, 0);
        super(slcRoundRecyclerView);
        this.d = slcContext;
        this.e = slcRoundRecyclerView;
        C324570ChA c324570ChA = new C324570ChA(slcContext);
        this.b = c324570ChA;
        getSlcView().setUserInputEnable(false);
        getSlcView().setLayoutManager(new LinearLayoutManager(slcContext.getContext(), 1, false));
        getSlcView().setAdapter(c324570ChA);
    }

    @Override // com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder
    public final void onBindSlice(final ISlice iSlice) {
        boolean z = true;
        if (!(iSlice instanceof SliceGroup)) {
            SlcDebug.assertNotPossible(null, new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.slices.group.SlcGroupViewHolder.onBindSlice.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("slice:GroupSliceVH:cannot bind ");
                    sb.append(iSlice.getClass().getCanonicalName());
                    return StringBuilderCache.release(sb);
                }
            });
            return;
        }
        if (this.c == null || !(!Intrinsics.areEqual(r1, this.d.getGlobalData()))) {
            z = false;
        }
        this.c = this.d.getGlobalData();
        C324570ChA c324570ChA = this.b;
        List<ISlice> slices = ((SliceGroup) iSlice).getSlices();
        c324570ChA.getClass();
        SlcDebug.assertMainThread();
        ((ArrayList) c324570ChA.a).clear();
        if (slices != null) {
            ((ArrayList) c324570ChA.a).addAll(slices);
        }
        SlcAdapterHelper.Companion companion = SlcAdapterHelper.Companion;
        List<ISlice> list = c324570ChA.a;
        companion.getClass();
        c324570ChA.LLLLIL(SlcAdapterHelper.Companion.LIZ(list), z);
        applyStyle(iSlice);
    }
}
