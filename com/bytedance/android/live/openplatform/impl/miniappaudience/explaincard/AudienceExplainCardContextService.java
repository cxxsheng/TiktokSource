package com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard;

import X.AbstractC1465370o7w;
import X.C04YG;
import X.C06KA;
import X.C07NN;
import X.C1470080oFX;
import X.C1470430oG6;
import X.C1470440oG7;
import X.C1470480oGB;
import X.C1470520oGF;
import X.C1470590oGM;
import X.C1471910oIU;
import X.C1471960oIZ;
import X.C1473360oKp;
import X.C1473370oKq;
import X.C1624460sGX;
import X.C268930AZc;
import X.InterfaceC1473450oKy;
import X.InterfaceC1702406ep;
import X.RunnableC1470500oGD;
import android.os.SystemClock;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.miniappaudience.entrancemonitor.EntranceType;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.atmosphere.hot.MiniAppHotAtmosphereView;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfSupplementInfoContextService;
import com.bytedance.android.live.openplatform.impl.miniappcommon.explaincard.MiniAppExplainCard;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.wrds.syncdata.openplatform.ExplainCardSupplementInfo;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS54S0210000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS89S0210000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AudienceExplainCardContextService extends AbstractC1465370o7w {
    public static final /* synthetic */ int h = 0;
    public View a;
    public boolean b;
    public AudienceExplainCardWidget<C1470520oGF> c;
    public final C1471910oIU d;
    public final TransmitHandler e;
    public final RunnableC1470500oGD f;
    public C1470480oGB g;

    @Override // X.AbstractC1465370o7w
    public final void onDestroy() {
        super.onDestroy();
        AudienceExplainCardWidget<C1470520oGF> audienceExplainCardWidget = this.c;
        if (audienceExplainCardWidget != null) {
            audienceExplainCardWidget.b.LIZLLL();
        }
        QmiHandler.removeCallbacksAndMessages2(this.e, null);
        DataCenter dataCenter = getOpenPlatformContext().c;
        if (dataCenter != null) {
            dataCenter.removeObserver(this.g);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0oGD] */
    public AudienceExplainCardContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.d = new C1471910oIU();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AudienceExplainCardContextService_<init>_uiHandler");
        this.e = transmitHandler;
        this.f = new Runnable() { // from class: X.0oGD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI(false);
            }
        };
    }

    public final void LJI(boolean z) {
        if (C1624460sGX.LIZJ(10) || !this.b) {
            return;
        }
        this.b = false;
        QmiHandler.removeCallbacks2(this.e, this.f);
        AudienceExplainCardWidget<C1470520oGF> audienceExplainCardWidget = this.c;
        if (audienceExplainCardWidget == null) {
            return;
        }
        this.d.LIZ("register hide tasks", new ALambdaS54S0210000_30((AudienceExplainCardWidget) audienceExplainCardWidget, (AudienceExplainCardWidget<C1470520oGF>) z, (boolean) this, (AudienceExplainCardContextService) 10));
    }

    public final void LJIIIIZZ(ShelfInfo shelfInfo, boolean z) {
        Long lValueOf;
        AudienceExplainCardWidget<C1470520oGF> audienceExplainCardWidget;
        C1470520oGF c1470520oGFLIZ = C1470430oG6.LIZ(shelfInfo);
        AudienceExplainCardWidget<C1470520oGF> audienceExplainCardWidget2 = this.c;
        if (audienceExplainCardWidget2 != null) {
            audienceExplainCardWidget2.setData(c1470520oGFLIZ);
        }
        AudienceExplainCardWidget<C1470520oGF> audienceExplainCardWidget3 = this.c;
        if (audienceExplainCardWidget3 != null) {
            audienceExplainCardWidget3.setOnClickBlock(new ALambdaS89S0210000_30(this, MountedMiniAppSource.ExplainCard, z, 0));
        }
        AudienceExplainCardWidget<C1470520oGF> audienceExplainCardWidget4 = this.c;
        if (audienceExplainCardWidget4 != null) {
            audienceExplainCardWidget4.setOnBtnClickBlock(new ALambdaS89S0210000_30(this, MountedMiniAppSource.ExplainCardButton, z, 0));
        }
        AudienceShelfSupplementInfoContextService audienceShelfSupplementInfoContextService = (AudienceShelfSupplementInfoContextService) getOpenPlatformContext().LIZIZ(AudienceShelfSupplementInfoContextService.class);
        if (c1470520oGFLIZ != null) {
            lValueOf = Long.valueOf(c1470520oGFLIZ.LIZ);
        } else {
            lValueOf = null;
        }
        ExplainCardSupplementInfo explainCardSupplementInfoLJI = audienceShelfSupplementInfoContextService.LJI(lValueOf);
        if (explainCardSupplementInfoLJI != null && (audienceExplainCardWidget = this.c) != null) {
            audienceExplainCardWidget.setSupplementInfo(explainCardSupplementInfoLJI);
        }
    }

    public final void LJII(final ShelfInfo shelfInfo, final boolean z, final boolean z2) {
        List<ShelfCardInfo> list;
        ShelfCardInfo shelfCardInfoPrevious;
        InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> interfaceC1702406epBn1;
        if (C1624460sGX.LIZJ(10)) {
            return;
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkCasting()) {
            ((C1471960oIZ) getOpenPlatformContext().LIZIZ(C1471960oIZ.class)).LJI(EntranceType.Shelf).LIZ("is casting", null);
            return;
        }
        DataCenter dataCenter = getOpenPlatformContext().c;
        if ((dataCenter == null || !Intrinsics.areEqual(dataCenter.get("cmd_commerce_ad_show", (String) Boolean.FALSE), Boolean.TRUE)) && C07NN.LIZLLL(getOpenPlatformContext().c).Dg(PaidSceneEnum.PAID_ROOM, null) && (list = shelfInfo.b) != null) {
            ListIterator<ShelfCardInfo> listIterator = list.listIterator(list.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    shelfCardInfoPrevious = listIterator.previous();
                    if (shelfCardInfoPrevious.getStatus() == 1) {
                        break;
                    }
                } else {
                    shelfCardInfoPrevious = null;
                    break;
                }
            }
            ShelfCardInfo shelfCardInfo = shelfCardInfoPrevious;
            if (shelfCardInfo != null) {
                C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.EXPLAIN_CARD);
                c1470080oFXLIZIZ.LJIILL();
                c1470080oFXLIZIZ.LJIILIIL("is_from_enter", z);
                this.b = true;
                C1470440oG7 value = C1470590oGM.LIZ.getValue();
                if ((value != null && value.LIZLLL() == 1) || shelfInfo.f6020m == 1) {
                    QmiHandler.removeCallbacks2(this.e, this.f);
                    if (shelfCardInfo.LJJIJ() > 0) {
                        this.e.postDelayed(this.f, shelfCardInfo.LJJIJ() * 1000);
                    }
                }
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1702406epBn1 = roomContextLIZLLL.bn1()) != null) {
                    interfaceC1702406epBn1.LIZ(new ALambdaS914S0100000_30(this, 941));
                }
                if (this.c == null) {
                    if (this.a != null) {
                        C268930AZc.LIZJ("AudienceExplainCardContextService", "content view is preloaded");
                    }
                    AudienceExplainCardWidget<C1470520oGF> audienceExplainCardWidget = new AudienceExplainCardWidget<>(getOpenPlatformContext().b, getOpenPlatformContext().f, new C1473360oKp(getOpenPlatformContext(), new MiniAppExplainCard(getOpenPlatformContext().b, null, 0, this.a), new MiniAppHotAtmosphereView(getOpenPlatformContext().b)));
                    audienceExplainCardWidget.setData(C1470430oG6.LIZ(shelfInfo));
                    audienceExplainCardWidget.setOnCloseBlock(new ALambdaS861S0100000_30(this, 616));
                    audienceExplainCardWidget.setOnClickBlock(new ALambdaS89S0210000_30(this, MountedMiniAppSource.ExplainCard, false, 0));
                    audienceExplainCardWidget.setOnBtnClickBlock(new ALambdaS89S0210000_30(this, MountedMiniAppSource.ExplainCardButton, false, 0));
                    this.c = audienceExplainCardWidget;
                }
                final AudienceExplainCardWidget<C1470520oGF> audienceExplainCardWidget2 = this.c;
                if (audienceExplainCardWidget2 == null) {
                    return;
                }
                C1471910oIU c1471910oIU = this.d;
                synchronized (c1471910oIU) {
                    if (SystemClock.uptimeMillis() - c1471910oIU.LIZJ >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        c1471910oIU.LIZ.clear();
                    }
                }
                this.d.LIZ("register show tasks", new Function1<C1471910oIU, Unit>() { // from class: com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceExplainCardContextService$realShowExplainCard$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C1471910oIU c1471910oIU2) {
                        C1471910oIU addTask = c1471910oIU2;
                        Intrinsics.checkNotNullParameter(addTask, "$this$addTask");
                        C268930AZc.LIZJ("AudienceExplainCardContextService", "show explain card");
                        if (!audienceExplainCardWidget2.d) {
                            addTask.LIZ("load widget", new ALambdaS914S0100000_30(audienceExplainCardWidget2, (AudienceExplainCardWidget<C1470520oGF>) 942));
                        }
                        AudienceExplainCardWidget<C1470520oGF> audienceExplainCardWidget3 = audienceExplainCardWidget2;
                        if (!audienceExplainCardWidget3.e) {
                            addTask.LIZ("show widget", new ALambdaS54S0210000_30(this, (AudienceExplainCardContextService) z2, (boolean) audienceExplainCardWidget3, (AudienceExplainCardWidget<C1470520oGF>) 11));
                            addTask.LIZ("setup explain card info", new ALambdaS54S0210000_30(this, shelfInfo, z2, 12));
                            if (!z || !C06KA.LIZ.getValue().LIZLLL()) {
                                addTask.LIZ("show toolbar anim", new ALambdaS54S0210000_30(this, z, shelfInfo, 13));
                            }
                            addTask.LIZ("show explain card", new ALambdaS54S0210000_30((AudienceExplainCardWidget) audienceExplainCardWidget2, (AudienceExplainCardWidget<C1470520oGF>) this, (AudienceExplainCardContextService) z, true));
                        } else {
                            addTask.LIZ("quick show explain card", new ALambdaS253S0300000_30((AudienceExplainCardWidget) audienceExplainCardWidget3, (AudienceExplainCardWidget<C1470520oGF>) this, (AudienceExplainCardContextService) shelfInfo, (ShelfInfo) 37));
                        }
                        addTask.LIZIZ();
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0oGB] */
    public static void LJIIIZ(final AudienceExplainCardContextService audienceExplainCardContextService, final ShelfInfo shelfInfo, final boolean z, final boolean z2, int i) {
        Object obj;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(shelfInfo, "shelfInfo");
        if (z && C06KA.LIZ.getValue().LIZIZ() == 1) {
            DataCenter dataCenter = audienceExplainCardContextService.getOpenPlatformContext().c;
            if (dataCenter != null) {
                obj = dataCenter.get("data_right_card_loaded", "");
            } else {
                obj = null;
            }
            if (true ^ Intrinsics.areEqual(obj, "3")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("right card widget is not loaded, wait until load, curr time: ");
                sb.append(SystemClock.uptimeMillis());
                C268930AZc.LIZJ("Perf", StringBuilderCache.release(sb));
                audienceExplainCardContextService.g = new Observer<KVData>() { // from class: X.0oGB
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj2) {
                        DataCenter dataCenter2 = this.a.getOpenPlatformContext().c;
                        if (dataCenter2 != null) {
                            dataCenter2.removeObserver(this);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("right card widget is finally loaded, show explain card, curr time: ");
                        sb2.append(SystemClock.uptimeMillis());
                        C268930AZc.LIZJ("Perf", StringBuilderCache.release(sb2));
                        this.a.LJII(shelfInfo, z, z2);
                    }
                };
                DataCenter dataCenter2 = audienceExplainCardContextService.getOpenPlatformContext().c;
                if (dataCenter2 != null) {
                    dataCenter2.observe("data_right_card_loaded", audienceExplainCardContextService.g, false);
                    return;
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("right card widget is already loaded, show explain card, curr time: ");
            sb2.append(SystemClock.uptimeMillis());
            C268930AZc.LIZJ("Perf", StringBuilderCache.release(sb2));
            audienceExplainCardContextService.LJII(shelfInfo, z, z2);
            return;
        }
        audienceExplainCardContextService.LJII(shelfInfo, z, z2);
    }
}
