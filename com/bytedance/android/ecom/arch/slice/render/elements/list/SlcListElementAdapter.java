package com.bytedance.android.ecom.arch.slice.render.elements.list;

import X.C359460DwL;
import X.C359480DwN;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindForConfig;
import com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfo;
import com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfoKt;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcItemView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SlcListElementAdapter extends RecyclerView.Adapter<C359480DwN> {
    public List<C359460DwL> a = CollectionsKt__CollectionsKt.emptyList();
    public Map<String, ? extends Object> b = MapsKt__MapsKt.emptyMap();
    public final SlcTemplateContext c;
    public final List<SlcElement> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.a.get(i).LIZ;
    }

    public final void updateRawData(Map<String, ? extends Object> map) {
        SlcBindForConfig slcBindForConfig;
        if (Intrinsics.areEqual(this.b, map)) {
            return;
        }
        this.b = map;
        final List<C359460DwL> list = this.a;
        final ArrayList arrayList = new ArrayList();
        List<SlcElement> list2 = this.d;
        if (list2 != null) {
            for (SlcElement slcElement : list2) {
                SlcBindInfo slcBindInfo = slcElement.bindInfo;
                if (slcBindInfo != null && (slcBindForConfig = slcBindInfo.LIZLLL) != null) {
                    List<SlcElement> listLIZ = SlcBindInfoKt.LIZ(slcElement, this.c, slcBindForConfig, map);
                    int i = (int) slcElement.itemKey;
                    Iterator<SlcElement> it = listLIZ.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C359460DwL(i, it.next()));
                    }
                } else {
                    arrayList.add(new C359460DwL((int) slcElement.itemKey, slcElement));
                }
            }
        }
        boolean zIsEmpty = list.isEmpty();
        this.a = arrayList;
        if (zIsEmpty) {
            notifyDataSetChanged();
        } else {
            DiffUtil.calculateDiff(new DiffUtil.Callback(list, arrayList) { // from class: X.0DwM
                public final List<C359460DwL> a;
                public final List<C359460DwL> b;

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areContentsTheSame(int i2, int i3) {
                    return false;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getNewListSize() {
                    return this.b.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getOldListSize() {
                    return this.a.size();
                }

                {
                    this.a = list;
                    this.b = arrayList;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areItemsTheSame(int i2, int i3) {
                    if (this.a.get(i2).LIZIZ.itemKey == this.b.get(i3).LIZIZ.itemKey) {
                        return true;
                    }
                    return false;
                }
            }).dispatchUpdatesTo(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C359480DwN(new SlcItemView(viewGroup.getContext(), null));
    }

    public SlcListElementAdapter(SlcTemplateContext slcTemplateContext, List<SlcElement> list) {
        this.c = slcTemplateContext;
        this.d = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r6, int r7) {
        /*
            r5 = this;
            X.0DwN r6 = (X.C359480DwN) r6
            java.util.List<X.0DwL> r0 = r5.a
            java.lang.Object r0 = r0.get(r7)
            X.0DwL r0 = (X.C359460DwL) r0
            com.bytedance.android.ecom.arch.slice.render.SlcElement r4 = r0.LIZIZ
            com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcItemView r3 = r6.a
            com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext r2 = r5.c
            com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?> r0 = r3.f
            if (r0 != 0) goto L23
            java.lang.String r1 = r4.getType()
            r0 = 1
            com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager r0 = r2.createByType(r1, r0)
            r3.setRootViewManager(r0)
            r0.initView$slice_render_release(r4)
        L23:
            com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfo r0 = r4.bindInfo
            if (r0 == 0) goto L3f
            com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindForConfig r2 = r0.LIZLLL
            if (r2 == 0) goto L3f
            X.0CbS r1 = r4.forConfigValue
            java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r5.b
            java.util.Map r1 = com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfoKt.LIZJ(r0, r2, r1)
            if (r1 == 0) goto L3f
        L35:
            com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcItemView r0 = r6.a
            com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<?> r0 = r0.f
            if (r0 == 0) goto L3e
            r0.bindData(r1)
        L3e:
            return
        L3f:
            java.util.Map<java.lang.String, ? extends java.lang.Object> r1 = r5.b
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.list.SlcListElementAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
