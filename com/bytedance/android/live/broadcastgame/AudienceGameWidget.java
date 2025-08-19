package com.bytedance.android.live.broadcastgame;

import X.AbstractC1465680o8R;
import X.C06DC;
import X.C0ACE;
import X.C1464280o6B;
import X.C1464710o6s;
import X.C1465660o8P;
import X.C1465710o8U;
import X.C1929207aJ;
import X.C1929307aK;
import X.InterfaceC1162704Zy;
import X.InterfaceC1464760o6x;
import X.InterfaceC1464820o73;
import X.InterfaceC1465700o8T;
import X.InterfaceC644650PAe;
import Y.AObserverS260S0100000_30;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.widget.GameHonorEffectWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.message.model.InteractControlMessage;
import com.bytedance.android.livesdk.message.model.MiniAppCommonMessage;
import com.bytedance.android.livesdk.wrds.interact.InteractControlSyncData;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.List;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AudienceGameWidget extends AbstractC1465680o8R implements OnMessageListener {
    public InterfaceC1464760o6x a;
    public InterfaceC1464820o73 b;
    public IMessageManager c;
    public final C1465710o8U d;
    public InterfaceC1465700o8T e;
    public boolean f;
    public boolean g;
    public String h;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d37d1;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // X.AbstractC1465680o8R, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1464760o6x interfaceC1464760o6x = this.a;
        if (interfaceC1464760o6x != null) {
            interfaceC1464760o6x.onDestroy();
        }
        IMessageManager iMessageManager = this.c;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        InterfaceC1465700o8T interfaceC1465700o8T = this.e;
        if (interfaceC1465700o8T != null) {
            interfaceC1465700o8T.onDestroy();
        }
        this.e = null;
        this.a = null;
    }

    public AudienceGameWidget() {
        C1465710o8U c1465710o8U = new C1465710o8U();
        this.d = c1465710o8U;
        InteractGameService.Companion.getClass();
        C1464710o6s c1464710o6s = (C1464710o6s) InteractGameService.diComponent;
        c1464710o6s.getClass();
        this.b = c1464710o6s.LIZ.LIZLLL.get();
        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
        if (iHostApp != null) {
            iHostApp.registerLiveLifeCycleListener(c1465710o8U);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1465700o8T audienceMagicBoxBehavior;
        InterfaceC1162704Zy<C1464280o6B> interfaceC1162704ZyJl1;
        enableSubWidgetManager();
        this.subWidgetManager.load(R.id.sk6, new GameHonorEffectWidget());
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_audience_interact_game", null);
        }
        C1929207aJ.w.getClass();
        C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
        if (c1929207aJLIZ != null && (interfaceC1162704ZyJl1 = c1929207aJLIZ.jl1()) != null) {
            interfaceC1162704ZyJl1.setValue(null);
        }
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager");
        this.c = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.MINI_APP_COMMON_MESSAGE.getIntType(), this);
        }
        IMessageManager iMessageManager2 = this.c;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.INTERACT_OPEN_PLATFORM_CONTROL_MESSAGE.getIntType(), this);
        }
        if (C06DC.LIZ.getValue().booleanValue()) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            audienceMagicBoxBehavior = new AudienceInteractPlayBehavior(context, dataCenter2);
        } else {
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            DataCenter dataCenter3 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
            audienceMagicBoxBehavior = new AudienceMagicBoxBehavior(context2, dataCenter3);
        }
        this.e = audienceMagicBoxBehavior;
        audienceMagicBoxBehavior.LIZ(new ALambdaS914S0100000_30(this, 506));
        this.dataCenter.observe("data_linkmic_game_switch", new AObserverS260S0100000_30(this, 1));
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        List<InteractControlSyncData.ClientOperation> list;
        InterfaceC644650PAe linkMicGameTraceUtils;
        InterfaceC644650PAe linkMicGameTraceUtils2;
        InterfaceC644650PAe linkMicGameTraceUtils3;
        InterfaceC644650PAe linkMicGameTraceUtils4;
        if (iMessage instanceof MiniAppCommonMessage) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("received MiniAppCommonMessage, ");
            sb.append(iMessage);
            ALogger.i("AAM.AudienceGameWidget", StringBuilderCache.release(sb));
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (linkMicGameTraceUtils4 = iInteractService.getLinkMicGameTraceUtils()) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("message: ");
                sb2.append(iMessage);
                sb2.append(", ");
                linkMicGameTraceUtils4.LIZ(0, "onReceivedMiniAppCommonMessage", StringBuilderCache.release(sb2), false);
            }
            MiniAppCommonMessage miniAppCommonMessage = (MiniAppCommonMessage) iMessage;
            if (miniAppCommonMessage.b != 1) {
                ALogger.i("AAM.AudienceGameWidget", "received MiniAppCommonMessage return, cause: scene is not multiPlayer");
                IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService2 != null && (linkMicGameTraceUtils3 = iInteractService2.getLinkMicGameTraceUtils()) != null) {
                    linkMicGameTraceUtils3.LIZ(0, "onReceivedMiniAppCommonMessageReturn", "scene is not multiPlayer", false);
                    return;
                }
                return;
            }
            int i = miniAppCommonMessage.d;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            this.f = false;
                            if (this.g) {
                                C1465660o8P c1465660o8P = C1465660o8P.LIZIZ;
                                if (c1465660o8P.LJI() && Intrinsics.areEqual(this.h, miniAppCommonMessage.c)) {
                                    c1465660o8P.LJ("MiniAppCommonMessage#STATUS_END_WATCH");
                                    this.h = null;
                                }
                            }
                        }
                    } else {
                        this.f = true;
                        if (C1465660o8P.LIZIZ.LJI()) {
                            IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
                            if (iInteractService3 != null && (linkMicGameTraceUtils2 = iInteractService3.getLinkMicGameTraceUtils()) != null) {
                                linkMicGameTraceUtils2.LIZ(0, "onReceivedMiniAppCommonMessageReturn", "xplay is running", false);
                                return;
                            }
                            return;
                        }
                        Ig(miniAppCommonMessage, true);
                    }
                } else if (this.f) {
                    Ig(miniAppCommonMessage, true);
                } else if (Intrinsics.areEqual(this.h, miniAppCommonMessage.c)) {
                    C1465660o8P.LIZIZ.LJ("MiniAppCommonMessage#STATUS_END_PLAY");
                    this.h = null;
                }
            } else {
                if (this.d.a) {
                    ALogger.i("AAM.AudienceGameWidget", "received MiniAppCommonMessage return, cause: isAppBackground true");
                    IInteractService iInteractService4 = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService4 != null && (linkMicGameTraceUtils = iInteractService4.getLinkMicGameTraceUtils()) != null) {
                        linkMicGameTraceUtils.LIZ(0, "onReceivedMiniAppCommonMessageReturn", "isAppBackground true", false);
                        return;
                    }
                    return;
                }
                Ig(miniAppCommonMessage, false);
            }
        }
        if ((iMessage instanceof InteractControlMessage) && (list = ((InteractControlMessage) iMessage).d) != null) {
            for (InteractControlSyncData.ClientOperation clientOperation : list) {
                C0ACE c0ace = clientOperation.c;
                Integer num = clientOperation.e;
                if (num != null && num.intValue() == 1 && c0ace != null) {
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30(this, c0ace, 23));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x012a A[PHI: r22
      0x012a: PHI (r22v3 java.lang.String) = (r22v1 java.lang.String), (r22v4 java.lang.String) binds: [B:21:0x006c, B:19:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ig(com.bytedance.android.livesdk.message.model.MiniAppCommonMessage r31, boolean r32) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.AudienceGameWidget.Ig(com.bytedance.android.livesdk.message.model.MiniAppCommonMessage, boolean):void");
    }
}
