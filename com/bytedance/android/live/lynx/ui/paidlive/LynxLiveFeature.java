package com.bytedance.android.live.lynx.ui.paidlive;

import X.C07V1;
import X.C2257311DGs;
import X.C943710aYY;
import X.C943740aYb;
import X.InterfaceC18559078o;
import X.InterfaceC943840aYl;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS109S0100000_22;
import Y.AObjectS146S0100000_6;
import Y.AObjectS160S0100000_22;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.lynx.ui.paidlive.LynxLiveFeature;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.live.api.RoomStatApi;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.xelement.live.ILynxLiveLight;
import com.bytedance.ies.xelement.live.ILynxLiveLightExitRoomListener;
import com.bytedance.ies.xelement.live.ILynxLiveLightPlayer;
import com.bytedance.ies.xelement.live.LynxLiveLight;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes16.dex */
public final class LynxLiveFeature extends LynxLiveLight {
    public IPaidLivePresenter j;
    public C2257311DGs k;
    public Room l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6002m;
    public Bundle n;
    public HashMap<String, Object> o;
    public boolean p;
    public final AObjectS160S0100000_22 q;
    public final AObjectS146S0100000_6 r;
    public final C943740aYb s;

    /* renamed from: t, reason: collision with root package name */
    public final C943710aYY f6003t;

    @Override // com.bytedance.ies.xelement.live.LynxLiveLight, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() throws JSONException {
        super.destroy();
        IPaidLivePresenter iPaidLivePresenter = this.j;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.release();
        }
        this.j = null;
        C2257311DGs c2257311DGs = this.k;
        if (c2257311DGs != null) {
            c2257311DGs.stopMessage(false);
        }
        C2257311DGs c2257311DGs2 = this.k;
        if (c2257311DGs2 != null) {
            c2257311DGs2.release();
        }
        this.k = null;
    }

    @Override // com.bytedance.ies.xelement.live.LynxLiveLight, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onDetach() {
        super.onDetach();
        IPaidLivePresenter iPaidLivePresenter = this.j;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.LIZIZ();
        }
        C2257311DGs c2257311DGs = this.k;
        if (c2257311DGs != null) {
            c2257311DGs.stopMessage(false);
        }
        LJIIJJI();
    }

    public final void LJIIJJI() {
        InterfaceC943840aYl interfaceC943840aYl;
        ILivePlayerClient iLivePlayerClientLIZLLL;
        IRoomEventHub eventHub;
        ILynxLiveLightPlayer iLynxLiveLightPlayerPlayer = player();
        Object playable = null;
        if (iLynxLiveLightPlayerPlayer != null) {
            playable = iLynxLiveLightPlayerPlayer.getPlayable();
        }
        if ((playable instanceof InterfaceC943840aYl) && (interfaceC943840aYl = (InterfaceC943840aYl) playable) != null && (iLivePlayerClientLIZLLL = interfaceC943840aYl.LIZLLL()) != null && (eventHub = iLivePlayerClientLIZLLL.getEventHub()) != null) {
            MutableLiveData<Boolean> playComplete = eventHub.getPlayComplete();
            if (playComplete != null) {
                playComplete.removeObserver(this.q);
            }
            MutableLiveData<Boolean> firstFrame = eventHub.getFirstFrame();
            if (firstFrame != null) {
                firstFrame.removeObserver(this.r);
            }
        }
    }

    public final void LJFF() {
        Long lValueOf;
        if (this.l == null) {
            return;
        }
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.live.lynx.ui.paidlive.LynxLiveFeature$checkLiveAlive$provider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        RoomStatApi roomStatApi = (RoomStatApi) LiveClient.get().getService(RoomStatApi.class);
        Room room = this.l;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        roomStatApi.checkRoom(str, String.valueOf(lValueOf)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS890S0100000_6(this, 509), 18), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(40), 18));
    }

    @LynxProp(name = "enablelynxenterroom")
    public final void setEnableEnterRoom(Boolean bool) {
        this.p = Intrinsics.areEqual(bool, Boolean.TRUE);
    }

    @LynxProp(name = "extralogparams")
    public final void setExtraLogParams(ReadableMap readableMap) {
        HashMap<String, Object> hashMap;
        if (readableMap != null) {
            hashMap = readableMap.toHashMap();
        } else {
            hashMap = null;
        }
        this.o = hashMap;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0aYb] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0aYY] */
    public LynxLiveFeature(final LynxContext lynxContext) {
        super(lynxContext);
        this.p = true;
        this.q = new AObjectS160S0100000_22(this, 5);
        this.r = new AObjectS146S0100000_6(this, 54);
        setMILynxLiveLight(new ILynxLiveLight() { // from class: X.0aYW
            @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
            public final ILynxLiveLightPlayer customPlayer() {
                return null;
            }

            @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
            public final boolean isShared(InterfaceC943840aYl interfaceC943840aYl) {
                return false;
            }

            @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
            public final void resumePlay(InterfaceC943840aYl interfaceC943840aYl) {
                ILynxLiveLight.DefaultImpls.resumePlay(this, interfaceC943840aYl);
            }

            @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
            public final void addSceneObserve(InterfaceC943840aYl interfaceC943840aYl, Observer<C0ZP4> observer) {
                ILynxLiveLight.DefaultImpls.addSceneObserve(this, interfaceC943840aYl, observer);
            }

            @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
            public final void removeSceneObserve(InterfaceC943840aYl interfaceC943840aYl, Observer<C0ZP4> observer) {
                ILynxLiveLight.DefaultImpls.removeSceneObserve(this, interfaceC943840aYl, observer);
            }

            @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
            public final void xLiveEnterRoom(HashMap<String, Object> params, Object obj, ILynxLiveLightExitRoomListener iLynxLiveLightExitRoomListener) {
                long id;
                String multiStreamData;
                Long lSafeToLong;
                Intrinsics.checkNotNullParameter(params, "params");
                String str = (String) params.get("room_id");
                String str2 = (String) params.get("enter_from_merge");
                String str3 = (String) params.get("enter_method");
                if (str != null && (lSafeToLong = ExtKt.safeToLong(str)) != null) {
                    id = lSafeToLong.longValue();
                } else {
                    Room room = this.LIZ.l;
                    if (room != null) {
                        id = room.getId();
                    } else {
                        id = 0;
                    }
                }
                Room room2 = this.LIZ.l;
                Context context = null;
                if (room2 != null) {
                    multiStreamData = room2.getMultiStreamData();
                } else {
                    multiStreamData = null;
                }
                Bundle bundle = this.LIZ.n;
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
                bundle.putString("enter_from_merge", str2);
                bundle.putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "type_no_feed");
                bundle.putString("enter_method", str3);
                bundle.putString("live.intent.extra.ENTER_TYPE", "click");
                bundle.putString("live.intent.extra.PULL_STREAM_DATA", multiStreamData);
                Bundle bundle2 = new Bundle();
                bundle2.putString("enter_method", str3);
                bundle2.putString("enter_from_merge", str2);
                RoomBundleUtilsKt.putEnterLiveExtra(bundle, bundle2);
                IHostAction iHostAction = (IHostAction) ServiceManager.LJIIJ(IHostAction.class);
                LynxContext lynxContext2 = lynxContext;
                if (lynxContext2 != null) {
                    context = lynxContext2.getContext();
                }
                iHostAction.startLive(context, id, bundle);
            }
        });
        View view = getView();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS57S0100000_20(this, 27));
        }
        this.s = new C07V1() { // from class: X.0aYb
            @Override // X.C07V1
            public final void LIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                C2257311DGs c2257311DGs = this.LIZ.k;
                if (c2257311DGs != null) {
                    c2257311DGs.addMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
                C2257311DGs c2257311DGs2 = this.LIZ.k;
                if (c2257311DGs2 != null) {
                    c2257311DGs2.addMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
                }
            }

            @Override // X.C07V1
            public final void LIZIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                C2257311DGs c2257311DGs = this.LIZ.k;
                if (c2257311DGs != null) {
                    c2257311DGs.removeMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
                C2257311DGs c2257311DGs2 = this.LIZ.k;
                if (c2257311DGs2 != null) {
                    c2257311DGs2.removeMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
                }
            }
        };
        this.f6003t = new PaidLiveCallback() { // from class: X.0aYY
            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void LLJJ(Bundle bundle) {
                LynxLiveFeature lynxLiveFeature = this.a;
                if (lynxLiveFeature.p) {
                    lynxLiveFeature.n = bundle;
                    ILynxLiveLight mILynxLiveLight = lynxLiveFeature.getMILynxLiveLight();
                    if (mILynxLiveLight != null) {
                        HashMap<String, Object> map = this.a.o;
                        if (map == null) {
                            map = new HashMap<>();
                        }
                        mILynxLiveLight.xLiveEnterRoom(map, null, null);
                    }
                }
            }

            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void refreshStreamUrl(IRoom iRoom) {
                Room room;
                InterfaceC943840aYl interfaceC943840aYl;
                ILivePlayerClient iLivePlayerClientLIZLLL;
                Object playable = null;
                if ((iRoom instanceof Room) && (room = (Room) iRoom) != null) {
                    LynxLiveFeature lynxLiveFeature = this.a;
                    ILynxLiveLightPlayer iLynxLiveLightPlayerPlayer = lynxLiveFeature.player();
                    if (iLynxLiveLightPlayerPlayer != null) {
                        playable = iLynxLiveLightPlayerPlayer.getPlayable();
                    }
                    if ((playable instanceof InterfaceC943840aYl) && (interfaceC943840aYl = (InterfaceC943840aYl) playable) != null && (iLivePlayerClientLIZLLL = interfaceC943840aYl.LIZLLL()) != null) {
                        String multiStreamData = room.getMultiStreamData();
                        Intrinsics.checkNotNullExpressionValue(multiStreamData, "getMultiStreamData(...)");
                        iLivePlayerClientLIZLLL.switchStreamData(multiStreamData);
                        lynxLiveFeature.LJIIJJI();
                        IRoomEventHub eventHub = iLivePlayerClientLIZLLL.getEventHub();
                        eventHub.getPlayComplete().observeForever(lynxLiveFeature.q);
                        eventHub.getFirstFrame().observeForever(lynxLiveFeature.r);
                    }
                }
            }

            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void LIZ(int i, Long l, String str, boolean z) {
                String string;
                String string2;
                String str2 = "0";
                if (l != null) {
                    LynxLiveFeature lynxLiveFeature = this.a;
                    long jLongValue = l.longValue();
                    Pair[] pairArr = new Pair[2];
                    Room room = lynxLiveFeature.l;
                    if (room == null || (string2 = Long.valueOf(room.getId()).toString()) == null) {
                        string2 = "0";
                    }
                    pairArr[0] = TuplesKt.to("room_id", string2);
                    pairArr[1] = TuplesKt.to("remain_second", Long.valueOf(jLongValue));
                    lynxLiveFeature.LJII("paidTrialCountDown", MapsKt__MapsKt.mutableMapOf(pairArr));
                }
                LynxLiveFeature lynxLiveFeature2 = this.a;
                Pair[] pairArr2 = new Pair[2];
                Room room2 = lynxLiveFeature2.l;
                if (room2 != null && (string = Long.valueOf(room2.getId()).toString()) != null) {
                    str2 = string;
                }
                pairArr2[0] = TuplesKt.to("room_id", str2);
                pairArr2[1] = TuplesKt.to("paid_status", Integer.valueOf(i));
                lynxLiveFeature2.LJII("paidStatusUpdate", MapsKt__MapsKt.mutableMapOf(pairArr2));
            }
        };
    }

    @Override // com.bytedance.ies.xelement.live.LynxLiveLight
    @LynxProp(name = "mute")
    public void setVolume(Boolean bool) {
        super.setVolume(bool);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set volume: mute=");
        sb.append(bool);
        sb.append(", paidLivePresenter=");
        sb.append(this.j);
        ALogger.i("LynxLiveFeature", StringBuilderCache.release(sb));
        boolean zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
        this.f6002m = zAreEqual;
        IPaidLivePresenter iPaidLivePresenter = this.j;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.LJ(!zAreEqual);
        }
    }

    @LynxProp(name = "roomdata")
    public final void setRoom(String str) {
        String multiStreamData;
        Long lValueOf;
        long id;
        Boolean boolValueOf;
        IPaidLivePresenter iPaidLivePresenterCreatePaidLivePresenter;
        try {
            this.l = (Room) GsonHelper.get().fromJson(str, Room.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.pai.lyn94", "sero", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LynxLiveFeature", "episode parse error: " + e.getMessage());
        }
        Room room = this.l;
        ViewGroup viewGroup = null;
        if (room != null) {
            multiStreamData = room.getMultiStreamData();
        } else {
            multiStreamData = null;
        }
        setStreamData(multiStreamData);
        Room room2 = this.l;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        setRoomId(String.valueOf(lValueOf));
        Room room3 = this.l;
        if (room3 != null) {
            id = room3.getId();
        } else {
            id = 0;
        }
        this.k = MessagePlatform.LIZJ(100000, 100018, id, new HashMap(), null, null, null, null, 496);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initPaidLivePresenter, room=");
        sb.append(this.l);
        sb.append(", is paid room=");
        Room room4 = this.l;
        if (room4 != null) {
            boolValueOf = Boolean.valueOf(room4.isPaidRoom());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALogger.i("LynxLiveFeature", StringBuilderCache.release(sb));
        Room room5 = this.l;
        if (room5 != null && room5.isPaidRoom()) {
            if (this.j == null) {
                InterfaceC18559078o interfaceC18559078o = (InterfaceC18559078o) ServiceManager.getService(InterfaceC18559078o.class);
                if (interfaceC18559078o != null) {
                    iPaidLivePresenterCreatePaidLivePresenter = interfaceC18559078o.createPaidLivePresenter();
                } else {
                    iPaidLivePresenterCreatePaidLivePresenter = null;
                }
                this.j = iPaidLivePresenterCreatePaidLivePresenter;
            }
            IPaidLivePresenter iPaidLivePresenter = this.j;
            if (iPaidLivePresenter != null) {
                Room room6 = this.l;
                View view = getView();
                if (view instanceof ViewGroup) {
                    viewGroup = (ViewGroup) view;
                }
                IPaidLivePresenter.DefaultImpls.bindData$default(iPaidLivePresenter, room6, viewGroup, false, null, this.f6003t, 6, null, this.s, null, 332, null);
            }
        }
    }

    @Override // com.bytedance.ies.xelement.live.LynxLiveLight
    @LynxUIMethod
    public void play(ReadableMap readableMap, final Callback callback) {
        LJFF();
        super.play(readableMap, new Callback() { // from class: X.0aYZ
            @Override // com.lynx.react.bridge.Callback
            public final void invoke(Object[] objArr) {
                Long lValueOf;
                Object playable;
                InterfaceC943840aYl interfaceC943840aYl;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive play callback, args[0]=");
                sb.append(objArr[0]);
                sb.append(", roomId=");
                Room room = this.LIZ.l;
                ILivePlayerClient iLivePlayerClientLIZLLL = null;
                if (room != null) {
                    lValueOf = Long.valueOf(room.getId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                ALogger.i("LynxLiveFeature", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(objArr[0], (Object) 0)) {
                    LynxLiveFeature lynxLiveFeature = this.LIZ;
                    ILynxLiveLightPlayer iLynxLiveLightPlayerPlayer = lynxLiveFeature.player();
                    if (iLynxLiveLightPlayerPlayer != null) {
                        playable = iLynxLiveLightPlayerPlayer.getPlayable();
                    } else {
                        playable = null;
                    }
                    if ((playable instanceof InterfaceC943840aYl) && (interfaceC943840aYl = (InterfaceC943840aYl) playable) != null) {
                        iLivePlayerClientLIZLLL = interfaceC943840aYl.LIZLLL();
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("startPlay: client=");
                    sb2.append(iLivePlayerClientLIZLLL);
                    sb2.append(", messageManager=");
                    sb2.append(lynxLiveFeature.k);
                    sb2.append(", isMute=");
                    sb2.append(lynxLiveFeature.f6002m);
                    ALogger.i("LynxLiveFeature", StringBuilderCache.release(sb2));
                    C2257311DGs c2257311DGs = lynxLiveFeature.k;
                    if (c2257311DGs != null) {
                        c2257311DGs.startMessage();
                    }
                    if (iLivePlayerClientLIZLLL != null) {
                        IRoomEventHub eventHub = iLivePlayerClientLIZLLL.getEventHub();
                        eventHub.getPlayComplete().observeForever(lynxLiveFeature.q);
                        eventHub.getFirstFrame().observeForever(lynxLiveFeature.r);
                        IPaidLivePresenter iPaidLivePresenter = lynxLiveFeature.j;
                        if (iPaidLivePresenter != null) {
                            iPaidLivePresenter.LJ(!lynxLiveFeature.f6002m);
                        }
                        IPaidLivePresenter iPaidLivePresenter2 = lynxLiveFeature.j;
                        if (iPaidLivePresenter2 != null) {
                            iPaidLivePresenter2.LJFF(iLivePlayerClientLIZLLL, Boolean.TRUE);
                        }
                    }
                }
                Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.invoke(objArr[0]);
                }
            }
        });
    }

    @Override // com.bytedance.ies.xelement.live.LynxLiveLight
    @LynxUIMethod
    public void stop(ReadableMap readableMap, final Callback callback) {
        super.stop(readableMap, new Callback() { // from class: X.0aYa
            @Override // com.lynx.react.bridge.Callback
            public final void invoke(Object[] objArr) {
                Long lValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive stop callback, args[0]=");
                sb.append(objArr[0]);
                sb.append(", roomId=");
                Room room = this.LIZ.l;
                if (room != null) {
                    lValueOf = Long.valueOf(room.getId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                ALogger.i("LynxLiveFeature", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(objArr[0], (Object) 0)) {
                    LynxLiveFeature lynxLiveFeature = this.LIZ;
                    IPaidLivePresenter iPaidLivePresenter = lynxLiveFeature.j;
                    if (iPaidLivePresenter != null) {
                        iPaidLivePresenter.LIZIZ();
                    }
                    C2257311DGs c2257311DGs = lynxLiveFeature.k;
                    if (c2257311DGs != null) {
                        c2257311DGs.stopMessage(false);
                    }
                    lynxLiveFeature.LJIIJJI();
                }
                Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.invoke(objArr[0]);
                }
            }
        });
    }

    public final void LJII(String str, Map<String, Object> map) {
        EventEmitter eventEmitter = getLynxContext().getEventEmitter();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), str);
        for (String str2 : map.keySet()) {
            Intrinsics.checkNotNullExpressionValue(str2, "next(...)");
            String str3 = str2;
            lynxDetailEvent.addDetail(str3, map.get(str3));
        }
        eventEmitter.sendCustomEvent(lynxDetailEvent);
    }
}
