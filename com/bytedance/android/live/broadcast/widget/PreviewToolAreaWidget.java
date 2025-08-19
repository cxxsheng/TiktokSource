package com.bytedance.android.live.broadcast.widget;

import X.C1428170n9w;
import X.C1441520nVT;
import X.C1442060nWL;
import X.C1442070nWM;
import X.C1448790nhC;
import X.C1448820nhF;
import X.C944660aa5;
import X.InterfaceC1444130nZg;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewToolAreaWidget extends AbsPreviewWidget {
    public WidgetManager A;
    public InterfaceC1444130nZg B;
    public boolean v;
    public PreviewToolAreaAdapter w;
    public GridLayoutManager x;
    public final Lazy p = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 315));
    public final Lazy q = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS312S0000000_15.get$arr$(36));
    public final Lazy r = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 316));
    public final Map<String, C1448790nhC> s = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public List<C1448790nhC> f5698t = CollectionsKt__CollectionsKt.emptyList();
    public final Map<C1448790nhC, Integer> u = new LinkedHashMap();
    public boolean y = true;
    public final int z = UtilityKotlinExtentionsKt.LJIIJ(16);

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewToolAreaWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38ac;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a181";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C1448820nhF Ah() {
        return (C1448820nhF) this.p.getValue();
    }

    public final boolean Ch() {
        RoomCreateInfo value = Jg().kl1().getValue();
        boolean z = false;
        if (value != null && value.C == 1) {
            z = true;
        }
        return !z;
    }

    public final void Dh() {
        Float fValueOf;
        int iFloatValue;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            fValueOf = Float.valueOf(viewGroup.getY());
        } else {
            fValueOf = null;
        }
        InterfaceC1444130nZg interfaceC1444130nZg = this.B;
        if (interfaceC1444130nZg != null) {
            if (fValueOf != null) {
                iFloatValue = (int) fValueOf.floatValue();
            } else {
                iFloatValue = 0;
            }
            interfaceC1444130nZg.LIZ(iFloatValue);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.w = null;
        this.x = null;
        ((LinkedHashMap) this.s).clear();
        this.f5698t = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onCreate();
        WidgetManager widgetManager = this.A;
        if (widgetManager != null) {
            Bh(widgetManager);
            C1441520nVT.LIZIZ();
            zh();
            this.x = new GridLayoutManager(this.context, 5);
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            PreviewToolAreaAdapter previewToolAreaAdapter = new PreviewToolAreaAdapter(context);
            ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 469);
            aLambdaS914S0100000_30.invoke(Integer.valueOf(((ArrayList) previewToolAreaAdapter.c).size()));
            previewToolAreaAdapter.d = aLambdaS914S0100000_30;
            previewToolAreaAdapter.setData(this.f5698t);
            Dh();
            this.w = previewToolAreaAdapter;
            View view = this.contentView;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wq2);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(this.x);
                recyclerView.setAdapter(this.w);
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0nib
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                        int iLJIIJ;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        if (parent.getChildAdapterPosition(view2) >= 5) {
                            if (C649420PSn.LIZJ()) {
                                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(19);
                            } else {
                                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(20);
                            }
                            outRect.top = iLJIIJ;
                        }
                        int i = this.a.z / 2;
                        outRect.left = i;
                        outRect.right = i;
                    }
                });
            }
            Disposable disposableSubscribe = Jg().ol1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 470), 206));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
        Disposable disposableSubscribe2 = Jg().nl1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 471), 206));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe2);
        Disposable disposableSubscribe3 = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber("ecom.fansclub.update.config").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS358S0000000_6.get$arr$(28), 206));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe3);
        C1441520nVT.LIZIZ();
    }

    public final void Eh() {
        String strLLIZ;
        String strLLIZ2;
        if (this.v) {
            ALogger.w("PreviewToolAreaWidget", "start to refreshAdapterVisibility");
            PreviewToolAreaAdapter previewToolAreaAdapter = this.w;
            if (previewToolAreaAdapter != null) {
                for (Map.Entry entry : ((LinkedHashMap) this.u).entrySet()) {
                    int iIntValue = ((Number) entry.getValue()).intValue();
                    String str = "widget为空";
                    if (iIntValue > 0) {
                        C1448790nhC toolItem = (C1448790nhC) entry.getKey();
                        Intrinsics.checkNotNullParameter(toolItem, "toolItem");
                        if (((ArrayList) previewToolAreaAdapter.c).contains(toolItem)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(toolItem.c);
                            sb.append(" in toolList skip add and Soft");
                            ALogger.d("PreviewToolAreaAdapter", StringBuilderCache.release(sb));
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("start addDataAndSoft for ");
                            sb2.append(toolItem.c);
                            sb2.append(", item priority:");
                            sb2.append(toolItem.d);
                            ALogger.d("PreviewToolAreaAdapter", StringBuilderCache.release(sb2));
                            ((ArrayList) previewToolAreaAdapter.c).add(toolItem);
                            CollectionsKt__MutableCollectionsJVMKt.sort(previewToolAreaAdapter.c);
                            C1441520nVT.LIZIZ();
                            previewToolAreaAdapter.LLLLJI();
                            previewToolAreaAdapter.LLLLIL();
                            previewToolAreaAdapter.notifyDataSetChanged();
                            String str2 = toolItem.c;
                            IPreviewWidget iPreviewWidget = toolItem.a;
                            if (iPreviewWidget == null || (strLLIZ = iPreviewWidget.LLIZ()) == null) {
                                strLLIZ = "widget为空";
                            }
                            C1428170n9w.LIZ(str2, strLLIZ);
                        }
                    } else if (iIntValue < 0) {
                        C1448790nhC toolItem2 = (C1448790nhC) entry.getKey();
                        Intrinsics.checkNotNullParameter(toolItem2, "toolItem");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("start removeData for ");
                        sb3.append(toolItem2.c);
                        ALogger.d("PreviewToolAreaAdapter", StringBuilderCache.release(sb3));
                        C1441520nVT.LIZIZ();
                        ((ArrayList) previewToolAreaAdapter.c).remove(toolItem2);
                        previewToolAreaAdapter.LLLLJI();
                        previewToolAreaAdapter.LLLLIL();
                        previewToolAreaAdapter.notifyDataSetChanged();
                        String str3 = toolItem2.c;
                        IPreviewWidget iPreviewWidget2 = toolItem2.a;
                        if (iPreviewWidget2 != null && (strLLIZ2 = iPreviewWidget2.LLIZ()) != null) {
                            str = strLLIZ2;
                        }
                        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_GUIDE_TOOLBAR_REMOVE_ITEM, null, null, null);
                        c944660aa5LIZJ.LJIILIIL(0);
                        c944660aa5LIZJ.LIZJ(str3);
                        c944660aa5LIZJ.LJIIIIZZ("item唯一标识符", str3);
                        c944660aa5LIZJ.LJIIIIZZ(str, MiPushMessage.KEY_TITLE);
                        c944660aa5LIZJ.LIZ().LIZ();
                    }
                }
                ((LinkedHashMap) this.u).clear();
                this.v = false;
                Dh();
                return;
            }
            ALogger.e("PreviewToolAreaWidget", "refreshAdapterVisibility : null adapter");
        }
    }

    public final void zh() {
        Object next;
        if (this.s.isEmpty()) {
            ALogger.e("PreviewToolAreaWidget", "empty mAllToolItemMap");
            return;
        }
        C1441520nVT.LIZIZ();
        Object value = this.r.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        List<C1442070nWM> listLIZ = ((C1442060nWL) value).LIZ();
        if (listLIZ != null) {
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C1442070nWM c1442070nWM = (C1442070nWM) next;
                    if (c1442070nWM.LIZJ() == Ch() && c1442070nWM.LIZIZ() == Jg().gl1().getValue()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1442070nWM c1442070nWM2 = (C1442070nWM) next;
            if (c1442070nWM2 != null) {
                ArrayList arrayList = new ArrayList();
                List<String> listLIZ2 = c1442070nWM2.LIZ();
                if (listLIZ2 != null) {
                    int i = 0;
                    for (String str : listLIZ2) {
                        C1448790nhC c1448790nhC = (C1448790nhC) ((LinkedHashMap) this.s).get(str);
                        if (c1448790nhC != null) {
                            c1448790nhC.d = i;
                            i++;
                            arrayList.add(c1448790nhC);
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("can not find item with key:");
                            sb.append(str);
                            sb.append(" in mAllToolItemMap");
                            ALogger.e("PreviewToolAreaWidget", StringBuilderCache.release(sb));
                        }
                    }
                }
                this.f5698t = arrayList;
                int size = arrayList.size();
                Iterator it2 = arrayList.iterator();
                String strRelease = "[";
                int i2 = 0;
                while (it2.hasNext()) {
                    C1448790nhC c1448790nhC2 = (C1448790nhC) it2.next();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(c1448790nhC2.c);
                    strRelease = StringBuilderCache.release(sb2);
                    i2++;
                    if (i2 != size) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease);
                        sb3.append(", ");
                        strRelease = StringBuilderCache.release(sb3);
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease);
                sb4.append(']');
                String configSortedIds = StringBuilderCache.release(sb4);
                Intrinsics.checkNotNullParameter(configSortedIds, "configSortedIds");
                C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_GUIDE_TOOLBAR_CONFIG, null, null, null);
                c944660aa5LIZJ.LJIILIIL(0);
                c944660aa5LIZJ.LJIIIIZZ(configSortedIds, "config_sorted_ids");
                c944660aa5LIZJ.LIZ().LIZ();
                return;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("can not find configItem for LiveMode:");
        sb5.append(Jg().gl1().getValue().name());
        sb5.append(",isOldAnchor:");
        sb5.append(Ch());
        ALogger.e("PreviewToolAreaWidget", StringBuilderCache.release(sb5));
        this.f5698t = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        if (liveMode != null) {
            zh();
            PreviewToolAreaAdapter previewToolAreaAdapter = this.w;
            if (previewToolAreaAdapter != null) {
                previewToolAreaAdapter.setData(this.f5698t);
            }
            Dh();
        }
    }

    public final void Bh(WidgetManager widgetManager) {
        ((LinkedHashMap) this.s).clear();
        Map<Widget, ViewGroup> widgetViewGroupHashMap = widgetManager.widgetViewGroupHashMap;
        Intrinsics.checkNotNullExpressionValue(widgetViewGroupHashMap, "widgetViewGroupHashMap");
        for (Map.Entry<Widget, ViewGroup> entry : widgetViewGroupHashMap.entrySet()) {
            ToolAreaItem toolAreaItem = (ToolAreaItem) entry.getKey().getClass().getAnnotation(ToolAreaItem.class);
            if (toolAreaItem != null) {
                LifecycleOwner key = entry.getKey();
                Intrinsics.checkNotNull(key, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.preview.base.IPreviewWidget");
                ViewGroup value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                C1448790nhC c1448790nhC = new C1448790nhC((IPreviewWidget) key, value, toolAreaItem.key());
                ViewGroup viewGroup = c1448790nhC.b;
                if (viewGroup instanceof ToolItemFrameLayout) {
                    ToolItemFrameLayout toolItemFrameLayout = (ToolItemFrameLayout) viewGroup;
                    toolItemFrameLayout.a = null;
                    toolItemFrameLayout.setVisibilityChangeListener(new ALambdaS503S0200000_30(this, c1448790nhC, 44));
                    ((ToolItemFrameLayout) c1448790nhC.b).setDispatchTouchEventListener(new ALambdaS914S0100000_30(c1448790nhC, 468));
                }
                this.s.put(toolAreaItem.key(), c1448790nhC);
            }
        }
    }
}
