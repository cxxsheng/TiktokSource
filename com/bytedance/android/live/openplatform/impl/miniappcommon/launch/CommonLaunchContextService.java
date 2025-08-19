package com.bytedance.android.live.openplatform.impl.miniappcommon.launch;

import X.AbstractC1465370o7w;
import X.C06KR;
import X.C0UQW;
import X.C1412410mkW;
import X.C1469260oED;
import X.C1469690oEu;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C921060Zy1;
import X.InterfaceC1485280oe3;
import X.InterfaceC2350331Gse;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.live.openplatform.impl.base.context.ContextServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS158S1200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

@ContextServiceImpl(audienceService = "com.bytedance.android.live.openplatform.impl.miniappaudience.launch.AudienceLaunchContextServiceV2", liveAnchorService = "com.bytedance.android.live.openplatform.impl.miniappcommon.launch.CommonLaunchContextService", previewAnchorService = "com.bytedance.android.live.openplatform.impl.miniappanchor.launch.PreviewAnchorLaunchContextServiceV2")
/* loaded from: classes25.dex */
public class CommonLaunchContextService extends AbstractC1465370o7w {
    public static final C1469260oED Companion = new Object() { // from class: X.0oED
    };
    public long miniAppLaunchTime;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonLaunchContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.miniAppLaunchTime = -1L;
    }

    private final void openMiniAppWithLogin(Function0<Unit> function0) {
        if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            Context context = getOpenPlatformContext().b;
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11946d));
            builder.setSource("open_platform");
            builder.setFromType(-1);
            Disposable disposableSubscribe = interfaceC1485280oe3User.login(context, builder.build()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(function0, (Function0<Unit>) 959), 418), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(230), 418));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            autoDispose(disposableSubscribe);
            return;
        }
        function0.invoke();
    }

    public void appendCommonParams(C1469690oEu schemaInfoBuilder) {
        Intrinsics.checkNotNullParameter(schemaInfoBuilder, "schemaInfoBuilder");
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (currentScene != 0) {
            if (currentScene != 8) {
                if (currentScene == 12) {
                    schemaInfoBuilder.LIZIZ("live_category", "party");
                }
            } else {
                schemaInfoBuilder.LIZIZ("live_category", "1v6");
            }
        } else {
            schemaInfoBuilder.LIZIZ("live_category", "single");
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkCasting()) {
            schemaInfoBuilder.LIZIZ("if_mp_live_projection", ProfileManager.VERSION);
        }
    }

    public final void notifyRoomLoggerManager(int i) {
        if (!C921060Zy1.LIZ.getValue().booleanValue()) {
        }
        switch (i) {
            case 1:
                RxBus.LIZJ().LIZ(new C0UQW(1));
                break;
            case 2:
                RxBus.LIZJ().LIZ(new C0UQW(2));
                break;
            case 3:
                RxBus.LIZJ().LIZ(new C0UQW(3));
                break;
            case 4:
                RxBus.LIZJ().LIZ(new C0UQW(4));
                break;
            case 5:
                RxBus.LIZJ().LIZ(new C0UQW(5));
                break;
            case 6:
                RxBus.LIZJ().LIZ(new C0UQW(6));
                break;
        }
    }

    public final void miniAppScreenStateChange(int i) {
        if (!new SSettingKey<Boolean>() { // from class: X.0Oq8
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return;
        }
        switch (i) {
            case 1:
                RxBus.LIZJ().LIZ(new C06KR(true, 4));
                break;
            case 2:
                RxBus.LIZJ().LIZ(new C06KR(true, 8));
                break;
            case 3:
                RxBus.LIZJ().LIZ(new C06KR(false, 8));
                break;
            case 4:
                RxBus.LIZJ().LIZ(new C06KR(false, 4));
                break;
            case 5:
                RxBus.LIZJ().LIZ(new C06KR(false, 4));
                RxBus.LIZJ().LIZ(new C06KR(false, 8));
                break;
            case 6:
                RxBus.LIZJ().LIZ(new C06KR(true, 4));
                RxBus.LIZJ().LIZ(new C06KR(true, 8));
                break;
        }
    }

    public final void doOpenMicroApp(String str, final Function0<Unit> function0) {
        String strLJII;
        ILiveMiniAppService iLiveMiniAppService = (ILiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
        if (iLiveMiniAppService != null) {
            iLiveMiniAppService.setMiniAppActivityStatue(true);
        }
        C1469690oEu c1469690oEu = new C1469690oEu(str);
        appendCommonParams(c1469690oEu);
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ();
        SchemaInfo schemaInfoLIZJ = c1469690oEu.LIZJ();
        if (schemaInfoLIZJ != null && (strLJII = schemaInfoLIZJ.LJII()) != null) {
            str = strLJII;
        }
        iHostLiveOpenPlatformLJIJJ.openMiniApp(str, new InterfaceC2350331Gse() { // from class: X.0oDg
            @Override // X.InterfaceC2350331Gse
            public final void LIZIZ(String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            }

            @Override // X.InterfaceC2350331Gse
            public final void onAppExit() {
                OpenPlatformContext openPlatformContext = this.LIZ.getOpenPlatformContext();
                Intrinsics.checkNotNull(openPlatformContext, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext");
                ((MiniAppContext) openPlatformContext).LJIIL(MiniAppContext.StopType.ON_APP_EXIT);
                ILiveMiniAppService iLiveMiniAppService2 = (ILiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
                if (iLiveMiniAppService2 != null) {
                    iLiveMiniAppService2.setMiniAppActivityStatue(false);
                }
                ((AbstractC1469250oEC) this.LIZ.getOpenPlatformContext().LIZIZ(AbstractC1469250oEC.class)).reportMiniAppClose(System.currentTimeMillis() - this.LIZ.miniAppLaunchTime);
            }

            @Override // X.InterfaceC2350331Gse
            public final void onScreenStateChange(int i) {
                this.LIZ.miniAppScreenStateChange(i);
                this.LIZ.notifyRoomLoggerManager(i);
            }

            @Override // X.InterfaceC2350331Gse
            public final void LIZ(InterfaceC1459970nzE miniAppInstance) {
                Intrinsics.checkNotNullParameter(miniAppInstance, "miniAppInstance");
                this.LIZ.miniAppLaunchTime = System.currentTimeMillis();
                OpenPlatformContext openPlatformContext = this.LIZ.getOpenPlatformContext();
                Intrinsics.checkNotNull(openPlatformContext, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext");
                ((MiniAppContext) openPlatformContext).LJIIJJI(miniAppInstance);
                ((AbstractC1469250oEC) this.LIZ.getOpenPlatformContext().LIZIZ(AbstractC1469250oEC.class)).reportMiniAppShow();
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
    }

    public void openMicroApp(String schema, C1412410mkW c1412410mkW, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        openMiniAppWithLogin(new ALambdaS158S1200000_30(this, (CommonLaunchContextService) schema, (String) function0, (Function0<Unit>) 7));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void openMicroApp$default(CommonLaunchContextService commonLaunchContextService, String str, C1412410mkW c1412410mkW, Function0 function0, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                c1412410mkW = null;
            }
            if ((i & 4) != 0) {
                function0 = null;
            }
            commonLaunchContextService.openMicroApp(str, c1412410mkW, function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openMicroApp");
    }
}
