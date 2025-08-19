package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.C077G;
import X.C078V;
import X.C07AX;
import X.C1621630sBy;
import X.C1673606aB;
import X.C1673706aC;
import X.C1694206dV;
import X.C1713006gX;
import X.C18521077c;
import X.C19845312e0;
import X.C637580Osr;
import X.C955200ar5;
import X.InterfaceC1862307Ba;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveBroadcastToolbarWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_NEW_TOOLBAR_UI_OPT;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class LiveBroadcastToolbarWidget extends LiveToolbarWidget {
    public ViewGroup b;
    public ViewGroup c;
    public boolean d;
    public final List<ToolbarButton> a = new ArrayList();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 268));

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4291;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a138";
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget, com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ((ArrayList) this.a).clear();
        this.dataCenter.removeObserver("data_broadcast_game_list", this);
        this.dataCenter.removeObserver("data_pk_entrance_text", this);
        C078V c078v = this.mUnfoldedToolbarManager;
        if (c078v != null) {
            c078v.LJIILIIL = false;
        }
        super.onUnload();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget
    public final void configToolbarViews() {
        super.configToolbarViews();
        final LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        for (final ToolbarButton toolbarButton : this.a) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("left-configview-");
            sb.append(toolbarButton.name());
            AnchorMainPostOptUtils.post(new Runnable() { // from class: X.07BV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LiveBroadcastToolbarWidget liveBroadcastToolbarWidget = this.a;
                    View viewConfigToView = liveBroadcastToolbarWidget.configToView(layoutInflaterFrom, toolbarButton, liveBroadcastToolbarWidget.b);
                    C1673706aC c1673706aC = ExtendedToolbarButton.g;
                    ToolbarButton toolbarButton2 = toolbarButton;
                    c1673706aC.getClass();
                    C1673606aB c1673606aBLIZ = C1673706aC.LIZ(toolbarButton2);
                    Map<ExtendedToolbarButton, View> mViewMap = this.a.mViewMap;
                    Intrinsics.checkNotNullExpressionValue(mViewMap, "mViewMap");
                    mViewMap.put(c1673606aBLIZ, viewConfigToView);
                    ViewParent parent = viewConfigToView.getParent();
                    if (parent instanceof ViewGroup) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, viewConfigToView);
                    }
                    ViewGroup viewGroup = this.a.b;
                    if (viewGroup != null) {
                        viewGroup.addView(viewConfigToView);
                    }
                    this.a.mUnfoldedToolbarManager.LJJII(viewConfigToView, c1673606aBLIZ);
                }
            }, StringBuilderCache.release(sb), false);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget
    public final void removeButtonsFromContainer() {
        super.removeButtonsFromContainer();
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ExtendedToolbarButton.g.getClass();
            C1673606aB c1673606aBLIZ = C1673706aC.LIZ((ToolbarButton) next);
            View view = this.mViewMap.get(c1673606aBLIZ);
            if (view != null) {
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                }
                this.mUnfoldedToolbarManager.LJJIFFI(view, c1673606aBLIZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Fh() {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveBroadcastToolbarWidget.Fh():void");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        this.dataCenter.observe("data_broadcast_game_list", this);
        this.dataCenter.observe("data_pk_entrance_text", this);
        TimonTransmit.android_view_View_post(this.containerView, new Runnable() { // from class: X.07BX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.Fh();
            }
        });
        C078V c078v = this.mUnfoldedToolbarManager;
        if (c078v != null) {
            c078v.LJIILIIL = true;
        }
    }

    public final void Eh(boolean z) {
        if (!this.isAnchor || !this.isViewValid) {
            return;
        }
        LiveMode liveMode = (LiveMode) this.dataCenter.get("data_live_mode");
        List<ToolbarButton> mUnfoldedList = this.mUnfoldedList;
        Intrinsics.checkNotNullExpressionValue(mUnfoldedList, "mUnfoldedList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mUnfoldedList, 10));
        Iterator<T> it = mUnfoldedList.iterator();
        while (it.hasNext()) {
            arrayList.add(((ToolbarButton) it.next()).extended());
        }
        if (z) {
            ToolbarDisableController toolbarDisableController = (ToolbarDisableController) this.e.getValue();
            C078V mUnfoldedToolbarManager = this.mUnfoldedToolbarManager;
            Intrinsics.checkNotNullExpressionValue(mUnfoldedToolbarManager, "mUnfoldedToolbarManager");
            toolbarDisableController.LIZ(mUnfoldedToolbarManager, arrayList, new ALambdaS887S0100000_3(liveMode, 599));
            return;
        }
        ToolbarDisableController toolbarDisableController2 = (ToolbarDisableController) this.e.getValue();
        C078V mUnfoldedToolbarManager2 = this.mUnfoldedToolbarManager;
        Intrinsics.checkNotNullExpressionValue(mUnfoldedToolbarManager2, "mUnfoldedToolbarManager");
        toolbarDisableController2.LIZIZ(mUnfoldedToolbarManager2);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget
    public final void initUnfoldedList(List<ToolbarButton> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (DataCenterExtensionsKt.isBroadcastVideo(this.dataCenter) || DataCenterExtensionsKt.isBroadcastAudio(this.dataCenter) || DataCenterExtensionsKt.isBroadcastScreenRecord(this.dataCenter) || DataCenterExtensionsKt.isBroadcastThirdParty(this.dataCenter) || DataCenterExtensionsKt.isBroadcastMedia(this.dataCenter)) {
            list.clear();
            C1713006gX.LIZLLL().getClass();
            C07AX c07ax = (C07AX) C19845312e0.LIZIZ(C07AX.class);
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            list.addAll(c07ax.LIZIZ(dataCenter));
            ((ArrayList) this.a).clear();
            List<ToolbarButton> list2 = this.a;
            C1713006gX.LIZLLL().getClass();
            C07AX c07ax2 = (C07AX) C19845312e0.LIZIZ(C07AX.class);
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            ((ArrayList) list2).addAll(c07ax2.LIZ(dataCenter2));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget
    public final void hideOtherView(boolean z) {
        ViewParent parent;
        ViewParent parent2;
        ViewParent parent3;
        ViewGroup.LayoutParams layoutParams;
        List<ToolbarButton> mUnfoldedList = this.mUnfoldedList;
        Intrinsics.checkNotNullExpressionValue(mUnfoldedList, "mUnfoldedList");
        hideVisibleView(z, CollectionsKt___CollectionsKt.plus((Collection) mUnfoldedList, (Iterable) this.a));
        ViewGroup.LayoutParams layoutParams2 = null;
        if (z) {
            View view = this.mViewMap.get(new C1673606aB(ToolbarButton.GAME_EXIT));
            if (view != null) {
                parent2 = view.getParent();
            } else {
                parent2 = null;
            }
            if (Intrinsics.areEqual(parent2, this.mToolbarContainer)) {
                if (view != null) {
                    layoutParams = view.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.mToolbarContainer, view);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.addView(view, layoutParams);
                }
            }
            View view2 = this.mViewMap.get(ToolbarButton.MORE.extended());
            if (view2 != null) {
                parent3 = view2.getParent();
            } else {
                parent3 = null;
            }
            if (Intrinsics.areEqual(parent3, this.mToolbarContainer)) {
                if (view2 != null) {
                    layoutParams2 = view2.getLayoutParams();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.mToolbarContainer, view2);
                ViewGroup viewGroup2 = this.b;
                if (viewGroup2 != null) {
                    viewGroup2.addView(view2, layoutParams2);
                    return;
                }
                return;
            }
            return;
        }
        View view3 = this.mViewMap.get(ToolbarButton.MORE.extended());
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if (!Intrinsics.areEqual(parent, this.b)) {
            return;
        }
        if (view3 != null) {
            layoutParams2 = view3.getLayoutParams();
        }
        ViewGroup viewGroup3 = this.b;
        if (viewGroup3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, view3);
        }
        this.mToolbarContainer.addView(view3, layoutParams2);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget
    public final void onChanged(KVData kVData) {
        String key;
        BroadcastPauseEvent broadcastPauseEvent;
        TextView textView;
        super.onChanged(kVData);
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != -2135400523) {
                if (iHashCode != -1802015048) {
                    if (iHashCode == -79069753 && key.equals("data_pk_entrance_text")) {
                        C1673706aC c1673706aC = ExtendedToolbarButton.g;
                        ToolbarButton toolbarButton = ToolbarButton.PK;
                        c1673706aC.getClass();
                        View view = this.mViewMap.get(C1673706aC.LIZ(toolbarButton));
                        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ty_res_0x7f0aae99)) != null) {
                            textView.setText(Dh(toolbarButton));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!key.equals("data_broadcast_game_list")) {
                    return;
                }
                Fh();
                return;
            }
            if (!key.equals("data_broadcast_pause_state") || kVData == null || (broadcastPauseEvent = (BroadcastPauseEvent) kVData.getData()) == null) {
                return;
            }
            if (broadcastPauseEvent.LIZ != 1 && broadcastPauseEvent.LIZ != 2) {
                if (broadcastPauseEvent.LIZ != 3) {
                    return;
                }
                Eh(false);
                return;
            }
            Eh(true);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        InterfaceC1862307Ba liveLargeFontService;
        super.onInit(objArr);
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.t_);
        if (C1694206dV.LIZ()) {
            InterfaceC1862307Ba liveLargeFontService2 = ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).getLiveLargeFontService();
            if (liveLargeFontService2 != null) {
                ViewGroup mToolbarContainer = this.mToolbarContainer;
                Intrinsics.checkNotNullExpressionValue(mToolbarContainer, "mToolbarContainer");
                ((C955200ar5) liveLargeFontService2).LIZIZ(mToolbarContainer);
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null && (liveLargeFontService = ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).getLiveLargeFontService()) != null) {
                ((C955200ar5) liveLargeFontService).LIZIZ(viewGroup);
            }
        }
        Boolean value = LIVE_ANCHOR_NEW_TOOLBAR_UI_OPT.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        boolean zBooleanValue = value.booleanValue();
        this.d = zBooleanValue;
        if (zBooleanValue) {
            ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.anv);
            this.c = viewGroup2;
            if (viewGroup2 != null) {
                LayoutParamExtensionsKt.LJIIJ(viewGroup2, UtilityKotlinExtentionsKt.LJIIJ(52));
            }
            ViewGroup viewGroup3 = this.b;
            if (viewGroup3 != null) {
                LayoutParamExtensionsKt.LJIIJ(viewGroup3, UtilityKotlinExtentionsKt.LJIIJ(52));
            }
            ViewGroup viewGroup4 = this.mToolbarContainer;
            if (viewGroup4 != null) {
                LayoutParamExtensionsKt.LJIIJ(viewGroup4, UtilityKotlinExtentionsKt.LJIIJ(52));
            }
        }
    }

    public final String Dh(ToolbarButton toolbarButton) {
        int i;
        int i2;
        String strLJJIIJZLJL;
        if (toolbarButton == null) {
            i = -1;
        } else {
            i = C077G.LIZ[toolbarButton.ordinal()];
        }
        int i3 = R.string.__res_0x7f119c92;
        Integer numValueOf = null;
        switch (i) {
            case 1:
                numValueOf = Integer.valueOf(R.string.__res_0x7f118f73);
                break;
            case 2:
                if (!C637580Osr.LIZ()) {
                    i3 = R.string.__res_0x7f119c91;
                }
                numValueOf = Integer.valueOf(i3);
                break;
            case 3:
                if (DataCenterExtensionsKt.isBroadcastScreenRecord(this.dataCenter) && C18521077c.LIZ.getValue().booleanValue()) {
                    i2 = R.string.__res_0x7f118f69;
                } else {
                    i2 = R.string.__res_0x7f118f68;
                }
                numValueOf = Integer.valueOf(i2);
                break;
            case 4:
                numValueOf = Integer.valueOf(R.string.__res_0x7f1191e3);
                break;
            case 5:
                numValueOf = Integer.valueOf(R.string.__res_0x7f118f6b);
                break;
            case 6:
                numValueOf = Integer.valueOf(R.string.__res_0x7f118f76);
                break;
            case 7:
                numValueOf = Integer.valueOf(R.string.__res_0x7f118f6c);
                break;
            case 8:
                numValueOf = Integer.valueOf(R.string.__res_0x7f118f7a);
                break;
            case 9:
                numValueOf = Integer.valueOf(R.string.__res_0x7f118f7c);
                break;
            case 10:
                numValueOf = Integer.valueOf(R.string.__res_0x7f118f6f);
                break;
            case 11:
                numValueOf = Integer.valueOf(R.string.__res_0x7f118f70);
                break;
            case 12:
                numValueOf = Integer.valueOf(R.string.__res_0x7f118f79);
                break;
            case 13:
                numValueOf = Integer.valueOf(R.string.__res_0x7f118f71);
                break;
            case 14:
                numValueOf = Integer.valueOf(R.string.__res_0x7f118f72);
                break;
            case 15:
                numValueOf = Integer.valueOf(R.string.__res_0x7f118f6a);
                break;
            case 16:
                numValueOf = Integer.valueOf(R.string.__res_0x7f119d19);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                numValueOf = Integer.valueOf(R.string.__res_0x7f118f7b);
                break;
            case 18:
                numValueOf = Integer.valueOf(R.string.__res_0x7f118f78);
                break;
            case 19:
                if (!C637580Osr.LIZ()) {
                    i3 = R.string.__res_0x7f118f74;
                }
                numValueOf = Integer.valueOf(i3);
                break;
            case 20:
                numValueOf = Integer.valueOf(R.string.__res_0x7f118f75);
                break;
        }
        if (numValueOf != null) {
            String strLJJIII = C1621630sBy.LJJIII(numValueOf.intValue());
            if (strLJJIII == null) {
                return "";
            }
            return strLJJIII;
        }
        if (toolbarButton != null) {
            int i4 = C077G.LIZ[toolbarButton.ordinal()];
            if (i4 != 21) {
                if (i4 == 22) {
                    strLJJIIJZLJL = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getControlService().LIZIZ();
                }
            } else {
                strLJJIIJZLJL = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJJIIJZLJL();
            }
            if (strLJJIIJZLJL != null) {
                return strLJJIIJZLJL;
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0135  */
    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View configToView(android.view.LayoutInflater r10, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r11, android.view.ViewGroup r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveBroadcastToolbarWidget.configToView(android.view.LayoutInflater, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton, android.view.ViewGroup):android.view.View");
    }
}
