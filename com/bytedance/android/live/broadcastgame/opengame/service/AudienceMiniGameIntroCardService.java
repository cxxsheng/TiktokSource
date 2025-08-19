package com.bytedance.android.live.broadcastgame.opengame.service;

import X.C04YG;
import X.C1476950oQc;
import X.C1614906Dw;
import X.C828000WTj;
import X.C828130WTw;
import X.InterfaceC1466690oA4;
import X.InterfaceC1473450oKy;
import X.InterfaceC1702406ep;
import X.InterfaceC2344361Gj1;
import Y.ACListenerS42S0200000_30;
import Y.ACListenerS59S0100000_22;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.openplatform.miniapp.card.IntroduceCardWidget;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS54S0210000_30;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS99S0110000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AudienceMiniGameIntroCardService implements InterfaceC1466690oA4 {
    public final PluginContext a;
    public final C1476950oQc b;
    public IntroduceCardWidget<C828130WTw> c;
    public final CompositeDisposable d;
    public long e;
    public C828130WTw f;

    @Override // X.InterfaceC1466690oA4
    public final void onServiceInit() {
    }

    public AudienceMiniGameIntroCardService(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.a = pluginContext;
        this.b = new C1476950oQc();
        this.d = new CompositeDisposable();
    }

    public final void LIZIZ(final C828130WTw gameIntroCardInfo) {
        final long jLongValue;
        InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> interfaceC1702406epBn1;
        Intrinsics.checkNotNullParameter(gameIntroCardInfo, "gameIntroCardInfo");
        if (gameIntroCardInfo.LJIIJ > 1) {
            return;
        }
        DataCenter dataCenter = this.a.getDataCenter();
        if (dataCenter != null && Intrinsics.areEqual(dataCenter.get("cmd_commerce_ad_show", (String) Boolean.FALSE), Boolean.TRUE)) {
            return;
        }
        final long j = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a.getDataCenter(), 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702406epBn1 = roomContextLIZLLL.bn1()) != null) {
            interfaceC1702406epBn1.LIZ(new ALambdaS914S0100000_30(this, 634));
        }
        IntroduceCardWidget<C828130WTw> introduceCardWidget = new IntroduceCardWidget<>(this.a.getContext(), this.a.getRoomId());
        if (introduceCardWidget.e == null) {
            Context ctx = introduceCardWidget.a;
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            introduceCardWidget.e = new C828000WTj(ctx);
        }
        C828000WTj c828000WTj = introduceCardWidget.e;
        if (c828000WTj != null) {
            c828000WTj.setData(gameIntroCardInfo);
        }
        introduceCardWidget.LJIIZILJ(new ACListenerS59S0100000_22(this, 6));
        introduceCardWidget.LJII(new ACListenerS42S0200000_30(this, gameIntroCardInfo, 6));
        this.c = introduceCardWidget;
        Long l = gameIntroCardInfo.LJIIIZ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 10;
        }
        final IntroduceCardWidget<C828130WTw> introduceCardWidget2 = this.c;
        if (introduceCardWidget2 == null) {
            return;
        }
        if (gameIntroCardInfo.LJIIJJI) {
            j = PageSessionHandleDelay.DEFAULT;
        }
        C1476950oQc c1476950oQc = this.b;
        synchronized (c1476950oQc) {
            if (SystemClock.uptimeMillis() - c1476950oQc.LIZJ >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                c1476950oQc.LIZ.clear();
            }
        }
        this.b.LIZ(TrackLoadSettingsAtom.TYPE, new Function1<C1476950oQc, Unit>() { // from class: com.bytedance.android.live.broadcastgame.opengame.service.AudienceMiniGameIntroCardService$showCard$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1476950oQc c1476950oQc2) {
                IntroduceCardWidget<C828130WTw> introduceCardWidget3;
                InterfaceC2344361Gj1 interfaceC2344361Gj1;
                C1476950oQc addTask = c1476950oQc2;
                Intrinsics.checkNotNullParameter(addTask, "$this$addTask");
                if (!introduceCardWidget2.c && (introduceCardWidget3 = this.c) != null && (interfaceC2344361Gj1 = (InterfaceC2344361Gj1) introduceCardWidget3.f.getValue()) != null) {
                    interfaceC2344361Gj1.LIZIZ(introduceCardWidget3, C1614906Dw.LIZ);
                }
                IntroduceCardWidget<C828130WTw> introduceCardWidget4 = introduceCardWidget2;
                if (!introduceCardWidget4.d) {
                    addTask.LIZ("show", new ALambdaS56S0100100_30(introduceCardWidget4, (IntroduceCardWidget<C828130WTw>) j, 17));
                    addTask.LIZ("展示toolbar动画", AFLambdaS388S0000000_30.get$arr$(130));
                    addTask.LIZ("展示卡片动画", new ALambdaS253S0300000_30((IntroduceCardWidget) introduceCardWidget2, (IntroduceCardWidget<C828130WTw>) this, (AudienceMiniGameIntroCardService) gameIntroCardInfo, (C828130WTw) 22));
                    addTask.LIZ("自动隐藏", new ALambdaS56S0100100_30(this, jLongValue, 18));
                }
                addTask.LIZIZ();
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZ(AudienceMiniGameIntroCardService audienceMiniGameIntroCardService, boolean z, boolean z2, int i) {
        InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> interfaceC1702406epBn1;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        IntroduceCardWidget<C828130WTw> introduceCardWidget = audienceMiniGameIntroCardService.c;
        if (introduceCardWidget != null) {
            audienceMiniGameIntroCardService.d.clear();
            if (introduceCardWidget.d) {
                C1476950oQc c1476950oQc = audienceMiniGameIntroCardService.b;
                c1476950oQc.LIZ("隐藏卡片动画", new ALambdaS99S0110000_30((IntroduceCardWidget) introduceCardWidget, (IntroduceCardWidget<C828130WTw>) z2, true));
                c1476950oQc.LIZ("dismiss widget", new ALambdaS54S0210000_30((IntroduceCardWidget) introduceCardWidget, (IntroduceCardWidget<C828130WTw>) audienceMiniGameIntroCardService, (AudienceMiniGameIntroCardService) z, true));
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, audienceMiniGameIntroCardService.a.getDataCenter(), 0L, 2);
                if (roomContextLIZLLL != null && (interfaceC1702406epBn1 = roomContextLIZLLL.bn1()) != null) {
                    interfaceC1702406epBn1.LIZ(new ALambdaS914S0100000_30(audienceMiniGameIntroCardService, 632));
                }
            }
            audienceMiniGameIntroCardService.b.LIZ("unload widget", new ALambdaS914S0100000_30(introduceCardWidget, (IntroduceCardWidget<C828130WTw>) 633));
        }
    }
}
