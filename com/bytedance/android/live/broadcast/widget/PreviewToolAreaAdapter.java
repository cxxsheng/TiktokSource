package com.bytedance.android.live.broadcast.widget;

import X.C1428170n9w;
import X.C1441520nVT;
import X.C1448790nhC;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewToolAreaAdapter extends RecyclerView.Adapter<ViewHolder> {
    public final Context a;
    public List<C1448790nhC> b;
    public final List<C1448790nhC> c;
    public Function1<? super Integer, Unit> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public final void LLLLJI() {
        this.d.invoke(Integer.valueOf(((ArrayList) this.c).size()));
    }

    public final void LLLLIL() {
        List<C1448790nhC> list = this.c;
        if (list != null && ((ArrayList) list).size() > 1) {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(((C1448790nhC) ((ArrayList) this.c).get(i)).c, "ALL_TYPE_STAR_GRAPH_TASK")) {
                    if (i >= 0 && i < this.c.size()) {
                        Object objRemove = ((ArrayList) this.c).remove(i);
                        if (((ArrayList) this.c).size() < 10) {
                            ((ArrayList) this.c).add(objRemove);
                            return;
                        } else {
                            ((ArrayList) this.c).add(9, objRemove);
                            return;
                        }
                    }
                    return;
                }
            }
        }
    }

    public static final class ViewHolder extends RecyclerView.ViewHolder {
        public final View a;
        public final Lazy b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View item) {
            super(item);
            Intrinsics.checkNotNullParameter(item, "item");
            this.a = item;
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 314));
        }

        public final void h2(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            ViewParent parent = container.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, container);
            }
            if (((ViewGroup) this.b.getValue()).getChildCount() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) this.b.getValue());
            }
            ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
            layoutParams.width = -2;
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(container, layoutParams);
            container.setClipChildren(false);
            container.setClipToPadding(false);
            ((ViewGroup) this.b.getValue()).addView(container);
            LayoutParamExtensionsKt.LJIIIZ(container, 17);
        }
    }

    public PreviewToolAreaAdapter(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = CollectionsKt__CollectionsKt.emptyList();
        this.c = new ArrayList();
        this.d = AFLambdaS365S0000000_12.get$arr$(22);
    }

    public final void setData(List<C1448790nhC> tools) {
        String strLLIZ;
        Intrinsics.checkNotNullParameter(tools, "tools");
        this.b = tools;
        ((ArrayList) this.c).clear();
        List<C1448790nhC> list = this.c;
        List<C1448790nhC> list2 = this.b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            C1448790nhC c1448790nhC = (C1448790nhC) obj;
            IPreviewWidget iPreviewWidget = c1448790nhC.a;
            if (iPreviewWidget != null && iPreviewWidget.cc() == 0) {
                String str = c1448790nhC.c;
                IPreviewWidget iPreviewWidget2 = c1448790nhC.a;
                if (iPreviewWidget2 == null || (strLLIZ = iPreviewWidget2.LLIZ()) == null) {
                    strLLIZ = "widget为空";
                }
                C1428170n9w.LIZ(str, strLLIZ);
                arrayList.add(obj);
            }
        }
        ((ArrayList) list).addAll(arrayList);
        CollectionsKt__MutableCollectionsJVMKt.sort(this.c);
        C1441520nVT.LIZIZ();
        LLLLIL();
        notifyDataSetChanged();
        LLLLJI();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d38ad, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ViewHolder holder = (ViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            C1448790nhC c1448790nhC = (C1448790nhC) ((ArrayList) this.c).get(i);
            holder.h2(c1448790nhC.b);
            IPreviewWidget iPreviewWidget = c1448790nhC.a;
            if (iPreviewWidget != null) {
                iPreviewWidget.lc("live_start");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.pre123", "obivhol", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("PreviewToolAreaAdapter", "onBindViewHolder", e);
        }
    }
}
