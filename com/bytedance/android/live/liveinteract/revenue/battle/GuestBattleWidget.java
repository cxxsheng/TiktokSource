package com.bytedance.android.live.liveinteract.revenue.battle;

import X.AbstractC307930BvQ;
import X.AbstractC308950Bx4;
import X.AnonymousClass0671;
import X.C0C07;
import X.C0C5M;
import X.C0C5O;
import X.C0CB7;
import X.C0CCE;
import X.C0CKT;
import X.C0Q6W;
import X.C1295704vQ;
import X.C12M5;
import X.C15812060x;
import X.C1596210rWy;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1635900sYz;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C21248617yr;
import X.C2461009dt;
import X.C274780Aj3;
import X.C289910BHu;
import X.C303430BoA;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C306570BtE;
import X.C306580BtF;
import X.C306670BtO;
import X.C306710BtS;
import X.C306770BtY;
import X.C307420Bub;
import X.C307460Buf;
import X.C307490Bui;
import X.C307950BvS;
import X.C307960BvT;
import X.C308920Bx1;
import X.C308930Bx2;
import X.C309140BxN;
import X.C309150BxO;
import X.C309170BxQ;
import X.C309180BxR;
import X.C309190BxS;
import X.C309200BxT;
import X.C309210BxU;
import X.C309240BxX;
import X.C309360Bxj;
import X.C309390Bxm;
import X.C309400Bxn;
import X.C309420Bxp;
import X.C309430Bxq;
import X.C312290C5w;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1419010mvA;
import X.InterfaceC1596470rXO;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC306560BtD;
import X.InterfaceC307540Bun;
import X.InterfaceC309000Bx9;
import X.InterfaceC309410Bxo;
import X.InterfaceC312270C5u;
import X.InterfaceC314510CEk;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IGuestBattleFinishContent;
import com.bytedance.android.live.base.model.message.IGuestBattleMessage;
import com.bytedance.android.live.base.model.message.IGuestBattleScoreMessage;
import com.bytedance.android.live.base.model.message.IGuestBattleUpdateContent;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.plantform.api.LinkGuestBattleApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.playmode.IncompatibleTag;
import com.bytedance.android.live.liveinteract.playmode.SceneType;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicUILayout;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleConfig;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.IGuestBattleBubbleGuideContent;
import com.bytedance.android.livesdk.message.model.ILinkmicPlaymodeMessage;
import com.bytedance.android.livesdk.message.model.IPlayModeGuideBubbleContent;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS0S2114100_6;
import kotlin.jvm.internal.ALambdaS77S0110000_6;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS8S0101100_6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class GuestBattleWidget extends AbstractC307930BvQ implements InterfaceC306560BtD, OnMessageListener, Observer<KVData> {
    public final SceneType a;
    public int b;
    public int c;
    public IMessageManager d;
    public Disposable e;
    public Disposable f;
    public Disposable g;
    public final CompositeDisposable h;
    public long i;
    public long j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public int f5953m;
    public final GuestBattleStateMachine n;
    public C306580BtF o;
    public IGuestBattleFinishContent p;
    public boolean q;
    public int r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public int f5954t;

    @Override // X.AbstractC307930BvQ, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC307930BvQ
    public final InterfaceC307540Bun createPlayModeStore() {
        return new C307950BvS(this) { // from class: X.0BvR
            @Override // X.C307950BvS, X.AbstractC307990BvW
            public final void LIZ() {
                DataCenter dataCenter = this.LIZ;
                C306580BtF.k.getClass();
                dataCenter.lambda$put$1("guest_battle_is_showing", Boolean.valueOf(C306570BtE.LJ()));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
            }
        };
    }

    public final boolean isAnchor() {
        return DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false);
    }

    public final AbstractC308950Bx4 vh() {
        return this.n.LIZ();
    }

    public final IRoom getRoom() {
        IRoom iRoomSafeRoom;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || (iRoomSafeRoom = DataCenterMiddlewareExKt.safeRoom(dataCenter)) == null) {
            return DataCenterMiddlewareExKt.getEMPTY_IROOM();
        }
        return iRoomSafeRoom;
    }

    @Override // X.InterfaceC307520Bul
    public final boolean isOpen() {
        C306580BtF c306580BtF = this.o;
        if (c306580BtF != null) {
            return c306580BtF.k3();
        }
        return false;
    }

    public final void Ig() {
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.f;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.g;
        if (disposable3 != null) {
            disposable3.dispose();
        }
    }

    @Override // X.InterfaceC307520Bul
    public final C307420Bub getPlayModeInfo() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1199ad);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return new C307420Bub(5, strLJJIII);
    }

    public final IGuestBattleInfo uh() {
        C306580BtF.k.getClass();
        C306580BtF c306580BtFLIZIZ = C306570BtE.LIZIZ();
        if (c306580BtFLIZIZ != null) {
            return c306580BtFLIZIZ.k90();
        }
        return null;
    }

    public static void Ch() {
        if (C308930Bx2.LIZLLL()) {
            ALogger.d("GuestBattleFullLinkMonitor", "uiRenderStart");
            C308920Bx1 c308920Bx1 = C308930Bx2.LIZLLL;
            c308920Bx1.LJIIIIZZ = System.currentTimeMillis() - c308920Bx1.LIZ;
            c308920Bx1.LJIJ.onNext(Unit.INSTANCE);
        }
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ.LJIIJJI(null);
        }
        if (C308930Bx2.LIZLLL()) {
            ALogger.d("GuestBattleFullLinkMonitor", "uiRenderEnd");
            C308920Bx1 c308920Bx12 = C308930Bx2.LIZLLL;
            c308920Bx12.LJIIIZ = System.currentTimeMillis() - c308920Bx12.LIZ;
            c308920Bx12.LJIJI.onNext(Unit.INSTANCE);
        }
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ2 = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ2 != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ2.LJIIJ(null);
        }
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ3 = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ3 != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ3.recordSubElementShow("playmode_end", System.currentTimeMillis());
        }
    }

    @Override // X.InterfaceC307520Bul
    public final ArrayList<C307490Bui> getIncompatibleSourceList() {
        IncompatibleTag incompatibleTag = IncompatibleTag.PLAY_MODE;
        return CollectionsKt__CollectionsKt.arrayListOf(new C307490Bui(incompatibleTag, 7), new C307490Bui(incompatibleTag, 16, ""), new C307490Bui(incompatibleTag, 11, ""), new C307490Bui(incompatibleTag, 17, ""), new C307490Bui(incompatibleTag, 6, ""), new C307490Bui(incompatibleTag, 29, ""));
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        int size;
        String finishUserIdStr;
        String str;
        List<IGuestBattleInfo.IBattleResult> results;
        List<IGuestBattleInfo.IBattleResult> results2;
        super.onDestroy();
        int size2 = 0;
        C306710BtS.LIZIZ = false;
        C306710BtS.LJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuestBattle.Widget.onDestroy state=");
        sb.append(vh());
        sb.append(' ');
        sb.append(uh());
        ALogger.e("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
        LiveTracingMonitor.EventModule eventModule = C308930Bx2.LIZ;
        ALogger.d("GuestBattleFullLinkMonitor", "reset");
        C308930Bx2.LIZIZ = false;
        C308930Bx2.LIZLLL.LIZ();
        if (vh().LIZ()) {
            wh(vh().LIZ);
        }
        Dh("onDestroy");
        IMessageManager iMessageManager = this.d;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        int finishReason = 1;
        if (!isAnchor()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C306710BtS.LIZJ(linkedHashMap, true);
            TalkRoomLogUtils.LJJJ(null, 5, linkedHashMap, 0L, 19);
        } else {
            IGuestBattleInfo iGuestBattleInfoUh = uh();
            if (iGuestBattleInfoUh != null && (results2 = iGuestBattleInfoUh.getResults()) != null) {
                size = results2.size();
            } else {
                size = 1;
            }
            Integer numValueOf = Integer.valueOf(size - 1);
            IGuestBattleInfo iGuestBattleInfoUh2 = uh();
            if (iGuestBattleInfoUh2 != null && (results = iGuestBattleInfoUh2.getResults()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : results) {
                    IGuestBattleInfo.IBattleResult iBattleResult = (IGuestBattleInfo.IBattleResult) obj;
                    if (!TextUtils.isEmpty(iBattleResult.getScore()) && !Intrinsics.areEqual(iBattleResult.getScore(), "0")) {
                        arrayList.add(obj);
                    }
                }
                size2 = arrayList.size();
            }
            Integer numValueOf2 = Integer.valueOf(size2);
            IGuestBattleFinishContent iGuestBattleFinishContent = this.p;
            if (iGuestBattleFinishContent != null) {
                finishReason = iGuestBattleFinishContent.getFinishReason();
            }
            Integer numValueOf3 = Integer.valueOf(finishReason);
            IGuestBattleFinishContent iGuestBattleFinishContent2 = this.p;
            if (iGuestBattleFinishContent2 == null || (finishUserIdStr = iGuestBattleFinishContent2.getFinishUserIdStr()) == null) {
                finishUserIdStr = "";
            }
            if (isAnchor()) {
                str = "anchor";
            } else {
                str = "admin";
            }
            TalkRoomLogUtils.LJJIL(5, numValueOf, numValueOf2, numValueOf3, finishUserIdStr, str, null, 259);
        }
        this.h.dispose();
        this.dataCenter.removeObserver(this);
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C0CCE value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        List<Long> playModes;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe2;
        IMiddlewareUserService iMiddlewareUserService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Observable<? extends UserAttr> observableObserveCurrentUserAttr;
        Observable<? extends UserAttr> observableObserveOn;
        Disposable disposableSubscribe3;
        InterfaceC312270C5u value2;
        BehaviorSubject behaviorSubjectLJJIIJ2;
        Disposable disposableSubscribe4;
        IWRDSMessageManager iWRDSMessageManager;
        super.onCreate();
        ALogger.i("[GuestBattle]GuestBattleWidget", "GuestBattle.Widget.onCreate");
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager");
        this.d = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_GUEST_BATTLE_MESSAGE.getKey(), this);
        }
        IMessageManager iMessageManager2 = this.d;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.LINK_GUEST_BATTLE_SCORE_MESSAGE.getKey(), this);
        }
        IMessageManager iMessageManager3 = this.d;
        if (iMessageManager3 != null) {
            iMessageManager3.addMessageListener(MessageType.LINK_MIC_GUIDE_MESSAGE.getKey(), this);
        }
        IMessageManager iMessageManager4 = this.d;
        List<Long> playModes2 = null;
        if ((iMessageManager4 instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iMessageManager4) != null) {
            iWRDSMessageManager.addWRDSMessageListener(MessageType.LINK_MIC_PLAYMODE.getIntType(), this, "ChestGameSubSyncKey");
        }
        if (!C306670BtO.LIZ()) {
            PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LINK_MIC_GUEST_BATTLE_ANCHOR_ENABLE;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
        Pair pairLIZ = C183P.LIZ(GuestBattleWidget$onCreate$pair$1.INSTANCE);
        C306580BtF c306580BtF = (C306580BtF) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c306580BtF.b.LIZ(c306580BtF, C306580BtF.l[0])).LIZLLL(this);
        C183Q.LIZ(InterfaceC309000Bx9.class, c306580BtF);
        this.h.add((Disposable) pairLIZ.getSecond());
        this.o = c306580BtF;
        if (getRoom().isLiveTypeAudio()) {
            Object obj = this.dataCenter.get("data_room_audio_chat_ui_layout", (String) Integer.valueOf(C309430Bxq.LJIIJ()));
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            this.f5953m = ((Number) obj).intValue();
            if (!((Boolean) C0Q6W.LLIIIILZ.getValue(null, C0Q6W.LIZ[108])).booleanValue()) {
                this.dataCenter.observe("data_room_audio_chat_ui_layout", this);
            }
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJI(this).LJJ();
            if (interfaceC1702406epLJJ != null && (value2 = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ2 = value2.LJJIIJ()) != null && (disposableSubscribe4 = behaviorSubjectLJJIIJ2.subscribe(new AConsumerS94S0100000_6((Function1) new AnonymousClass1(this), 153))) != null) {
                bind(disposableSubscribe4);
            }
        } else {
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJI(this).LLIIZ();
            if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new AnonymousClass2(this), 153))) != null) {
                bind(disposableSubscribe);
            }
        }
        this.b = C309430Bxq.LJ();
        if (isAnchor()) {
            Kg(getRoom().getId());
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("room playModes = ");
            ILinkerDetail linkerDetail = getRoom().getLinkerDetail();
            if (linkerDetail != null) {
                playModes2 = linkerDetail.getPlayModes();
            }
            sb.append(playModes2);
            ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
            ILinkerDetail linkerDetail2 = getRoom().getLinkerDetail();
            if (linkerDetail2 != null && (playModes = linkerDetail2.getPlayModes()) != null && playModes.contains(5L)) {
                Lg(false, true);
            } else {
                removePreGetEnterInfoObserver();
            }
            if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
                Kg(getRoom().getId());
            }
        }
        if (!isAnchor() && C306670BtO.LIZ && (iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (observableObserveCurrentUserAttr = iMiddlewareUserCenterUser.observeCurrentUserAttr()) != null && (observableObserveOn = observableObserveCurrentUserAttr.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe3 = observableObserveOn.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS887S0100000_3(this, 87), 153))) != null) {
            bind(disposableSubscribe3);
        }
        new C306770BtY(this);
        C306580BtF.k.getClass();
        C306580BtF c306580BtFLIZIZ = C306570BtE.LIZIZ();
        if (c306580BtFLIZIZ != null && (interfaceC1162204ZtAl1 = c306580BtFLIZIZ.al1()) != null && (observableOnValueChanged = interfaceC1162204ZtAl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 313), 153))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.h);
        }
        if (this.a == SceneType.SCENE_VIDEO_TALKROOM) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("action_type", "guest_battle_video_dynamic_true");
            linkedHashMap.put("card_type", "main");
            linkedHashMap.put("biz_id", "guest_battle");
            MiddlewareLiveLogger.inst().sendLog("livesdk_multilink_dynamic_element", linkedHashMap, IRoom.class, C274780Aj3.class);
        }
    }

    /* renamed from: com.bytedance.android.live.liveinteract.revenue.battle.GuestBattleWidget$onCreate$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C312290C5w, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, GuestBattleWidget.class, "onVoiceSceneChanged", "onVoiceSceneChanged(Lcom/bytedance/android/livesdk/chatroom/viewmodel/SwitchSceneEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C312290C5w c312290C5w) {
            invoke2(c312290C5w);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C312290C5w p0) {
            String strLJJIII;
            Intrinsics.checkNotNullParameter(p0, "p0");
            GuestBattleWidget guestBattleWidget = (GuestBattleWidget) this.receiver;
            int i = guestBattleWidget.b;
            int iIntValue = guestBattleWidget.c;
            if (iIntValue == 0) {
                Integer numLJI = C309430Bxq.LJI();
                if (numLJI != null) {
                    iIntValue = numLJI.intValue();
                } else {
                    iIntValue = 0;
                }
            }
            int i2 = p0.LIZ;
            guestBattleWidget.b = i2;
            int i3 = p0.LIZIZ;
            guestBattleWidget.c = i3;
            if (i != 0) {
                if (i == i2) {
                    if (iIntValue != i3) {
                        if (LinkMicUILayout.isVoiceChat1v8(iIntValue) && i3 == 26) {
                            return;
                        }
                        if ((iIntValue == 26 && LinkMicUILayout.isVoiceChat1v8(i3)) || GuestBattleWidget.Jg(iIntValue, guestBattleWidget.c)) {
                            return;
                        }
                        int i4 = guestBattleWidget.c;
                        if (iIntValue == 27) {
                            if (i4 == 30) {
                                return;
                            }
                        } else if (iIntValue == 30 && i4 == 27) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (!guestBattleWidget.vh().LIZ() || p0.LIZIZ == 24) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("voiceSceneChangedTo ");
                sb.append(p0.LIZ);
                guestBattleWidget.Dh(StringBuilderCache.release(sb));
                IGuestBattleInfo iGuestBattleInfo = guestBattleWidget.vh().LIZ;
                if (!guestBattleWidget.isAnchor()) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1199ba);
                } else {
                    strLJJIII = "";
                }
                iGuestBattleInfo.setFinishToast(strLJJIII);
                iGuestBattleInfo.setFinishReason(4);
                IGuestBattleInfo iGuestBattleInfoUh = guestBattleWidget.uh();
                if (iGuestBattleInfoUh != null) {
                    iGuestBattleInfoUh.setFinishReason(4);
                }
                guestBattleWidget.n.LIZIZ(new C309180BxR(guestBattleWidget.vh().LIZ));
            }
        }
    }

    /* renamed from: com.bytedance.android.live.liveinteract.revenue.battle.GuestBattleWidget$onCreate$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<C0C5M, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, GuestBattleWidget.class, "onVideoSceneChanged", "onVideoSceneChanged(Lcom/bytedance/android/livesdk/chatroom/viewmodel/SwitchSceneWithPlayModeEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0C5M c0c5m) {
            invoke2(c0c5m);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0C5M p0) {
            String strLJJIII;
            Intrinsics.checkNotNullParameter(p0, "p0");
            GuestBattleWidget guestBattleWidget = (GuestBattleWidget) this.receiver;
            int i = guestBattleWidget.b;
            int i2 = p0.LIZ;
            guestBattleWidget.b = i2;
            if (i != 0 && i != i2 && guestBattleWidget.vh().LIZ() && p0.LIZJ != 24) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("videoSceneChangeTo ");
                sb.append(p0.LIZ);
                sb.append(' ');
                sb.append(p0.LIZIZ);
                guestBattleWidget.Dh(StringBuilderCache.release(sb));
                IGuestBattleInfo iGuestBattleInfo = guestBattleWidget.vh().LIZ;
                if (!guestBattleWidget.isAnchor()) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1199ba);
                } else {
                    strLJJIII = "";
                }
                iGuestBattleInfo.setFinishToast(strLJJIII);
                guestBattleWidget.vh().LIZ.setFinishReason(4);
                IGuestBattleInfo iGuestBattleInfoUh = guestBattleWidget.uh();
                if (iGuestBattleInfoUh != null) {
                    iGuestBattleInfoUh.setFinishReason(4);
                }
                guestBattleWidget.n.LIZIZ(new C309180BxR(guestBattleWidget.vh().LIZ));
            }
        }
    }

    public final boolean bind(Disposable disposable) {
        return this.h.add(disposable);
    }

    public final void Bh(IGuestBattleInfo iGuestBattleInfo) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        Hh(iGuestBattleInfo);
        C306580BtF c306580BtF = this.o;
        if (c306580BtF != null && (interfaceC1162204ZtAl1 = c306580BtF.al1()) != null) {
            interfaceC1162204ZtAl1.setValue(Integer.valueOf(iGuestBattleInfo.getBattleStatus()));
        }
    }

    @Override // X.InterfaceC306560BtD
    public final void H4(String requestPage) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        if (this.context != null) {
            this.s = requestPage;
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C303430BoA.LIZ(context, requestPage);
            C306710BtS.LJ(requestPage);
        }
    }

    @Override // X.InterfaceC307520Bul
    public final void tryStopPlayMode(HashMap<String, Object> map) {
        Integer num = (Integer) map.get(MiPushCommandMessage.KEY_REASON);
        if (num != null) {
            th(num.intValue());
        }
    }

    public GuestBattleWidget(SceneType sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        this.a = sceneType;
        this.h = new CompositeDisposable();
        this.f5953m = C309430Bxq.LJIIJ();
        this.n = new GuestBattleStateMachine(new GuestBattleWidget$stateMachine$1(this));
        this.s = "";
        this.f5954t = 0;
    }

    public final void Dh(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetBattleStatus reason=");
        sb.append(reason);
        sb.append(" currentState=");
        sb.append(vh());
        ALogger.w("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
        if (vh().LIZ() && isAnchor()) {
            th(4);
        }
        Ig();
    }

    public final void Fh(IGuestBattleInfo iGuestBattleInfo) {
        Ig();
        long j = 1000;
        long finishTime = iGuestBattleInfo.getFinishTime() - (iGuestBattleInfo.getCurrentTime() / j);
        this.j = System.currentTimeMillis() + (j * finishTime);
        this.e = Observable.timer(finishTime, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 316), 153));
    }

    public final void Ih(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#updateStage# currentStage:");
        sb.append(this.r);
        sb.append(", newStage:");
        sb.append(i);
        ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
        if (this.r == i) {
            return;
        }
        this.r = i;
    }

    @Override // X.InterfaceC306560BtD
    public final void B8(String requestPage) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showManagerDialog-requestPage=");
        sb.append(requestPage);
        ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
        this.s = requestPage;
        if (new SSettingKey<Boolean>() { // from class: X.0Bx6
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("type", "open_icon_click");
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("request_page", requestPage);
            jsonObject.add(MiPushMessage.KEY_EXTRA, jsonObject2);
            InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
            if (interfaceC314510CEkDynamicService != null) {
                interfaceC314510CEkDynamicService.X3("guest_battle", jsonObject, "playmode_action", false);
                return;
            }
            return;
        }
        Context context = this.context;
        if (context != null) {
            C303430BoA.LIZ(context, requestPage);
            C306710BtS.LJ(requestPage);
        }
    }

    public final void Kg(long j) {
        Single<C12M5<IGuestBattleConfig>> singleFetchGuestBattleConfig = ((LinkGuestBattleApi) LiveClient.get().getService(LinkGuestBattleApi.class)).fetchGuestBattleConfig(j);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = singleFetchGuestBattleConfig.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 48), 153), new AConsumerS94S0100000_6((Function1) AFLambdaS357S0000000_5.get$arr$(20), 153));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        bind(disposableSubscribe);
    }

    public final void wh(IGuestBattleInfo iGuestBattleInfo) {
        long jCurrentTimeMillis;
        String str;
        if (isAnchor()) {
            return;
        }
        if (this.i > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.i;
        } else {
            jCurrentTimeMillis = 0;
        }
        long battleId = iGuestBattleInfo.getBattleId();
        HashMap map = new HashMap();
        map.put("user_cnt", String.valueOf(C309430Bxq.LJJJI()));
        map.put("game_name", "bomb");
        map.put("game_id", String.valueOf(battleId));
        map.put("duration", String.valueOf(jCurrentTimeMillis / 1000));
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        if (TalkRoomLogUtils.LJJIIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("if_enlarge", str);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_connection_game_duration", map, IRoom.class);
        this.i = 0L;
    }

    public static void Hh(IGuestBattleInfo iGuestBattleInfo) {
        String str;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#GuestBattleDebug# [updateDressId] dressId= ");
        sb.append(iGuestBattleInfo.getDressId());
        ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
        if (iGuestBattleInfo.getDressId() != null) {
            C306580BtF.k.getClass();
            C306580BtF c306580BtFLIZIZ = C306570BtE.LIZIZ();
            if (c306580BtFLIZIZ != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c306580BtFLIZIZ.j.LIZ(c306580BtFLIZIZ, C306580BtF.l[8])) != null) {
                str = (String) interfaceC1162304Zu2.getValue();
            } else {
                str = null;
            }
            String dressId = iGuestBattleInfo.getDressId();
            C306580BtF c306580BtFLIZIZ2 = C306570BtE.LIZIZ();
            if (c306580BtFLIZIZ2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c306580BtFLIZIZ2.j.LIZ(c306580BtFLIZIZ2, C306580BtF.l[8])) != null) {
                String dressId2 = iGuestBattleInfo.getDressId();
                if (dressId2 == null) {
                    dressId2 = "";
                }
                interfaceC1162304Zu.setValue(dressId2);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#GuestBattleDebug# [updateDressId] currentDressId= ");
            sb2.append(str);
            sb2.append(" newDressId=");
            sb2.append(dressId);
            ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.AbstractC307930BvQ, X.InterfaceC307520Bul
    public final C307460Buf isCanOpen(HashMap<String, Object> map) {
        boolean z;
        Boolean boolLIZ;
        Object obj;
        boolean zBooleanValue;
        int i;
        InterfaceC309410Bxo interfaceC309410BxoLJIIL = C1635900sYz.LJIIL();
        if (interfaceC309410BxoLJIIL != null && interfaceC309410BxoLJIIL.Q31()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            IncompatibleTag incompatibleTag = IncompatibleTag.PLAY_MODE;
            int playModeKey = getPlayModeKey();
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a191);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            return new C307460Buf(incompatibleTag, playModeKey, false, "giftVote", strLJJIII);
        }
        if (getRoom().isLiveTypeAudio()) {
            boolLIZ = C0C07.LL.LIZ();
        } else {
            boolLIZ = C0C07.LLJJJ.LIZ();
        }
        if (!boolLIZ.booleanValue()) {
            IncompatibleTag incompatibleTag2 = IncompatibleTag.PLAY_MODE;
            int playModeKey2 = getPlayModeKey();
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a190);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            return new C307460Buf(incompatibleTag2, playModeKey2, false, "gift", strLJJIII2);
        }
        if (map != null) {
            obj = map.get("anchorEnable");
        } else {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Boolean boolLIZ2 = LiveInfraPluginProperties.LINK_MIC_GUEST_BATTLE_ANCHOR_ENABLE.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ2, "getValue(...)");
            zBooleanValue = boolLIZ2.booleanValue();
        }
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (zBooleanValue) {
            i = 1;
        } else {
            i = 2;
        }
        if (linkUserInfoCenter != null && linkUserInfoCenter.LIZJ() >= i) {
            return super.isCanOpen(map);
        }
        IncompatibleTag incompatibleTag3 = IncompatibleTag.PLAY_MODE;
        int playModeKey3 = getPlayModeKey();
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f1199be, Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
        return new C307460Buf(incompatibleTag3, playModeKey3, false, "cnt", strLJJIIJ);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Integer num;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "data_room_audio_chat_ui_layout") && (num = (Integer) kVData.getData()) != null) {
            int iIntValue = num.intValue();
            int i = this.f5953m;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uiLayout change, currentUiLayout=");
            sb.append(i);
            sb.append(", newUiLayout=");
            sb.append(iIntValue);
            ALogger.d("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
            if (iIntValue != i) {
                this.f5953m = iIntValue;
                if (vh().LIZ() && iIntValue != 24) {
                    if (LinkMicUILayout.isVoiceChat1v8(i) && iIntValue == 26) {
                        return;
                    }
                    if ((i == 26 && LinkMicUILayout.isVoiceChat1v8(iIntValue)) || Jg(i, iIntValue)) {
                        return;
                    }
                    if (i == 27) {
                        if (iIntValue == 30) {
                            return;
                        }
                    } else if (i == 30 && iIntValue == 27) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("voiceChatPlayMode ");
                    sb2.append(i);
                    sb2.append(" -> ");
                    sb2.append(iIntValue);
                    Dh(StringBuilderCache.release(sb2));
                    IGuestBattleInfo iGuestBattleInfo = vh().LIZ;
                    iGuestBattleInfo.setFinishToast(C1621630sBy.LJJIII(R.string.__res_0x7f1199ba));
                    iGuestBattleInfo.setFinishReason(4);
                    IGuestBattleInfo iGuestBattleInfoUh = uh();
                    if (iGuestBattleInfoUh != null) {
                        iGuestBattleInfoUh.setFinishReason(4);
                    }
                    this.n.LIZIZ(new C309180BxR(iGuestBattleInfo));
                }
            }
        }
    }

    public final void th(int i) {
        IGuestBattleInfo iGuestBattleInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try finish guest battle reason=");
        sb.append(i);
        ALogger.w("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
        if (!this.n.LIZ().LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("battle already finished ");
            sb2.append(uh());
            ALogger.e("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb2));
            return;
        }
        AbstractC308950Bx4 abstractC308950Bx4Vh = vh();
        if (abstractC308950Bx4Vh != null && (iGuestBattleInfo = abstractC308950Bx4Vh.LIZ) != null) {
            iGuestBattleInfo.setFinishReason(i);
        }
        IGuestBattleInfo iGuestBattleInfoUh = uh();
        if (iGuestBattleInfoUh != null) {
            iGuestBattleInfoUh.setFinishReason(i);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<IGuestBattleInfoResponse>> singleFinishBattle = ((LinkGuestBattleApi) LiveClient.get().getService(LinkGuestBattleApi.class)).finishBattle(getRoom().getId(), i);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC1419010mvA) singleFinishBattle.compose(new C945080aal()).as(C1634230sWI.LJ(C1295704vQ.LIZIZ(this.context)))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS8S0101100_6(i, this, jCurrentTimeMillis, 9), 153), new AConsumerS94S0100000_6((Function1) new ALambdaS8S0101100_6(this, i, jCurrentTimeMillis, 10), 153));
    }

    @Override // X.InterfaceC307520Bul
    public final void tryStartPlayMode(HashMap<String, Object> map) {
        int iIntValue;
        String str;
        Integer num = (Integer) map.get("duration");
        Boolean bool = (Boolean) map.get("anchorEnable");
        Integer num2 = (Integer) map.get("loserNum");
        Integer num3 = (Integer) map.get("scoreType");
        Integer num4 = (Integer) map.get("uiType");
        if (num != null && bool != null && num2 != null && num3 != null) {
            int iIntValue2 = num.intValue();
            boolean zBooleanValue = bool.booleanValue();
            int iIntValue3 = num2.intValue();
            int iIntValue4 = num3.intValue();
            if (num4 != null) {
                iIntValue = num4.intValue();
            } else {
                iIntValue = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start guest battle duration=");
            sb.append(iIntValue2);
            sb.append(",anchorEnable：");
            sb.append(zBooleanValue);
            ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
            if (this.q) {
                ALogger.i("[GuestBattle]GuestBattleWidget", "start guest battle return, cause: isWaitingStartGuestBattle");
                return;
            }
            this.q = true;
            C306580BtF.k.getClass();
            if (C306570BtE.LIZLLL()) {
                str = "stop";
            } else {
                C306580BtF c306580BtFLIZIZ = C306570BtE.LIZIZ();
                if (c306580BtFLIZIZ != null && c306580BtFLIZIZ.al1().getValue().intValue() == 2) {
                    str = "restart_game";
                } else {
                    str = "new_game";
                }
            }
            String str2 = this.s;
            long jCurrentTimeMillis = System.currentTimeMillis();
            LiveTracingMonitor.EventModule eventModule = C308930Bx2.LIZ;
            ALogger.d("GuestBattleFullLinkMonitor", "createGuestBattleApiRequest");
            C308920Bx1 c308920Bx1 = C308930Bx2.LIZLLL;
            c308920Bx1.LIZIZ = System.currentTimeMillis() - c308920Bx1.LIZ;
            c308920Bx1.LJIIJJI.onNext(Unit.INSTANCE);
            Single<C12M5<IGuestBattleInfoResponse>> singleOpenBattle = ((LinkGuestBattleApi) LiveClient.get().getService(LinkGuestBattleApi.class)).openBattle(getRoom().getId(), iIntValue2, zBooleanValue, iIntValue3, iIntValue4, iIntValue);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = singleOpenBattle.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS0S2114100_6(this, jCurrentTimeMillis, iIntValue2, iIntValue3, str, zBooleanValue, iIntValue4, iIntValue, str2, 0), 153), new AConsumerS94S0100000_6((Function1) new ALambdaS0S2114100_6(this, iIntValue2, iIntValue3, str, zBooleanValue, iIntValue4, iIntValue, str2, jCurrentTimeMillis, 1), 153));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            bind(disposableSubscribe);
            return;
        }
        ALogger.e("[GuestBattle]GuestBattleWidget", "tryStartPlayMode failed, cause: invalid params");
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        int battleStage;
        List<? extends IGuestBattleInfo.IBattleResult> arrayList;
        C2461009dt c2461009dt;
        int i;
        InterfaceC1162304Zu interfaceC1162304Zu;
        String str;
        List<? extends IGuestBattleInfo.IBattleResult> arrayList2;
        boolean z;
        String ownerUserIdString;
        IPlayModeGuideBubbleContent playModeGuideBubbleContent;
        final IPlayModeGuideBubbleContent playModeGuideBubbleContent2;
        IText text;
        String strLJJIII;
        if (iMessage instanceof ILinkMicGuideMessageBridge) {
            ILinkMicGuideMessageBridge iLinkMicGuideMessageBridge = (ILinkMicGuideMessageBridge) iMessage;
            if (iLinkMicGuideMessageBridge.getGuidelineType() == 7) {
                IGuestBattleBubbleGuideContent guestBattleBubbleGuideContent = iLinkMicGuideMessageBridge.getGuestBattleBubbleGuideContent();
                if (guestBattleBubbleGuideContent != null) {
                    text = guestBattleBubbleGuideContent.getText();
                } else {
                    text = null;
                }
                if (text == null || (strLJJIII = text.getDefaultPattern()) == null) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1199af);
                }
                this.dataCenter.lambda$put$1("cmd_show_self_bubble_on_openplatform_behavior", new IconBubbleCommand(strLJJIII, null, null, 5, null, null, 1001, 0, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, "fight")), 1, null, null, null));
            } else if (iLinkMicGuideMessageBridge.getGuidelineType() == 13 && (playModeGuideBubbleContent = iLinkMicGuideMessageBridge.getPlayModeGuideBubbleContent()) != null && playModeGuideBubbleContent.getPlayMode() == 40 && (playModeGuideBubbleContent2 = iLinkMicGuideMessageBridge.getPlayModeGuideBubbleContent()) != null && playModeGuideBubbleContent2.getRichText() != null) {
                AnonymousClass0671.LIZ.getClass();
                C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
                IText richText = playModeGuideBubbleContent2.getRichText();
                Intrinsics.checkNotNullExpressionValue(richText, "getRichText(...)");
                c1596210rWy.LJ(richText, null, new C15812060x(0.0f), new InterfaceC1596470rXO() { // from class: X.0BwQ
                    @Override // X.InterfaceC1596470rXO
                    public final void LIZ(IImageModel model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                    }

                    @Override // X.InterfaceC1596470rXO
                    public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                        Intrinsics.checkNotNullParameter(spannable, "spannable");
                        Intrinsics.checkNotNullParameter(info, "info");
                        IconBubbleCommand iconBubbleCommand = new IconBubbleCommand(null, playModeGuideBubbleContent2.getRichText(), playModeGuideBubbleContent2.getSchema(), 5, null, null, 1, 0, playModeGuideBubbleContent2.getExtra(), 1, null, null, null);
                        iconBubbleCommand.LJIILIIL = spannable;
                        DataCenter dataCenter = this.dataCenter;
                        if (dataCenter != null) {
                            dataCenter.lambda$put$1("cmd_show_self_bubble_on_openplatform_behavior", iconBubbleCommand);
                        }
                    }
                });
            }
        }
        if (iMessage instanceof IGuestBattleMessage) {
            IGuestBattleMessage iGuestBattleMessage = (IGuestBattleMessage) iMessage;
            IGuestBattleInfo battleInfo = iGuestBattleMessage.getBattleInfo();
            switch (iGuestBattleMessage.getMsgType()) {
                case 1:
                    str = "create_msg";
                    break;
                case 2:
                    str = "update_msg";
                    break;
                case 3:
                    str = "show_result_msg";
                    break;
                case 4:
                    str = "finish_msg";
                    break;
                case 5:
                    str = "pause_msg";
                    break;
                case 6:
                    str = "resume_msg";
                    break;
                default:
                    str = "";
                    break;
            }
            battleInfo.setSourceFrom(str);
            IGuestBattleInfo battleInfo2 = iGuestBattleMessage.getBattleInfo();
            List<IGuestBattleInfo.IBattleResult> rawResults = iGuestBattleMessage.getBattleInfo().getRawResults();
            if (rawResults == null || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) rawResults)) == null) {
                arrayList2 = new ArrayList<>();
            }
            battleInfo2.setResults(arrayList2);
            switch (iGuestBattleMessage.getMsgType()) {
                case 1:
                    IGuestBattleInfo battleInfo3 = iGuestBattleMessage.getBattleInfo();
                    Intrinsics.checkNotNullExpressionValue(battleInfo3, "getBattleInfo(...)");
                    if (C308930Bx2.LIZLLL()) {
                        ALogger.d("GuestBattleFullLinkMonitor", "receiveStartGuestBattleMsg");
                        C308920Bx1 c308920Bx1 = C308930Bx2.LIZLLL;
                        c308920Bx1.LIZLLL = System.currentTimeMillis() - c308920Bx1.LIZ;
                        c308920Bx1.LJIILIIL.onNext(Unit.INSTANCE);
                    }
                    IGuestBattleInfo iGuestBattleInfoUh = uh();
                    if (iGuestBattleInfoUh != null && iGuestBattleInfoUh.getBattleId() == battleInfo3.getBattleId() && this.n.LIZ().LIZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("battle has created ");
                        sb.append(battleInfo3);
                        sb.append(" current=");
                        sb.append(uh());
                        ALogger.e("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
                        break;
                    } else {
                        List<IGuestBattleInfo.IBattleResult> rawResults2 = battleInfo3.getRawResults();
                        if (rawResults2 != null) {
                            AbstractC308950Bx4 abstractC308950Bx4Vh = vh();
                            abstractC308950Bx4Vh.getClass();
                            if (!(abstractC308950Bx4Vh instanceof C309390Bxm)) {
                                vh().getClass();
                            }
                            Iterator<T> it = rawResults2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Object next = it.next();
                                    String guestIdStr = ((IGuestBattleInfo.IBattleResult) next).getGuestIdStr();
                                    IRoom room = getRoom();
                                    if (room != null) {
                                        ownerUserIdString = room.getOwnerUserIdString();
                                    } else {
                                        ownerUserIdString = null;
                                    }
                                    if (Intrinsics.areEqual(guestIdStr, ownerUserIdString)) {
                                        if (next != null) {
                                            z = true;
                                        }
                                    }
                                }
                            }
                            z = false;
                            PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LINK_MIC_GUEST_BATTLE_ANCHOR_ENABLE;
                            Boolean boolValueOf = Boolean.valueOf(z);
                            pluginProperty.getClass();
                            C289910BHu.LJ(pluginProperty, boolValueOf);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("#GuestBattleDebug# [checkAnchorEnable] enable: ");
                            sb2.append(z);
                            ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb2));
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("GuestBattle.Message.onBattleCreateMsg.Receive ");
                        sb3.append(battleInfo3);
                        ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb3));
                        C309420Bxp c309420Bxp = C309420Bxp.LIZ;
                        String currentState = vh().LIZIZ;
                        Intrinsics.checkNotNullParameter(currentState, "currentState");
                        if (C309420Bxp.LJIIZILJ()) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("battle_info", battleInfo3);
                            jSONObject.put("current_state", currentState);
                            c309420Bxp.LJIJJ("receive_battle_create_msg", jSONObject);
                            C0CB7.LJLJJL("receive_battle_create_msg", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))));
                        }
                        this.n.LIZIZ(new C309150BxO(battleInfo3));
                        Ih(battleInfo3.getBattleStage());
                        break;
                    }
                    break;
                case 2:
                    xh(iGuestBattleMessage.getBattleInfo(), iGuestBattleMessage.getUpdateContent());
                    break;
                case 3:
                    IGuestBattleInfo battleInfo4 = iGuestBattleMessage.getBattleInfo();
                    Intrinsics.checkNotNullExpressionValue(battleInfo4, "getBattleInfo(...)");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("GuestBattle.Message.onBattleShowResultMsg.Receive ");
                    sb4.append(battleInfo4);
                    ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb4));
                    C309420Bxp c309420Bxp2 = C309420Bxp.LIZ;
                    String currentState2 = vh().LIZIZ;
                    Intrinsics.checkNotNullParameter(currentState2, "currentState");
                    if (C309420Bxp.LJIIZILJ()) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("battle_info", battleInfo4);
                        jSONObject2.put("current_state", currentState2);
                        c309420Bxp2.LJIJJ("receive_show_result_msg", jSONObject2);
                        C0CB7.LJLJJL("receive_show_result_msg", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2))));
                    }
                    this.n.LIZIZ(new C309210BxU(battleInfo4));
                    Ih(battleInfo4.getBattleStage());
                    break;
                case 4:
                    IGuestBattleInfo battleInfo5 = iGuestBattleMessage.getBattleInfo();
                    if (battleInfo5 == null) {
                        battleInfo5 = (IGuestBattleInfo) C21248617yr.LIZLLL(IGuestBattleInfo.class);
                    }
                    IGuestBattleInfo iGuestBattleInfoUh2 = uh();
                    if (iGuestBattleInfoUh2 != null && iGuestBattleInfoUh2.getBattleId() == battleInfo5.getBattleId()) {
                        this.p = iGuestBattleMessage.getFinishContent();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("GuestBattle.Message.onBattleFinishMsg.Receive ");
                        sb5.append(battleInfo5);
                        ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb5));
                        C309420Bxp c309420Bxp3 = C309420Bxp.LIZ;
                        String currentState3 = vh().LIZIZ;
                        Intrinsics.checkNotNullParameter(battleInfo5, "battleInfo");
                        Intrinsics.checkNotNullParameter(currentState3, "currentState");
                        if (C309420Bxp.LJIIZILJ()) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("battle_info", battleInfo5);
                            jSONObject3.put("current_state", currentState3);
                            c309420Bxp3.LJIJJ("receive_battle_finish_msg", jSONObject3);
                            C0CB7.LJLJJL("receive_battle_finish_msg", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3))));
                        }
                        battleInfo5.setFinishToast(iGuestBattleMessage.getFinishToast());
                        this.n.LIZIZ(new C309170BxQ(battleInfo5));
                        if (isAnchor()) {
                            LiveTracingMonitor.EventModule eventModule = C308930Bx2.LIZ;
                            JSONObject jSONObject4 = new JSONObject();
                            C308930Bx2.LIZJ(iGuestBattleMessage.getBattleInfo(), jSONObject4);
                            jSONObject4.put(MiPushCommandMessage.KEY_REASON, iGuestBattleMessage.getFinishToast());
                            C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.ReceiveFinishGuestBattleMsg, jSONObject4, C308930Bx2.LIZ, 0, null, false, null, 120);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("receiveFinishGuestBattleMsg, reason: ");
                            sb6.append(iGuestBattleMessage.getFinishToast());
                            ALogger.d("GuestBattleFullLinkMonitor", StringBuilderCache.release(sb6));
                        }
                        Ih(0);
                        ALogger.i("GuestBattleChest", "Battle Finish!");
                        this.dataCenter.lambda$put$1("data_adjust_public_screen_for_subtitle", 0);
                        break;
                    } else {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("battle finish id different ");
                        sb7.append(battleInfo5);
                        sb7.append("  current=");
                        sb7.append(uh());
                        ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb7));
                        break;
                    }
                    break;
                case 5:
                    IGuestBattleInfo battleInfo6 = iGuestBattleMessage.getBattleInfo();
                    if (battleInfo6 == null) {
                        battleInfo6 = (IGuestBattleInfo) C21248617yr.LIZLLL(IGuestBattleInfo.class);
                    }
                    IGuestBattleInfo iGuestBattleInfoUh3 = uh();
                    if (iGuestBattleInfoUh3 != null && iGuestBattleInfoUh3.getBattleId() == battleInfo6.getBattleId()) {
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("GuestBattle.Message.onBattlePauseMsg.Receive ");
                        sb8.append(battleInfo6);
                        ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb8));
                        C309420Bxp c309420Bxp4 = C309420Bxp.LIZ;
                        String currentState4 = vh().LIZIZ;
                        Intrinsics.checkNotNullParameter(battleInfo6, "battleInfo");
                        Intrinsics.checkNotNullParameter(currentState4, "currentState");
                        if (C309420Bxp.LJIIZILJ()) {
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("battle_info", battleInfo6);
                            jSONObject5.put("current_state", currentState4);
                            c309420Bxp4.LJIJJ("receive_battle_pause_msg", jSONObject5);
                        }
                        this.n.LIZIZ(new C309140BxN(battleInfo6));
                        Ih(battleInfo6.getBattleStage());
                        break;
                    } else {
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("battle pause id different ");
                        sb9.append(battleInfo6);
                        sb9.append("  current=");
                        sb9.append(uh());
                        ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb9));
                        break;
                    }
                case 6:
                    IGuestBattleInfo battleInfo7 = iGuestBattleMessage.getBattleInfo();
                    if (battleInfo7 == null) {
                        battleInfo7 = (IGuestBattleInfo) C21248617yr.LIZLLL(IGuestBattleInfo.class);
                    }
                    IGuestBattleInfo iGuestBattleInfoUh4 = uh();
                    if (iGuestBattleInfoUh4 != null && iGuestBattleInfoUh4.getBattleId() == battleInfo7.getBattleId()) {
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("GuestBattle.Message.onBattleResumeMsg.Receive ");
                        sb10.append(battleInfo7);
                        ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb10));
                        C309420Bxp c309420Bxp5 = C309420Bxp.LIZ;
                        String currentState5 = vh().LIZIZ;
                        Intrinsics.checkNotNullParameter(battleInfo7, "battleInfo");
                        Intrinsics.checkNotNullParameter(currentState5, "currentState");
                        if (C309420Bxp.LJIIZILJ()) {
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put("battle_info", battleInfo7);
                            jSONObject6.put("current_state", currentState5);
                            c309420Bxp5.LJIJJ("receive_battle_resume_msg", jSONObject6);
                        }
                        this.n.LIZIZ(new C309200BxT(battleInfo7));
                        Ih(battleInfo7.getBattleStage());
                        break;
                    } else {
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append("battle resume id different ");
                        sb11.append(battleInfo7);
                        sb11.append("  current=");
                        sb11.append(uh());
                        ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb11));
                        break;
                    }
            }
        } else if (iMessage instanceof IGuestBattleScoreMessage) {
            IGuestBattleScoreMessage iGuestBattleScoreMessage = (IGuestBattleScoreMessage) iMessage;
            IGuestBattleInfo battleInfo8 = iGuestBattleScoreMessage.getBattleInfo();
            boolean zCrownUpgrade = iGuestBattleScoreMessage.crownUpgrade();
            IGuestBattleUpdateContent iGuestBattleUpdateContent = (IGuestBattleUpdateContent) C21248617yr.LIZLLL(IGuestBattleUpdateContent.class);
            iGuestBattleUpdateContent.setCrownUpgrade(zCrownUpgrade);
            if (battleInfo8 != null) {
                List<IGuestBattleInfo.IBattleResult> rawResults3 = battleInfo8.getRawResults();
                if (rawResults3 == null || (arrayList = CollectionsKt___CollectionsKt.toList(rawResults3)) == null) {
                    arrayList = new ArrayList<>();
                }
                battleInfo8.setResults(arrayList);
                xh(battleInfo8, iGuestBattleUpdateContent);
            }
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("onBattleScoreUpdateMsg.message:");
            sb12.append(iGuestBattleScoreMessage);
            ALogger.d("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb12));
            if (battleInfo8 != null) {
                battleStage = battleInfo8.getBattleStage();
            } else {
                battleStage = 0;
            }
            Ih(battleStage);
        }
        if (iMessage instanceof ILinkmicPlaymodeMessage) {
            ILinkmicPlaymodeMessage iLinkmicPlaymodeMessage = (ILinkmicPlaymodeMessage) iMessage;
            if (Intrinsics.areEqual(iLinkmicPlaymodeMessage.getWrdsSubKeyFlex(), "ChestGameSubSyncKey")) {
                List<C2461009dt> linkmicChestGameStatusList = iLinkmicPlaymodeMessage.getLinkmicChestGameStatusList();
                if (linkmicChestGameStatusList != null) {
                    c2461009dt = linkmicChestGameStatusList.get(0);
                } else {
                    c2461009dt = null;
                }
                C306580BtF c306580BtF = this.o;
                if (c306580BtF != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c306580BtF.f.LIZ(c306580BtF, C306580BtF.l[4])) != null) {
                    interfaceC1162304Zu.setValue(c2461009dt);
                }
                if (c2461009dt != null && this.f5954t == c2461009dt.c) {
                    return;
                }
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("data_adjust_public_screen_for_subtitle", 0);
                }
                if (c2461009dt == null) {
                    i = 0;
                } else {
                    i = c2461009dt.c;
                }
                this.f5954t = i;
            }
        }
    }

    public static boolean Jg(int i, int i2) {
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAnchorManualUiLayout() == 22) {
            if (i == 22 && LinkMicUILayout.isVoiceChat1v8(i2)) {
                return true;
            }
            if (LinkMicUILayout.isVoiceChat1v8(i) && i2 == 22) {
                return true;
            }
            if (i == 26 && i2 == 22) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Eh(JsonObject jsonObject, String str) {
        JsonObject jsonObject2 = new JsonObject();
        if (jsonObject != null) {
            jsonObject2.add("data", jsonObject);
        }
        InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
        if (interfaceC314510CEkDynamicService != null) {
            interfaceC314510CEkDynamicService.X3("guest_battle", jsonObject2, str, false);
        }
    }

    @Override // X.AbstractC307930BvQ
    public final void onPreGetEnterInfo(EnterRoomInfoResult enterRoomInfoResult, boolean z) {
        FlexModel flexOriginInstance;
        IGuestBattleInfo iGuestBattleInfo;
        LinkmicPlayModeInfo linkmicPlayModeInfo;
        IGuestBattleInfo battleInfo;
        if (enterRoomInfoResult != null && (linkmicPlayModeInfo = enterRoomInfoResult.getLinkmicPlayModeInfo()) != null && (battleInfo = linkmicPlayModeInfo.getBattleInfo()) != null) {
            flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(battleInfo);
        } else {
            flexOriginInstance = null;
        }
        if ((flexOriginInstance instanceof IGuestBattleInfo) && (iGuestBattleInfo = (IGuestBattleInfo) flexOriginInstance) != null) {
            if (z) {
                ALogger.i("PlayMode_PreEnter_Listen", "onAsyncGetEnterInfo--嘉宾作战命中预加载异步到达");
            } else {
                ALogger.i("PlayMode_PreEnter_Listen", "onAsyncGetEnterInfo--嘉宾作战命中预加载提前到达");
            }
            onPreGetEnterInfoUniversal(5);
            zh(iGuestBattleInfo, false);
            LinkmicPlayModeInfo linkmicPlayModeInfo2 = enterRoomInfoResult.getLinkmicPlayModeInfo();
            if (linkmicPlayModeInfo2 != null) {
                linkmicPlayModeInfo2.setBattleInfo(null);
            }
        }
    }

    public final void zh(IGuestBattleInfo battleInfo, boolean z) {
        List<? extends IGuestBattleInfo.IBattleResult> listEmptyList;
        String str;
        Intrinsics.checkNotNullParameter(battleInfo, "battleInfo");
        List<IGuestBattleInfo.IBattleResult> rawResults = battleInfo.getRawResults();
        if (rawResults == null || (listEmptyList = CollectionsKt___CollectionsKt.toMutableList((Collection) rawResults)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        battleInfo.setResults(listEmptyList);
        if (z) {
            str = "get_info_fallback";
        } else {
            str = "get_info";
        }
        battleInfo.setSourceFrom(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#GuestBattleDebug# onFetchGuestBattleInfo battleInfo=");
        sb.append(battleInfo);
        sb.append(" timeout=");
        sb.append(z);
        ALogger.e("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
        Hh(battleInfo);
        this.r = battleInfo.getBattleStage();
        this.n.LIZIZ(new C309190BxS(battleInfo));
    }

    public final void Lg(final boolean z, final boolean z2) {
        EnterRoomInfoResult enterRoomInfoResult;
        LinkmicPlayModeInfo linkmicPlayModeInfo;
        Pair<Boolean, Long> pairConsumeEnterInfoConfig = LinkMicPlayMode.consumeEnterInfoConfig(5);
        Boolean first = pairConsumeEnterInfoConfig.getFirst();
        pairConsumeEnterInfoConfig.getSecond();
        if (first.booleanValue() && !isAnchor() && !z) {
            DataCenter dataCenter = this.dataCenter;
            IGuestBattleInfo battleInfo = null;
            if (dataCenter != null) {
                enterRoomInfoResult = (EnterRoomInfoResult) dataCenter.get("data_room_enter_info", (String) null);
                if (enterRoomInfoResult != null && (linkmicPlayModeInfo = enterRoomInfoResult.getLinkmicPlayModeInfo()) != null) {
                    battleInfo = linkmicPlayModeInfo.getBattleInfo();
                }
            } else {
                enterRoomInfoResult = null;
            }
            onPreEnterConsume(enterRoomInfoResult);
            if (battleInfo != null) {
                ALogger.i("[GuestBattle]GuestBattleWidget", "[preEnterRoom] has got fight info from enter info, no need to fetch again");
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#GuestBattleDebug# [preEnterRoom] [fetchGuestBattleInfo] try fetch timeout=");
        sb.append(z);
        ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<IPlayModeInfoResponse>> playModeInfo = ((LinkGuestBattleApi) LiveClient.get().getService(LinkGuestBattleApi.class)).getPlayModeInfo(getRoom().getId(), true);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        setMGetPlayModeInfoDisposable(playModeInfo.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<C12M5<IPlayModeInfoResponse>, Unit>() { // from class: com.bytedance.android.live.liveinteract.revenue.battle.GuestBattleWidget$fetchGuestBattleInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C12M5<IPlayModeInfoResponse> c12m5) throws JSONException {
                IPlayModeInfoResponse iPlayModeInfoResponse;
                LinkmicPlayModeInfo linkmicPlayModeInfo2;
                IGuestBattleInfo battleInfo2;
                String toast;
                C12M5<IPlayModeInfoResponse> c12m52 = c12m5;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#GuestBattleDebug# [preEnterRoom] [fetchGuestBattleInfo] success duration ");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb2));
                this.onAsyncGetPlayModeInfo(5, z2);
                if (c12m52 != null && (iPlayModeInfoResponse = c12m52.LIZJ) != null && (linkmicPlayModeInfo2 = iPlayModeInfoResponse.getLinkmicPlayModeInfo()) != null && (battleInfo2 = linkmicPlayModeInfo2.getBattleInfo()) != null) {
                    C309420Bxp c309420Bxp = C309420Bxp.LIZ;
                    String currentState = this.vh().LIZIZ;
                    boolean z3 = z;
                    Intrinsics.checkNotNullParameter(currentState, "currentState");
                    if (z3) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("battle_info", battleInfo2);
                        jSONObject.put("current_state", currentState);
                        c309420Bxp.LJIJJ("fetch_battle_info_success", jSONObject);
                    }
                    this.zh(battleInfo2, z);
                    IPlayModeInfoResponse iPlayModeInfoResponse2 = c12m52.LIZJ;
                    String toast2 = null;
                    if (iPlayModeInfoResponse2 != null) {
                        toast = iPlayModeInfoResponse2.getToast();
                    } else {
                        toast = null;
                    }
                    if (!TextUtils.isEmpty(toast)) {
                        IPlayModeInfoResponse iPlayModeInfoResponse3 = c12m52.LIZJ;
                        if (iPlayModeInfoResponse3 != null) {
                            toast2 = iPlayModeInfoResponse3.getToast();
                        }
                        ToastUtil.centerToast(toast2);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 153), new AConsumerS94S0100000_6((Function1) new ALambdaS77S0110000_6(this, z, 15), 153)));
        Disposable mGetPlayModeInfoDisposable = getMGetPlayModeInfoDisposable();
        if (mGetPlayModeInfoDisposable != null) {
            bind(mGetPlayModeInfoDisposable);
        }
    }

    public final void xh(IGuestBattleInfo iGuestBattleInfo, IGuestBattleUpdateContent iGuestBattleUpdateContent) throws JSONException {
        boolean z;
        InterfaceC1162304Zu interfaceC1162304Zu;
        IGuestBattleInfo iGuestBattleInfoUh;
        if (iGuestBattleInfo == null) {
            return;
        }
        IGuestBattleInfo iGuestBattleInfoUh2 = uh();
        if (iGuestBattleInfoUh2 != null && iGuestBattleInfo.getBattleId() == iGuestBattleInfoUh2.getBattleId()) {
            z = true;
        } else {
            z = false;
        }
        long currentTime = 0;
        if (!z && (iGuestBattleInfoUh = uh()) != null && iGuestBattleInfoUh.getBattleId() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBattleUpdateMsg not same battle, msg:");
            sb.append(iGuestBattleInfo);
            sb.append(" current:");
            sb.append(uh());
            ALogger.e("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
            return;
        }
        IGuestBattleInfo iGuestBattleInfoUh3 = uh();
        if (iGuestBattleInfoUh3 != null) {
            currentTime = iGuestBattleInfoUh3.getCurrentTime();
        }
        if (currentTime > iGuestBattleInfo.getCurrentTime()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onBattleUpdateMsg timestamp invalid, msg:");
            sb2.append(iGuestBattleInfo);
            sb2.append(" current:");
            sb2.append(uh());
            ALogger.e("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb2));
            return;
        }
        AbstractC308950Bx4 abstractC308950Bx4Vh = vh();
        abstractC308950Bx4Vh.getClass();
        if (!(abstractC308950Bx4Vh instanceof C309390Bxm)) {
            AbstractC308950Bx4 abstractC308950Bx4Vh2 = vh();
            abstractC308950Bx4Vh2.getClass();
            if (!(abstractC308950Bx4Vh2 instanceof C309400Bxn) && !isAnchor()) {
                C309420Bxp c309420Bxp = C309420Bxp.LIZ;
                String currentState = vh().LIZIZ;
                Intrinsics.checkNotNullParameter(currentState, "currentState");
                if (C309420Bxp.LJIIZILJ()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("battle_info", iGuestBattleInfo);
                    jSONObject.put("current_state", currentState);
                    c309420Bxp.LJIJJ("update_msg_start_battle", jSONObject);
                }
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("#GuestBattleDebug# [onBattleUpdateMsg] push IM battleInfo: ");
        sb3.append(iGuestBattleInfo);
        sb3.append(". updateContent: ");
        sb3.append(iGuestBattleUpdateContent);
        ALogger.d("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb3));
        C306580BtF.k.getClass();
        C306580BtF c306580BtFLIZIZ = C306570BtE.LIZIZ();
        if (c306580BtFLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c306580BtFLIZIZ.i.LIZ(c306580BtFLIZIZ, C306580BtF.l[7])) != null) {
            interfaceC1162304Zu.setValue(Integer.valueOf((int) iGuestBattleInfo.getLoserNum()));
        }
        this.n.LIZIZ(new C309240BxX(iGuestBattleInfo));
        Ih(iGuestBattleInfo.getBattleStage());
    }

    public final void Ah(IGuestBattleInfo iGuestBattleInfo, boolean z, boolean z2) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        if (!z2) {
            this.l = System.currentTimeMillis();
        }
        this.i = System.currentTimeMillis();
        C306580BtF c306580BtF = this.o;
        if (c306580BtF != null && (interfaceC1162204ZtAl1 = c306580BtF.al1()) != null) {
            interfaceC1162204ZtAl1.setValue(1);
        }
        C306580BtF c306580BtF2 = this.o;
        if (c306580BtF2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c306580BtF2.d.LIZ(c306580BtF2, C306580BtF.l[2])) != null) {
            interfaceC1162304Zu.setValue(Long.valueOf(iGuestBattleInfo.getCurrentTime() / 1000));
        }
        Ig();
        if (z) {
            Fh(iGuestBattleInfo);
        }
        if (!isAnchor() && (Intrinsics.areEqual(iGuestBattleInfo.getSourceFrom(), "create_msg") || Intrinsics.areEqual(iGuestBattleInfo.getSourceFrom(), "update_msg"))) {
            long battleId = iGuestBattleInfo.getBattleId();
            HashMap map = new HashMap();
            map.put("user_cnt", String.valueOf(C309430Bxq.LJJJI()));
            map.put("game_name", "bomb");
            map.put("game_id", String.valueOf(battleId));
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
            C306710BtS.LIZJ(map, true);
            MiddlewareLiveLogger.inst().sendLog("livesdk_connection_game_transform", map, IRoom.class);
        }
        if (getRoom().isLiveTypeAudio()) {
            Object obj = this.dataCenter.get("data_room_audio_chat_ui_layout", (String) Integer.valueOf(C309430Bxq.LJIIJ()));
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            this.f5953m = ((Number) obj).intValue();
        }
        Hh(iGuestBattleInfo);
        this.dataCenter.lambda$put$1("data_adjust_public_screen_for_subtitle", 0);
    }

    @Override // X.InterfaceC306560BtD
    public final String J5(int i, int i2, int i3, int i4, boolean z) {
        C307460Buf c307460BufLJIIL;
        C308930Bx2.LJFF();
        HashMap<String, Object> map = new HashMap<>();
        map.put("duration", Integer.valueOf(i));
        map.put("anchorEnable", Boolean.valueOf(z));
        map.put("loserNum", Integer.valueOf(i2));
        map.put("scoreType", Integer.valueOf(i3));
        map.put("uiType", Integer.valueOf(i4));
        C306480Bt5.h.getClass();
        C0C5O c0c5oLJ = C306470Bt4.LJ();
        if (c0c5oLJ != null && (c307460BufLJIIL = c0c5oLJ.LJIIL(5, map)) != null && !c307460BufLJIIL.LIZJ) {
            String str = c307460BufLJIIL.LIZLLL;
            if (str == null) {
                return "playModeService";
            }
            return str;
        }
        return "";
    }
}
