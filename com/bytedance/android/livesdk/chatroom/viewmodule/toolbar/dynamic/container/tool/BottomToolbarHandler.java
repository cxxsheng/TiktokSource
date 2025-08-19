package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool;

import X.AbstractC1941107cE;
import X.AbstractC1953007e9;
import X.C06KL;
import X.C06PF;
import X.C078V;
import X.C078W;
import X.C078Z;
import X.C1622900sE1;
import X.C1623080sEJ;
import X.C1623170sES;
import X.C18560078p;
import X.C1888507Lc;
import X.C1888607Ld;
import X.InterfaceC1621920sCR;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ErrorReason;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarReasonTag;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ContainerContextEnv;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessInject;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class BottomToolbarHandler extends AbstractC1953007e9 {
    public final HashMap<Integer, Boolean> e;
    public final HashMap<Integer, Disposable> f;
    public final Lazy g;
    public final Lazy h;

    @Override // X.AbstractC1953007e9
    public final boolean LJIILIIL() {
        return false;
    }

    @Override // X.InterfaceC1953407eD
    public final C078W LJIIIZ(int i) {
        return this.b.get(Integer.valueOf(i));
    }

    @Override // X.AbstractC1953007e9
    public final void LJIJ(C1888507Lc data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C078W c078wLJIIIZ = LJIIIZ(data.LIZ);
        if (c078wLJIIIZ != null) {
            c078wLJIIIZ.KC(data);
            C078V c078v = (C078V) this.h.getValue();
            if (c078v != null) {
                c078v.LJJIJ(data, c078wLJIIIZ);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomToolbarHandler(ContainerContextEnv env) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        this.e = new HashMap<>();
        this.f = new HashMap<>();
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(env, 284));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(216));
    }

    @Override // X.AbstractC1953007e9
    public final void LJIIZILJ(C1888507Lc data) {
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unload ");
        sb.append(data);
        LJIILL(StringBuilderCache.release(sb));
        this.a.LJ(data);
        LJIJI(data);
        C078W c078wRemove = this.b.remove(Integer.valueOf(data.LIZ));
        this.e.remove(Integer.valueOf(data.LIZ));
        LJIJJ(data, 8);
        C078V c078v = (C078V) this.h.getValue();
        if (c078v != null) {
            c078v.LJJIIZ(data, c078wRemove);
        }
        LJIILLIIL(data, false);
    }

    public final void LJIJI(C1888507Lc c1888507Lc) {
        int i = c1888507Lc.LIZ;
        View viewLIZ = this.a.LIZ(i);
        C078W c078wLJIIIZ = LJIIIZ(i);
        if (c078wLJIIIZ != null && viewLIZ != null) {
            DataCenter dataCenter = this.d;
            if (dataCenter != null) {
                c078wLJIIIZ.j0(viewLIZ, dataCenter);
                c078wLJIIIZ.onHide(c1888507Lc.LJIIJJI.LIZIZ);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, null);
            Disposable disposableRemove = this.f.remove(Integer.valueOf(c1888507Lc.LIZ));
            if (disposableRemove != null) {
                disposableRemove.dispose();
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unload ");
        sb.append(c1888507Lc);
        sb.append(" behavior is null");
        LJIILL(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1953007e9, X.InterfaceC1953507eE
    public final void LJJL(String str) {
        boolean zBooleanValue;
        for (Map.Entry<Integer, C078W> entry : this.b.entrySet()) {
            C1888507Lc c1888507Lc = new C1888507Lc();
            c1888507Lc.LIZ = entry.getKey().intValue();
            C1888607Ld c1888607Ld = c1888507Lc.LJIIJJI;
            Boolean bool = this.e.get(entry.getKey());
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            c1888607Ld.LIZIZ = zBooleanValue;
            LJIJI(c1888507Lc);
        }
        HashMap<Integer, Disposable> map = this.f;
        if (!map.isEmpty()) {
            Iterator<Map.Entry<Integer, Disposable>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().dispose();
            }
        }
        this.f.clear();
        this.b.clear();
        this.e.clear();
    }

    @Override // X.AbstractC1953007e9
    public final boolean LJIILJJIL(final C1888507Lc data) {
        final ILivePreviewBusinessBridge iLivePreviewBusinessBridgeProvide;
        int i;
        ILivePreviewBusinessInject iLivePreviewBusinessInject;
        ILivePreviewBusinessBridge.Provider provider;
        Intrinsics.checkNotNullParameter(data, "data");
        final int i2 = data.LIZ;
        AbstractC1941107cE abstractC1941107cED3 = this.a.D3(i2);
        ALambdaS476S0200000_3 aLambdaS476S0200000_3 = new ALambdaS476S0200000_3(data, this, 82);
        if (abstractC1941107cED3 == null) {
            C1623080sEJ c1623080sEJ = C1623080sEJ.LIZIZ;
            c1623080sEJ.LJII(data.LIZ, c1623080sEJ.LJFF(), "NotFoundConfig");
            aLambdaS476S0200000_3.invoke(ErrorReason.NOT_FOUND_TOOLBAR_CONFIG.getValue());
            return false;
        }
        final ToolbarButton toolbarButtonLJIIJJI = abstractC1941107cED3.LJIIJJI(this.c, false);
        if (toolbarButtonLJIIJJI == null) {
            C1623080sEJ c1623080sEJ2 = C1623080sEJ.LIZIZ;
            c1623080sEJ2.LJII(data.LIZ, c1623080sEJ2.LJFF(), "NotFoundButton");
            aLambdaS476S0200000_3.invoke(ErrorReason.NOT_FOUND_TOOLBAR_BUTTON.getValue());
            return false;
        }
        if (abstractC1941107cED3.LJIIL() && LJIIIZ(i2) != null) {
            if (this.a.LJI(i2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getOrCreateBehavior ");
                sb.append(data);
                sb.append(" is showing");
                LJIILL(StringBuilderCache.release(sb));
                aLambdaS476S0200000_3.invoke(ErrorReason.TOOLBAR_VIEW_IS_SHOWING.getValue());
                return false;
            }
            C1623080sEJ c1623080sEJ3 = C1623080sEJ.LIZIZ;
            c1623080sEJ3.LJII(data.LIZ, c1623080sEJ3.LJFF(), "ExistedButNotShow");
        }
        LJIJI(data);
        final C078W c078wLJIIL = LJIIL(data);
        if (c078wLJIIL != null && !(c078wLJIIL instanceof C06PF)) {
            this.b.put(Integer.valueOf(i2), c078wLJIIL);
            this.e.put(Integer.valueOf(i2), Boolean.valueOf(data.LJIIJJI.LIZIZ));
            View viewLJFF = this.a.LJFF(data);
            if (viewLJFF == null) {
                C1623080sEJ c1623080sEJ4 = C1623080sEJ.LIZIZ;
                c1623080sEJ4.LJII(data.LIZ, c1623080sEJ4.LJFF(), "ViewIsNull");
                C1623170sES.LIZ(i2, ToolbarReasonTag.CONFIG_ERROR, "view is null return");
                return false;
            }
            InterfaceC1621920sCR interfaceC1621920sCR = this.a.c;
            final ILiveEnterRoomCallback iLiveEnterRoomCallbackOnBindBridge = null;
            if (!(interfaceC1621920sCR instanceof ILivePreviewBusinessBridge.Provider) || (provider = (ILivePreviewBusinessBridge.Provider) interfaceC1621920sCR) == null || (iLivePreviewBusinessBridgeProvide = provider.provide()) == null || !((Boolean) this.g.getValue()).booleanValue()) {
                iLivePreviewBusinessBridgeProvide = null;
            }
            if ((c078wLJIIL instanceof ILivePreviewBusinessInject) && (iLivePreviewBusinessInject = (ILivePreviewBusinessInject) c078wLJIIL) != null && iLivePreviewBusinessBridgeProvide != null) {
                iLiveEnterRoomCallbackOnBindBridge = iLivePreviewBusinessInject.onBindBridge(iLivePreviewBusinessBridgeProvide);
            }
            if (((Boolean) this.g.getValue()).booleanValue()) {
                if (iLivePreviewBusinessBridgeProvide == null) {
                    LJIILL("获取enterRoom Bridge 为空");
                }
                if (iLiveEnterRoomCallbackOnBindBridge == null) {
                    LJIILL("获取enterRoomCallback 为空");
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJFF, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool.BottomToolbarHandler$loadBehavior$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, BottomToolbarHandler$loadBehavior$1.class.getName());
                        LIZ(this, view);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool.BottomToolbarHandler$loadBehavior$1 r7, android.view.View r8) {
                    /*
                        r7.getClass()
                        X.078V r1 = X.C1673506aA.LJFF()
                        com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = r1
                        boolean r0 = r1.LJIJI(r0)
                        r4 = 0
                        if (r0 == 0) goto L31
                        X.078V r1 = X.C1673506aA.LJFF()
                        com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = r1
                        java.lang.String r1 = r1.LJIILL(r0)
                        java.lang.String r0 = "getDisablePromptContent(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        boolean r0 = android.text.TextUtils.isEmpty(r1)
                        if (r0 != 0) goto L92
                        java.lang.Class<com.bytedance.android.livesdkapi.api.IUtilsCommonService> r0 = com.bytedance.android.livesdkapi.api.IUtilsCommonService.class
                        com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
                        com.bytedance.android.livesdkapi.api.IUtilsCommonService r0 = (com.bytedance.android.livesdkapi.api.IUtilsCommonService) r0
                        r0.showCenterToast(r1)
                        goto L92
                    L31:
                        com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool.BottomToolbarHandler r0 = r2
                        kotlin.Lazy r0 = r0.g
                        java.lang.Object r0 = r0.getValue()
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        java.lang.String r6 = "livesdk_toolbar_icon_click"
                        if (r0 == 0) goto L75
                        com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback r1 = r3
                        if (r1 == 0) goto L75
                        com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge r0 = r4
                        if (r0 == 0) goto L73
                        boolean r0 = r0.enterRoom(r1)
                        java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                    L53:
                        java.lang.Boolean r0 = java.lang.Boolean.TRUE
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L75
                        com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool.BottomToolbarHandler r1 = r2
                        java.lang.String r0 = "toolbar预览流点击进房"
                        r1.LJIILL(r0)
                        com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge r3 = r4
                        if (r3 == 0) goto L92
                        kotlin.jvm.internal.ALambdaS916S0100000_32 r2 = new kotlin.jvm.internal.ALambdaS916S0100000_32
                        X.07Lc r1 = r7
                        r0 = 205(0xcd, float:2.87E-43)
                        r2.<init>(r1, r0)
                        r3.sendLogger(r6, r2)
                        goto L92
                    L73:
                        r1 = r4
                        goto L53
                    L75:
                        X.078W r0 = r5
                        r0.onClick(r8)
                        X.07GT r5 = X.C07GT.LIZLLL()
                        com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool.BottomToolbarHandler r0 = r2
                        com.bytedance.ies.sdk.widgets.DataCenter r3 = r0.d
                        int r2 = r6
                        com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ContainerContextEnv r0 = r0.a
                        int r1 = r0.LIZLLL(r2)
                        X.07Lc r0 = r7
                        r5.getClass()
                        X.C07GT.LJ(r3, r6, r2, r1, r0)
                    L92:
                        X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lde
                        boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lde
                        if (r0 == 0) goto Lea
                        X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lde
                        boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lde
                        if (r0 == 0) goto Lea
                        java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lde
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lde
                        r2.<init>()     // Catch: java.lang.Exception -> Lde
                        long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lde
                        r2.append(r0)     // Catch: java.lang.Exception -> Lde
                        java.lang.String r0 = ",2,"
                        r2.append(r0)     // Catch: java.lang.Exception -> Lde
                        java.lang.String r0 = r7.toString()     // Catch: java.lang.Exception -> Lde
                        r2.append(r0)     // Catch: java.lang.Exception -> Lde
                        r1 = 44
                        r2.append(r1)     // Catch: java.lang.Exception -> Lde
                        if (r8 == 0) goto Lcb
                        java.lang.Class r0 = r8.getClass()     // Catch: java.lang.Exception -> Lde
                        java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lde
                    Lcb:
                        r2.append(r4)     // Catch: java.lang.Exception -> Lde
                        r2.append(r1)     // Catch: java.lang.Exception -> Lde
                        r2.append(r3)     // Catch: java.lang.Exception -> Lde
                        java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lde
                        X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lde
                        r0.LIZ(r1)     // Catch: java.lang.Exception -> Lde
                        return
                    Lde:
                        r4 = move-exception
                        java.lang.String r3 = "c.b.a.li.ch.vie2.to.dy.con.too1.BottomToolbarHandler$loadBehavior$1"
                        java.lang.String r2 = "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_dynamic_container_tool_BottomToolbarHandler$loadBehavior$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    Lea:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool.BottomToolbarHandler$loadBehavior$1.LIZ(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool.BottomToolbarHandler$loadBehavior$1, android.view.View):void");
                }
            });
            DataCenter dataCenter = this.d;
            if (dataCenter != null && DataCenterMiddlewareExKt.isInPreview(dataCenter) && viewLJFF.getVisibility() == 0 && iLivePreviewBusinessBridgeProvide != null) {
                Disposable disposable = this.f.get(Integer.valueOf(data.LIZ));
                if (disposable != null) {
                    disposable.dispose();
                }
                this.f.put(Integer.valueOf(data.LIZ), RxUtilKt.LJ(iLivePreviewBusinessBridgeProvide.observeVHSelect()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(iLivePreviewBusinessBridgeProvide, data, 81), 383)));
            }
            DataCenter dataCenter2 = this.d;
            if (dataCenter2 != null) {
                c078wLJIIL.LLLLLLIL(viewLJFF, dataCenter2);
                c078wLJIIL.ry(toolbarButtonLJIIJJI);
                c078wLJIIL.Fq(data);
            }
            if (C06KL.LIZJ(this.d) && data.LIZ == C18560078p.LJ.getId()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("hideView ");
                sb2.append(data);
                LJIILL(StringBuilderCache.release(sb2));
                this.a.LJ(data);
                C078W c078w = this.b.get(Integer.valueOf(data.LIZ));
                i = 0;
                if (c078w != null) {
                    c078w.onHide(false);
                }
                LJIJJ(data, 8);
            } else {
                i = 0;
            }
            if (viewLJFF.getVisibility() == 0) {
                LJIJJ(data, i);
            } else {
                LJIILL("view not visible");
            }
            C078V c078v = (C078V) this.h.getValue();
            if (c078v != null) {
                c078v.LJJ(data, c078wLJIIL);
            }
            if (!data.LJIIL) {
                LJIILLIIL(data, true);
            }
            return true;
        }
        C1623080sEJ c1623080sEJ5 = C1623080sEJ.LIZIZ;
        c1623080sEJ5.LJII(data.LIZ, c1623080sEJ5.LJFF(), "BehaviorIsNull");
        aLambdaS476S0200000_3.invoke(ErrorReason.TOOLBAR_BEHAVIOR_IS_NULL.getValue());
        return false;
    }

    public final void LJIJJ(C1888507Lc c1888507Lc, int i) {
        DataCenter dataCenter;
        ToolbarButton toolbarButtonLIZIZ = C1622900sE1.LIZIZ(c1888507Lc, false, false);
        DataCenter dataCenter2 = this.d;
        if (dataCenter2 != null && i == 0 && toolbarButtonLIZIZ != null) {
            dataCenter2.lambda$put$1("data_toolbar_visible", toolbarButtonLIZIZ.name());
        }
        int i2 = c1888507Lc.LIZ;
        C078Z c078z = new C078Z(i);
        C078W c078wLJIIIZ = LJIIIZ(i2);
        if (c078wLJIIIZ != null) {
            c078wLJIIIZ.qd(c078z);
        }
        if (toolbarButtonLIZIZ != null && (dataCenter = this.d) != null && ((Boolean) dataCenter.get("cmd_hide_other_toolbar", (String) Boolean.FALSE)).booleanValue()) {
            this.d.lambda$put$1("cmd_toolbar_visibility_controller", new Pair(toolbarButtonLIZIZ.extended(), Integer.valueOf(i)));
        }
    }
}
