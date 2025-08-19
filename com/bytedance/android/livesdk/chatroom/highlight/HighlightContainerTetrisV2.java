package com.bytedance.android.livesdk.chatroom.highlight;

import X.C06AF;
import X.C06EZ;
import X.C1567205y7;
import X.C1589730rMW;
import X.C1592160rQR;
import X.C1615306Ea;
import X.C1615406Eb;
import X.C1699506eM;
import X.C267290ASu;
import X.InterfaceC1595470rVm;
import X.InterfaceC1595520rVr;
import X.InterfaceC1595550rVu;
import X.InterfaceC1702406ep;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.IPinService;
import com.bytedance.android.livesdk.interactivity.api.highlight.container.WidgetHighlightProcessor;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightContainerSyncData;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class HighlightContainerTetrisV2 extends LiveTetris implements InterfaceC1595470rVm, InterfaceC1595550rVu, Observer {
    public FrameLayout o;
    public InterfaceC1595520rVr r;
    public InterfaceC1595520rVr s;
    public final CompositeDisposable p = new CompositeDisposable();
    public final List<InterfaceC1595520rVr> q = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final Set<String> f6274t = new LinkedHashSet();
    public final Map<String, FrameLayout> u = new HashMap();

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1595470rVm
    public final DataCenter getDataCenter() {
        return ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
    }

    @Override // X.InterfaceC1595470rVm
    public final RoomContext getDataContext() {
        return ((C1567205y7) LJJIJIIJI()).LIZIZ();
    }

    @Override // X.InterfaceC1595470rVm
    public final Context getContext() {
        FrameLayout frameLayout = this.o;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            frameLayout = null;
        }
        Context context = frameLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final WRDSSettingItem<HighlightContainerSyncData> LJJJJ() {
        InterfaceC1702406ep<C1592160rQR> interfaceC1702406epJo1;
        C1592160rQR value;
        RoomContext roomContextLIZIZ = ((C1567205y7) LJJIJIIJI()).LIZIZ();
        if (roomContextLIZIZ != null && (interfaceC1702406epJo1 = roomContextLIZIZ.jo1()) != null && (value = interfaceC1702406epJo1.getValue()) != null) {
            return value.al1();
        }
        return null;
    }

    public final void LJJJJI() {
        int i;
        if (!this.f6274t.isEmpty()) {
            i = 8;
        } else {
            i = 0;
        }
        FrameLayout frameLayout = this.o;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            frameLayout = null;
        }
        UIUtils.setViewVisibility(frameLayout, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("highlight handle conflict, visibility: ");
        sb.append(i);
        C267290ASu.LIZ(StringBuilderCache.release(sb));
    }

    public final void LJJJJJL() {
        InterfaceC1595520rVr interfaceC1595520rVr = this.s;
        if (interfaceC1595520rVr != null) {
            interfaceC1595520rVr.LJIILIIL(this);
            this.s = null;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unload ");
            sb.append(interfaceC1595520rVr.getId());
            C267290ASu.LIZ(StringBuilderCache.release(sb));
        }
    }

    public final void LJJJJL() {
        String id;
        InterfaceC1595520rVr interfaceC1595520rVr = this.r;
        if (interfaceC1595520rVr != null && interfaceC1595520rVr.LJIIIZ()) {
            InterfaceC1595520rVr interfaceC1595520rVr2 = this.r;
            if (interfaceC1595520rVr2 != null) {
                interfaceC1595520rVr2.LJIILIIL(this);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unload ");
            InterfaceC1595520rVr interfaceC1595520rVr3 = this.r;
            if (interfaceC1595520rVr3 != null) {
                id = interfaceC1595520rVr3.getId();
            } else {
                id = null;
            }
            sb.append(id);
            C267290ASu.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        this.p.clear();
        LJJJJJL();
        LJJJJL();
        Iterator it = ((ArrayList) this.q).iterator();
        while (it.hasNext()) {
            ((InterfaceC1595520rVr) it.next()).onDestroy();
        }
        InterfaceC1595520rVr interfaceC1595520rVr = this.r;
        if (interfaceC1595520rVr != null) {
            interfaceC1595520rVr.onDestroy();
        }
        FrameLayout frameLayout = null;
        this.r = null;
        ((ArrayList) this.q).clear();
        ((HashMap) this.u).clear();
        FrameLayout frameLayout2 = this.o;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            frameLayout = frameLayout2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        DataCenter dataCenter;
        Observable<HighlightContainerSyncData> observable;
        Disposable disposableSubscribe;
        C1615306Ea value = C1615406Eb.LIZ.getValue();
        if (value.LIZ() && value.LIZJ()) {
            ((ArrayList) this.q).add(((IPinService) ServiceManager.LJIIJ(IPinService.class)).getPinContainerHighlightProcessor());
        }
        InterfaceC1595520rVr pSPinContainerHighlightProcessor = null;
        if (C1589730rMW.LIZ(getDataCenter())) {
            IPinService iPinService = (IPinService) ServiceManager.getService(IPinService.class);
            if (iPinService != null) {
                pSPinContainerHighlightProcessor = iPinService.getPSPinContainerHighlightProcessor();
            }
            this.r = pSPinContainerHighlightProcessor;
        }
        if (C06EZ.LIZ()) {
            ((ArrayList) this.q).add(new AnnouncementHighlightProcessor());
        }
        InterfaceC1595520rVr interfaceC1595520rVr = this.r;
        if (interfaceC1595520rVr != null) {
            interfaceC1595520rVr.LJIIL(this);
        }
        Iterator it = ((ArrayList) this.q).iterator();
        while (it.hasNext()) {
            ((InterfaceC1595520rVr) it.next()).LJIIL(this);
        }
        WRDSSettingItem<HighlightContainerSyncData> wRDSSettingItemLJJJJ = LJJJJ();
        if (wRDSSettingItemLJJJJ != null && (observable = wRDSSettingItemLJJJJ.LJ) != null && (disposableSubscribe = observable.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 161), 112))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.p);
        }
        DataCenter dataCenter2 = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter2 != null) {
            dataCenter2.observe("data_keyboard_status_douyin", this);
            if (DataCenterExtensionsKt.isAnchor(dataCenter2, false)) {
                dataCenter2.observe("data_effect_or_wgame_is_playing", this);
                dataCenter2.observe("data_guess_game_show", this);
                dataCenter2.observe("data_blink_is_playing", this);
            }
        }
        MiddlewareBaseLayerContext middlewareBaseLayerContext = (MiddlewareBaseLayerContext) LJJIJIIJI();
        DataCenter dataCenter3 = middlewareBaseLayerContext.getDataCenter();
        if (dataCenter3 != null) {
            LJJJJLI((Boolean) dataCenter3.get("data_keyboard_status_douyin", (String) Boolean.FALSE), "keyboard");
        }
        if (C06AF.LIZ(middlewareBaseLayerContext) && (dataCenter = middlewareBaseLayerContext.getDataCenter()) != null) {
            Boolean bool = Boolean.FALSE;
            LJJJJLI((Boolean) dataCenter.get("data_blink_is_playing", (String) bool), "game_blink");
            LJJJJLI((Boolean) dataCenter.get("data_effect_or_wgame_is_playing", (String) bool), "game_effect");
            LJJJJLI((Boolean) dataCenter.get("data_guess_game_show", (String) bool), "game_drawer_guess");
        }
        LJJJJI();
    }

    @Override // X.InterfaceC1595470rVm
    public final View LIZ(int i) throws Throwable {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        FrameLayout frameLayout = this.o;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            frameLayout = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, frameLayout, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d3e42);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.o = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        return viewLIZJ;
    }

    public final void LJJJJJ(HighlightItem highlightItem) {
        String id;
        InterfaceC1595520rVr interfaceC1595520rVr = this.r;
        if (interfaceC1595520rVr != null && !interfaceC1595520rVr.LJIIIZ()) {
            InterfaceC1595520rVr interfaceC1595520rVr2 = this.r;
            if (interfaceC1595520rVr2 != null) {
                interfaceC1595520rVr2.LJIIJJI(this);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load ");
            InterfaceC1595520rVr interfaceC1595520rVr3 = this.r;
            Long lValueOf = null;
            if (interfaceC1595520rVr3 != null) {
                id = interfaceC1595520rVr3.getId();
            } else {
                id = null;
            }
            sb.append(id);
            sb.append(". itemId=");
            if (highlightItem != null) {
                lValueOf = Long.valueOf(highlightItem.itemId);
            }
            sb.append(lValueOf);
            C267290ASu.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1595470rVm
    public final void LJII(PinContainerHighlightProcessor processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        if (Intrinsics.areEqual(processor, this.r)) {
            LJJJJJ(null);
            return;
        }
        InterfaceC1595520rVr interfaceC1595520rVr = this.s;
        if (interfaceC1595520rVr != null && interfaceC1595520rVr.getPriority() > processor.b) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestLoadModule failed. processor=");
            sb.append(processor.getId());
            sb.append(" curProcessor=");
            sb.append(interfaceC1595520rVr.getId());
            C267290ASu.LIZ(StringBuilderCache.release(sb));
            return;
        }
        LJJJJIZL(processor, null);
    }

    @Override // X.InterfaceC1595470rVm
    public final void LJJ(WidgetHighlightProcessor processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        if (Intrinsics.areEqual(processor, this.r)) {
            LJJJJL();
            return;
        }
        String id = null;
        HighlightContainerSyncData highlightContainerSyncDataLIZJ = null;
        if (Intrinsics.areEqual(this.s, processor)) {
            LJJJJJL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestUnloadModule id=");
            sb.append(processor.getId());
            C267290ASu.LIZ(StringBuilderCache.release(sb));
            WRDSSettingItem<HighlightContainerSyncData> wRDSSettingItemLJJJJ = LJJJJ();
            if (wRDSSettingItemLJJJJ != null) {
                highlightContainerSyncDataLIZJ = wRDSSettingItemLJJJJ.LIZJ();
            }
            LJJJIL(highlightContainerSyncDataLIZJ);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("requestUnloadModule failed. processor=");
        sb2.append(processor.getId());
        sb2.append(" curProcessor=");
        InterfaceC1595520rVr interfaceC1595520rVr = this.s;
        if (interfaceC1595520rVr != null) {
            id = interfaceC1595520rVr.getId();
        }
        sb2.append(id);
        C267290ASu.LIZ(StringBuilderCache.release(sb2));
    }

    public final void LJJJIL(HighlightContainerSyncData highlightContainerSyncData) {
        Object next;
        List<HighlightItem> list;
        Object next2;
        if (highlightContainerSyncData != null && (list = highlightContainerSyncData.highlightItems) != null) {
            InterfaceC1595520rVr interfaceC1595520rVr = this.r;
            if (interfaceC1595520rVr != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        HighlightItem highlightItem = (HighlightItem) next2;
                        Intrinsics.checkNotNull(highlightItem);
                        if (interfaceC1595520rVr.LIZIZ(highlightItem)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                HighlightItem highlightItem2 = (HighlightItem) next2;
                if (highlightItem2 != null) {
                    LJJJJJ(highlightItem2);
                } else if (interfaceC1595520rVr.canShow()) {
                    LJJJJJ(null);
                } else {
                    LJJJJL();
                }
            }
            for (HighlightItem highlightItem3 : list) {
                Iterator it2 = ((ArrayList) this.q).iterator();
                while (it2.hasNext()) {
                    InterfaceC1595520rVr interfaceC1595520rVr2 = (InterfaceC1595520rVr) it2.next();
                    Intrinsics.checkNotNull(highlightItem3);
                    if (interfaceC1595520rVr2.LIZIZ(highlightItem3)) {
                        LJJJJIZL(interfaceC1595520rVr2, highlightItem3);
                        return;
                    }
                }
            }
        }
        List<InterfaceC1595520rVr> list2 = this.q;
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1595520rVr interfaceC1595520rVr3 : list2) {
            if (interfaceC1595520rVr3.canShow()) {
                arrayList.add(interfaceC1595520rVr3);
            }
        }
        Iterator it3 = arrayList.iterator();
        if (!it3.hasNext()) {
            next = null;
        } else {
            next = it3.next();
            if (it3.hasNext()) {
                int priority = ((InterfaceC1595520rVr) next).getPriority();
                do {
                    Object next3 = it3.next();
                    int priority2 = ((InterfaceC1595520rVr) next3).getPriority();
                    if (priority < priority2) {
                        next = next3;
                        priority = priority2;
                    }
                } while (it3.hasNext());
            }
        }
        InterfaceC1595520rVr interfaceC1595520rVr4 = (InterfaceC1595520rVr) next;
        if (interfaceC1595520rVr4 != null) {
            LJJJJIZL(interfaceC1595520rVr4, null);
        } else {
            LJJJJJL();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && kVData.getData() != null) {
            String key = kVData.getKey();
            switch (key.hashCode()) {
                case -1126599662:
                    if (key.equals("data_effect_or_wgame_is_playing")) {
                        LJJJJLI((Boolean) kVData.getData(), "game_effect");
                        LJJJJI();
                        break;
                    }
                    break;
                case 294674590:
                    if (key.equals("data_keyboard_status_douyin")) {
                        LJJJJLI((Boolean) kVData.getData(), "keyboard");
                        LJJJJI();
                        break;
                    }
                    break;
                case 1650649809:
                    if (key.equals("data_blink_is_playing")) {
                        LJJJJLI((Boolean) kVData.getData(), "game_blink");
                        LJJJJI();
                        break;
                    }
                    break;
                case 1982638125:
                    if (key.equals("data_guess_game_show")) {
                        LJJJJLI((Boolean) kVData.getData(), "game_drawer_guess");
                        LJJJJI();
                        break;
                    }
                    break;
            }
        }
    }

    public final void LJJJJLI(Boolean bool, String str) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            this.f6274t.add(str);
        } else {
            this.f6274t.remove(str);
        }
    }

    @Override // X.InterfaceC1595550rVu
    public final void LJFF(InterfaceC1595520rVr ps, Element<?> element) {
        Intrinsics.checkNotNullParameter(ps, "ps");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detach element. processor=");
        sb.append(ps.getId());
        sb.append(". element is ");
        sb.append("not null");
        C267290ASu.LIZ(StringBuilderCache.release(sb));
        LJJJ(element);
        View view = (View) ((HashMap) this.u).get(ps.getId());
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIJI(view);
        }
    }

    public final void LJJJJIZL(InterfaceC1595520rVr interfaceC1595520rVr, HighlightItem highlightItem) {
        Long lValueOf;
        if (Intrinsics.areEqual(this.s, interfaceC1595520rVr)) {
            return;
        }
        LJJJJJL();
        this.s = interfaceC1595520rVr;
        interfaceC1595520rVr.LJIIJJI(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load ");
        sb.append(interfaceC1595520rVr.getId());
        sb.append(". itemId=");
        if (highlightItem != null) {
            lValueOf = Long.valueOf(highlightItem.itemId);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        C267290ASu.LIZ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC1595550rVu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.core.tetris.layer.core.element.Element LJJI(X.InterfaceC1595520rVr r6, X.C06LK r7) {
        /*
            r5 = this;
            java.lang.String r0 = "ps"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r7 instanceof X.C06LK
            if (r0 == 0) goto L2b
            boolean r0 = r7.isServiceWidget()
            if (r0 == 0) goto L94
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "attach service element. processor="
            r1.append(r0)
            java.lang.String r0 = r6.getId()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C267290ASu.LIZ(r0)
            com.bytedance.android.live.core.tetris.layer.core.element.Element r3 = r5.LJJIIJ(r7)
        L2a:
            return r3
        L2b:
            if (r7 != 0) goto L94
            java.lang.String r2 = "null"
        L2f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "attach element. processor="
            r1.append(r0)
            java.lang.String r0 = r6.getId()
            r1.append(r0)
            java.lang.String r0 = " elementAttribute is "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C267290ASu.LIZ(r0)
            java.util.Map<java.lang.String, android.widget.FrameLayout> r1 = r5.u
            java.lang.String r0 = r6.getId()
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.Object r4 = r1.get(r0)
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            r3 = 0
            if (r4 != 0) goto L90
            android.widget.FrameLayout r4 = new android.widget.FrameLayout
            android.content.Context r0 = r5.getContext()
            r4.<init>(r0)
            android.widget.FrameLayout r2 = r5.o
            if (r2 != 0) goto L72
            java.lang.String r0 = "rootView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r2 = r3
        L72:
            android.view.ViewGroup$LayoutParams r1 = new android.view.ViewGroup$LayoutParams
            r0 = -1
            r1.<init>(r0, r0)
            r2.addView(r4, r1)
            java.util.Map<java.lang.String, android.widget.FrameLayout> r1 = r5.u
            java.lang.String r0 = r6.getId()
            java.util.HashMap r1 = (java.util.HashMap) r1
            r1.put(r0, r4)
        L86:
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r4)
            if (r7 == 0) goto L2a
            com.bytedance.android.live.core.tetris.layer.core.element.Element r3 = r5.LJJIIJZLJL(r7, r4)
            return r3
        L90:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r4)
            goto L86
        L94:
            java.lang.String r2 = "not null"
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.highlight.HighlightContainerTetrisV2.LJJI(X.0rVr, X.06LK):com.bytedance.android.live.core.tetris.layer.core.element.Element");
    }
}
