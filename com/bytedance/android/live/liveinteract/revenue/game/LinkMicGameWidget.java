package com.bytedance.android.live.liveinteract.revenue.game;

import X.AbstractC307930BvQ;
import X.C0C44;
import X.C0C58;
import X.C0C7H;
import X.C0C8L;
import X.C0CAV;
import X.C0CBI;
import X.C0CHJ;
import X.C0CKS;
import X.C0POK;
import X.C0POL;
import X.C0Q6W;
import X.C0QFO;
import X.C0QFP;
import X.C1465660o8P;
import X.C1621630sBy;
import X.C2579309wy;
import X.C307420Bub;
import X.C307490Bui;
import X.C307960BvT;
import X.C309360Bxj;
import X.C309840ByV;
import X.C310440BzT;
import X.C312800C7v;
import X.C644850PAy;
import X.C651610PaO;
import X.C651620PaP;
import X.C651630PaQ;
import X.C651680PaV;
import X.C651750Pac;
import X.C663870PuA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1466950oAU;
import X.InterfaceC1467490oBM;
import X.InterfaceC1702406ep;
import X.InterfaceC304490Bps;
import X.InterfaceC307540Bun;
import X.InterfaceC309940Byf;
import X.InterfaceC644810PAu;
import X.InterfaceC651690PaW;
import X.InterfaceC651700PaX;
import X.RunnableC651640PaR;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayGuestType;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.revenue.game.LinkMicGameWidget;
import com.bytedance.android.live.liveinteract.revenue.game.linker.GameRtcRoomController;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicGameInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo;
import com.bytedance.android.livesdk.config.interact.BarrageGameCleanScreenConfig;
import com.bytedance.android.livesdk.event.BarrageCleanScreenEvent;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.message.model.UpdateGameScoreMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LinkMicGameWidget extends AbstractC307930BvQ implements Observer<KVData>, OnMessageListener {
    public IMessageManager a;
    public C0CHJ b;
    public C651610PaO c;
    public InterfaceC651690PaW d;
    public GameRtcRoomController g;
    public Disposable h;
    public boolean i;
    public InterfaceC651700PaX j;
    public long k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public long f5958m;
    public Disposable n;
    public final TransmitHandler p;
    public RunnableC651640PaR q;
    public final C0POL r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final C0POK f5959t;
    public final C651680PaV u;
    public boolean e = C651750Pac.LIZJ();
    public boolean f = C651750Pac.LIZLLL();
    public final CompositeDisposable o = new CompositeDisposable();

    @Override // X.InterfaceC307520Bul
    public final ArrayList<C307490Bui> getIncompatibleSourceList() {
        return null;
    }

    @Override // X.AbstractC307930BvQ, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC307520Bul
    public final void tryStartPlayMode(HashMap<String, Object> map) {
    }

    @Override // X.InterfaceC307520Bul
    public final void tryStopPlayMode(HashMap<String, Object> map) {
    }

    public final boolean isAnchor() {
        return DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false);
    }

    @Override // X.InterfaceC307520Bul
    public final boolean isOpen() {
        C0CHJ c0chj = this.b;
        if (c0chj == null || !c0chj.LIZ) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC307520Bul
    public final C307420Bub getPlayModeInfo() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1197a2);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return new C307420Bub(31, strLJJIII);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0POK] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0PaV] */
    public LinkMicGameWidget() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LinkMicGameWidget_<init>_handler");
        this.p = transmitHandler;
        this.r = new C0POL(this);
        this.f5959t = new InterfaceC1466950oAU() { // from class: X.0POK
            @Override // X.InterfaceC1466950oAU
            public final void LIZLLL(InterfaceC651700PaX instance) {
                Intrinsics.checkNotNullParameter(instance, "instance");
                this.LIZ.Lg(instance, false);
            }

            @Override // X.InterfaceC1466950oAU
            public final void LIZ(InterfaceC651700PaX instance) {
                Intrinsics.checkNotNullParameter(instance, "instance");
                LinkMicGameWidget linkMicGameWidget = this.LIZ;
                linkMicGameWidget.getClass();
                ALogger.i("LinkMicGameWidget", "onInstanceDestroy");
                C0C44.LIZ.LIZ(0, "xplay_instance_destroy", "", linkMicGameWidget.isAnchor());
                linkMicGameWidget.uh(false);
                linkMicGameWidget.j = null;
                Disposable disposable = linkMicGameWidget.n;
                if (disposable != null) {
                    disposable.dispose();
                }
                linkMicGameWidget.n = null;
                MainThreadPostUtils.LIZLLL(linkMicGameWidget.r);
            }
        };
        this.u = new InterfaceC1467490oBM() { // from class: X.0PaV
            @Override // X.InterfaceC1467490oBM
            public final boolean isEnable() {
                LinkMicGameWidget linkMicGameWidget = this.LIZ;
                if (linkMicGameWidget.f5958m == 16) {
                    ALogger.i("LinkMicGameWidget", "disable XplayCameraDisplayProvider, cause: GAME_FIX_1V8 not support");
                    return false;
                }
                if (!linkMicGameWidget.isAnchor()) {
                    ALogger.i("LinkMicGameWidget", "disable XplayCameraDisplayProvider, cause: guest not support");
                    return false;
                }
                ALogger.i("LinkMicGameWidget", "enable XplayCameraDisplayProvider");
                return true;
            }

            @Override // X.InterfaceC1467490oBM
            public final InterfaceC1467510oBO LJ(InterfaceC651700PaX instance) {
                Intrinsics.checkNotNullParameter(instance, "instance");
                final LinkMicGameWidget linkMicGameWidget = this.LIZ;
                return new InterfaceC1467510oBO() { // from class: X.0PaU
                    @Override // X.InterfaceC1467510oBO
                    public final void onDestroyView() {
                        C0C44.LIZ.LIZ(0, "camera_display_on_destroy_view", "", linkMicGameWidget.isAnchor());
                        InterfaceC651690PaW interfaceC651690PaW = linkMicGameWidget.d;
                        if (interfaceC651690PaW != null) {
                            interfaceC651690PaW.LIZLLL();
                        }
                    }

                    @Override // X.InterfaceC1467510oBO
                    public final void LIZ(ViewGroup parentView) {
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                        C0C44.LIZ.LIZ(0, "camera_display_on_create_view", "", linkMicGameWidget.isAnchor());
                        InterfaceC651690PaW interfaceC651690PaW = linkMicGameWidget.d;
                        if (interfaceC651690PaW != null) {
                            interfaceC651690PaW.LIZ(parentView);
                        }
                    }
                };
            }
        };
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1162204Zt<Boolean> clearScreen;
        InterfaceC1162204Zt<Boolean> clearScreen2;
        super.onDestroy();
        ALogger.i("LinkMicGameWidget", "onDestroy");
        if (this.i) {
            this.i = false;
            IGameDataService iGameDataServiceLIZ = C309360Bxj.LIZ();
            if (iGameDataServiceLIZ != null && (clearScreen = iGameDataServiceLIZ.getClearScreen()) != null && clearScreen.getValue().booleanValue()) {
                ALogger.d("LinkMicGameWidget", "resetCleanMode");
                IGameDataService iGameDataServiceLIZ2 = C309360Bxj.LIZ();
                if (iGameDataServiceLIZ2 != null && (clearScreen2 = iGameDataServiceLIZ2.getClearScreen()) != null) {
                    clearScreen2.setValue(Boolean.FALSE);
                }
                RxBus.LIZJ().LIZ(new BarrageCleanScreenEvent(false));
            }
        }
        RunnableC651640PaR runnableC651640PaR = this.q;
        if (runnableC651640PaR != null) {
            QmiHandler.removeCallbacks2(this.p, runnableC651640PaR);
            this.q = null;
        }
        this.dataCenter.removeObserver(this);
        C651610PaO c651610PaO = this.c;
        if (c651610PaO != null) {
            C0CHJ c0chj = c651610PaO.LIZJ;
            if (c0chj != null) {
                c0chj.LJIIIIZZ = 3;
            }
            c651610PaO.LIZ(false);
        }
        InterfaceC651690PaW interfaceC651690PaW = this.d;
        if (interfaceC651690PaW != null) {
            interfaceC651690PaW.onDestroy();
        }
        GameRtcRoomController gameRtcRoomController = this.g;
        if (gameRtcRoomController != null) {
            gameRtcRoomController.detach();
        }
        this.b = null;
        InterfaceC307540Bun store = getStore();
        if (store != null) {
            store.onDestory();
        }
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.n;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.l;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        C1465660o8P c1465660o8P = C1465660o8P.LIZIZ;
        c1465660o8P.LJII(this.f5959t);
        c1465660o8P.LJIIL(XplayScene.Video);
        c1465660o8P.LJII(this.u);
        c1465660o8P.LIZLLL();
        c1465660o8P.LJIIIIZZ();
        MainThreadPostUtils.LIZLLL(this.r);
        this.o.dispose();
        this.dataCenter.lambda$put$1("data_linkmic_game_switch", Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ed  */
    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.revenue.game.LinkMicGameWidget.onCreate():void");
    }

    public final void th(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update targetUiLayout: ");
        sb.append(j);
        ALogger.i("LinkMicGameWidget", StringBuilderCache.release(sb));
        C651630PaQ.f.getClass();
        C651630PaQ c651630PaQLIZ = C651620PaP.LIZ();
        if (c651630PaQLIZ != null) {
            c651630PaQLIZ.e = j;
        }
        this.f5958m = j;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Boolean bool;
        InterfaceC1162204Zt<Boolean> clearScreen;
        long j;
        KVData kVData = (KVData) obj;
        String key2 = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "data_linkmic_game_state")) {
            C0CHJ c0chj = (C0CHJ) kVData.getData();
            if (c0chj != null) {
                C0CHJ c0chj2 = this.b;
                if (c0chj2 != null && c0chj2.LIZ && !c0chj.LIZ) {
                    if (c0chj2 != null) {
                        j = c0chj2.LJII;
                    } else {
                        j = 0;
                    }
                    c0chj.LJII = j;
                    C651630PaQ.f.getClass();
                    C651630PaQ c651630PaQLIZ = C651620PaP.LIZ();
                    if (c651630PaQLIZ != null) {
                        c651630PaQLIZ.c = null;
                    }
                    getStore().LJLLL(C663870PuA.LIZIZ, null);
                }
                this.b = c0chj;
                Ig(c0chj);
                return;
            }
            return;
        }
        if (kVData != null) {
            key2 = kVData.getKey();
        }
        if (!Intrinsics.areEqual(key2, "data_hide_screen") || !this.i || isAnchor() || (bool = (Boolean) kVData.getData()) == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        IGameDataService iGameDataServiceLIZ = C309360Bxj.LIZ();
        if (iGameDataServiceLIZ == null || (clearScreen = iGameDataServiceLIZ.getClearScreen()) == null) {
            return;
        }
        clearScreen.setValue(Boolean.valueOf(zBooleanValue));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0PaR, java.lang.Object, java.lang.Runnable] */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        List<C2579309wy> list;
        if (iMessage instanceof UpdateGameScoreMessage) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessage getGameOpenInfo :");
            sb.append(this.b);
            sb.append(" message.appId:");
            UpdateGameScoreMessage updateGameScoreMessage = (UpdateGameScoreMessage) iMessage;
            sb.append(updateGameScoreMessage.a);
            sb.append(" message.gameStatus:");
            sb.append(updateGameScoreMessage.d);
            ALogger.i("LinkMicGameWidget", StringBuilderCache.release(sb));
            C0CHJ c0chj = this.b;
            if (c0chj != null && !Intrinsics.areEqual(c0chj.LIZIZ, updateGameScoreMessage.a)) {
                return;
            }
            int i = updateGameScoreMessage.d;
            if (i == UpdateGameScoreMessage.i) {
                RunnableC651640PaR runnableC651640PaR = this.q;
                if (runnableC651640PaR != null) {
                    QmiHandler.removeCallbacks2(this.p, runnableC651640PaR);
                    this.q = null;
                }
                ?? r3 = new Runnable() { // from class: X.0PaR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LinkMicGameWidget linkMicGameWidget = this.a;
                        linkMicGameWidget.getClass();
                        C651630PaQ.f.getClass();
                        C651630PaQ c651630PaQLIZ = C651620PaP.LIZ();
                        if (c651630PaQLIZ != null) {
                            c651630PaQLIZ.c = null;
                        }
                        linkMicGameWidget.getStore().LJLLL(C663870PuA.LIZIZ, null);
                    }
                };
                this.q = r3;
                TransmitHandler transmitHandler = this.p;
                Intrinsics.checkNotNull(r3);
                transmitHandler.postDelayed(r3, 60000L);
                return;
            }
            if (i == UpdateGameScoreMessage.h && (list = updateGameScoreMessage.b) != null && list.isEmpty()) {
                return;
            }
            RunnableC651640PaR runnableC651640PaR2 = this.q;
            if (runnableC651640PaR2 != null) {
                QmiHandler.removeCallbacks2(this.p, runnableC651640PaR2);
                this.q = null;
            }
            C651630PaQ.f.getClass();
            C651630PaQ c651630PaQLIZ = C651620PaP.LIZ();
            if (c651630PaQLIZ != null) {
                c651630PaQLIZ.c = updateGameScoreMessage.b;
            }
            getStore().LJLLL(C663870PuA.LIZIZ, updateGameScoreMessage.b);
        }
    }

    public final void Ig(C0CHJ c0chj) {
        C310440BzT value;
        C310440BzT value2;
        GameRtcRoomController gameRtcRoomController;
        InterfaceC309940Byf interfaceC309940ByfLIZ;
        ILayerControl.ILayer iLayerL;
        IMessage newestWRDSMessage;
        IWRDSMessageManager iWRDSMessageManager;
        if (Intrinsics.areEqual(c0chj.LIZJ, "danmu")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispenseGameState: ");
            sb.append(c0chj);
            ALogger.i("LinkMicGameWidget", StringBuilderCache.release(sb));
            th(c0chj.LJII);
            if (isAnchor()) {
                C0C44 c0c44 = C0C44.LIZ;
                boolean zIsAnchor = isAnchor();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("dispenseGameState: ");
                sb2.append(c0chj);
                c0c44.LIZ(0, "dispenseGameState", StringBuilderCache.release(sb2), zIsAnchor);
            }
            C651610PaO c651610PaO = this.c;
            if (c651610PaO != null) {
                c651610PaO.LIZJ = c0chj;
                c651610PaO.LIZ.LJZ(c0chj, "linkmic_game_state");
                c651610PaO.LIZ(c0chj.LIZ);
            }
            InterfaceC651690PaW interfaceC651690PaW = this.d;
            if (interfaceC651690PaW != null) {
                interfaceC651690PaW.LIZIZ(c0chj.LIZ);
            }
            if (c0chj.LIZ) {
                IMessageManager iMessageManager = this.a;
                if ((iMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iMessageManager) != null) {
                    newestWRDSMessage = iWRDSMessageManager.getNewestWRDSMessage(MessageType.UPDATE_GAME_SCORE_MESSAGE.getIntType());
                } else {
                    newestWRDSMessage = null;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("dispenseGameState lastWrdsData: ");
                sb3.append(newestWRDSMessage);
                ALogger.i("LinkMicGameWidget", StringBuilderCache.release(sb3));
                onMessage(newestWRDSMessage);
            }
            if (C0C7H.LJIIJ().LJIIL()) {
                InterfaceC309940Byf.o2.getClass();
                InterfaceC309940Byf interfaceC309940ByfLIZ2 = C312800C7v.LIZ();
                if (interfaceC309940ByfLIZ2 != null && (iLayerL = interfaceC309940ByfLIZ2.L(C0C58.LJIIL().LJIIJ())) != null) {
                    VideoMixer.VideoMixerDescription layerDescription = iLayerL.getLayerDescription();
                    C0CHJ c0chj2 = this.b;
                    int i = 1;
                    if (c0chj2 == null || !c0chj2.LIZ) {
                        i = 2;
                    }
                    layerDescription.setMode(i);
                    iLayerL.updateDescription(layerDescription);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("updateAnchorLayer, mode: ");
                    sb4.append(layerDescription.getMode());
                    ALogger.i("LinkMicGameWidget", StringBuilderCache.release(sb4));
                }
            }
            if (!isAnchor() && ((Boolean) C0Q6W.l.getValue(null, C0Q6W.LIZ[243])).booleanValue()) {
                ALogger.i("LinkMicGameWidget", "updateLinkWindowLayoutConfig");
                if (InterfaceC309940Byf.o2 != null && (interfaceC309940ByfLIZ = C312800C7v.LIZ()) != null) {
                    interfaceC309940ByfLIZ.fb();
                }
            }
            if (!c0chj.LIZ && (gameRtcRoomController = this.g) != null) {
                gameRtcRoomController.LJIIJJI();
            }
            if (c0chj.LIZ) {
                InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJI(this).LJIJ();
                if (interfaceC1702406epLJIJ != null && (value2 = interfaceC1702406epLJIJ.getValue()) != null) {
                    value2.Zk1(31);
                }
            } else {
                InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ2 = C309360Bxj.LJI(this).LJIJ();
                if (interfaceC1702406epLJIJ2 != null && (value = interfaceC1702406epLJIJ2.getValue()) != null) {
                    value.cl1(31);
                }
            }
            this.dataCenter.lambda$put$1("data_linkmic_game_switch", Boolean.valueOf(c0chj.LIZ));
        }
    }

    public final void uh(boolean z) {
        ViewGroup viewGroupE;
        ViewGroup viewGroupF;
        ViewGroup value;
        InterfaceC1162704Zy<ViewGroup> interfaceC1162704ZyAl1;
        XplayGuestType xplayGuestTypeLIZ;
        boolean z2;
        InterfaceC1162204Zt<Boolean> clearScreen;
        InterfaceC1162204Zt<Boolean> clearScreen2;
        InterfaceC1162204Zt<Boolean> clearScreen3;
        InterfaceC1162204Zt<Boolean> clearScreen4;
        InterfaceC1162204Zt<Boolean> clearScreen5;
        InterfaceC1162204Zt<Boolean> clearScreen6;
        C0CBI anchorRtcManager;
        ViewGroup value2;
        InterfaceC651700PaX interfaceC651700PaX;
        InterfaceC644810PAu interfaceC644810PAu;
        InterfaceC1162704Zy<ViewGroup> interfaceC1162704ZyAl12;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateXplayState, isXplayRunning: ");
        sb.append(z);
        sb.append(", isFromInit: ");
        sb.append(this.s);
        String strRelease = StringBuilderCache.release(sb);
        ALogger.i("LinkMicGameWidget", strRelease);
        C0C44.LIZ.LIZ(0, "updateXplayState", strRelease, isAnchor());
        this.i = z;
        C0CAV c0cavLJI = C309840ByV.LJI();
        if (c0cavLJI != null) {
            viewGroupE = c0cavLJI.e();
        } else {
            viewGroupE = null;
        }
        C0CAV c0cavLJI2 = C309840ByV.LJI();
        if (c0cavLJI2 != null) {
            viewGroupF = c0cavLJI2.F();
        } else {
            viewGroupF = null;
        }
        if (isAnchor()) {
            InterfaceC304490Bps.O3.getClass();
            InterfaceC304490Bps interfaceC304490BpsLIZ = C0C8L.LIZ();
            if (interfaceC304490BpsLIZ != null) {
                anchorRtcManager = interfaceC304490BpsLIZ.getAnchorRtcManager();
            } else {
                anchorRtcManager = null;
            }
            if (z) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a822));
            }
            C0QFP.f.getClass();
            C0QFP c0qfpLIZ = C0QFO.LIZ();
            if (c0qfpLIZ != null && (interfaceC1162704ZyAl12 = c0qfpLIZ.al1()) != null) {
                value2 = interfaceC1162704ZyAl12.getValue();
            } else {
                value2 = null;
            }
            InterfaceC651690PaW interfaceC651690PaW = this.d;
            if (interfaceC651690PaW != null) {
                interfaceC651690PaW.LIZJ(new C644850PAy(z, viewGroupE, viewGroupF, value2, anchorRtcManager), this.j);
            }
            if (this.s && z && (interfaceC651700PaX = this.j) != null && (interfaceC644810PAu = (InterfaceC644810PAu) interfaceC651700PaX.getService(InterfaceC644810PAu.class)) != null && Intrinsics.areEqual(interfaceC644810PAu.LJJZ(), Boolean.TRUE)) {
                C0CKS.LIZ.LIZ(LinkMonitorData.XplayShowAndFirstFrameSuccess, null, null, 0, null, null, null, null, null);
            }
        } else {
            if (z) {
                InterfaceC651700PaX interfaceC651700PaX2 = this.j;
                if (interfaceC651700PaX2 != null) {
                    xplayGuestTypeLIZ = interfaceC651700PaX2.LIZ();
                } else {
                    xplayGuestTypeLIZ = null;
                }
                if (xplayGuestTypeLIZ != XplayGuestType.SILENCE) {
                    ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a842));
                }
            }
            C0QFP.f.getClass();
            C0QFP c0qfpLIZ2 = C0QFO.LIZ();
            if (c0qfpLIZ2 != null && (interfaceC1162704ZyAl1 = c0qfpLIZ2.al1()) != null) {
                value = interfaceC1162704ZyAl1.getValue();
            } else {
                value = null;
            }
            InterfaceC651690PaW interfaceC651690PaW2 = this.d;
            if (interfaceC651690PaW2 != null) {
                interfaceC651690PaW2.LIZJ(new C644850PAy(z, viewGroupE, viewGroupF, value, null), this.j);
            }
        }
        C651630PaQ.f.getClass();
        if (!C651620PaP.LIZJ()) {
            ALogger.i("LinkMicGameWidget", "tryAutoChangeCleanScreenStatus return, cause: disable XplayFloatWindow");
            IGameDataService iGameDataServiceLIZ = C309360Bxj.LIZ();
            if (iGameDataServiceLIZ != null && (clearScreen6 = iGameDataServiceLIZ.getClearScreen()) != null) {
                clearScreen6.setValue(Boolean.FALSE);
            }
        } else {
            IGameDataService iGameDataServiceLIZ2 = C309360Bxj.LIZ();
            if (iGameDataServiceLIZ2 != null && (clearScreen5 = iGameDataServiceLIZ2.getClearScreen()) != null && clearScreen5.getValue().booleanValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryAutoChangeCleanScreenStatus, isXplayRunning: ");
            sb2.append(z);
            sb2.append(", isCleanMode: ");
            sb2.append(z2);
            sb2.append(", isFromInit: ");
            sb2.append(this.s);
            ALogger.i("LinkMicGameWidget", StringBuilderCache.release(sb2));
            if (z) {
                if (this.s) {
                    ALogger.i("LinkMicGameWidget", "tryAutoChangeCleanScreenStatus return, cause: mIsFromInit is true");
                    RxBus.LIZJ().LIZ(new BarrageCleanScreenEvent(z2));
                } else {
                    BarrageGameCleanScreenConfig barrageGameCleanScreenConfig = (BarrageGameCleanScreenConfig) C0Q6W.LLJJ.getValue(null, C0Q6W.LIZ[136]);
                    if (isAnchor()) {
                        if (barrageGameCleanScreenConfig != null && barrageGameCleanScreenConfig.isAnchorDefaultOpenCleanScreen()) {
                            ALogger.i("LinkMicGameWidget", "tryAutoChangeCleanScreenStatus, open clearScreen");
                            IGameDataService iGameDataServiceLIZ3 = C309360Bxj.LIZ();
                            if (iGameDataServiceLIZ3 != null && (clearScreen4 = iGameDataServiceLIZ3.getClearScreen()) != null) {
                                clearScreen4.setValue(Boolean.TRUE);
                            }
                        }
                    } else if (barrageGameCleanScreenConfig != null && barrageGameCleanScreenConfig.isGuestDefaultOpenCleanScreen()) {
                        ALogger.i("LinkMicGameWidget", "tryAutoChangeCleanScreenStatus, open clearScreen");
                        IGameDataService iGameDataServiceLIZ4 = C309360Bxj.LIZ();
                        if (iGameDataServiceLIZ4 != null && (clearScreen3 = iGameDataServiceLIZ4.getClearScreen()) != null) {
                            clearScreen3.setValue(Boolean.TRUE);
                        }
                    }
                }
            } else {
                IGameDataService iGameDataServiceLIZ5 = C309360Bxj.LIZ();
                if (iGameDataServiceLIZ5 != null && (clearScreen = iGameDataServiceLIZ5.getClearScreen()) != null && clearScreen.getValue().booleanValue()) {
                    ALogger.i("LinkMicGameWidget", "tryAutoChangeCleanScreenStatus, close clearScreen");
                    IGameDataService iGameDataServiceLIZ6 = C309360Bxj.LIZ();
                    if (iGameDataServiceLIZ6 != null && (clearScreen2 = iGameDataServiceLIZ6.getClearScreen()) != null) {
                        clearScreen2.setValue(Boolean.FALSE);
                    }
                }
            }
        }
        GameRtcRoomController gameRtcRoomController = this.g;
        if (gameRtcRoomController != null) {
            gameRtcRoomController.LIZ(z);
        }
    }

    @Override // X.AbstractC307930BvQ
    public final void onPreGetEnterInfo(EnterRoomInfoResult enterRoomInfoResult, boolean z) {
        LinkmicPlayModeInfo linkmicPlayModeInfo;
        ILinkMicGameInfo linkMicGameInfo;
        if (enterRoomInfoResult != null && (linkmicPlayModeInfo = enterRoomInfoResult.getLinkmicPlayModeInfo()) != null && (linkMicGameInfo = linkmicPlayModeInfo.getLinkMicGameInfo()) != null) {
            if (z) {
                ALogger.i("PlayMode_PreEnter_Listen", "onAsyncGetEnterInfo--弹幕玩法命中预加载异步到达");
            } else {
                ALogger.i("PlayMode_PreEnter_Listen", "onAsyncGetEnterInfo--弹幕玩法命中预加载提前到达");
            }
            onPreGetEnterInfoUniversal(31);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPreGetEnterInfo isAsync=");
            sb.append(z);
            Jg(linkMicGameInfo, StringBuilderCache.release(sb));
            LinkmicPlayModeInfo linkmicPlayModeInfo2 = enterRoomInfoResult.getLinkmicPlayModeInfo();
            if (linkmicPlayModeInfo2 != null) {
                linkmicPlayModeInfo2.setLinkMicGameInfo(null);
            }
        }
    }

    public final void Jg(ILinkMicGameInfo iLinkMicGameInfo, String str) {
        int uiLayout;
        ILinkerDetail linkerDetail;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFetchGameInfo, duration: ");
        sb.append(System.currentTimeMillis() - this.k);
        sb.append(", source: ");
        sb.append(str);
        ALogger.i("LinkMicGameWidget", StringBuilderCache.release(sb));
        String gameId = iLinkMicGameInfo.getGameId();
        String gameCategory = iLinkMicGameInfo.getGameCategory();
        Integer numValueOf = Integer.valueOf(iLinkMicGameInfo.getRunningType());
        Integer numValueOf2 = Integer.valueOf(iLinkMicGameInfo.getPublicStreamType());
        Room currentRoom = C309360Bxj.LJIIJJI(this).getCurrentRoom();
        if (currentRoom != null && (linkerDetail = currentRoom.getLinkerDetail()) != null) {
            uiLayout = linkerDetail.getUiLayout();
        } else {
            uiLayout = 0;
        }
        C0CHJ c0chj = new C0CHJ(true, gameId, gameCategory, numValueOf, numValueOf2, null, null, uiLayout, 0);
        this.b = c0chj;
        Ig(c0chj);
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ.LJIIJ(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Lg(final X.InterfaceC651700PaX r20, final boolean r21) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.revenue.game.LinkMicGameWidget.Lg(X.0PaX, boolean):void");
    }

    public final void Kg(int i, int i2, Runnable runnable) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("afterSwitchUiLayoutObservable, currentUiLayout: ");
        sb.append(i);
        sb.append(", targetUiLayout: ");
        sb.append(this.f5958m);
        sb.append(", switchUiLayout: ");
        sb.append(i2);
        String strRelease = StringBuilderCache.release(sb);
        ALogger.i("LinkMicGameWidget", strRelease);
        C0C44.LIZ.LIZ(0, "switch_ui_layout", strRelease, isAnchor());
        Integer numValueOf = Integer.valueOf(i2);
        if (numValueOf != null) {
            if (numValueOf.intValue() == 15 || numValueOf.intValue() == 16) {
                if (isAnchor()) {
                    C0CKS.LIZ.LIZ(LinkMonitorData.CheckSwitchUiLayoutSuccess, null, null, 0, null, null, null, null, null);
                }
                Disposable disposable = this.n;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.n = null;
                MainThreadPostUtils.LIZJ(runnable, C0Q6W.LJJJJLI());
            }
        }
    }
}
