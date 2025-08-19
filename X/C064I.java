package X;

import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.AudienceLandscapeClearScreenCompositeWidget;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.064I, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C064I extends AbstractC1621006Gf<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8> {
    @Override // X.InterfaceC1621406Gj
    public final Class<? extends Widget> LJII() {
        return null;
    }

    @Override // X.C06A3
    public final /* synthetic */ void LJIILIIL() {
    }

    @Override // X.InterfaceC1621406Gj
    public final void LJIILJJIL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
    }

    @Override // X.AbstractC1621006Gf
    public final C06A3 LJJ() {
        return this;
    }

    @Override // X.AbstractC1621006Gf
    public final InterfaceC15944065z LJJI() {
        return this;
    }

    @Override // X.C06A3
    public final boolean LIZJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return true;
    }

    @Override // X.InterfaceC1621406Gj
    public final boolean LJIIIIZZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return false;
    }

    @Override // X.InterfaceC15944065z
    public final ElementType LJIIJJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15909064q.LJLIL;
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(layerContext);
        if (interfaceC1540405tnLIZIZ != null) {
            if (interfaceC1540405tnLIZIZ.LP0()) {
                return new ClearScreenCompositeWidget() { // from class: X.05vU
                    public InterfaceC1558805wl f;

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
                    public final void onDestroy() {
                        super.onDestroy();
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
                    public final void onCreate() {
                        InterfaceC1558805wl interfaceC1558805wlLJI;
                        super.onCreate();
                        LayerContext componentContext = getComponentContext();
                        if (componentContext != null) {
                            interfaceC1558805wlLJI = C1572805z1.LJI(componentContext);
                        } else {
                            interfaceC1558805wlLJI = null;
                        }
                        this.f = interfaceC1558805wlLJI;
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, X.InterfaceC1549305vE
                    public final void MF() {
                        ViewGroup viewGroupBP;
                        uh(true);
                        InterfaceC1558805wl interfaceC1558805wl = this.f;
                        View viewXe0 = null;
                        if (interfaceC1558805wl != null) {
                            viewGroupBP = interfaceC1558805wl.BP();
                        } else {
                            viewGroupBP = null;
                        }
                        if (viewGroupBP != null) {
                            int childCount = viewGroupBP.getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                viewGroupBP.getChildAt(i).setVisibility(0);
                            }
                        }
                        IGiftCoreService iGiftCoreService = (IGiftCoreService) ServiceManager.getService(IGiftCoreService.class);
                        if (iGiftCoreService != null) {
                            iGiftCoreService.setNeedShowGiftEffectSwitch(true);
                        }
                        InterfaceC1558805wl interfaceC1558805wlLJI = C1572805z1.LJI(getComponentContext());
                        if (interfaceC1558805wlLJI != null) {
                            viewXe0 = interfaceC1558805wlLJI.Xe0();
                        }
                        UIUtils.setViewVisibility(viewXe0, 0);
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, X.InterfaceC1549305vE
                    public final void rP() {
                        ViewGroup viewGroupBP;
                        uh(false);
                        InterfaceC1558805wl interfaceC1558805wl = this.f;
                        View viewXe0 = null;
                        if (interfaceC1558805wl != null) {
                            viewGroupBP = interfaceC1558805wl.BP();
                        } else {
                            viewGroupBP = null;
                        }
                        if (viewGroupBP != null) {
                            int childCount = viewGroupBP.getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                viewGroupBP.getChildAt(i).setVisibility(8);
                            }
                        }
                        IGiftCoreService iGiftCoreService = (IGiftCoreService) ServiceManager.getService(IGiftCoreService.class);
                        if (iGiftCoreService != null) {
                            iGiftCoreService.setNeedShowGiftEffectSwitch(false);
                        }
                        InterfaceC1558805wl interfaceC1558805wlLJI = C1572805z1.LJI(getComponentContext());
                        if (interfaceC1558805wlLJI != null) {
                            viewXe0 = interfaceC1558805wlLJI.Xe0();
                        }
                        UIUtils.setViewVisibility(viewXe0, 8);
                    }

                    public final void uh(boolean z) {
                        ViewGroup viewGroupXU;
                        ViewGroup viewGroupSz;
                        int i;
                        int i2;
                        InterfaceC1558805wl interfaceC1558805wl = this.f;
                        ViewGroup viewGroupZa1 = null;
                        if (interfaceC1558805wl != null) {
                            viewGroupZa1 = interfaceC1558805wl.Za1();
                        }
                        int i3 = 0;
                        if (viewGroupZa1 != null) {
                            if (z) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            viewGroupZa1.setVisibility(i2);
                        }
                        InterfaceC1558805wl interfaceC1558805wl2 = this.f;
                        if (interfaceC1558805wl2 != null && (viewGroupSz = interfaceC1558805wl2.Sz()) != null) {
                            if (z) {
                                i = 0;
                            } else {
                                i = 8;
                            }
                            viewGroupSz.setVisibility(i);
                        }
                        InterfaceC1558805wl interfaceC1558805wl3 = this.f;
                        if (interfaceC1558805wl3 != null && (viewGroupXU = interfaceC1558805wl3.XU()) != null) {
                            if (!z) {
                                i3 = 8;
                            }
                            viewGroupXU.setVisibility(i3);
                        }
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget
                    public final void Lg(boolean z, boolean z2, boolean z3) {
                        boolean z4;
                        super.Lg(z, z2, z3);
                        if (!isPortraitView() && !z2) {
                            return;
                        }
                        if (z3 && isPortraitView()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        lh(z, z4);
                    }
                };
            }
            if (interfaceC1540405tnLIZIZ.isAudienceLandscape()) {
                return new AudienceLandscapeClearScreenCompositeWidget();
            }
            if (interfaceC1540405tnLIZIZ.isAudiencePortrait()) {
                return new ClearScreenCompositeWidget() { // from class: X.05vM
                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
                    public final void onCreate() {
                        super.onCreate();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onDestroy() {
                        /*
                            r4 = this;
                            super.onDestroy()
                            com.bytedance.ies.sdk.widgets.DataCenter r0 = r4.dataCenter
                            boolean r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LJFF(r0)
                            r3 = 0
                            if (r0 == 0) goto L67
                            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r4.Jg()
                            r1 = 1
                            if (r0 == 0) goto L67
                            X.04Zt r0 = r0.LJI()
                            if (r0 == 0) goto L67
                            java.lang.Object r0 = r0.getValue()
                            java.lang.Boolean r0 = (java.lang.Boolean) r0
                            boolean r0 = r0.booleanValue()
                            if (r0 != r1) goto L67
                        L25:
                            com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils.LJIIZILJ(r1)
                            boolean r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils.LJIILIIL
                            if (r0 == 0) goto L37
                            com.bytedance.ies.sdk.widgets.DataCenter r0 = r4.dataCenter
                            boolean r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LJFF(r0)
                            if (r0 != 0) goto L37
                            com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils.LJIIZILJ(r3)
                        L37:
                            com.bytedance.ies.sdk.widgets.DataCenter r2 = r4.dataCenter
                            if (r2 == 0) goto L4f
                            java.lang.String r1 = "DATA_IS_HIDE_INTERACTION"
                            java.lang.Boolean r0 = java.lang.Boolean.FALSE
                            r2.lambda$put$1(r1, r0)
                            java.lang.Class<com.bytedance.android.live.link.ILinkServiceExternal> r0 = com.bytedance.android.live.link.ILinkServiceExternal.class
                            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                            com.bytedance.android.live.link.ILinkServiceExternal r0 = (com.bytedance.android.live.link.ILinkServiceExternal) r0
                            if (r0 == 0) goto L4f
                            r0.updateInteractLayoutShow(r3)
                        L4f:
                            boolean r0 = com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils.useNewReset()
                            if (r0 == 0) goto L66
                            boolean r0 = r4.isAnchor()
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                            boolean r0 = com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils.enableNewClear(r0)
                            if (r0 == 0) goto L66
                            X.C06WE.LJIIJ()
                        L66:
                            return
                        L67:
                            r1 = 0
                            goto L25
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1550105vM.onDestroy():void");
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget
                    public final void onEvent(ToolbarClearScreenEvent t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        super.onEvent(t2);
                        lh(t2.LIZ, t2.LIZIZ);
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget
                    public final void th(Configuration newConfig) {
                        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                        if (ClearScreenHelper.LIZLLL()) {
                            onEvent(new ToolbarClearScreenEvent(false, true));
                        } else {
                            onEvent(new ToolbarClearScreenEvent(false, false));
                        }
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, X.InterfaceC1549305vE
                    public final void zk0(int i) {
                        InterfaceC1572905z2 interfaceC1572905z2LIZ;
                        InterfaceC1550705vS interfaceC1550705vS;
                        C1631206Kd c1631206KdLIZ;
                        boolean z;
                        DataCenter dataCenter = this.dataCenter;
                        if (dataCenter != null && (c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(dataCenter.hashCode()))) != null) {
                            if (i == 8) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c1631206KdLIZ.LIZIZ(new ClearScreenEvent(z));
                        }
                        LayerContext componentContext = getComponentContext();
                        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null && (interfaceC1550705vS = (InterfaceC1550705vS) interfaceC1572905z2LIZ.getAbility(InterfaceC1550705vS.class)) != null) {
                            interfaceC1550705vS.Dk0(i);
                        }
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget
                    public final void Ig(boolean z, boolean z2) {
                        super.Ig(false, z2);
                        lh(false, z2);
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget
                    public final void Lg(boolean z, boolean z2, boolean z3) {
                        super.Lg(z, z2, z3);
                        if (!isPortraitView() && !z2) {
                            return;
                        }
                        lh(z, ClearScreenHelper.LIZLLL());
                    }
                };
            }
        }
        return new ClearScreenCompositeWidget() { // from class: X.05vM
            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
            public final void onCreate() {
                super.onCreate();
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
            public final void onDestroy() {
                /*
                    this = this;
                    super.onDestroy()
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r4.dataCenter
                    boolean r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LJFF(r0)
                    r3 = 0
                    if (r0 == 0) goto L67
                    com.bytedance.android.livesdk.chatroom.RoomContext r0 = r4.Jg()
                    r1 = 1
                    if (r0 == 0) goto L67
                    X.04Zt r0 = r0.LJI()
                    if (r0 == 0) goto L67
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != r1) goto L67
                L25:
                    com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils.LJIIZILJ(r1)
                    boolean r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils.LJIILIIL
                    if (r0 == 0) goto L37
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r4.dataCenter
                    boolean r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LJFF(r0)
                    if (r0 != 0) goto L37
                    com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils.LJIIZILJ(r3)
                L37:
                    com.bytedance.ies.sdk.widgets.DataCenter r2 = r4.dataCenter
                    if (r2 == 0) goto L4f
                    java.lang.String r1 = "DATA_IS_HIDE_INTERACTION"
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    r2.lambda$put$1(r1, r0)
                    java.lang.Class<com.bytedance.android.live.link.ILinkServiceExternal> r0 = com.bytedance.android.live.link.ILinkServiceExternal.class
                    com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                    com.bytedance.android.live.link.ILinkServiceExternal r0 = (com.bytedance.android.live.link.ILinkServiceExternal) r0
                    if (r0 == 0) goto L4f
                    r0.updateInteractLayoutShow(r3)
                L4f:
                    boolean r0 = com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils.useNewReset()
                    if (r0 == 0) goto L66
                    boolean r0 = r4.isAnchor()
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    boolean r0 = com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils.enableNewClear(r0)
                    if (r0 == 0) goto L66
                    X.C06WE.LJIIJ()
                L66:
                    return
                L67:
                    r1 = 0
                    goto L25
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1550105vM.onDestroy():void");
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget
            public final void onEvent(ToolbarClearScreenEvent t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                super.onEvent(t2);
                lh(t2.LIZ, t2.LIZIZ);
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget
            public final void th(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                if (ClearScreenHelper.LIZLLL()) {
                    onEvent(new ToolbarClearScreenEvent(false, true));
                } else {
                    onEvent(new ToolbarClearScreenEvent(false, false));
                }
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget, X.InterfaceC1549305vE
            public final void zk0(int i) {
                InterfaceC1572905z2 interfaceC1572905z2LIZ;
                InterfaceC1550705vS interfaceC1550705vS;
                C1631206Kd c1631206KdLIZ;
                boolean z;
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null && (c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(dataCenter.hashCode()))) != null) {
                    if (i == 8) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c1631206KdLIZ.LIZIZ(new ClearScreenEvent(z));
                }
                LayerContext componentContext = getComponentContext();
                if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null && (interfaceC1550705vS = (InterfaceC1550705vS) interfaceC1572905z2LIZ.getAbility(InterfaceC1550705vS.class)) != null) {
                    interfaceC1550705vS.Dk0(i);
                }
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget
            public final void Ig(boolean z, boolean z2) {
                super.Ig(false, z2);
                lh(false, z2);
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.clearscreen.ClearScreenCompositeWidget
            public final void Lg(boolean z, boolean z2, boolean z3) {
                super.Lg(z, z2, z3);
                if (!isPortraitView() && !z2) {
                    return;
                }
                lh(z, ClearScreenHelper.LIZLLL());
            }
        };
    }
}
