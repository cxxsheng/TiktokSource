package com.bytedance.android.ecom.arch.slice.slices;

import X.C0DZ4;
import X.C1895570zJo;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.SlcContext$createSliceLayoutParam$1;
import com.bytedance.android.ecom.arch.slice.SliceGroup;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.style.SlcStyle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public abstract class SlcBaseViewHolder<Slice extends ISlice> extends RecyclerView.ViewHolder implements ISlcViewHolder {
    public ISlice a;

    public abstract SlcContext getSlcContext();

    public final void init() {
    }

    public void onAfterBindSlice(ISlice iSlice) {
    }

    public abstract void onBindSlice(ISlice iSlice);

    public void onRecycleViewHolder() {
    }

    @Override // com.bytedance.android.ecom.arch.slice.slices.ISlcViewHolder, com.bytedance.android.ecom.arch.slice.slices.ISlcRootView
    public View getSlcRootView() {
        return getSlcView();
    }

    public final boolean hasBindSlice() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final Context getContext() {
        return getSlcContext().getContext();
    }

    @Override // com.bytedance.android.ecom.arch.slice.slices.ISlcViewHolder
    public final void recycleViewHolder() {
        ISlice iSlice = this.a;
        if (iSlice != null) {
            iSlice.setSlcViewHolder(null);
        }
        this.a = null;
        onRecycleViewHolder();
    }

    public SlcBaseViewHolder(View view) {
        super(view);
    }

    public static C1895570zJo h2(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof C1895570zJo)) {
            C1895570zJo c1895570zJo = new C1895570zJo();
            view.setBackground(c1895570zJo);
            return c1895570zJo;
        }
        return (C1895570zJo) background;
    }

    @Override // com.bytedance.android.ecom.arch.slice.slices.ISlcViewHolder
    public final void LLLZIIL(boolean z) {
        ISlice iSlice = this.a;
        if (iSlice == null) {
            SlcDebug.assertNotPossible(null, (SlcBaseViewHolder$rebind$1) new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder$rebind$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    return "SlcViewHolder rebind: slice is null";
                }
            });
        } else {
            LLLZZ(iSlice, z);
        }
    }

    public static List i2(List list) {
        try {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Float.valueOf(C0DZ4.LIZJ(0.0f, it.next())));
            }
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.slices.SlcBaseViewHolder", "toFloatList", "java/lang/Throwable", ProfileManager.VERSION);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:155:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03a9 A[PHI: r7 r8
      0x03a9: PHI (r7v5 float) = (r7v4 float), (r7v6 float) binds: [B:214:0x04c9, B:169:0x03a1] A[DONT_GENERATE, DONT_INLINE]
      0x03a9: PHI (r8v5 float) = (r8v4 float), (r8v6 float) binds: [B:214:0x04c9, B:169:0x03a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applyStyle(com.bytedance.android.ecom.arch.slice.ISlice r18) {
        /*
            Method dump skipped, instructions count: 1398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder.applyStyle(com.bytedance.android.ecom.arch.slice.ISlice):void");
    }

    public void recordExposureLog(boolean z, Map<String, ? extends Object> map) {
        List<ISlice> slices;
        IAction showAction;
        if (z) {
            ISlice iSlice = this.a;
            if (iSlice != null && (showAction = iSlice.getShowAction()) != null) {
                handleAction(showAction, getSlcView(), map);
            }
            ISlice iSlice2 = this.a;
            if ((iSlice2 instanceof SliceGroup) && (slices = ((SliceGroup) iSlice2).getSlices()) != null) {
                Iterator<T> it = slices.iterator();
                while (it.hasNext()) {
                    IAction showAction2 = ((ISlice) it.next()).getShowAction();
                    if (showAction2 != null) {
                        handleAction(showAction2, getSlcView(), map);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.slices.ISlcViewHolder
    public final void LLLZZ(ISlice iSlice, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        RecyclerView.LayoutManager layoutManager;
        boolean z2;
        RecyclerView.LayoutManager layoutManager2;
        RecyclerView.LayoutParams layoutParamsGenerateDefaultLayoutParams;
        ISlice iSlice2 = this.a;
        RecyclerView.LayoutParams layoutParams2 = null;
        if (iSlice2 != null) {
            iSlice2.setSlcViewHolder(null);
        }
        this.a = iSlice;
        iSlice.setSlcViewHolder(this);
        SlcStyle style = iSlice.getStyle();
        if (style == null) {
            style = new SlcStyle("stretch", null);
        }
        ViewGroup.LayoutParams layoutParams3 = getSlcView().getLayoutParams();
        if (layoutParams3 == null) {
            SlcContext slcContext = getSlcContext();
            RecyclerView recyclerView = slcContext.LIZLLL;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (layoutManager != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            SlcDebug.LIZ(z2, null, (SlcContext$createSliceLayoutParam$1) new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.SlcContext$createSliceLayoutParam$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    return "slice:SlcContext:recycler.layoutManager is null";
                }
            });
            RecyclerView recyclerView2 = slcContext.LIZLLL;
            if (recyclerView2 != null && (layoutManager2 = recyclerView2.getLayoutManager()) != null && (layoutParamsGenerateDefaultLayoutParams = layoutManager2.generateDefaultLayoutParams()) != null) {
                ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).width = -1;
                ((ViewGroup.MarginLayoutParams) layoutParamsGenerateDefaultLayoutParams).height = -2;
                layoutParams2 = layoutParamsGenerateDefaultLayoutParams;
            }
            if (z && (layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams)) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams2).setFullSpan(true);
            }
            layoutParams3 = layoutParams2;
        }
        if (getSlcView().getLayoutParams() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getSlcView(), layoutParams3);
        }
        if (layoutParams3 instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams3).setFullSpan(z);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getSlcView(), layoutParams3);
        if (style.getWidth() == null && (layoutParams = getSlcView().getLayoutParams()) != null) {
            layoutParams.width = -1;
        }
        onBindSlice(iSlice);
        onAfterBindSlice(iSlice);
    }

    public final void handleAction(IAction iAction, View view, Map<String, ? extends Object> map) {
        SlcBaseViewHolderKt.handleAction(getSlcContext(), this.a, iAction, view, map);
    }
}
