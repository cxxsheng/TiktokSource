package com.bytedance.android.live.liveinteract.interactivesong.impl;

import X.AbstractC19783912Ly;
import X.AbstractC307930BvQ;
import X.AbstractC308590BwU;
import X.C04O3;
import X.C0A8P;
import X.C0C5F;
import X.C0C8O;
import X.C0C8P;
import X.C0CAN;
import X.C0CHK;
import X.C0CHY;
import X.C0CHZ;
import X.C0CI6;
import X.C0CID;
import X.C0CIE;
import X.C0CIG;
import X.C0CIO;
import X.C0CIP;
import X.C0PZH;
import X.C0Q5Y;
import X.C0Q6X;
import X.C12M5;
import X.C1608610rqy;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1812906we;
import X.C183P;
import X.C183Q;
import X.C1946107d2;
import X.C274780Aj3;
import X.C289910BHu;
import X.C297540Bef;
import X.C302670Bmw;
import X.C302690Bmy;
import X.C306630BtK;
import X.C307420Bub;
import X.C307490Bui;
import X.C308710Bwg;
import X.C309290Bxc;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C309890Bya;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC306530BtA;
import X.InterfaceC644870PBa;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import Y.AObjectS146S0100000_6;
import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.liveinteract.interactivesong.logger.OpenSource;
import com.bytedance.android.live.liveinteract.interactivesong.logger.UserType;
import com.bytedance.android.live.liveinteract.interactivesong.panel.InteractiveSongMvManager;
import com.bytedance.android.live.liveinteract.interactivesong.speech.SpeechRecognizerProxy;
import com.bytedance.android.live.liveinteract.interactivesong.speech.SpeechRhythm;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.model.OrderSongTurnOnConfig;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult;
import com.bytedance.android.livesdk.chatroom.model.interact.IMVBaseInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.link.model.bridge.Linkmic2DAvatar;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.MultiLinkSettingHelper;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class InteractiveSongWidget extends AbstractC307930BvQ implements OnMessageListener, InterfaceC306530BtA, Observer<KVData> {
    public static final /* synthetic */ int A = 0;
    public boolean a;
    public C0CIG b;
    public IMessageManager c;
    public boolean f;
    public boolean g;
    public final C0CAN i;
    public List<Long> j;
    public List<Long> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5885m;
    public C0CIE n;
    public C309890Bya o;
    public String p;
    public boolean q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public HSImageView f5886t;
    public FrameLayout u;
    public InteractiveSongMvManager v;
    public boolean w;
    public SpeechRecognizerProxy x;
    public final Function1<IOrderSingMVInfo, Unit> y;
    public final Function1<Long, Unit> z;
    public final CompositeDisposable d = new CompositeDisposable();
    public boolean e = true;
    public final SpeechRhythm h = new SpeechRhythm(this);

    @Override // X.InterfaceC307520Bul
    public final ArrayList<C307490Bui> getIncompatibleSourceList() {
        return null;
    }

    @Override // X.InterfaceC307520Bul
    public final boolean isOpen() {
        return false;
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

    @Override // X.InterfaceC306530BtA
    public final String df() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0682 A[PHI: r17
      0x0682: PHI (r17v3 java.lang.String) = (r17v1 java.lang.String), (r17v4 java.lang.String) binds: [B:376:0x0680, B:374:0x067c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0722  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0790 A[PHI: r18
      0x0790: PHI (r18v2 java.lang.String) = (r18v0 java.lang.String), (r18v3 java.lang.String) binds: [B:450:0x078e, B:448:0x078a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r23) {
        /*
            Method dump skipped, instructions count: 2224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongWidget.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F
    public final int getScene() {
        return C309430Bxq.LJ();
    }

    public final boolean isAnchor() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return false;
        }
        return DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false);
    }

    public final String Lg() {
        String str = this.s;
        if (str != null && str.length() != 0) {
            String str2 = this.s;
            Intrinsics.checkNotNull(str2);
            return str2;
        }
        return UserType.ADMIN.getValue();
    }

    @Override // X.InterfaceC307520Bul
    public final C307420Bub getPlayModeInfo() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119cbe);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return new C307420Bub(19, strLJJIII);
    }

    public static boolean zh() {
        Integer numLJI;
        if (C309430Bxq.LJ() == 5 && (numLJI = C309430Bxq.LJI()) != null && numLJI.intValue() == 27) {
            InteractiveSongContext.x.getClass();
            if (C0CID.LJFF()) {
                return true;
            }
        }
        Integer numLJI2 = C309430Bxq.LJI();
        if (numLJI2 != null && numLJI2.intValue() == 30) {
            return true;
        }
        return false;
    }

    public final void th() {
        C0PZH c0pzhLIZIZ;
        WRDSSettingItem<IRoomLinkMicSyncData> wRDSSettingItemAl1;
        Observable<C1608610rqy<IRoomLinkMicSyncData>> observable;
        Disposable disposableSubscribe;
        if (C0Q6X.LJI() && (c0pzhLIZIZ = LinkWRDSHelper.LIZIZ()) != null && (wRDSSettingItemAl1 = c0pzhLIZIZ.al1()) != null && (observable = wRDSSettingItemAl1.LJFF) != null && (disposableSubscribe = observable.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 152), 87))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.d);
        }
    }

    public InteractiveSongWidget() {
        C0CAN value = C1946107d2.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.i = value;
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.w = true;
        this.y = new ALambdaS890S0100000_6(this, 155);
        this.z = new ALambdaS890S0100000_6(this, 151);
    }

    public final void Bh() {
        PluginProperty<OrderSongTurnOnConfig> pluginProperty = LiveInfraPluginProperties.INTERACTIVE_SONG_TURN_ON_CONFIG;
        OrderSongTurnOnConfig orderSongTurnOnConfigLIZ = pluginProperty.LIZ();
        if (orderSongTurnOnConfigLIZ == null) {
            return;
        }
        orderSongTurnOnConfigLIZ.setGiftIdListStr(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, this.j));
        orderSongTurnOnConfigLIZ.setOrderSingAutoEnlarge(Boolean.valueOf(this.f5885m));
        orderSongTurnOnConfigLIZ.setAutoPlayMv(Boolean.valueOf(this.q));
        orderSongTurnOnConfigLIZ.setAuditionGiftIdListStr(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, this.k));
        orderSongTurnOnConfigLIZ.setShowGiftInfo(Boolean.valueOf(this.l));
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, orderSongTurnOnConfigLIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Jg() {
        /*
            r2 = this;
            android.widget.FrameLayout r0 = r2.u
            if (r0 == 0) goto L5
            return
        L5:
            boolean r0 = r2.isAnchor()
            if (r0 == 0) goto L2c
            X.0CBu r0 = X.InterfaceC309820ByT.LJJJJL
            r0.getClass()
            X.0ByT r0 = X.C313830CBu.LIZ()
            if (r0 == 0) goto L42
            X.0CAV r0 = r0.commonWindowManager()
            if (r0 == 0) goto L42
            android.widget.FrameLayout r1 = r0.m()
        L20:
            r2.u = r1
            if (r1 == 0) goto L2b
            com.bytedance.android.live.liveinteract.interactivesong.panel.InteractiveSongMvManager r0 = r2.v
            if (r0 == 0) goto L2b
            r0.LJIIIIZZ(r1)
        L2b:
            return
        L2c:
            X.0CBt r0 = com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService.Companion
            r0.getClass()
            com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService r0 = X.C313820CBt.LIZ()
            if (r0 == 0) goto L42
            X.0CAV r0 = r0.commonWindowManager()
            if (r0 == 0) goto L42
            android.widget.FrameLayout r1 = r0.m()
            goto L20
        L42:
            r1 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongWidget.Jg():void");
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        C0CHY value;
        C0CHK c0chk;
        InterfaceC1702406ep<C0CHY> interfaceC1702406epBl1;
        ConcurrentHashMap<String, C0CIO> concurrentHashMapBl1;
        long j;
        DataCenter dataCenter;
        if (KtvSettingHelper.LJIILIIL().booleanValue() && (dataCenter = this.dataCenter) != null) {
            dataCenter.removeObserver(this);
        }
        super.onDestroy();
        SpeechRecognizerProxy speechRecognizerProxy = this.x;
        if (speechRecognizerProxy != null) {
            speechRecognizerProxy.LJIIIZ(true);
        }
        SpeechRhythm speechRhythm = this.h;
        speechRhythm.LIZJ.clear();
        speechRhythm.LJ();
        if (this.a) {
            this.a = false;
            if (isAnchor()) {
                C309290Bxc.LJII(Lg(), null, this.g);
                this.s = null;
            } else {
                C309290Bxc.LJFF(this.g);
            }
        }
        if (!isAnchor()) {
            InteractiveSongMvManager interactiveSongMvManager = this.v;
            if (interactiveSongMvManager != null) {
                interactiveSongMvManager.LIZ();
            }
            InteractiveSongContext.x.getClass();
            InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ != null) {
                j = interactiveSongContextLIZIZ.v;
            } else {
                j = 0;
            }
            if (C309290Bxc.LIZ() != null) {
                long j2 = j / 1000;
                HashMap map = new HashMap();
                map.put("live_type", "voice_live");
                String functionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2();
                if (functionType2 != null) {
                    map.put("function_type2", functionType2);
                }
                map.put("duration", String.valueOf(j2));
                MiddlewareLiveLogger.inst().sendLog("livesdk_audience_mv_watch_duration", map, IRoom.class, C274780Aj3.class);
            }
        }
        if (C0Q6X.LJIIIZ()) {
            InteractiveSongContext.x.getClass();
            InteractiveSongContext.z.clear();
        }
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ2 != null && (concurrentHashMapBl1 = interactiveSongContextLIZIZ2.bl1()) != null) {
            concurrentHashMapBl1.clear();
        }
        IMessageManager iMessageManager = this.c;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        C0CIE c0cie = this.n;
        if (c0cie != null) {
            c0cie.b = true;
            c0cie.d = null;
            c0cie.e = null;
            c0cie.LJ();
        }
        if (!this.i.LIZLLL() || PadConfigUtils.LIZ()) {
            C0CIE c0cie2 = this.n;
            if (c0cie2 != null) {
                C0C8O.e.getClass();
                C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
                if (c0chzLIZIZ != null) {
                    c0chzLIZIZ.LJJIIJ(c0cie2);
                }
            }
            C309890Bya c309890Bya = this.o;
            if (c309890Bya != null) {
                C0C8O.e.getClass();
                C0C8O c0c8oLIZ = C0C8P.LIZ();
                if (c0c8oLIZ != null && (interfaceC1702406epBl1 = c0c8oLIZ.bl1()) != null) {
                    value = interfaceC1702406epBl1.getValue();
                } else {
                    value = null;
                }
                if ((value instanceof C0CHK) && (c0chk = (C0CHK) value) != null) {
                    c0chk.LJ.remove(c309890Bya);
                    c309890Bya.LIZIZ = false;
                }
            }
        }
        C0CIG c0cig = this.b;
        if (c0cig != null) {
            c0cig.c.clear();
        }
        this.d.clear();
        InteractiveSongMvManager interactiveSongMvManager2 = this.v;
        if (interactiveSongMvManager2 != null) {
            interactiveSongMvManager2.LJFF();
        }
        this.u = null;
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        boolean z;
        IRoom iRoomSafeRoom;
        InterfaceC644870PBa interfaceC644870PBaDl1;
        boolean zBooleanValue;
        boolean z2;
        boolean z3;
        IRoom value;
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyLIZIZ;
        ArrayList<Integer> value2;
        C0C5F value3;
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyLIZIZ2;
        ArrayList<Integer> value4;
        InteractiveSongContext interactiveSongContextLIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<AbstractC308590BwU> interfaceC1162204ZtAl1;
        Observable<AbstractC308590BwU> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl12;
        Observable<Integer> observableOnValueChanged3;
        Disposable disposableSubscribe3;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value5;
        ILinkInitResult linkInitResult;
        List<Integer> playModes;
        InterfaceC1162204Zt<IRoom> room2;
        InterfaceC1162204Zt<IRoom> room3;
        IRoom value6;
        ILinkInitResult linkInitResult2;
        List<Integer> playModes2;
        IRoom value7;
        ILinkerDetail linkerDetail;
        List<Long> playModes3;
        InterfaceC1162204Zt<IRoom> room4;
        IRoom value8;
        ILinkInitResult linkInitResult3;
        List<Integer> playModes4;
        IRoom value9;
        ILinkerDetail linkerDetail2;
        List<Long> playModes5;
        Boolean bool;
        C0CHY value10;
        C0CHK c0chk;
        InterfaceC1702406ep<C0CHY> interfaceC1702406epBl1;
        super.onCreate();
        if (this.i.LIZLLL() && !PadConfigUtils.LIZ()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C0C8O.e.getClass();
            C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
            if (c0chzLIZIZ != null) {
                C0CIE c0cie = new C0CIE();
                this.n = c0cie;
                Intrinsics.checkNotNull(c0cie);
                c0chzLIZIZ.LJIJJLI(c0cie);
            }
            C0C8O c0c8oLIZ = C0C8P.LIZ();
            if (c0c8oLIZ != null && (interfaceC1702406epBl1 = c0c8oLIZ.bl1()) != null) {
                value10 = interfaceC1702406epBl1.getValue();
            } else {
                value10 = null;
            }
            if ((value10 instanceof C0CHK) && (c0chk = (C0CHK) value10) != null) {
                C309890Bya c309890Bya = new C309890Bya();
                this.o = c309890Bya;
                Intrinsics.checkNotNull(c309890Bya);
                c309890Bya.LIZJ(c0chk);
                c0chk.LJ.add(c309890Bya);
                c309890Bya.LIZIZ = true;
            }
        }
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager");
        this.c = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC_ORDER_SING_MESSAGE.getKey(), this);
        }
        IMessageManager iMessageManager2 = this.c;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.LINK_MIC_ORDER_SING_SCORE_MESSAGE.getKey(), this);
        }
        IMessageManager iMessageManager3 = this.c;
        if (iMessageManager3 != null) {
            iMessageManager3.addMessageListener(MessageType.LINKER.getKey(), this);
        }
        IMessageManager iMessageManager4 = this.c;
        if (iMessageManager4 != null) {
            iMessageManager4.addMessageListener(MessageType.LINK_MIC_ENLARGE_GUEST_MESSAGE.getKey(), this);
        }
        Pair pairLIZ = C183P.LIZ(InteractiveSongWidget$initContext$pair$1.INSTANCE);
        InteractiveSongContext interactiveSongContext = (InteractiveSongContext) pairLIZ.getFirst();
        interactiveSongContext.cl1().LIZLLL(this);
        C183Q.LIZ("InteractiveSongContext", interactiveSongContext);
        this.d.add((Disposable) pairLIZ.getSecond());
        Pair pairLIZ2 = C183P.LIZ(InteractiveSongWidget$initContext$interactiveSongViewModelPair$1.INSTANCE);
        this.b = (C0CIG) pairLIZ2.getFirst();
        this.d.add((Disposable) pairLIZ2.getSecond());
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            iRoomSafeRoom = DataCenterMiddlewareExKt.safeRoom(dataCenter);
        } else {
            iRoomSafeRoom = null;
        }
        boolean zIsAnchor = isAnchor();
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ2 != null) {
            interfaceC644870PBaDl1 = interactiveSongContextLIZIZ2.dl1();
        } else {
            interfaceC644870PBaDl1 = null;
        }
        SpeechRecognizerProxy speechRecognizerProxy = new SpeechRecognizerProxy(iRoomSafeRoom, zIsAnchor, interfaceC644870PBaDl1, this);
        this.x = speechRecognizerProxy;
        speechRecognizerProxy.LJFF();
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("key_order_song_first_load", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!((Boolean) MultiLinkSettingHelper.LIZJ.getValue()).booleanValue()) {
            zBooleanValue = true;
        }
        InterfaceC1162204Zt<IRoom> room5 = C309360Bxj.LJIIJJI(this).getRoom();
        if (room5 != null && (value9 = room5.getValue()) != null && (linkerDetail2 = value9.getLinkerDetail()) != null && (playModes5 = linkerDetail2.getPlayModes()) != null && playModes5.contains(19L)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || ((room4 = C309360Bxj.LJIIJJI(this).getRoom()) != null && (value8 = room4.getValue()) != null && (linkInitResult3 = value8.getLinkInitResult()) != null && (playModes4 = linkInitResult3.getPlayModes()) != null && playModes4.contains(19))) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (zBooleanValue && z3) {
            DataCenter dataCenter3 = this.dataCenter;
            if (dataCenter3 != null) {
                dataCenter3.lambda$put$1("key_order_song_first_load", Boolean.FALSE);
            }
            C0CID.LJI("19", true, true);
            C0CIE c0cie2 = this.n;
            if (c0cie2 != null) {
                c0cie2.LJFF(true);
            }
        }
        if (!isAnchor() && (((room2 = C309360Bxj.LJIIJJI(this).getRoom()) != null && (value7 = room2.getValue()) != null && (linkerDetail = value7.getLinkerDetail()) != null && (playModes3 = linkerDetail.getPlayModes()) != null && playModes3.contains(19L)) || ((room3 = C309360Bxj.LJIIJJI(this).getRoom()) != null && (value6 = room3.getValue()) != null && (linkInitResult2 = value6.getLinkInitResult()) != null && (playModes2 = linkInitResult2.getPlayModes()) != null && playModes2.contains(19)))) {
            this.dataCenter.observe("data_online_changed_list", this, true);
            this.dataCenter.observe("data_room_audio_chat_ui_layout_before", this);
            this.dataCenter.observe("data_room_audio_chat_ui_layout", this);
        }
        if (isAnchor() && (room = C309360Bxj.LJIIJJI(this).getRoom()) != null && (value5 = room.getValue()) != null && (linkInitResult = value5.getLinkInitResult()) != null && (playModes = linkInitResult.getPlayModes()) != null && playModes.contains(19)) {
            this.dataCenter.observe("data_online_changed_list", this, true);
            this.dataCenter.observe("data_room_audio_chat_ui_layout", this);
        }
        if (isAnchor()) {
            RxUtilKt.LIZIZ(((InterfaceC918970Zue) ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).registerJsEventSubscriber("livesdk_anchor_playmode_open_success").observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 153), 87)), this.d);
            RxUtilKt.LIZIZ(((InterfaceC918970Zue) ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).registerJsEventSubscriber("livesdk_anchor_playmode_over").observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 154), 87)), this.d);
            this.dataCenter.observe("data_room_audio_chat_ui_layout", this);
            this.dataCenter.observe("data_room_audio_chat_ui_layout_before", this);
        } else if (!isAnchor()) {
            this.dataCenter.observe("data_room_audio_chat_ui_layout", this);
            this.dataCenter.observe("data_room_audio_chat_ui_layout_before", this);
        }
        TeamFightContext.j.getClass();
        TeamFightContext teamFightContextLIZJ = C306630BtK.LIZJ();
        if (teamFightContextLIZJ != null && (interfaceC1162204ZtAl12 = teamFightContextLIZJ.al1()) != null && (observableOnValueChanged3 = interfaceC1162204ZtAl12.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 148), 87))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.d);
        }
        LinkRoomFightContext.i.getClass();
        LinkRoomFightContext linkRoomFightContextLIZ = C308710Bwg.LIZ();
        if (linkRoomFightContextLIZ != null && (interfaceC1162204ZtAl1 = linkRoomFightContextLIZ.al1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtAl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 149), 87))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.d);
        }
        C0CIG c0cig = this.b;
        if (c0cig != null) {
            c0cig.b.observe(this, new AObjectS146S0100000_6(this, 12));
        }
        if (!isAnchor()) {
            this.d.add(RxBus.LIZJ().LIZIZ(C04O3.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 150), 87)));
        }
        if (C0Q6X.LJIIIZ() && (interactiveSongContextLIZIZ = C0CID.LIZIZ()) != null && (interfaceC1162204ZtJl1 = interactiveSongContextLIZIZ.jl1()) != null && (observableOnValueChanged = interfaceC1162204ZtJl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(58), 87))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.d);
        }
        th();
        C0CIP roomInteractivityService = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomInteractivityService(this.dataContext);
        if (roomInteractivityService != null && (interfaceC1162704ZyLIZIZ = roomInteractivityService.LIZIZ()) != null && (value2 = interfaceC1162704ZyLIZIZ.getValue()) != null && value2.contains(19)) {
            C0CIP roomInteractivityService2 = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomInteractivityService(this.dataContext);
            if (roomInteractivityService2 != null && (interfaceC1162704ZyLIZIZ2 = roomInteractivityService2.LIZIZ()) != null && (value4 = interfaceC1162704ZyLIZIZ2.getValue()) != null) {
                value4.remove((Object) 19);
            }
            InterfaceC1702406ep<C0C5F> interfaceC1702406epEb = C309360Bxj.LJIIJJI(this).eb();
            if (interfaceC1702406epEb == null || (value3 = interfaceC1702406epEb.getValue()) == null || value3.LIZJ != 9) {
                xh(null, false);
            }
        }
        InterfaceC1162204Zt<IRoom> room6 = C309360Bxj.LJIIJJI(this).getRoom();
        if (room6 != null && (value = room6.getValue()) != null && value.isLiveTypeAudio()) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            this.v = new InteractiveSongMvManager(context, this.dataCenter);
        }
    }

    @Override // X.InterfaceC306530BtA
    public final void P(String str) {
        xh(str, true);
    }

    @Override // X.InterfaceC306530BtA
    public final void u0(HSImageView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f5886t = view;
    }

    public final void Ch(C0CIO micInfoItem) {
        C0CIE c0cie = this.n;
        if (c0cie != null) {
            Intrinsics.checkNotNullParameter(micInfoItem, "micInfoItem");
            if (c0cie.c) {
                c0cie.b = false;
                c0cie.e = micInfoItem;
                c0cie.LJ();
            }
        }
    }

    public final void uh(boolean z) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        this.f5885m = z;
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) interactiveSongContextLIZIZ.s.LIZ(interactiveSongContextLIZIZ, InteractiveSongContext.y[13])) != null) {
            interfaceC1162304Zu.setValue(Boolean.valueOf(z));
        }
    }

    public static String Kg(IOrderSingMVInfo iOrderSingMVInfo) {
        String vid;
        InteractiveSongContext interactiveSongContextLIZIZ;
        C0A8P c0a8p;
        String str;
        IMVBaseInfo mvBaseInfo;
        C0A8P c0a8p2;
        IOrderSingMVInfo iOrderSingMVInfo2;
        IMVBaseInfo mvBaseInfo2;
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
        String vid2 = null;
        if (interactiveSongContextLIZIZ2 != null && (c0a8p2 = interactiveSongContextLIZIZ2.u) != null && (iOrderSingMVInfo2 = c0a8p2.LIZIZ) != null && (mvBaseInfo2 = iOrderSingMVInfo2.getMvBaseInfo()) != null) {
            vid = mvBaseInfo2.getVid();
        } else {
            vid = null;
        }
        if (iOrderSingMVInfo != null && (mvBaseInfo = iOrderSingMVInfo.getMvBaseInfo()) != null) {
            vid2 = mvBaseInfo.getVid();
        }
        if (!Intrinsics.areEqual(vid, vid2) || (interactiveSongContextLIZIZ = C0CID.LIZIZ()) == null || (c0a8p = interactiveSongContextLIZIZ.u) == null || (str = c0a8p.LIZ) == null) {
            return "推荐";
        }
        return str;
    }

    @Override // X.InterfaceC306530BtA
    public final void onSei(String sei) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "audio_mv_sei", false, 2, (Object) null)) {
            Object obj = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(sei).get("audio_mv_sei");
            if ((obj instanceof JSONObject) && (jSONObject = (JSONObject) obj) != null) {
                InteractiveSongMvManager interactiveSongMvManager = this.v;
                if (interactiveSongMvManager != null && interactiveSongMvManager.LJII(this.y, jSONObject)) {
                    Jg();
                    InteractiveSongMvManager interactiveSongMvManager2 = this.v;
                    if (interactiveSongMvManager2 != null) {
                        interactiveSongMvManager2.LJ(true, isAnchor());
                    }
                }
            } else {
                return;
            }
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "music_beat_result", false, 2, (Object) null)) {
            this.h.LIZIZ(sei);
        }
    }

    public final void vh(List<Long> list) {
        List list2;
        long diamondCount;
        ILiteGiftProtocol iLiteGiftProtocolFindLiteGiftById;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162204Zt<List<Long>> interfaceC1162204ZtZk1;
        this.j = list;
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (interfaceC1162204ZtZk1 = interactiveSongContextLIZIZ.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(list);
        }
        InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) interactiveSongContextLIZIZ2.k.LIZ(interactiveSongContextLIZIZ2, InteractiveSongContext.y[8])) != null) {
            list2 = (List) interfaceC1162304Zu.getValue();
            if (list2 != null) {
                list2.clear();
            }
        } else {
            list2 = null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            IMiddlewareGiftCoreService iMiddlewareGiftCoreService = (IMiddlewareGiftCoreService) ServiceManager.getService(IMiddlewareGiftCoreService.class);
            if (iMiddlewareGiftCoreService != null && (iLiteGiftProtocolFindLiteGiftById = iMiddlewareGiftCoreService.findLiteGiftById(jLongValue)) != null) {
                diamondCount = iLiteGiftProtocolFindLiteGiftById.getDiamondCount();
            } else {
                diamondCount = 0;
            }
            if (list2 != null) {
                list2.add(Long.valueOf(diamondCount));
            }
        }
    }

    public final void wh(List<Long> list) {
        List list2;
        long diamondCount;
        ILiteGiftProtocol iLiteGiftProtocolFindLiteGiftById;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162204Zt<List<Long>> interfaceC1162204ZtAl1;
        this.k = list;
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (interfaceC1162204ZtAl1 = interactiveSongContextLIZIZ.al1()) != null) {
            interfaceC1162204ZtAl1.setValue(list);
        }
        InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) interactiveSongContextLIZIZ2.f5883m.LIZ(interactiveSongContextLIZIZ2, InteractiveSongContext.y[10])) != null) {
            list2 = (List) interfaceC1162304Zu.getValue();
            if (list2 != null) {
                list2.clear();
            }
        } else {
            list2 = null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            IMiddlewareGiftCoreService iMiddlewareGiftCoreService = (IMiddlewareGiftCoreService) ServiceManager.getService(IMiddlewareGiftCoreService.class);
            if (iMiddlewareGiftCoreService != null && (iLiteGiftProtocolFindLiteGiftById = iMiddlewareGiftCoreService.findLiteGiftById(jLongValue)) != null) {
                diamondCount = iLiteGiftProtocolFindLiteGiftById.getDiamondCount();
            } else {
                diamondCount = 0;
            }
            if (list2 != null) {
                list2.add(Long.valueOf(diamondCount));
            }
        }
    }

    public final boolean Ig(String str) {
        C0CI6 c0ci6;
        boolean z;
        int iIntValue;
        Linkmic2DAvatar linkmic2DAvatar;
        Linkmic2DAvatar linkmic2DAvatar2;
        BehaviorSubject<List<C0CI6>> behaviorSubject;
        List<C0CI6> value;
        Object next;
        String idString;
        C0C8O.e.getClass();
        C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = null;
        if (c0chzLIZIZ != null && (behaviorSubject = c0chzLIZIZ.LJI) != null && (value = behaviorSubject.getValue()) != null) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    IBaseUser user = ((C0CI6) next).LIZ.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c0ci6 = (C0CI6) next;
            if (c0ci6 != null) {
                iLinkPlayerInfoBridge = c0ci6.LIZ;
            }
        } else {
            c0ci6 = null;
        }
        if (iLinkPlayerInfoBridge != null && (linkmic2DAvatar = iLinkPlayerInfoBridge.getLinkmic2DAvatar()) != null && Intrinsics.areEqual(linkmic2DAvatar.getEnableAvatar(), Boolean.TRUE) && iLinkPlayerInfoBridge != null && (linkmic2DAvatar2 = iLinkPlayerInfoBridge.getLinkmic2DAvatar()) != null && linkmic2DAvatar2.getImage() != null) {
            z = true;
        } else {
            z = false;
        }
        C0CID c0cid = InteractiveSongContext.x;
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        boolean zLIZLLL = C0CID.LIZLLL(c0cid, c0ci6, iIntValue, false, 4);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSupportRhythmDetect, support3DVideoAvatar: ");
        sb.append(zLIZLLL);
        sb.append(", support2DAvatar: ");
        sb.append(z);
        ALogger.i("InteractiveSongWidget", StringBuilderCache.release(sb));
        if (!zh() || this.h.LIZLLL) {
            return false;
        }
        if (!zLIZLLL && !z) {
            return false;
        }
        return true;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        List list;
        Object next;
        IBaseUser user;
        IRoom iRoomSafeRoom;
        long id;
        KVData kVData = (KVData) obj;
        String idString = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "data_online_changed_list") && (list = (List) kVData.getData()) != null && (!list.isEmpty()) && this.e) {
            InteractiveSongContext.x.getClass();
            if (C0CID.LJFF()) {
                this.e = false;
                HSImageView hSImageView = this.f5886t;
                if (hSImageView != null) {
                    UtilityKotlinExtentionsKt.LJIL(hSImageView);
                }
                HSImageView hSImageView2 = this.f5886t;
                if (hSImageView2 != null) {
                    C0Q5Y.LIZJ(hSImageView2, C1812906we.LIZ("obj/live-android/ttlive_request_song_game_start.webp"), new ALambdaS837S0100000_6(this, 86));
                }
                C0CIG c0cig = this.b;
                if (c0cig != null) {
                    DataCenter dataCenter = this.dataCenter;
                    if (dataCenter != null) {
                        iRoomSafeRoom = DataCenterMiddlewareExKt.safeRoom(dataCenter);
                    } else {
                        iRoomSafeRoom = null;
                    }
                    LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
                    if (iRoomSafeRoom != null) {
                        id = iRoomSafeRoom.getId();
                    } else {
                        id = 0;
                    }
                    Single<C12M5<IPlayModeInfoResponse>> singleFetchPlayModeInfo = linkApi.fetchPlayModeInfo(id, true);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    RxUtilKt.LIZIZ(singleFetchPlayModeInfo.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(c0cig, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 88), new AConsumerS94S0100000_6((Function1) AFLambdaS354S0000000_2.get$arr$(25), 88)), c0cig.c);
                }
                if (isAnchor() && zh() && !this.h.LIZLLL) {
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                Linkmic2DAvatar linkmic2DAvatar = ((ILinkPlayerInfoBridge) next).getLinkmic2DAvatar();
                                if (linkmic2DAvatar != null && Intrinsics.areEqual(linkmic2DAvatar.getEnableAvatar(), Boolean.TRUE)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) next;
                        if (iLinkPlayerInfoBridge != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
                            idString = user.getIdString();
                        }
                    }
                    if (Intrinsics.areEqual(idString, C309430Bxq.LJJJJZI())) {
                        this.h.LIZLLL();
                    }
                }
            }
        }
    }

    public final void Ah(Function0 function0, boolean z) {
        if (function0 != null) {
            function0.invoke();
        }
        C0CIE c0cie = this.n;
        if (c0cie != null && c0cie.c) {
            c0cie.d = Boolean.valueOf(z);
            c0cie.LJ();
        }
        C309890Bya c309890Bya = this.o;
        if (c309890Bya != null && c309890Bya.LIZIZ) {
            c309890Bya.LIZJ = Boolean.valueOf(z);
            c309890Bya.LIZLLL();
        }
    }

    public final void xh(String str, boolean z) {
        IRoom iRoomSafeRoom;
        long id;
        int value;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        String value2 = str;
        if (isAnchor()) {
            InteractiveSongContext.x.getClass();
            if (C0CID.LJFF()) {
                ToastUtil.centerToast(R.string.__res_0x7f11a196);
                return;
            }
            if (value2 == null) {
                value2 = OpenSource.CONVENIENT_PAGE.getValue();
            }
            if (z) {
                Integer numLIZ = LiveInfraPluginProperties.INTERACTIVE_SONG_SETTING_STATE.LIZ();
                if (numLIZ != null) {
                    if (numLIZ.intValue() == 0) {
                        C302670Bmw.LIZLLL(this.context, value2);
                        return;
                    }
                    if (numLIZ.intValue() != 1) {
                        return;
                    }
                    C0CIG c0cig = this.b;
                    if (c0cig != null) {
                        DataCenter dataCenter = this.dataCenter;
                        if (dataCenter != null) {
                            iRoomSafeRoom = DataCenterMiddlewareExKt.safeRoom(dataCenter);
                        } else {
                            iRoomSafeRoom = null;
                        }
                        OrderSongTurnOnConfig orderSongTurnOnConfigLIZ = LiveInfraPluginProperties.INTERACTIVE_SONG_TURN_ON_CONFIG.LIZ();
                        if (orderSongTurnOnConfigLIZ != null) {
                            LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
                            if (iRoomSafeRoom != null) {
                                id = iRoomSafeRoom.getId();
                            } else {
                                id = 0;
                            }
                            String giftIdListStr = orderSongTurnOnConfigLIZ.getGiftIdListStr();
                            String str2 = "";
                            if (giftIdListStr == null) {
                                giftIdListStr = "";
                            }
                            if (Intrinsics.areEqual(orderSongTurnOnConfigLIZ.getOrderSingAutoEnlarge(), Boolean.TRUE)) {
                                value = LinkApi.OrderSingAutoEnlarge.ORDER_SING_AUTO_ENLARGE_OPEN.getValue();
                            } else {
                                value = LinkApi.OrderSingAutoEnlarge.ORDER_SING_AUTO_ENLARGE_OFF.getValue();
                            }
                            Boolean autoPlayMv = orderSongTurnOnConfigLIZ.getAutoPlayMv();
                            if (autoPlayMv != null) {
                                zBooleanValue = autoPlayMv.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            String auditionGiftIdListStr = orderSongTurnOnConfigLIZ.getAuditionGiftIdListStr();
                            if (auditionGiftIdListStr != null) {
                                str2 = auditionGiftIdListStr;
                            }
                            Boolean showGiftInfo = orderSongTurnOnConfigLIZ.getShowGiftInfo();
                            if (showGiftInfo != null) {
                                zBooleanValue2 = showGiftInfo.booleanValue();
                            } else {
                                zBooleanValue2 = false;
                            }
                            Observable observableOrderSingTurnOn$default = LinkApi.CC.orderSingTurnOn$default(linkApi, id, giftIdListStr, value, zBooleanValue, str2, zBooleanValue2, 0, 64, null);
                            C1637570sbg c1637570sbg = RxUtil.LIZ;
                            RxUtilKt.LIZIZ(observableOrderSingTurnOn$default.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(57), 88), new AConsumerS94S0100000_6((Function1) AFLambdaS354S0000000_2.get$arr$(26), 88)), c0cig.c);
                        }
                    }
                    if (!this.a) {
                        this.a = true;
                        C309290Bxc.LJI(value2, UserType.ANCHOR.getValue(), null, false, false);
                    }
                    this.f = true;
                    return;
                }
                return;
            }
            C302670Bmw.LIZLLL(this.context, value2);
        }
    }

    @Override // X.InterfaceC306530BtA
    public final void T(long j, String toUserId, Map logMap, boolean z) {
        Object obj;
        String str;
        ConcurrentHashMap<String, C0CIO> concurrentHashMapBl1;
        C0CIO c0cio;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        logMap.put("play_mode", C297540Bef.LIZIZ());
        boolean zContains = this.j.contains(Long.valueOf(j));
        String str2 = ProfileManager.VERSION;
        if (!zContains) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        logMap.put("is_request_song", obj);
        if (C302690Bmy.LJI(null)) {
            if (!this.k.contains(Long.valueOf(j))) {
                str2 = "0";
            }
            logMap.put("is_test_song", str2);
        }
        if (z) {
            return;
        }
        toUserId.toString();
        logMap.put("request_song_guest_id", toUserId);
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (concurrentHashMapBl1 = interactiveSongContextLIZIZ.bl1()) != null && (c0cio = concurrentHashMapBl1.get(toUserId)) != null && c0cio.LIZIZ > 0) {
            str = "golden_mic";
        } else {
            str = "";
        }
        logMap.put("request_song_guest_level", str);
    }

    @Override // X.InterfaceC306530BtA
    public final void m1(final String mvId, String itemId, String closeSource, boolean z, final Function0<Unit> function0) {
        String str;
        C0CIG c0cig;
        long id;
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(closeSource, "closeSource");
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        C0CIG c0cig2 = this.b;
        IRoom iRoomSafeRoom = null;
        if (c0cig2 != null) {
            str = c0cig2.d;
        } else {
            str = null;
        }
        if ((Intrinsics.areEqual(str, currentUserIdStr) || z) && (c0cig = this.b) != null) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                iRoomSafeRoom = DataCenterMiddlewareExKt.safeRoom(dataCenter);
            }
            Function0<Unit> function02 = new Function0<Unit>() { // from class: com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongWidget$closeMvBackground$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    String vid;
                    IOrderSingMVInfo iOrderSingMVInfo;
                    IMVBaseInfo mvBaseInfo;
                    String str2 = mvId;
                    InteractiveSongMvManager interactiveSongMvManager = this.v;
                    if (interactiveSongMvManager != null && (iOrderSingMVInfo = interactiveSongMvManager.LJIIIIZZ) != null && (mvBaseInfo = iOrderSingMVInfo.getMvBaseInfo()) != null) {
                        vid = mvBaseInfo.getVid();
                    } else {
                        vid = null;
                    }
                    if (Intrinsics.areEqual(str2, vid)) {
                        InteractiveSongMvManager interactiveSongMvManager2 = this.v;
                        if (interactiveSongMvManager2 != null) {
                            interactiveSongMvManager2.LIZIZ();
                        }
                        this.getClass();
                    }
                    Function0<Unit> function03 = function0;
                    if (function03 != null) {
                        function03.invoke();
                    }
                    return Unit.INSTANCE;
                }
            };
            LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
            if (iRoomSafeRoom != null) {
                id = iRoomSafeRoom.getId();
            } else {
                id = 0;
            }
            Observable<AbstractC19783912Ly> observableClosePlayingMv = linkApi.closePlayingMv(id, itemId, mvId, closeSource);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableClosePlayingMv.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(function02, (Function0<Unit>) 146), 88), new AConsumerS94S0100000_6((Function1) AFLambdaS354S0000000_2.get$arr$(24), 88)), c0cig.c);
        }
    }
}
