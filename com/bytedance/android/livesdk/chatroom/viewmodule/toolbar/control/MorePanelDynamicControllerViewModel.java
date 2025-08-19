package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control;

import X.C04YG;
import X.C078D;
import X.C078I;
import X.C078J;
import X.C078O;
import X.C07C4;
import X.C07D8;
import X.C1637570sbg;
import X.C1806206vZ;
import X.C1807106vi;
import X.C1807206vj;
import X.C18525077g;
import X.C18576079f;
import X.C18581079k;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C945080aal;
import X.InterfaceC1702506eq;
import X.InterfaceC1806306va;
import X.InterfaceC1806606vd;
import X.InterfaceC1825806yj;
import X.InterfaceC18563078s;
import Y.AConsumerS91S0100000_3;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.PanelWidget;
import com.bytedance.android.live.base.model.morepanel.AreaPattern;
import com.bytedance.android.live.core.backend.BackendSwitchConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.BubbleEnv;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.LoadStrategy;
import com.bytedance.android.livesdkapi.depend.model.live.MorePanelData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomOthersData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.SingleSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS62S0001000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS992S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes34.dex */
public final class MorePanelDynamicControllerViewModel extends ViewModel implements InterfaceC1806606vd<PanelWidget>, C078O, InterfaceC18563078s<AreaPattern>, C07C4 {
    public static final Companion w = new Companion();
    public final DataCenter a;
    public final C1807106vi b;
    public final CompositeDisposable c;
    public final ArrayList<PanelWidget> d;
    public AreaPattern e;
    public boolean f;
    public boolean g;
    public Function1<? super Boolean, Unit> h;
    public Function1<? super Throwable, Unit> i;
    public final boolean j;
    public final String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final long f6381m;
    public final int n;
    public final long o;
    public Disposable p;
    public BubbleEnv q;
    public final PublishSubject<C07D8> r;
    public final PublishSubject s;

    /* renamed from: t, reason: collision with root package name */
    public final PublishSubject<C07D8> f6382t;
    public final PublishSubject u;
    public C1806206vZ v;

    @Override // X.C078O
    public final boolean Q0() {
        return this.f;
    }

    @Override // X.C07C4
    public final C1806206vZ Vl0() {
        return this.v;
    }

    @Override // X.C07C4
    public final PublishSubject WJ0() {
        return this.s;
    }

    @Override // X.InterfaceC18563078s
    public final AreaPattern ZW() {
        return this.e;
    }

    @Override // X.C07C4
    public final PublishSubject lS() {
        return this.u;
    }

    @Override // X.C07C4
    public final BubbleEnv u31() {
        return this.q;
    }

    @Override // X.C07C4
    public final void eO0() {
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C078O
    public final boolean rq() {
        return !this.d.isEmpty();
    }

    @Override // X.InterfaceC1806606vd
    public final boolean wJ() {
        return !C078D.LIZ(DataCenterExtensionsKt.room(this.a));
    }

    @Override // X.InterfaceC1806606vd
    public final boolean yI() {
        return !C078D.LIZ(DataCenterExtensionsKt.room(this.a));
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Yk1(AFLambdaS299S0000000_3.get$arr$(210));
        this.f = false;
        this.h = null;
        this.i = null;
        C078I.LIZ.clear();
        this.c.clear();
        eO0();
    }

    @Override // X.C07C4
    public final void Vg1(BubbleEnv bubbleEnv) {
        this.q = bubbleEnv;
    }

    @Override // X.C07C4
    public final void rI(C1806206vZ c1806206vZ) {
        this.v = c1806206vZ;
    }

    @Override // X.C078O
    public final void LW(Disposable dis) {
        Intrinsics.checkNotNullParameter(dis, "dis");
        this.c.add(dis);
    }

    @Override // X.C07C4
    public final void jh1(C07D8 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.f6382t.onNext(item);
    }

    @Override // X.C07C4
    public final void YV(InterfaceC1825806yj buttonModel) {
        C07D8 c07d8LIZIZ;
        Intrinsics.checkNotNullParameter(buttonModel, "buttonModel");
        if (buttonModel.LIZLLL() && (c07d8LIZIZ = buttonModel.LIZIZ()) != null) {
            this.r.onNext(c07d8LIZIZ);
        }
    }

    public final void Yk1(Function0<String> function0) {
        if (!this.j) {
            return;
        }
        ALogger.i(this.k, function0.invoke());
    }

    public static final class Companion {
        @JvmStatic
        public final <T> T getInstance(DataCenter dataCenter) {
            InterfaceC1702506eq interfaceC1702506eq;
            T t2;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
            if (roomContextLIZLLL == null || (interfaceC1702506eq = (InterfaceC1702506eq) roomContextLIZLLL.T1.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[56])) == null || (t2 = (T) interfaceC1702506eq.getValue()) == null) {
                return null;
            }
            return t2;
        }

        @JvmStatic
        public final void initOnce(DataCenter dataCenter) {
            RoomContext roomContextLIZLLL;
            InterfaceC1702506eq interfaceC1702506eq;
            if (C18581079k.LIZIZ() && dataCenter != null && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2)) != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContextLIZLLL.T1.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[56])) != null) {
                interfaceC1702506eq.LIZJ(new ALambdaS834S0100000_3(dataCenter, 274));
            }
        }
    }

    @Override // X.C07C4
    public final void VX(Function1 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        eO0();
        Observable<Long> observableTimer = Observable.timer(400L, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
        this.p = RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(task, (Function1<? super C07C4, Unit>) this, (MorePanelDynamicControllerViewModel) 77), 381));
    }

    @Override // X.InterfaceC1806606vd
    public final C1807206vj fM(int i) {
        PanelWidget next;
        Iterator<PanelWidget> it = this.d.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.id == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        PanelWidget panelWidget = next;
        if (panelWidget == null) {
            return null;
        }
        return new C1807206vj(panelWidget.imageUrl, panelWidget.title, panelWidget.name);
    }

    @Override // X.InterfaceC1806606vd
    public final List<PanelWidget> t21(Function1<? super PanelWidget, Boolean> filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        ArrayList<PanelWidget> arrayList = this.d;
        ArrayList arrayList2 = new ArrayList();
        Iterator<PanelWidget> it = arrayList.iterator();
        while (it.hasNext()) {
            PanelWidget next = it.next();
            if (filter.invoke(next).booleanValue()) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    @Override // X.InterfaceC1806606vd
    public final C1807206vj uj0(C1806206vZ model) {
        PanelWidget next;
        Intrinsics.checkNotNullParameter(model, "model");
        Iterator<PanelWidget> it = this.d.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.id == model.h) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        PanelWidget panelWidget = next;
        if (panelWidget == null) {
            return null;
        }
        return new C1807206vj(panelWidget.imageUrl, panelWidget.title, panelWidget.name);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1806606vd
    public final void Bl0(List<InterfaceC1806306va> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList<PanelWidget> arrayList = this.d;
        if (arrayList.isEmpty()) {
            Yk1(AFLambdaS299S0000000_3.get$arr$(208));
            return;
        }
        LinkedList linkedList = new LinkedList(list);
        list.clear();
        Iterator<PanelWidget> it = arrayList.iterator();
        while (it.hasNext()) {
            PanelWidget next = it.next();
            Iterator it2 = linkedList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (((InterfaceC1806306va) next2).getComponentId() == next.id) {
                        if (next2 != null && linkedList.remove(next2)) {
                            list.add(next2);
                        }
                    }
                }
            }
        }
        Iterator it3 = linkedList.iterator();
        while (it3.hasNext()) {
            list.add(it3.next());
        }
    }

    public final boolean Zk1(MorePanelInfoData morePanelInfoData) {
        List<PanelArea> list;
        Object next;
        List<PanelWidget> list2 = null;
        if (morePanelInfoData != null && (list = morePanelInfoData.areaList) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((PanelArea) next).type == 2) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            PanelArea panelArea = (PanelArea) next;
            if (panelArea != null) {
                AreaPattern areaPattern = panelArea.areaPattern;
                if (areaPattern != null) {
                    this.e = areaPattern;
                }
                list2 = panelArea.dataList;
                if (list2 != null) {
                    Yk1(new ALambdaS528S0200000_3(this, (MorePanelDynamicControllerViewModel) list2, (List<PanelWidget>) 21));
                }
            }
        }
        Yk1(new ALambdaS834S0100000_3(this, 275));
        boolean z = !this.d.equals(list2);
        if (z && list2 != null) {
            this.d.clear();
            this.d.addAll(list2);
        }
        return z;
    }

    @Override // X.C078O
    public final void Nf1(C18576079f dialogInterface) {
        C078J c078j;
        RoomOthersData roomOthersData;
        MorePanelData morePanelInfo;
        Object obj;
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        if (this.l) {
            this.l = false;
            if (this.f6381m != -1) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.f6381m;
                boolean zRq = rq();
                String str = ProfileManager.VERSION;
                if (!zRq) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                if (!this.f) {
                    str = "0";
                }
                C2359291HGy.LIZLLL().sendLog("livesdk_more_panel_first_click_stat_log", MapsKt__MapsKt.mapOf(TuplesKt.to("firstClickTime", String.valueOf(jUptimeMillis)), TuplesKt.to("hasData", obj), TuplesKt.to("isPreLoading", str), TuplesKt.to("preLoadTime", String.valueOf(this.n))), Room.class, C274780Aj3.class);
            }
        }
        Room room = DataCenterExtensionsKt.room(this.a);
        if (C078D.LIZ(room)) {
            c078j = new C078J() { // from class: X.078E
                @Override // X.C078J
                public final void LIZ(C18576079f dialogInterface2, C078O requestInterface) {
                    Intrinsics.checkNotNullParameter(dialogInterface2, "dialogInterface");
                    Intrinsics.checkNotNullParameter(requestInterface, "requestInterface");
                    ALogger.i("MorePanelDynamic", "MorePanelOnlyLocalDataStrategy");
                    dialogInterface2.LIZIZ();
                }
            };
        } else if (room != null && (roomOthersData = room.others) != null && (morePanelInfo = roomOthersData.getMorePanelInfo()) != null && morePanelInfo.getLoadStrategy() == LoadStrategy.Request.getValue()) {
            c078j = new C078J() { // from class: X.078L
                @Override // X.C078J
                public final void LIZ(C18576079f dialogInterface2, C078O requestInterface) {
                    Intrinsics.checkNotNullParameter(dialogInterface2, "dialogInterface");
                    Intrinsics.checkNotNullParameter(requestInterface, "requestInterface");
                    ALogger.i("MorePanelDynamic", "MorePanelBlockStrategy");
                    requestInterface.ZM(2, new ALambdaS887S0100000_3(dialogInterface2, 610), new ALambdaS887S0100000_3(dialogInterface2, 611));
                }
            };
        } else {
            c078j = new C078J() { // from class: X.078N
                public Disposable LIZ;

                @Override // X.C078J
                public final void LIZ(C18576079f dialogInterface2, C078O requestInterface) {
                    Intrinsics.checkNotNullParameter(dialogInterface2, "dialogInterface");
                    Intrinsics.checkNotNullParameter(requestInterface, "requestInterface");
                    ALogger.i("MorePanelDynamic", "MorePanelOnlyBlockOnceStrategy");
                    Disposable disposable = this.LIZ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    SingleSubject singleSubject = new SingleSubject();
                    Disposable disposableSubscribe = singleSubject.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(dialogInterface2, 614), 382), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(390), 382));
                    if (disposableSubscribe != null) {
                        requestInterface.LW(disposableSubscribe);
                    } else {
                        disposableSubscribe = null;
                    }
                    this.LIZ = disposableSubscribe;
                    requestInterface.ZM(2, new ALambdaS476S0200000_3((C078M) dialogInterface2, (C078M) singleSubject, (SingleSubject<Boolean>) 78), new ALambdaS476S0200000_3((C078M) dialogInterface2, (C078M) singleSubject, (SingleSubject<Boolean>) 79));
                    if (requestInterface.rq()) {
                        ALogger.i("MorePanelDynamic", "open direct");
                        singleSubject.onSuccess(Boolean.FALSE);
                    }
                }
            };
        }
        c078j.LIZ(dialogInterface, this);
    }

    @Override // X.InterfaceC1806606vd
    public final C1807106vi tp0(C1806206vZ model) {
        PanelWidget next;
        Intrinsics.checkNotNullParameter(model, "model");
        String value = new SSettingKey<String>() { // from class: X.078G
        }.getValue();
        if (!TextUtils.isEmpty(value)) {
            String strLJFF = model.LJFF();
            Intrinsics.checkNotNull(value);
            if (StringsKt__StringsKt.contains$default((CharSequence) value, (CharSequence) strLJFF, false, 2, (Object) null)) {
                return null;
            }
        }
        if (this.g && this.d.isEmpty()) {
            Yk1(AFLambdaS299S0000000_3.get$arr$(209));
            return null;
        }
        Iterator<PanelWidget> it = this.d.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                PanelWidget panelWidget = next;
                if (panelWidget.id == model.h) {
                    int i = panelWidget.showType;
                    if (!new SSettingKey<Boolean>() { // from class: X.078F
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue().booleanValue() || i == 3) {
                        break;
                    }
                    if (((Boolean) this.a.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue()) {
                        if (i == 1) {
                            break;
                        }
                    } else if (i == 2) {
                        break;
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        PanelWidget panelWidget2 = next;
        if (panelWidget2 == null) {
            return this.b;
        }
        if (!panelWidget2.needGray()) {
            return null;
        }
        String str = panelWidget2.toast;
        if (str == null) {
            str = "";
        }
        return new C1807106vi(3, "DYNAMIC_CONFIG", str);
    }

    public MorePanelDynamicControllerViewModel(DataCenter dataCenter) {
        RoomOthersData roomOthersData;
        MorePanelData morePanelInfo;
        IRoomModuleService iRoomModuleService;
        ILiveRoomBackendUtils liveRoomBackendUtils;
        long id;
        boolean z;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        this.b = new C1807106vi(2, "DYNAMIC_CONFIG", "");
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.c = compositeDisposable;
        this.d = new ArrayList<>();
        this.j = true;
        this.k = "MorePanelDynamic";
        this.l = true;
        this.f6381m = -1L;
        this.n = 1;
        this.o = 10L;
        this.f6381m = SystemClock.uptimeMillis();
        if (!C18525077g.LIZIZ) {
            ToolbarButton.ROOM_CHANNEL.setServerId(31L);
            ToolbarButton.GAME_PROMOTE_AUDIENCE_MORE.setServerId(5L);
            ToolbarButton.SHARE.setServerId(20L);
            ToolbarButton.LIVE_IM_ENTRANCE_MORE.setServerId(21L);
            ToolbarButton.PROMPT.setServerId(1001L);
            ToolbarButton.WISH_LIST.setServerId(1002L);
            ToolbarButton.VOTE.setServerId(1003L);
            ToolbarButton.MANAGE.setServerId(1004L);
            ToolbarButton.DOU_PLUS_PROMOTE_AUDIENCE.setServerId(1005L);
            ToolbarButton.DOU_PLUS_PROMOTE.setServerId(1005L);
            ToolbarButton.BARRAGE_SETTING.setServerId(1006L);
            ToolbarButton.GIFT_EFFECT.setServerId(1007L);
            ToolbarButton.CLEAR_SCREEN.setServerId(1008L);
            ToolbarButton.CLEAR_SCREEN_OPTIMIZE_OFF.setServerId(1008L);
            ToolbarButton.CLEAR_SCREEN_OPTIMIZE_ON.setServerId(1008L);
            ToolbarButton.CAST_SCREEN.setServerId(1009L);
            ToolbarButton.PAD_AND_PC_PLAY.setServerId(1012L);
            ToolbarButton.PLAY_SETTING.setServerId(1013L);
            ToolbarButton.LIVE_FLOAT_WINDOW_PLAY.setServerId(1016L);
            ToolbarButton.AUDIENCE_RECORD.setServerId(1035L);
            ToolbarButton.RECORD_COMBINE.setServerId(1017L);
            ToolbarButton.RECORD.setServerId(1017L);
            ToolbarButton.VIP_IM.setServerId(1018L);
            ToolbarButton.COLLECT.setServerId(1019L);
            ToolbarButton.IN_ROOM_RESOLUTION.setServerId(1020L);
            ToolbarButton.AUDIENCE_RESOLUTION.setServerId(1020L);
            ToolbarButton.SCHEDULE_CLOSE.setServerId(1021L);
            ToolbarButton.PREDICTOR_GUESS.setServerId(1022L);
            ToolbarButton.REPORT.setServerId(1023L);
            ToolbarButton.DISLIKE.setServerId(1024L);
            ToolbarButton.LIKE_FEEDBACK.setServerId(1025L);
            ToolbarButton.GIFT_CONSUMER_TOAST.setServerId(1026L);
            ToolbarButton.MINOR_REFUND.setServerId(1027L);
            ToolbarButton.REN_QI_BAO.setServerId(1028L);
            ToolbarButton.LIVE_PICTURE_TYPE.setServerId(1029L);
            ToolbarButton.LIVE_WIDGET.setServerId(1030L);
            ToolbarButton.SHAKE_MATCH_SETTING.setServerId(1031L);
            ToolbarButton.VS_INTERACTIVE.setServerId(1032L);
            ToolbarButton.MARKETING_WIDGET_PIN_BUTTON.setServerId(1033L);
            ToolbarButton.ASSEMBLED_SETTING.setServerId(1037L);
            ToolbarButton.SHARE_TO_DAILY.setServerId(1034L);
            ToolbarButton.AUDIO_SUBTITLE_SETTING.setServerId(1039L);
            ToolbarButton.PLAY_QUALITY_OPT.setServerId(1044L);
            ToolbarButton.AUDIENCE_PUBLIC_SCREEN_CONFIG.setServerId(1050L);
            ToolbarButton.FollowerShare.setServerId(1053L);
            ToolbarButton.SWITCH_ACCOUNT.setServerId(1054L);
            ToolbarButton.COPY_LINK.setServerId(1056L);
            ToolbarButton.QR_CODE.setServerId(1057L);
            ToolbarButton.IM_LIST_VIRTUAL.setServerId(1058L);
            ToolbarButton.WATCH_LATER.setServerId(1062L);
            C18525077g.LIZIZ = true;
        }
        if (!this.f && !(!r7.isEmpty()) && (iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)) != null && (liveRoomBackendUtils = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
            Room room = DataCenterExtensionsKt.room(dataCenter);
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
            AFLambdaS299S0000000_3 aFLambdaS299S0000000_3 = AFLambdaS299S0000000_3.get$arr$(212);
            ALambdaS992S0100000_3 aLambdaS992S0100000_3 = new ALambdaS992S0100000_3(this, 1);
            BackendSwitchConfig value = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue();
            if (value != null && value.getMorePanel()) {
                z = true;
            } else {
                z = false;
            }
            ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils, id, roomContextLIZLLL, MorePanelInfoData.class, aFLambdaS299S0000000_3, null, aLambdaS992S0100000_3, null, null, compositeDisposable, z, false, false, 3152, null);
        }
        Room room2 = DataCenterExtensionsKt.room(dataCenter);
        Boolean value2 = new SSettingKey<Boolean>() { // from class: X.078H
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        if (value2.booleanValue() && room2 != null && (roomOthersData = room2.others) != null && (morePanelInfo = roomOthersData.getMorePanelInfo()) != null && (morePanelInfo.getLoadStrategy() == LoadStrategy.RequestWithRoomData.getValue() || morePanelInfo.getLoadStrategy() == LoadStrategy.LoadStrategyUnknown.getValue())) {
            Integer value3 = new SSettingKey<Integer>() { // from class: X.04UH
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            int iIntValue = value3.intValue();
            this.n = iIntValue;
            Integer value4 = new SSettingKey<Integer>() { // from class: X.04UM
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            int iNextInt = Random.Default.nextInt(iIntValue, value4.intValue() + iIntValue);
            Yk1(new ALambdaS62S0001000_3(iNextInt, 0));
            Observable<Long> observableTimer = Observable.timer(iNextInt, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 612), 381)), compositeDisposable);
        }
        PublishSubject<C07D8> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.r = publishSubjectCreate;
        this.s = publishSubjectCreate;
        PublishSubject<C07D8> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.f6382t = publishSubjectCreate2;
        this.u = publishSubjectCreate2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d1, code lost:
    
        r0 = 1;
     */
    @Override // X.C078O
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ZM(int r15, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r16, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r17) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelDynamicControllerViewModel.ZM(int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
    }
}
