package com.bytedance.android.livesdk.arch.plugin.biz;

import X.AbstractC1622330sD6;
import X.AbstractC1622360sD9;
import X.AbstractC1941107cE;
import X.C06KL;
import X.C06PF;
import X.C078V;
import X.C078W;
import X.C078Z;
import X.C079C;
import X.C1621880sCN;
import X.C1622070sCg;
import X.C1622230sCw;
import X.C1622240sCx;
import X.C1622900sE1;
import X.C18560078p;
import X.C1888507Lc;
import X.InterfaceC1621890sCO;
import X.InterfaceC1621930sCS;
import X.InterfaceC1621950sCU;
import X.InterfaceC1622060sCf;
import Y.AConsumerS119S0100000_32;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.arch.plugin.Identity;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarService;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessInject;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.livesdkapi.toolbar.ToolbarBehaviorData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS132S0101000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class BehaviorPlugin extends AbstractC1622360sD9 {
    public C078W LIZIZ;

    public abstract C078W LIZIZ(boolean z, boolean z2, C1622070sCg c1622070sCg);

    public abstract void LIZLLL(boolean z, boolean z2, C1622070sCg c1622070sCg);

    public abstract void LJ(boolean z, C1622070sCg c1622070sCg);

    public BehaviorPlugin() {
        super(Identity.HandleBehavior);
    }

    public static final class Unfold extends BehaviorPlugin {
        public Disposable LIZJ;
        public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(53));

        public final void LJFF(boolean z, C1622070sCg c1622070sCg) {
            C078W c078w = this.LIZIZ;
            View view = c1622070sCg.LIZLLL;
            if (c078w != null && view != null) {
                DataCenter dataCenter = c1622070sCg.LIZ.getDataCenter();
                if (dataCenter != null) {
                    c078w.j0(view, dataCenter);
                    c078w.onHide(z);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
                Disposable disposable = this.LIZJ;
                if (disposable != null) {
                    disposable.dispose();
                }
            }
        }

        @Override // com.bytedance.android.livesdk.arch.plugin.biz.BehaviorPlugin
        public final void LJ(boolean z, C1622070sCg tbComp) {
            Intrinsics.checkNotNullParameter(tbComp, "tbComp");
            if (z) {
                return;
            }
            InterfaceC1621890sCO.LIZ.getClass();
            InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
            Pair[] pairArr = new Pair[2];
            ToolbarMatchInterface toolbarMatchInterface = tbComp.LJI;
            String strLIZIZ = null;
            if (toolbarMatchInterface != null) {
                strLIZIZ = toolbarMatchInterface.LIZIZ();
            }
            pairArr[0] = TuplesKt.to("comp", strLIZIZ);
            pairArr[1] = TuplesKt.to("container", "右下角");
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            if (interfaceC1621890sCOLIZ != null) {
                SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder.LIZJ("update behavior");
                if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                    for (Map.Entry entry : mapMapOf.entrySet()) {
                        simpleAlogArgsBuilder.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                    }
                }
                interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
                C1622230sCw c1622230sCw = new C1622230sCw("update behavior");
                if (mapMapOf != null && (true ^ mapMapOf.isEmpty())) {
                    for (Map.Entry entry2 : mapMapOf.entrySet()) {
                        c1622230sCw.LIZ(String.valueOf(entry2.getValue()), (String) entry2.getKey());
                    }
                }
                interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(c1622230sCw));
            }
            C078W c078w = this.LIZIZ;
            if (c078w != null) {
                ToolbarMatchInterface toolbarMatchInterface2 = tbComp.LJI;
                Intrinsics.checkNotNull(toolbarMatchInterface2, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel");
                C1888507Lc c1888507Lc = (C1888507Lc) toolbarMatchInterface2;
                c078w.KC(c1888507Lc);
                C078V c078v = (C078V) this.LIZLLL.getValue();
                if (c078v != null) {
                    c078v.LJJIJ(c1888507Lc, c078w);
                }
            }
        }

        public final void LJI(DataCenter dataCenter, C1888507Lc c1888507Lc, int i) {
            ToolbarButton toolbarButtonLIZIZ = C1622900sE1.LIZIZ(c1888507Lc, false, false);
            if (dataCenter != null && i == 0 && toolbarButtonLIZIZ != null) {
                dataCenter.lambda$put$1("data_toolbar_visible", toolbarButtonLIZIZ.name());
            }
            C078W c078w = this.LIZIZ;
            if (c078w != null) {
                c078w.qd(new C078Z(i));
            }
            if (toolbarButtonLIZIZ != null && dataCenter != null && ((Boolean) dataCenter.get("cmd_hide_other_toolbar", (String) Boolean.FALSE)).booleanValue()) {
                dataCenter.lambda$put$1("cmd_toolbar_visibility_controller", new Pair(toolbarButtonLIZIZ.extended(), Integer.valueOf(i)));
            }
        }

        @Override // com.bytedance.android.livesdk.arch.plugin.biz.BehaviorPlugin
        public final void LIZLLL(boolean z, boolean z2, C1622070sCg tbComp) {
            String strLIZIZ;
            C078V c078v;
            InterfaceC1622060sCf tbContext;
            InterfaceC1621950sCU<AbstractC1622330sD6> interfaceC1621950sCUL40;
            Intrinsics.checkNotNullParameter(tbComp, "tbComp");
            if (z) {
                return;
            }
            InterfaceC1621930sCS interfaceC1621930sCS = tbComp.LIZ;
            IToolbarService iToolbarService = (IToolbarService) ServiceManager.getService(IToolbarService.class);
            if (iToolbarService != null && (tbContext = iToolbarService.getTbContext(interfaceC1621930sCS.LIZ(), interfaceC1621930sCS.getDataCenter())) != null && (interfaceC1621950sCUL40 = tbContext.l40(tbComp.LJIILL())) != null) {
                interfaceC1621950sCUL40.LJ(tbComp);
            }
            InterfaceC1621890sCO.LIZ.getClass();
            InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
            Pair[] pairArr = new Pair[2];
            ToolbarMatchInterface toolbarMatchInterface = tbComp.LJI;
            if (toolbarMatchInterface != null) {
                strLIZIZ = toolbarMatchInterface.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            pairArr[0] = TuplesKt.to("comp", strLIZIZ);
            pairArr[1] = TuplesKt.to("container", tbComp.LJIILL().LIZ);
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            if (interfaceC1621890sCOLIZ != null) {
                SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder.LIZJ("unload behavior");
                if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                    for (Map.Entry entry : mapMapOf.entrySet()) {
                        simpleAlogArgsBuilder.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                    }
                }
                interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
                C1622230sCw c1622230sCw = new C1622230sCw("unload behavior");
                if (mapMapOf != null && (true ^ mapMapOf.isEmpty())) {
                    for (Map.Entry entry2 : mapMapOf.entrySet()) {
                        c1622230sCw.LIZ(String.valueOf(entry2.getValue()), (String) entry2.getKey());
                    }
                }
                interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(c1622230sCw));
            }
            ToolbarMatchInterface toolbarMatchInterface2 = tbComp.LJI;
            Intrinsics.checkNotNull(toolbarMatchInterface2, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel");
            C1888507Lc c1888507Lc = (C1888507Lc) toolbarMatchInterface2;
            LJFF(z2, tbComp);
            LJI(tbComp.LIZ.getDataCenter(), c1888507Lc, 8);
            C078W c078w = this.LIZIZ;
            if (c078w != null && (c078v = (C078V) this.LIZLLL.getValue()) != null) {
                c078v.LJJIIZ(c1888507Lc, c078w);
            }
            BehaviorPlugin.LIZJ(z, c1888507Lc, false, tbComp);
            this.LIZIZ = null;
        }

        @Override // com.bytedance.android.livesdk.arch.plugin.biz.BehaviorPlugin
        public final C078W LIZIZ(boolean z, boolean z2, final C1622070sCg tbComp) {
            String strLIZIZ;
            String strLIZIZ2;
            final ToolbarButton toolbarButtonLJIIJJI;
            InterfaceC1622060sCf tbContext;
            final boolean zAreEqual;
            ILivePreviewBusinessBridge iLivePreviewBusinessBridgeCa1;
            DataCenter dataCenter;
            boolean z3;
            C078V c078v;
            InterfaceC1621950sCU<AbstractC1622330sD6> interfaceC1621950sCUL40;
            ILivePreviewBusinessInject iLivePreviewBusinessInject;
            Intrinsics.checkNotNullParameter(tbComp, "tbComp");
            final ILiveEnterRoomCallback iLiveEnterRoomCallbackOnBindBridge = null;
            if (z) {
                return null;
            }
            AbstractC1941107cE abstractC1941107cELIZJ = tbComp.LIZJ();
            boolean z4 = false;
            if (abstractC1941107cELIZJ != null && abstractC1941107cELIZJ.LJIIL() && this.LIZIZ != null && tbComp.LJI()) {
                InterfaceC1621890sCO.LIZ.getClass();
                InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
                if (interfaceC1621890sCOLIZ != null) {
                    SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                    simpleAlogArgsBuilder.LIZJ("behavior load return ,jumpIfExisted is true and toolbar isShowing");
                    interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
                    interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(new C1622230sCw("behavior load return ,jumpIfExisted is true and toolbar isShowing")));
                }
                return null;
            }
            InterfaceC1621890sCO.LIZ.getClass();
            InterfaceC1621890sCO interfaceC1621890sCOLIZ2 = C1621880sCN.LIZ();
            Pair[] pairArr = new Pair[2];
            ToolbarMatchInterface toolbarMatchInterface = tbComp.LJI;
            if (toolbarMatchInterface != null) {
                strLIZIZ = toolbarMatchInterface.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            pairArr[0] = TuplesKt.to("comp", strLIZIZ);
            pairArr[1] = TuplesKt.to("container", tbComp.LJIILL().LIZ);
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            if (interfaceC1621890sCOLIZ2 != null) {
                SimpleAlogArgsBuilder simpleAlogArgsBuilder2 = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder2.LIZJ("load behavior");
                if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                    for (Map.Entry entry : mapMapOf.entrySet()) {
                        simpleAlogArgsBuilder2.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                    }
                }
                interfaceC1621890sCOLIZ2.LIZ(simpleAlogArgsBuilder2.LIZIZ());
                C1622230sCw c1622230sCw = new C1622230sCw("load behavior");
                if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                    for (Map.Entry entry2 : mapMapOf.entrySet()) {
                        c1622230sCw.LIZ(String.valueOf(entry2.getValue()), (String) entry2.getKey());
                    }
                }
                interfaceC1621890sCOLIZ2.LIZJ(new C1622240sCx(c1622230sCw));
            }
            LJFF(z2, tbComp);
            C078W c078wLIZ = BehaviorPlugin.LIZ(z, tbComp);
            if (c078wLIZ != null && !(c078wLIZ instanceof C06PF)) {
                this.LIZIZ = c078wLIZ;
                final DataCenter dataCenter2 = tbComp.LIZ.getDataCenter();
                ToolbarMatchInterface toolbarMatchInterface2 = tbComp.LJI;
                Intrinsics.checkNotNull(toolbarMatchInterface2, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel");
                final C1888507Lc c1888507Lc = (C1888507Lc) toolbarMatchInterface2;
                AbstractC1941107cE abstractC1941107cELIZJ2 = tbComp.LIZJ();
                if (abstractC1941107cELIZJ2 != null) {
                    toolbarButtonLJIIJJI = abstractC1941107cELIZJ2.LJIIJJI(C079C.LIZ(dataCenter2, false), z);
                } else {
                    toolbarButtonLJIIJJI = null;
                }
                InterfaceC1621930sCS interfaceC1621930sCS = tbComp.LIZ;
                IToolbarService iToolbarService = (IToolbarService) ServiceManager.getService(IToolbarService.class);
                if (iToolbarService != null) {
                    tbContext = iToolbarService.getTbContext(interfaceC1621930sCS.LIZ(), interfaceC1621930sCS.getDataCenter());
                } else {
                    tbContext = null;
                }
                DataCenter dataCenter3 = tbComp.LIZ.getDataCenter();
                if (dataCenter3 != null) {
                    zAreEqual = Intrinsics.areEqual(dataCenter3.get("data_current_is_preview", (String) Boolean.FALSE), Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                if (tbContext == null || (iLivePreviewBusinessBridgeCa1 = tbContext.Ca1(tbComp.LJIILL())) == null || !zAreEqual) {
                    iLivePreviewBusinessBridgeCa1 = null;
                }
                C078W c078w = this.LIZIZ;
                if ((c078w instanceof ILivePreviewBusinessInject) && (iLivePreviewBusinessInject = (ILivePreviewBusinessInject) c078w) != null && iLivePreviewBusinessBridgeCa1 != null) {
                    iLiveEnterRoomCallbackOnBindBridge = iLivePreviewBusinessInject.onBindBridge(iLivePreviewBusinessBridgeCa1);
                }
                if (zAreEqual) {
                    if (iLivePreviewBusinessBridgeCa1 == null) {
                        InterfaceC1621890sCO.LIZ.getClass();
                        InterfaceC1621890sCO interfaceC1621890sCOLIZ3 = C1621880sCN.LIZ();
                        if (interfaceC1621890sCOLIZ3 != null) {
                            SimpleAlogArgsBuilder simpleAlogArgsBuilder3 = new SimpleAlogArgsBuilder();
                            simpleAlogArgsBuilder3.LIZJ("获取enterRoom Bridge 为空");
                            interfaceC1621890sCOLIZ3.LIZ(simpleAlogArgsBuilder3.LIZIZ());
                            interfaceC1621890sCOLIZ3.LIZJ(new C1622240sCx(new C1622230sCw("获取enterRoom Bridge 为空")));
                        }
                    }
                    if (iLiveEnterRoomCallbackOnBindBridge == null) {
                        InterfaceC1621890sCO.LIZ.getClass();
                        InterfaceC1621890sCO interfaceC1621890sCOLIZ4 = C1621880sCN.LIZ();
                        if (interfaceC1621890sCOLIZ4 != null) {
                            SimpleAlogArgsBuilder simpleAlogArgsBuilder4 = new SimpleAlogArgsBuilder();
                            simpleAlogArgsBuilder4.LIZJ("获取enterRoomCallback 为空");
                            interfaceC1621890sCOLIZ4.LIZ(simpleAlogArgsBuilder4.LIZIZ());
                            interfaceC1621890sCOLIZ4.LIZJ(new C1622240sCx(new C1622230sCw("获取enterRoomCallback 为空")));
                        }
                    }
                }
                View view = tbComp.LIZLLL;
                final int i = c1888507Lc.LIZ;
                if (view != null) {
                    dataCenter = dataCenter2;
                    z3 = true;
                    final ILivePreviewBusinessBridge iLivePreviewBusinessBridge = iLivePreviewBusinessBridgeCa1;
                    final InterfaceC1622060sCf interfaceC1622060sCf = tbContext;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.arch.plugin.biz.BehaviorPlugin$Unfold$loadBehavior$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, BehaviorPlugin$Unfold$loadBehavior$1.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:57:0x013f  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public static void LIZ(com.bytedance.android.livesdk.arch.plugin.biz.BehaviorPlugin$Unfold$loadBehavior$1 r10, android.view.View r11) {
                            /*
                                Method dump skipped, instructions count: 626
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.arch.plugin.biz.BehaviorPlugin$Unfold$loadBehavior$1.LIZ(com.bytedance.android.livesdk.arch.plugin.biz.BehaviorPlugin$Unfold$loadBehavior$1, android.view.View):void");
                        }
                    });
                } else {
                    dataCenter = dataCenter2;
                    z3 = true;
                }
                if (dataCenter != null && DataCenterMiddlewareExKt.isInPreview(dataCenter) == z3 && view != null && view.getVisibility() == 0 && iLivePreviewBusinessBridgeCa1 != null) {
                    Disposable disposable = this.LIZJ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.LIZJ = RxUtilKt.LJ(iLivePreviewBusinessBridgeCa1.observeVHSelect()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS132S0101000_32(iLivePreviewBusinessBridgeCa1, i, 2), 103));
                }
                View view2 = tbComp.LIZLLL;
                if (view2 != null && dataCenter != null) {
                    C078W c078w2 = this.LIZIZ;
                    if (c078w2 != null) {
                        c078w2.LLLLLLIL(view2, dataCenter);
                    }
                    C078W c078w3 = this.LIZIZ;
                    if (c078w3 != null) {
                        c078w3.ry(toolbarButtonLJIIJJI);
                    }
                    C078W c078w4 = this.LIZIZ;
                    if (c078w4 != null) {
                        c078w4.Fq(c1888507Lc);
                    }
                }
                if (C06KL.LIZJ(dataCenter) && c1888507Lc.LIZ == C18560078p.LJ.getId()) {
                    if (tbContext != null && (interfaceC1621950sCUL40 = tbContext.l40(tbComp.LJIILL())) != null) {
                        interfaceC1621950sCUL40.LIZ(tbComp);
                    }
                    C078W c078w5 = this.LIZIZ;
                    if (c078w5 != null) {
                        c078w5.onHide(z2);
                    }
                    LJI(dataCenter, c1888507Lc, 8);
                }
                if (view != null && view.getVisibility() == 0) {
                    LJI(dataCenter, c1888507Lc, 0);
                } else {
                    InterfaceC1621890sCO.LIZ.getClass();
                    InterfaceC1621890sCO interfaceC1621890sCOLIZ5 = C1621880sCN.LIZ();
                    if (interfaceC1621890sCOLIZ5 != null) {
                        SimpleAlogArgsBuilder simpleAlogArgsBuilder5 = new SimpleAlogArgsBuilder();
                        simpleAlogArgsBuilder5.LIZJ("after load behavior ,view is not visible");
                        interfaceC1621890sCOLIZ5.LIZ(simpleAlogArgsBuilder5.LIZIZ());
                        interfaceC1621890sCOLIZ5.LIZJ(new C1622240sCx(new C1622230sCw("after load behavior ,view is not visible")));
                    }
                }
                C078W c078w6 = this.LIZIZ;
                if (c078w6 != null && (c078v = (C078V) this.LIZLLL.getValue()) != null) {
                    c078v.LJJ(c1888507Lc, c078w6);
                }
                if (!c1888507Lc.LJIIL) {
                    BehaviorPlugin.LIZJ(z, c1888507Lc, z3, tbComp);
                }
                return this.LIZIZ;
            }
            InterfaceC1621890sCO.LIZ.getClass();
            InterfaceC1621890sCO interfaceC1621890sCOLIZ6 = C1621880sCN.LIZ();
            Pair[] pairArr2 = new Pair[3];
            ToolbarMatchInterface toolbarMatchInterface3 = tbComp.LJI;
            if (toolbarMatchInterface3 != null) {
                strLIZIZ2 = toolbarMatchInterface3.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            pairArr2[0] = TuplesKt.to("comp", strLIZIZ2);
            pairArr2[1] = TuplesKt.to("is_from_msg", Boolean.valueOf(z2));
            if (c078wLIZ != null) {
                z4 = true;
            }
            pairArr2[2] = TuplesKt.to("is_empty_behavior", Boolean.valueOf(z4));
            Map mapMapOf2 = MapsKt__MapsKt.mapOf(pairArr2);
            if (interfaceC1621890sCOLIZ6 != null) {
                SimpleAlogArgsBuilder simpleAlogArgsBuilder6 = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder6.LIZJ("behavior load fail by createBehavior");
                if (mapMapOf2 != null && (!mapMapOf2.isEmpty())) {
                    for (Map.Entry entry3 : mapMapOf2.entrySet()) {
                        simpleAlogArgsBuilder6.LIZ(String.valueOf(entry3.getValue()), (String) entry3.getKey());
                    }
                }
                interfaceC1621890sCOLIZ6.LIZ(simpleAlogArgsBuilder6.LIZIZ());
                C1622230sCw c1622230sCw2 = new C1622230sCw("behavior load fail by createBehavior");
                if (mapMapOf2 != null && (!mapMapOf2.isEmpty())) {
                    for (Map.Entry entry4 : mapMapOf2.entrySet()) {
                        c1622230sCw2.LIZ(String.valueOf(entry4.getValue()), (String) entry4.getKey());
                    }
                }
                c1622230sCw2.LIZJ = true;
                interfaceC1621890sCOLIZ6.LIZJ(new C1622240sCx(c1622230sCw2));
            }
            return null;
        }
    }

    public static C078W LIZ(boolean z, C1622070sCg tbComp) {
        C078W c078wLJII;
        Intrinsics.checkNotNullParameter(tbComp, "tbComp");
        ToolbarMatchInterface toolbarMatchInterface = tbComp.LJI;
        Intrinsics.checkNotNull(toolbarMatchInterface, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel");
        C1888507Lc button = (C1888507Lc) toolbarMatchInterface;
        DataCenter dataCenter = tbComp.LIZ.getDataCenter();
        boolean z2 = false;
        if (dataCenter != null && C079C.LIZ(dataCenter, false)) {
            z2 = true;
        }
        AbstractC1941107cE abstractC1941107cELIZJ = tbComp.LIZJ();
        if (abstractC1941107cELIZJ == null || (c078wLJII = abstractC1941107cELIZJ.LJII(button, z, Boolean.valueOf(z2))) == null) {
            if (tbComp.LIZJ() == null) {
                return null;
            }
            Intrinsics.checkNotNullParameter(button, "button");
            return new C06PF();
        }
        return c078wLJII;
    }

    public static final class Fold extends BehaviorPlugin {
        public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(55));

        @Override // com.bytedance.android.livesdk.arch.plugin.biz.BehaviorPlugin
        public final void LJ(boolean z, C1622070sCg tbComp) {
            Intrinsics.checkNotNullParameter(tbComp, "tbComp");
        }

        @Override // com.bytedance.android.livesdk.arch.plugin.biz.BehaviorPlugin
        public final void LIZLLL(boolean z, boolean z2, C1622070sCg tbComp) {
            String strLIZIZ;
            Intrinsics.checkNotNullParameter(tbComp, "tbComp");
            if (!z) {
                return;
            }
            InterfaceC1621890sCO.LIZ.getClass();
            InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
            Pair[] pairArr = new Pair[2];
            ToolbarMatchInterface toolbarMatchInterface = tbComp.LJI;
            if (toolbarMatchInterface != null) {
                strLIZIZ = toolbarMatchInterface.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            pairArr[0] = TuplesKt.to("comp", strLIZIZ);
            pairArr[1] = TuplesKt.to("container", tbComp.LJIILL().LIZ);
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            if (interfaceC1621890sCOLIZ != null) {
                SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder.LIZJ("unload behavior");
                if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                    for (Map.Entry entry : mapMapOf.entrySet()) {
                        simpleAlogArgsBuilder.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                    }
                }
                interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
                C1622230sCw c1622230sCw = new C1622230sCw("unload behavior");
                if (mapMapOf != null && (true ^ mapMapOf.isEmpty())) {
                    for (Map.Entry entry2 : mapMapOf.entrySet()) {
                        c1622230sCw.LIZ(String.valueOf(entry2.getValue()), (String) entry2.getKey());
                    }
                }
                interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(c1622230sCw));
            }
            ToolbarMatchInterface toolbarMatchInterface2 = tbComp.LJI;
            Intrinsics.checkNotNull(toolbarMatchInterface2, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel");
            C1888507Lc c1888507Lc = (C1888507Lc) toolbarMatchInterface2;
            C078V c078v = (C078V) this.LIZJ.getValue();
            C078W c078w = this.LIZIZ;
            if (c078v != null && c078w != null) {
                c078v.LJJIIZ(c1888507Lc, c078w);
            }
            BehaviorPlugin.LIZJ(z, c1888507Lc, false, tbComp);
            this.LIZIZ = null;
        }

        @Override // com.bytedance.android.livesdk.arch.plugin.biz.BehaviorPlugin
        public final C078W LIZIZ(boolean z, boolean z2, C1622070sCg tbComp) {
            boolean z3;
            ToolbarButton toolbarButtonLJIIJJI;
            String strLIZIZ;
            String strLIZIZ2;
            Intrinsics.checkNotNullParameter(tbComp, "tbComp");
            if (!z) {
                return null;
            }
            ToolbarMatchInterface toolbarMatchInterface = tbComp.LJI;
            Intrinsics.checkNotNull(toolbarMatchInterface, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel");
            C1888507Lc c1888507Lc = (C1888507Lc) toolbarMatchInterface;
            boolean z4 = false;
            if (C079C.LIZ(tbComp.LIZ.getDataCenter(), false)) {
                z3 = true;
            } else {
                z3 = false;
            }
            AbstractC1941107cE abstractC1941107cELIZJ = tbComp.LIZJ();
            if (abstractC1941107cELIZJ != null) {
                toolbarButtonLJIIJJI = abstractC1941107cELIZJ.LJIIJJI(z3, z);
            } else {
                toolbarButtonLJIIJJI = null;
            }
            if (toolbarButtonLJIIJJI == null) {
                InterfaceC1621890sCO.LIZ.getClass();
                InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
                Pair[] pairArr = new Pair[2];
                ToolbarMatchInterface toolbarMatchInterface2 = tbComp.LJI;
                if (toolbarMatchInterface2 != null) {
                    strLIZIZ2 = toolbarMatchInterface2.LIZIZ();
                } else {
                    strLIZIZ2 = null;
                }
                pairArr[0] = TuplesKt.to("comp", strLIZIZ2);
                pairArr[1] = TuplesKt.to("container", tbComp.LJIILL().LIZ);
                Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                if (interfaceC1621890sCOLIZ != null) {
                    SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                    simpleAlogArgsBuilder.LIZJ("load behavior fail, can't find ToolbarButton");
                    if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                        for (Map.Entry entry : mapMapOf.entrySet()) {
                            simpleAlogArgsBuilder.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                        }
                    }
                    interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
                    C1622230sCw c1622230sCw = new C1622230sCw("load behavior fail, can't find ToolbarButton");
                    if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                        for (Map.Entry entry2 : mapMapOf.entrySet()) {
                            c1622230sCw.LIZ(String.valueOf(entry2.getValue()), (String) entry2.getKey());
                        }
                    }
                    interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(c1622230sCw));
                }
                return null;
            }
            C078W c078wLIZ = BehaviorPlugin.LIZ(z, tbComp);
            if (c078wLIZ != null && !(c078wLIZ instanceof C06PF)) {
                this.LIZIZ = c078wLIZ;
                C078V c078v = (C078V) this.LIZJ.getValue();
                C078W c078w = this.LIZIZ;
                if (c078v != null && c078w != null) {
                    c078v.LJJ(c1888507Lc, c078w);
                }
                BehaviorPlugin.LIZJ(z, c1888507Lc, true, tbComp);
                return this.LIZIZ;
            }
            InterfaceC1621890sCO.LIZ.getClass();
            InterfaceC1621890sCO interfaceC1621890sCOLIZ2 = C1621880sCN.LIZ();
            Pair[] pairArr2 = new Pair[3];
            ToolbarMatchInterface toolbarMatchInterface3 = tbComp.LJI;
            if (toolbarMatchInterface3 != null) {
                strLIZIZ = toolbarMatchInterface3.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            pairArr2[0] = TuplesKt.to("comp", strLIZIZ);
            pairArr2[1] = TuplesKt.to("is_from_msg", Boolean.valueOf(z2));
            if (c078wLIZ != null) {
                z4 = true;
            }
            pairArr2[2] = TuplesKt.to("is_empty_behavior", Boolean.valueOf(z4));
            Map mapMapOf2 = MapsKt__MapsKt.mapOf(pairArr2);
            if (interfaceC1621890sCOLIZ2 != null) {
                SimpleAlogArgsBuilder simpleAlogArgsBuilder2 = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder2.LIZJ("behavior load fail by createBehavior");
                if (mapMapOf2 != null && (!mapMapOf2.isEmpty())) {
                    for (Map.Entry entry3 : mapMapOf2.entrySet()) {
                        simpleAlogArgsBuilder2.LIZ(String.valueOf(entry3.getValue()), (String) entry3.getKey());
                    }
                }
                interfaceC1621890sCOLIZ2.LIZ(simpleAlogArgsBuilder2.LIZIZ());
                C1622230sCw c1622230sCw2 = new C1622230sCw("behavior load fail by createBehavior");
                if (mapMapOf2 != null && (!mapMapOf2.isEmpty())) {
                    for (Map.Entry entry4 : mapMapOf2.entrySet()) {
                        c1622230sCw2.LIZ(String.valueOf(entry4.getValue()), (String) entry4.getKey());
                    }
                }
                interfaceC1621890sCOLIZ2.LIZJ(new C1622240sCx(c1622230sCw2));
            }
            return null;
        }
    }

    public static void LIZJ(boolean z, C1888507Lc data, boolean z2, C1622070sCg tbComp) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(tbComp, "tbComp");
        DataCenter dataCenter = tbComp.LIZ.getDataCenter();
        boolean zLIZ = C079C.LIZ(dataCenter, false);
        AbstractC1941107cE abstractC1941107cELIZJ = tbComp.LIZJ();
        if (abstractC1941107cELIZJ == null) {
            InterfaceC1621890sCO.LIZ.getClass();
            InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
            ToolbarMatchInterface toolbarMatchInterface = tbComp.LJI;
            String strLIZIZ = null;
            if (toolbarMatchInterface != null) {
                strLIZIZ = toolbarMatchInterface.LIZIZ();
            }
            Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("comp", String.valueOf(strLIZIZ)));
            if (interfaceC1621890sCOLIZ != null) {
                SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder.LIZJ("notify to component config fail, compConfig is null");
                if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                    for (Map.Entry entry : mapMapOf.entrySet()) {
                        simpleAlogArgsBuilder.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                    }
                }
                interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
                C1622230sCw c1622230sCw = new C1622230sCw("notify to component config fail, compConfig is null");
                if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                    for (Map.Entry entry2 : mapMapOf.entrySet()) {
                        c1622230sCw.LIZ(String.valueOf(entry2.getValue()), (String) entry2.getKey());
                    }
                }
                interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(c1622230sCw));
                return;
            }
            return;
        }
        if (z2) {
            str = "cmd_specific_behavior_loaded";
        } else {
            str = "cmd_specific_behavior_un_loaded";
        }
        String strLJIIIIZZ = abstractC1941107cELIZJ.LJIIIIZZ(z, zLIZ);
        if (dataCenter != null) {
            dataCenter.lambda$put$1(str, new ToolbarBehaviorData(strLJIIIIZZ, z, data.LJIIJJI.LIZIZ, data.LIZ, data.LIZLLL));
        }
        if (z2) {
            InterfaceC1621890sCO.LIZ.getClass();
            InterfaceC1621890sCO interfaceC1621890sCOLIZ2 = C1621880sCN.LIZ();
            if (interfaceC1621890sCOLIZ2 != null) {
                SimpleAlogArgsBuilder simpleAlogArgsBuilder2 = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder2.LIZJ("notify to component config afterBehaviorLoad");
                interfaceC1621890sCOLIZ2.LIZ(simpleAlogArgsBuilder2.LIZIZ());
                interfaceC1621890sCOLIZ2.LIZJ(new C1622240sCx(new C1622230sCw("notify to component config afterBehaviorLoad")));
            }
            abstractC1941107cELIZJ.LIZ(abstractC1941107cELIZJ.LJIIJJI(zLIZ, z));
            return;
        }
        InterfaceC1621890sCO.LIZ.getClass();
        InterfaceC1621890sCO interfaceC1621890sCOLIZ3 = C1621880sCN.LIZ();
        if (interfaceC1621890sCOLIZ3 != null) {
            SimpleAlogArgsBuilder simpleAlogArgsBuilder3 = new SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder3.LIZJ("notify to component config afterBehaviorUnLoaded");
            interfaceC1621890sCOLIZ3.LIZ(simpleAlogArgsBuilder3.LIZIZ());
            interfaceC1621890sCOLIZ3.LIZJ(new C1622240sCx(new C1622230sCw("notify to component config afterBehaviorUnLoaded")));
        }
        abstractC1941107cELIZJ.LIZIZ(abstractC1941107cELIZJ.LJIIJJI(zLIZ, z));
    }
}
