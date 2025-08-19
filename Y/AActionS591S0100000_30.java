package Y;

import X.AbstractC1432490nGu;
import X.C0PB3;
import X.C1417940mtR;
import X.C1428430nAM;
import X.C1432530nGy;
import X.C1433160nHz;
import X.C1444690naa;
import X.C1461640o1v;
import X.C1461840o2F;
import X.C1464610o6i;
import X.C1465390o7y;
import X.C1465740o8X;
import X.C1466890oAO;
import X.C1466900oAP;
import X.C1467080oAh;
import X.C1488080oiZ;
import X.C1593250rSC;
import X.C1621630sBy;
import X.C183P;
import X.C21234017wV;
import X.InterfaceC1162204Zt;
import X.InterfaceC1428420nAL;
import X.InterfaceC1466950oAU;
import X.InterfaceC1467010oAa;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer.GameCpMessageObserver;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGameMsgFloatWindow;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceBottomFuncViewModel;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceSettingViewModel;
import com.bytedance.android.live.broadcast.viewmodel.PreviewCompanionPermissionContext;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayGuestType;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.opengame.AudiencePluginManager;
import com.bytedance.android.live.broadcastgame.opengame.dialog.control.OpenControlCenterDialog;
import com.bytedance.android.live.broadcastgame.xplay.IXplayMainService;
import com.bytedance.android.live.broadcastgame.xplay.XplayGlobalServiceImpl;
import com.bytedance.android.live.broadcastgame.xplay.XplayInstance$start$1;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.broadcastgame.xplay.XplayMainService;
import com.bytedance.android.live.broadcastgame.xplay.XplayScope;
import com.bytedance.android.live.broadcastgame.xplay.singlecast.XplayGameCastService;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerSearchPageView;
import com.bytedance.android.live.room.discovery.AnchorPerfMonitorWidget;
import com.bytedance.android.live.room.utils.UsbDeviceUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.announcement.AnnouncementViewModel;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDVideoUploader;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class AActionS591S0100000_30 implements Action {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void run$12(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((Function0) aActionS591S0100000_30.l0).invoke();
    }

    public static final /* synthetic */ void run$28(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((Function0) aActionS591S0100000_30.l0).invoke();
    }

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
            case 21:
                run$21(this);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                run$22(this);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                run$23(this);
                break;
            case 24:
                run$24(this);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                run$25(this);
                break;
            case 26:
                run$26(this);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                run$27(this);
                break;
            case 28:
                run$28(this);
                break;
            case 29:
                run$29(this);
                break;
            case 30:
                run$30(this);
                break;
        }
    }

    public static final void run$1(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((GameCpMessageObserver) aActionS591S0100000_30.l0).c = true;
    }

    public static final void run$14(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((XplayGameCastService.GameCastSessionImpl) aActionS591S0100000_30.l0).stop();
    }

    public static final void run$2(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((LiveGameMsgFloatWindow) aActionS591S0100000_30.l0).v = false;
    }

    public static final void run$25(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((BDVideoUploader) aActionS591S0100000_30.l0).stop();
    }

    public static final void run$26(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((BDImageUploader) aActionS591S0100000_30.l0).stop();
    }

    public static final void run$27(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((BDVideoUploader) aActionS591S0100000_30.l0).stop();
    }

    public static final void run$10(AActionS591S0100000_30 aActionS591S0100000_30) {
        Function0<Unit> function0 = ((OpenControlCenterDialog) aActionS591S0100000_30.l0).c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void run$15(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((C1433160nHz) aActionS591S0100000_30.l0).e.clear();
    }

    public static final void run$16(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((C1432530nGy) aActionS591S0100000_30.l0).h.clear();
    }

    public static final void run$17(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((AbstractC1432490nGu) aActionS591S0100000_30.l0).getCompositeDisposable().clear();
    }

    public static final void run$18(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((StickerSearchPageView) aActionS591S0100000_30.l0).s.clear();
    }

    public static final void run$19(AActionS591S0100000_30 aActionS591S0100000_30) {
        HybridCard hybridCard = (HybridCard) ((WeakReference) aActionS591S0100000_30.l0).get();
        if (hybridCard != null) {
            hybridCard.release();
        }
    }

    public static final void run$3(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((C1444690naa) aActionS591S0100000_30.l0).b.clear();
    }

    public static final void run$30(AActionS591S0100000_30 aActionS591S0100000_30) {
        JSBridgeService.INSTANCE.LJZI((C1417940mtR) aActionS591S0100000_30.l0);
    }

    public static final void run$9(AActionS591S0100000_30 aActionS591S0100000_30) {
        LiveLoadingDialog liveLoadingDialog = ((AudiencePluginManager) aActionS591S0100000_30.l0).f5715t;
        if (liveLoadingDialog != null) {
            liveLoadingDialog.dismiss();
        }
    }

    public static final void run$0(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((InterfaceC1428420nAL) aActionS591S0100000_30.l0).onRelease();
        C1428430nAM.LIZ.LIZLLL((InterfaceC1428420nAL) aActionS591S0100000_30.l0);
    }

    public static final void run$20(AActionS591S0100000_30 aActionS591S0100000_30) {
        String str;
        List listLIZIZ = UsbDeviceUtils.LIZIZ();
        if (((ArrayList) listLIZIZ).size() == 1) {
            str = (String) CollectionsKt___CollectionsKt.first(listLIZIZ);
        } else {
            str = "";
        }
        ((AnchorPerfMonitorWidget) aActionS591S0100000_30.l0).th(str);
    }

    public static final void run$21(AActionS591S0100000_30 aActionS591S0100000_30) {
        if (((AnchorPerfMonitorWidget) aActionS591S0100000_30.l0).H.compareAndSet(0, 1)) {
            ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).showInnerPush(1);
        }
    }

    public static final void run$22(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((AnnouncementViewModel) aActionS591S0100000_30.l0).n.postValue(new C1488080oiZ(false, 6));
    }

    public static final void run$23(AActionS591S0100000_30 aActionS591S0100000_30) {
        C1488080oiZ value = ((AnnouncementViewModel) aActionS591S0100000_30.l0).n.getValue();
        if (value != null) {
            value.LIZ = false;
        }
        NextLiveData<C1488080oiZ> nextLiveData = ((AnnouncementViewModel) aActionS591S0100000_30.l0).n;
        nextLiveData.postValue(nextLiveData.getValue());
    }

    public static final void run$24(AActionS591S0100000_30 aActionS591S0100000_30) {
        C1488080oiZ value = ((AnnouncementViewModel) aActionS591S0100000_30.l0).n.getValue();
        if (value != null) {
            value.LIZ = false;
        }
        NextLiveData<C1488080oiZ> nextLiveData = ((AnnouncementViewModel) aActionS591S0100000_30.l0).n;
        nextLiveData.postValue(nextLiveData.getValue());
    }

    public static final void run$4(AActionS591S0100000_30 aActionS591S0100000_30) {
        C1461640o1v c1461640o1v = (C1461640o1v) aActionS591S0100000_30.l0;
        if (c1461640o1v.getViewInterface() != null) {
            c1461640o1v.getViewInterface().bE(C1621630sBy.LJJIII(R.string.__res_0x7f11ae5f), true);
        }
    }

    public static final void run$5(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((AnnounceSettingViewModel) aActionS591S0100000_30.l0).ol1().setValue(Boolean.FALSE);
        Disposable disposable = ((AnnounceSettingViewModel) aActionS591S0100000_30.l0).F;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void run$6(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((AnnounceSettingViewModel) aActionS591S0100000_30.l0).ol1().setValue(Boolean.FALSE);
        Disposable disposable = ((AnnounceSettingViewModel) aActionS591S0100000_30.l0).F;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void run$11(AActionS591S0100000_30 aActionS591S0100000_30) {
        XplayMainService xplayMainService = (XplayMainService) aActionS591S0100000_30.l0;
        IXplayMainService.State state = IXplayMainService.State.Starting;
        IXplayMainService.State state2 = xplayMainService.g;
        if (state2 == state && state != null) {
            xplayMainService.j = null;
            IXplayMainService.State state3 = IXplayMainService.State.Started;
            if (state3 != state2) {
                xplayMainService.g = state3;
                xplayMainService.h.onNext(state3);
            }
            if (((XplayMainService) aActionS591S0100000_30.l0).d.Zk1().getValue() == XplayScene.Video) {
                ((XplayMainService) aActionS591S0100000_30.l0).LIZIZ();
            }
            C1467080oAh.LIZ(state3, null, null);
        }
    }

    public static final void run$29(AActionS591S0100000_30 aActionS591S0100000_30) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        if (((C1465390o7y) aActionS591S0100000_30.l0).b.Zk1().getValue() != XplayScene.TalkRoom || !((C1465390o7y) aActionS591S0100000_30.l0).a.LIZLLL) {
            InteractGameContext.o.getClass();
            InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
            if (interactGameContextLIZJ != null && (interfaceC1162204ZtHl1 = interactGameContextLIZJ.hl1()) != null) {
                interfaceC1162204ZtHl1.setValue(Boolean.FALSE);
            }
        }
    }

    public static final void run$7(AActionS591S0100000_30 aActionS591S0100000_30) {
        Disposable disposable = ((PreviewCompanionPermissionContext) aActionS591S0100000_30.l0).f5667m;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        Disposable disposable2 = ((PreviewCompanionPermissionContext) aActionS591S0100000_30.l0).n;
        if (disposable2 != null && (!disposable2.isDisposed())) {
            disposable2.dispose();
        }
    }

    public static final void run$8(AActionS591S0100000_30 aActionS591S0100000_30) {
        ((AnnounceBottomFuncViewModel) aActionS591S0100000_30.l0).o.clear();
        Disposable disposable = ((AnnounceBottomFuncViewModel) aActionS591S0100000_30.l0).f5656m;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = ((AnnounceBottomFuncViewModel) aActionS591S0100000_30.l0).n;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = C1593250rSC.LIZ;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quit();
        }
    }

    public static final void run$13(AActionS591S0100000_30 aActionS591S0100000_30) {
        XplayGuestType xplayGuestType;
        InterfaceC1466950oAU interfaceC1466950oAU;
        C1466890oAO c1466890oAO = (C1466890oAO) aActionS591S0100000_30.l0;
        C1466900oAP c1466900oAP = c1466890oAO.LIZIZ;
        C1464610o6i xplayNewEnv = c1466890oAO.LIZ;
        c1466900oAP.getClass();
        Intrinsics.checkNotNullParameter(xplayNewEnv, "xplayNewEnv");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xplayInitialize, xplayScope=");
        sb.append(c1466900oAP.LIZIZ);
        XplayLog.LIZJ("XplayInstance", StringBuilderCache.release(sb));
        Object objLJFF = null;
        if (c1466900oAP.LIZIZ == null) {
            Pair pairLIZ = C183P.LIZ(XplayInstance$start$1.INSTANCE);
            C1461840o2F c1461840o2F = (C1461840o2F) pairLIZ.getFirst();
            RxUtilKt.LIZIZ((Disposable) pairLIZ.getSecond(), c1466900oAP.LIZ);
            c1466900oAP.LIZJ = xplayNewEnv.LJFF;
            C1465740o8X c1465740o8X = xplayNewEnv.LJIIIZ;
            if (c1465740o8X == null || (xplayGuestType = c1465740o8X.LJIIIIZZ) == null) {
                xplayGuestType = XplayGuestType.DEFAULT;
            }
            Intrinsics.checkNotNullParameter(xplayGuestType, "<set-?>");
            c1466900oAP.LIZLLL = xplayGuestType;
            c1461840o2F.Zk1().setValue(xplayNewEnv.LJFF);
            ScopeManager.LIZ.getClass();
            XplayScope.__ScopeImpl __scopeimpl = new XplayScope.__ScopeImpl(ScopeManager.LJ);
            __scopeimpl.setNewEnv(xplayNewEnv);
            __scopeimpl.setXplayInternalContext(c1461840o2F);
            __scopeimpl.setInstance(c1466900oAP);
            __scopeimpl.__buildScope();
            c1466900oAP.LIZIZ = __scopeimpl;
            C21234017wV.LIZ(__scopeimpl);
            XplayGlobalServiceImpl xplayGlobalServiceImpl = XplayGlobalServiceImpl.LIZ;
            XplayGlobalServiceImpl.LIZIZ.add(c1466900oAP);
            Set<C0PB3> set = C1467080oAh.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dispatch instance create: ");
            sb2.append(c1466900oAP);
            XplayLog.LIZ("XplayExtensionManager", StringBuilderCache.release(sb2));
            for (C0PB3 c0pb3 : C1467080oAh.LIZ) {
                if ((c0pb3 instanceof InterfaceC1466950oAU) && (interfaceC1466950oAU = (InterfaceC1466950oAU) c0pb3) != null) {
                    interfaceC1466950oAU.LIZLLL(c1466900oAP);
                }
            }
        }
        XplayScope xplayScope = ((C1466890oAO) aActionS591S0100000_30.l0).LIZIZ.LIZIZ;
        if (xplayScope != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(xplayScope, InterfaceC1467010oAa.class);
        }
        InterfaceC1467010oAa interfaceC1467010oAa = (InterfaceC1467010oAa) objLJFF;
        if (interfaceC1467010oAa != null) {
            interfaceC1467010oAa.launch();
        }
    }

    public AActionS591S0100000_30(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AActionS591S0100000_30(Object obj, InterfaceC1428420nAL<T> interfaceC1428420nAL) {
        this.$t = interfaceC1428420nAL;
        this.l0 = obj;
    }
}
