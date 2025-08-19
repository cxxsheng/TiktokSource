package Y;

import X.AbstractC1443570nYm;
import X.AbstractC1587520rIx;
import X.AbstractC1632900sU9;
import X.C04MW;
import X.C0Q6K;
import X.C1414550mny;
import X.C1486800ogV;
import X.C1538350q1e;
import X.C1539405td;
import X.C1576370r0y;
import X.C1576690r1U;
import X.C1577650r32;
import X.C1579780r6T;
import X.C1579790r6U;
import X.C1586890rHw;
import X.C1587400rIl;
import X.C1587410rIm;
import X.C1587430rIo;
import X.C1589580rMH;
import X.C1592200rQV;
import X.C1593070rRu;
import X.C1593110rRy;
import X.C1603040rhz;
import X.C1628370sMq;
import X.C1632870sU6;
import X.C1635670sYc;
import X.C1635930sZ2;
import X.C1636530sa0;
import X.C1636540sa1;
import X.C1639120seB;
import X.C1640270sg2;
import X.C1640310sg6;
import X.C1643170ski;
import X.C1645230so2;
import X.C1647920ssN;
import X.C1649400sul;
import X.C1649790svO;
import X.C1689206ch;
import X.C17HY;
import X.C20878916gK;
import X.C21068417Pz;
import X.C21149017in;
import X.C21198317qk;
import X.C21206317s2;
import X.C21236917wy;
import X.C284160AyB;
import X.C658270Pl8;
import X.C944880aaR;
import X.InterfaceC1575560qzf;
import X.InterfaceC1577120r2B;
import X.InterfaceC1615320s1n;
import X.InterfaceC1628180sMX;
import X.InterfaceC1628430sMw;
import X.InterfaceC1640890sh2;
import X.InterfaceC20992016yZ;
import X.ViewOnClickListenerC1575330qzI;
import X.ViewOnClickListenerC1603730rj6;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.message.IActivityInteractiveMessage;
import com.bytedance.android.live.base.model.message.IRichTextMessage;
import com.bytedance.android.live.base.model.message.IVSInteractiveMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxCompatKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.profit.privilege.model.danmu.DanmakuTabList;
import com.bytedance.android.live.profit.privilege.model.danmu.PrivilegeBarrageResponse;
import com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse;
import com.bytedance.android.live.profit.privilege.service.PrivilegePreloadService;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.live.revenue.platform.network.dynamic.DynamicHostNetworkServiceImpl;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ContainerType;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.api.entity.PublicScreenRichTextUtilsKt;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.HighlevelNoMessageMonitorEnum;
import com.bytedance.android.livesdk.interactivity.api.utils.PSTopMessagePayload;
import com.bytedance.android.livesdk.interactivity.enteranim.view.EnterAnimationView;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveHelper;
import com.bytedance.android.livesdk.interactivity.textmessage.message.AudioChatUpdateMessage;
import com.bytedance.android.livesdk.interactivity.textmessage.render.TextMessageSpanAction;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdk.message.model.IPreloadMessage;
import com.bytedance.android.livesdk.vs.model.message.VSInRoomBannerMessage;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl;
import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public class AObjectS323S0100000_32 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            default:
                return null;
        }
    }

    public AObjectS323S0100000_32(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$10(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        ((C1636530sa0) aObjectS323S0100000_32.l0).b.H30((IActivityInteractiveMessage) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$12(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        ((C1636530sa0) aObjectS323S0100000_32.l0).b.FH((IVSInteractiveMessage) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        ((C1636530sa0) aObjectS323S0100000_32.l0).b.LW0((VSInRoomBannerMessage) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$17(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        ((C1636540sa1) aObjectS323S0100000_32.l0).b.H30((IActivityInteractiveMessage) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$18(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        ((C1636540sa1) aObjectS323S0100000_32.l0).b.FH((IVSInteractiveMessage) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$19(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        ((C1636540sa1) aObjectS323S0100000_32.l0).b.LW0((VSInRoomBannerMessage) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$24(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C1586890rHw c1586890rHw = (C1586890rHw) obj;
        ((C1587410rIm) aObjectS323S0100000_32.l0).LIZIZ(c1586890rHw);
        return c1586890rHw;
    }

    public static final Object invoke$26(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C1586890rHw c1586890rHw = (C1586890rHw) obj;
        ((C1587400rIl) aObjectS323S0100000_32.l0).LIZIZ(c1586890rHw);
        return c1586890rHw;
    }

    public static final Object invoke$28(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C1586890rHw c1586890rHw = (C1586890rHw) obj;
        ((C1587430rIo) aObjectS323S0100000_32.l0).LIZIZ(c1586890rHw);
        return c1586890rHw;
    }

    public static final Object invoke$36(AObjectS323S0100000_32 aObjectS323S0100000_32, Object it) {
        BehaviorSubject behaviorSubject = (BehaviorSubject) aObjectS323S0100000_32.l0;
        Intrinsics.checkNotNullParameter(it, "it");
        behaviorSubject.onNext(it);
        return Unit.INSTANCE;
    }

    public static final Object invoke$39(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        Function1 function1 = (Function1) aObjectS323S0100000_32.l0;
        Intrinsics.checkNotNull(obj);
        function1.invoke(obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$44(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        ((InterfaceC1640890sh2) aObjectS323S0100000_32.l0).onFailed((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$45(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        ((C1589580rMH) aObjectS323S0100000_32.l0).LJL((List) obj);
        return null;
    }

    public static final Object invoke$47(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        return Boolean.valueOf(C1576690r1U.LIZ((AudioChatUpdateMessage) aObjectS323S0100000_32.l0, (AbstractC1587520rIx) obj));
    }

    public AObjectS323S0100000_32(C1589580rMH c1589580rMH, int i) {
        this.$t = i;
        if (45 - i != 0) {
            this.l0 = c1589580rMH;
        } else {
            this.l0 = c1589580rMH;
        }
    }

    public static final Object invoke$1(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        IInterceptor iInterceptor = (IInterceptor) aObjectS323S0100000_32.l0;
        InterfaceC1628180sMX it = (InterfaceC1628180sMX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addInterceptor(iInterceptor);
        return Unit.INSTANCE;
    }

    public static final Object invoke$14(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C1636540sa1 c1636540sa1 = (C1636540sa1) aObjectS323S0100000_32.l0;
        Throwable th = (Throwable) obj;
        LiveInteractiveHelper liveInteractiveHelper = c1636540sa1.b;
        if (liveInteractiveHelper != null) {
            ALogger.stacktrace(6, liveInteractiveHelper.getLogTag(), th.getStackTrace());
            return null;
        }
        c1636540sa1.contentView.setVisibility(8);
        return null;
    }

    public static final Object invoke$16(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C1636530sa0 c1636530sa0 = (C1636530sa0) aObjectS323S0100000_32.l0;
        Throwable th = (Throwable) obj;
        LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper = c1636530sa0.b;
        if (liveInteractiveAnnieXHelper != null) {
            ALogger.stacktrace(6, liveInteractiveAnnieXHelper.getLogTag(), th.getStackTrace());
            return null;
        }
        c1636530sa0.contentView.setVisibility(8);
        return null;
    }

    public static final Object invoke$21(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        ((C21149017in) aObjectS323S0100000_32.l0).e.getClass();
        C1649400sul.LIZIZ.setValue(null, C1649400sul.LIZ[0], Long.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static final Object invoke$22(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C1649790svO c1649790svO = (C1649790svO) aObjectS323S0100000_32.l0;
        Object obj2 = ((C04MW) obj).LIZ;
        if (obj2 instanceof C1645230so2) {
            C1645230so2 c1645230so2 = (C1645230so2) obj2;
            if (c1645230so2.LJIILIIL) {
                c1649790svO.LIZLLL(c1645230so2);
            } else {
                c1649790svO.LIZJ(c1645230so2);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$25(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C1587410rIm c1587410rIm = (C1587410rIm) aObjectS323S0100000_32.l0;
        C1586890rHw c1586890rHw = (C1586890rHw) obj;
        PublicScreenRichTextUtilsKt.LIZIZ(c1586890rHw, (IRichTextMessage) c1587410rIm.LIZIZ, c1587410rIm.LJIIJJI(), c1587410rIm.LJJIJ, TextMessageSpanAction.CHAT_CONTENT);
        return c1586890rHw;
    }

    public static final Object invoke$27(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C1587400rIl c1587400rIl = (C1587400rIl) aObjectS323S0100000_32.l0;
        C1586890rHw c1586890rHw = (C1586890rHw) obj;
        PublicScreenRichTextUtilsKt.LIZIZ(c1586890rHw, (IRichTextMessage) c1587400rIl.LIZIZ, c1587400rIl.LJIIJJI(), c1587400rIl.LJJIJ, TextMessageSpanAction.CHAT_CONTENT);
        return c1586890rHw;
    }

    public static final Object invoke$29(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C1587430rIo c1587430rIo = (C1587430rIo) aObjectS323S0100000_32.l0;
        C1586890rHw c1586890rHw = (C1586890rHw) obj;
        PublicScreenRichTextUtilsKt.LIZIZ(c1586890rHw, (IRichTextMessage) c1587430rIo.LIZIZ, c1587430rIo.LJIIJJI(), c1587430rIo.LJJIJ, TextMessageSpanAction.CHAT_CONTENT);
        return c1586890rHw;
    }

    public static final Object invoke$3(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        Function1 function1 = (Function1) aObjectS323S0100000_32.l0;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNull(abstractC1443570nYm, "null cannot be cast to non-null type com.bytedance.live.datacontext.util.Some<T of com.bytedance.android.live.revenue.platform.room.impl.BaseRoomMessageService.useManager>");
        function1.invoke(((C1579780r6T) abstractC1443570nYm).LIZ);
        return Unit.INSTANCE;
    }

    public static final Object invoke$38(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        Function1 function1 = (Function1) aObjectS323S0100000_32.l0;
        Object second = ((Pair) obj).getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "component2(...)");
        function1.invoke(second);
        return Unit.INSTANCE;
    }

    public static final Object invoke$40(AObjectS323S0100000_32 aObjectS323S0100000_32, Object it) {
        AbstractC1632900sU9 abstractC1632900sU9 = (AbstractC1632900sU9) aObjectS323S0100000_32.l0;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Pair(abstractC1632900sU9.b, it);
    }

    public static final Object invoke$46(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        boolean z;
        Set set = (Set) aObjectS323S0100000_32.l0;
        T t2 = ((AbstractC1587520rIx) obj).LIZIZ;
        if (t2 != 0 && set.contains(Long.valueOf(t2.getMessageId()))) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$2(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        IPreviewSyncDataType iPreviewSyncDataType = (IPreviewSyncDataType) aObjectS323S0100000_32.l0;
        AbstractC1443570nYm optional = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNullParameter(optional, "optional");
        InterfaceC1628430sMw interfaceC1628430sMw = (InterfaceC1628430sMw) C1579790r6U.LIZIZ(optional);
        if (interfaceC1628430sMw != null) {
            Observable observableCreate = Observable.create(new AOSubscribeS372S0200000_32(interfaceC1628430sMw, iPreviewSyncDataType, 1));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            return RxCompatKt.LIZLLL(observableCreate);
        }
        Observable<IMessage> observable = C1628370sMq.e;
        Intrinsics.checkNotNull(observable, "null cannot be cast to non-null type io.reactivex.Observable<T of com.bytedance.android.live.revenue.platform.room.impl.BaseRoomMessageService.createWRDSMessageObservable>");
        return observable;
    }

    public static final Object invoke$34(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C21206317s2 c21206317s2 = (C21206317s2) aObjectS323S0100000_32.l0;
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ScreenChatSendResponse screenChatSendResponse = (ScreenChatSendResponse) it.LIZJ;
        c21206317s2.getClass();
        return new PrivilegeBarrageResponse(screenChatSendResponse.getUser(), screenChatSendResponse.getOrderId(), screenChatSendResponse.getLeftDiamond(), screenChatSendResponse.getMsgId(), screenChatSendResponse.getToast(), (int) screenChatSendResponse.getSkin(), screenChatSendResponse.getShowIdentity(), screenChatSendResponse.getIdentityLabel());
    }

    public static final Object invoke$35(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        Map map = (Map) aObjectS323S0100000_32.l0;
        for (IGift iGift : ((IGiftPage) obj).getGifts()) {
            map.put(Long.valueOf(iGift.getId()), iGift);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$42(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        EnterAnimationView enterAnimationView;
        C1593070rRu c1593070rRu = (C1593070rRu) aObjectS323S0100000_32.l0;
        BaseEnterUserMessage baseEnterUserMessage = (BaseEnterUserMessage) obj;
        if (c1593070rRu.isScreenPortrait() && c1593070rRu.isViewValid && (enterAnimationView = c1593070rRu.b) != null && enterAnimationView.getEntryController() != null) {
            ((ViewOnClickListenerC1603730rj6) c1593070rRu.b.getEntryController()).LIZJ(baseEnterUserMessage);
            return null;
        }
        return null;
    }

    public static final Object invoke$43(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        InterfaceC1640890sh2 interfaceC1640890sh2 = (InterfaceC1640890sh2) aObjectS323S0100000_32.l0;
        List<C1640270sg2> list = (List) obj;
        while (true) {
            boolean z = true;
            for (C1640270sg2 c1640270sg2 : list) {
                if (c1640270sg2.LIZJ == -1) {
                    Intrinsics.checkNotNull(list);
                    interfaceC1640890sh2.LIZIZ(list);
                    return Unit.INSTANCE;
                }
                if (!z || !c1640270sg2.LJ) {
                    z = false;
                }
            }
            interfaceC1640890sh2.LIZJ(z);
            Intrinsics.checkNotNull(list);
            interfaceC1640890sh2.onResult(list);
            return Unit.INSTANCE;
        }
    }

    public static final Object invoke$5(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C1639120seB record = (C1639120seB) obj;
        Intrinsics.checkNotNullParameter(record, "record");
        String strLIZ = C1635930sZ2.LIZ((IGiftMessage) aObjectS323S0100000_32.l0);
        record.getClass();
        Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
        record.LIZ = strLIZ;
        String strValueOf = String.valueOf(((IGiftMessage) aObjectS323S0100000_32.l0).getGiftId());
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        record.LJ = strValueOf;
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C1639120seB record = (C1639120seB) obj;
        Intrinsics.checkNotNullParameter(record, "record");
        String strLIZ = C1635930sZ2.LIZ((IGiftMessage) aObjectS323S0100000_32.l0);
        record.getClass();
        Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
        record.LIZ = strLIZ;
        String strValueOf = String.valueOf(((IGiftMessage) aObjectS323S0100000_32.l0).getGiftId());
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        record.LJ = strValueOf;
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        final ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI = (ViewOnClickListenerC1575330qzI) aObjectS323S0100000_32.l0;
        DelegateWidgetLoadTaskScheduler delegateWidgetLoadTaskScheduler = (DelegateWidgetLoadTaskScheduler) obj;
        viewOnClickListenerC1575330qzI.getClass();
        if (C1539405td.LIZ.getValue().booleanValue()) {
            C1576370r0y.LIZ("comment widget load success, try set content visible");
            viewOnClickListenerC1575330qzI.pi();
            return null;
        }
        delegateWidgetLoadTaskScheduler.scheduleP0WidgetLoadTask(viewOnClickListenerC1575330qzI.y1, new IWidgetVisibilityControl() { // from class: X.0r0Y
            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetVisible() {
                C1576370r0y.LIZ("comment widget load success, try set content visible");
                viewOnClickListenerC1575330qzI.pi();
            }

            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetInVisible() {
                C1576370r0y.LIZ("comment widget start load, set content gone");
                UIUtils.setViewVisibility(viewOnClickListenerC1575330qzI.contentView, 8);
                ALogger.i("CommentWidget", "CommentWidget setWidgetInVisible GONE");
            }
        });
        return null;
    }

    public static final Object invoke$9(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI = (ViewOnClickListenerC1575330qzI) aObjectS323S0100000_32.l0;
        InterfaceC1577120r2B interfaceC1577120r2B = (InterfaceC1577120r2B) obj;
        if (viewOnClickListenerC1575330qzI.q != null && viewOnClickListenerC1575330qzI.context != null && viewOnClickListenerC1575330qzI.h != null) {
            ALogger.i("AICloneTag", "manager init, set in commentwidget");
            C1577650r32 c1577650r32 = (C1577650r32) interfaceC1577120r2B;
            viewOnClickListenerC1575330qzI.f3445Y = c1577650r32;
            c1577650r32.LJFF(viewOnClickListenerC1575330qzI.context, viewOnClickListenerC1575330qzI.q, viewOnClickListenerC1575330qzI.h);
            return null;
        }
        ALogger.e("AICloneTag", "param is null");
        C944880aaR.LIZ(InteractivityMonitor.Event.AICloneInitFailed, viewOnClickListenerC1575330qzI.q, 1);
        return null;
    }

    public static final Object invoke$20(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C21149017in c21149017in = (C21149017in) aObjectS323S0100000_32.l0;
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        Integer num = 1;
        new C1635670sYc(c1643170ski.LIZIZ).LIZ("notice_scene", num.toString());
        C21068417Pz.LIZ(c1643170ski, false);
        DisposableKt.bind(((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/wallet_diamond_api/recharge_app_async_notice/", TypesJVMKt.getJavaType(Reflection.typeOf(Unit.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI).singleOrError().subscribe(new AConsumerS119S0100000_32((Object) new AObjectS323S0100000_32(c21149017in, 21), 436), new AConsumerS119S0100000_32((Object) new AObjectS125S0000000_32(4), 437)), c21149017in.a);
        return Unit.INSTANCE;
    }

    public static final Object invoke$23(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C1649790svO c1649790svO = (C1649790svO) aObjectS323S0100000_32.l0;
        if (obj instanceof C1645230so2) {
            C1645230so2 c1645230so2 = (C1645230so2) obj;
            c1649790svO.getClass();
            if (c1645230so2 != null) {
                int i = c1645230so2.LIZ;
                if (i != 0 && i != 1) {
                    if (i == 2) {
                        InterfaceC20992016yZ interfaceC20992016yZ = (InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class);
                        Context context = c1649790svO.a.getContext();
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                        interfaceC20992016yZ.openWallet((Activity) context);
                    }
                } else if (c1645230so2.LJIILIIL) {
                    c1649790svO.LIZLLL(c1645230so2);
                } else {
                    c1649790svO.LIZJ(c1645230so2);
                }
            }
        } else if (obj instanceof C1647920ssN) {
            c1649790svO.getClass();
            C20878916gK.LJ("ttlive_recharge", "recharge success, fetch wallet info.");
            ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().sync("recharge");
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$30(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C21206317s2 c21206317s2 = (C21206317s2) aObjectS323S0100000_32.l0;
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        C1640310sg6 c1640310sg6 = C1640310sg6.LIZ;
        String userId = c21206317s2.LIZJ();
        long jLIZIZ = c21206317s2.LIZIZ();
        String strLIZ = C284160AyB.LIZ(t2);
        String prompt = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        int iLIZ = C21236917wy.LIZ(t2);
        Intrinsics.checkNotNullParameter(userId, "userId");
        JSONObject jSONObjectLJIIJ = C1640310sg6.LJIIJ(Integer.valueOf(iLIZ), strLIZ, false);
        JSONObject jSONObjectLJIILIIL = C1640310sg6.LJIILIIL(null);
        Long lValueOf = Long.valueOf(jLIZIZ);
        c1640310sg6.getClass();
        C1640310sg6.LJIILL("ttlive_privilege_danmaku_tab_status_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, C1640310sg6.LJIIJJI(lValueOf, null));
        if (t2 instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) t2;
            C21198317qk.LIZIZ(apiServerException.getPrompt(), 0);
            if (apiServerException.getErrorCode() == 4024008 && (prompt = apiServerException.getPrompt()) == null) {
                prompt = "等级不足";
            }
        }
        c21206317s2.d.setValue(new DanmakuTabList(new ArrayList(), false, false, -1, 0, prompt));
        return Unit.INSTANCE;
    }

    public static final Object invoke$31(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C21206317s2 c21206317s2 = (C21206317s2) aObjectS323S0100000_32.l0;
        Throwable th = (Throwable) obj;
        C1640310sg6 c1640310sg6 = C1640310sg6.LIZ;
        String userId = c21206317s2.LIZJ();
        long jLIZIZ = c21206317s2.LIZIZ();
        Intrinsics.checkNotNull(th);
        String strLIZ = C284160AyB.LIZ(th);
        if (strLIZ == null) {
            strLIZ = "";
        }
        int iLIZ = C21236917wy.LIZ(th);
        Intrinsics.checkNotNullParameter(userId, "userId");
        JSONObject jSONObjectLJIIJ = C1640310sg6.LJIIJ(Integer.valueOf(iLIZ), strLIZ, false);
        JSONObject jSONObjectLJIILIIL = C1640310sg6.LJIILIIL(null);
        Long lValueOf = Long.valueOf(jLIZIZ);
        c1640310sg6.getClass();
        JSONObject jSONObjectLJIIJJI = C1640310sg6.LJIIJJI(lValueOf, null);
        C1640310sg6.LJIILL("ttlive_privilege_pay_grade_status_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObjectLJIIJJI);
        C1640310sg6.LJIILL("ttlive_privilege_pay_grade_status_error", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObjectLJIIJJI);
        return Unit.INSTANCE;
    }

    public static final Object invoke$32(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C21206317s2 c21206317s2 = (C21206317s2) aObjectS323S0100000_32.l0;
        Throwable th = (Throwable) obj;
        C1640310sg6 c1640310sg6 = C1640310sg6.LIZ;
        String userId = c21206317s2.LIZJ();
        long jLIZIZ = c21206317s2.LIZIZ();
        Intrinsics.checkNotNull(th);
        String strLIZ = C284160AyB.LIZ(th);
        if (strLIZ == null) {
            strLIZ = "";
        }
        int iLIZ = C21236917wy.LIZ(th);
        Intrinsics.checkNotNullParameter(userId, "userId");
        JSONObject jSONObjectLJIIJ = C1640310sg6.LJIIJ(Integer.valueOf(iLIZ), strLIZ, false);
        JSONObject jSONObjectLJIILIIL = C1640310sg6.LJIILIIL(null);
        Long lValueOf = Long.valueOf(jLIZIZ);
        c1640310sg6.getClass();
        JSONObject jSONObjectLJIIJJI = C1640310sg6.LJIIJJI(lValueOf, null);
        C1640310sg6.LJIILL("ttlive_gift_panel_touch_status_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObjectLJIIJJI);
        C1640310sg6.LJIILL("ttlive_gift_panel_touch_status_error", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObjectLJIIJJI);
        return Unit.INSTANCE;
    }

    public static final Object invoke$33(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C21206317s2 c21206317s2 = (C21206317s2) aObjectS323S0100000_32.l0;
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        C1640310sg6 c1640310sg6 = C1640310sg6.LIZ;
        String userId = c21206317s2.LIZJ();
        long jLIZIZ = c21206317s2.LIZIZ();
        String strLIZ = C284160AyB.LIZ(t2);
        if (strLIZ == null) {
            strLIZ = "";
        }
        int iLIZ = C21236917wy.LIZ(t2);
        Intrinsics.checkNotNullParameter(userId, "userId");
        JSONObject jSONObjectLJIIJ = C1640310sg6.LJIIJ(Integer.valueOf(iLIZ), strLIZ, false);
        JSONObject jSONObjectLJIILIIL = C1640310sg6.LJIILIIL(null);
        Long lValueOf = Long.valueOf(jLIZIZ);
        c1640310sg6.getClass();
        C1640310sg6.LJIILL("ttlive_privilege_info_growth_status_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, C1640310sg6.LJIIJJI(lValueOf, null));
        c21206317s2.LIZLLL(null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0rvt] */
    public static final Object invoke$37(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        DynamicHostNetworkServiceImpl dynamicHostNetworkServiceImpl = (DynamicHostNetworkServiceImpl) aObjectS323S0100000_32.l0;
        AbstractC1632900sU9 groupedObs = (AbstractC1632900sU9) obj;
        Intrinsics.checkNotNullParameter(groupedObs, "groupedObs");
        final ?? r0 = new Function2() { // from class: X.0rvt
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                boolean z;
                RoomDataSync old = (RoomDataSync) obj2;
                RoomDataSync roomDataSync = (RoomDataSync) obj3;
                Intrinsics.checkNotNullParameter(old, "old");
                Intrinsics.checkNotNullParameter(roomDataSync, "new");
                if (old.getVersion() == roomDataSync.getVersion()) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        BiPredicate biPredicate = new BiPredicate() { // from class: X.0rvu
            @Override // io.reactivex.functions.BiPredicate
            public final boolean test(Object p0, Object p1) {
                Function2 function2 = r0;
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return ((Boolean) function2.invoke(p0, p1)).booleanValue();
            }
        };
        groupedObs.getClass();
        ObjectHelper.requireNonNull(biPredicate, "comparer is null");
        return new C1632870sU6(groupedObs, Functions.identity(), biPredicate).LJJIIJZLJL(dynamicHostNetworkServiceImpl.c.LJIIIIZZ(), TimeUnit.MILLISECONDS).map(new AFunctionS464S0100000_32((Object) new AObjectS323S0100000_32(groupedObs, 40), 62)).LJJ(Schedulers.io(), 2);
    }

    public static final Object invoke$41(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        C1593070rRu c1593070rRu = (C1593070rRu) aObjectS323S0100000_32.l0;
        IMemberMessage iMemberMessage = (IMemberMessage) obj;
        EnterAnimationView enterAnimationView = c1593070rRu.b;
        C1603040rhz c1603040rhz = c1593070rRu.c;
        if (iMemberMessage == null || !c1593070rRu.isViewValid() || enterAnimationView == null || iMemberMessage.getAction() != 1) {
            C1592200rQV.LIZ(HighlevelNoMessageMonitorEnum.MemberDropCount);
        } else if (iMemberMessage.getEffectConfig() == null && iMemberMessage.getEnterType() == 0) {
            C1592200rQV.LIZ(HighlevelNoMessageMonitorEnum.MemberFilterCount);
        } else {
            boolean z = c1593070rRu.j;
            c1603040rhz.getClass();
            BaseEnterUserMessage baseEnterUserMessageLIZ = C1603040rhz.LIZ(iMemberMessage, z);
            if (C1593110rRy.LIZ(baseEnterUserMessageLIZ)) {
                c1593070rRu.Jg(baseEnterUserMessageLIZ);
                C1592200rQV.LIZ(HighlevelNoMessageMonitorEnum.MemberFilterCount);
            } else {
                if (enterAnimationView.b && enterAnimationView.getEntryController() != null && (baseEnterUserMessageLIZ.LJIIJ != null || baseEnterUserMessageLIZ.LJII != -1)) {
                    return baseEnterUserMessageLIZ;
                }
                C1592200rQV.LIZ(HighlevelNoMessageMonitorEnum.MemberFilterCount);
            }
        }
        return null;
    }

    public static final Object invoke$48(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        PSTopMessagePayload pSTopMessagePayload = (PSTopMessagePayload) obj;
        if (((C1589580rMH) aObjectS323S0100000_32.l0).F.LIZ > 0) {
            return Unit.INSTANCE;
        }
        if (pSTopMessagePayload.getPayload() != null) {
            C1589580rMH c1589580rMH = (C1589580rMH) aObjectS323S0100000_32.l0;
            if (c1589580rMH.x != null) {
                IRoom iRoom = c1589580rMH.c;
                if (iRoom != null) {
                    iRoom.getRoomId();
                }
                List<? extends IMessage> listOa = ((C1589580rMH) aObjectS323S0100000_32.l0).x.Oa(pSTopMessagePayload.getPayload(), pSTopMessagePayload.getActualRoomId());
                if (listOa != null && !listOa.isEmpty()) {
                    C1589580rMH c1589580rMH2 = (C1589580rMH) aObjectS323S0100000_32.l0;
                    c1589580rMH2.M = true;
                    c1589580rMH2.A.bb1(listOa);
                }
                pSTopMessagePayload.setPayload(null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0qze] */
    public static final Object invoke$8(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        final ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI = (ViewOnClickListenerC1575330qzI) aObjectS323S0100000_32.l0;
        InterfaceC1575560qzf interfaceC1575560qzf = (InterfaceC1575560qzf) obj;
        viewOnClickListenerC1575330qzI.S = interfaceC1575560qzf;
        if (interfaceC1575560qzf != null) {
            interfaceC1575560qzf.LIZIZ(ContainerType.PublicScreen, viewOnClickListenerC1575330qzI.j, viewOnClickListenerC1575330qzI);
            viewOnClickListenerC1575330qzI.T = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0qze
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI2 = viewOnClickListenerC1575330qzI;
                    InterfaceC1575560qzf interfaceC1575560qzf2 = viewOnClickListenerC1575330qzI2.S;
                    if (interfaceC1575560qzf2 != null && interfaceC1575560qzf2.isShowing()) {
                        viewOnClickListenerC1575330qzI2.S.LIZJ(ContainerType.PublicScreen);
                    }
                }
            };
            if (C1414550mny.LIZ.getValue().booleanValue()) {
                ViewTreeObserver viewTreeObserver = viewOnClickListenerC1575330qzI.contentView.getViewTreeObserver();
                viewOnClickListenerC1575330qzI.W = new WeakReference<>(viewTreeObserver);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, viewOnClickListenerC1575330qzI.T);
                return null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewOnClickListenerC1575330qzI.contentView.getViewTreeObserver(), viewOnClickListenerC1575330qzI.T);
            return null;
        }
        return null;
    }

    public static final Object invoke$0(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        PrivilegePreloadService privilegePreloadService = (PrivilegePreloadService) aObjectS323S0100000_32.l0;
        IPreloadMessage iPreloadMessage = (IPreloadMessage) obj;
        long scene = iPreloadMessage.getScene();
        String param = iPreloadMessage.getParam();
        privilegePreloadService.getClass();
        ALogger.w("PrivilegePreloadService", "creating preload card");
        Context context = privilegePreloadService.d.getContext();
        Uri uri = Uri.parse((String) C0Q6K.LIZIZ.getValue(null, C0Q6K.LIZ[0]));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        C1538350q1e c1538350q1eLJIIZILJ = Annie.LJIIZILJ(context, uri, "webcast");
        c1538350q1eLJIIZILJ.LIZLLL = new CommonLifecycle() { // from class: X.0POw
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onRelease() {
                ALogger.e("PrivilegePreloadService", "card released");
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                ALogger.w("PrivilegePreloadService", "load succeed");
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str, String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load error: url=");
                sb.append(str);
                sb.append(", reason=");
                sb.append(str2);
                ALogger.e("PrivilegePreloadService", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onContainerError(View view, int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load error: code=");
                sb.append(i);
                sb.append(", reason=");
                sb.append(errorMessage);
                ALogger.e("PrivilegePreloadService", StringBuilderCache.release(sb));
            }
        };
        final HybridCard hybridCardLIZ = c1538350q1eLJIIZILJ.LIZ();
        if (hybridCardLIZ != null) {
            hybridCardLIZ.registerMethod("close", new BaseStatelessMethod<Object, Object>() { // from class: X.0BlY
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                public final Object invoke(Object params, CallContext context2) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(context2, "context");
                    hybridCardLIZ.release();
                    return null;
                }
            });
            hybridCardLIZ.load(null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("preloadData", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, Long.valueOf(scene)), TuplesKt.to("param", param)))));
            RxUtilKt.LIZIZ(Disposables.LIZ(new AActionS591S0100000_30(new WeakReference(hybridCardLIZ), 19)), privilegePreloadService.f);
        } else {
            ALogger.e("PrivilegePreloadService", "create card failed");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$11(Y.AObjectS323S0100000_32 r6, java.lang.Object r7) throws org.json.JSONException {
        /*
            java.lang.Object r5 = r6.l0
            X.0sa1 r5 = (X.C1636540sa1) r5
            com.bytedance.android.livesdkapi.depend.model.live.IBannerInfo r7 = (com.bytedance.android.livesdkapi.depend.model.live.IBannerInfo) r7
            r5.d = r7
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
            X.07JV r0 = X.AnonymousClass0701.LJIJI(r0, r5)
            androidx.lifecycle.ViewModel r6 = r0.LIZ()
            r4 = 0
            if (r6 == 0) goto L5c
            boolean r0 = r6 instanceof com.bytedance.android.livesdk.interactivity.interactive.EpisodeInteractiveContext
            if (r0 == 0) goto L5c
            com.bytedance.android.livesdk.interactivity.interactive.EpisodeInteractiveContext r6 = (com.bytedance.android.livesdk.interactivity.interactive.EpisodeInteractiveContext) r6
            if (r6 == 0) goto L5d
            X.04Zt r0 = r6.bl1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5d
            kotlin.Lazy r0 = com.bytedance.android.livesdk.chatroom.vs_base.base.util.VSOptimizeUtils.LIZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.model.VSOptimizeConfig r0 = (com.bytedance.android.livesdkapi.model.VSOptimizeConfig) r0
            boolean r0 = r0.getInteractionLazy()
            if (r0 == 0) goto L56
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r5.dataCenter
            Y.AObjectS511S0100000_32 r1 = new Y.AObjectS511S0100000_32
            r0 = 3
            r1.<init>(r5, r0)
            io.reactivex.disposables.Disposable r1 = com.bytedance.android.livesdk.interactivity.interactive.utils.LiveInteractiveUtils.LJ(r2, r1)
            if (r1 == 0) goto L4e
            io.reactivex.disposables.CompositeDisposable r0 = r5.a
            r0.add(r1)
        L4e:
            com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveHelper r0 = r5.b
            if (r0 == 0) goto L55
            r0.LJIIJJI(r7)
        L55:
            return r4
        L56:
            java.lang.String r0 = "isInteractConfigExist"
            r5.Kg(r4, r0)
            goto L4e
        L5c:
            r6 = r4
        L5d:
            com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveHelper r0 = r5.b
            if (r0 == 0) goto L6e
            java.lang.String r0 = "update Landscape Status"
            r5.Kg(r4, r0)
        L66:
            android.view.View r1 = r5.contentView
            r0 = 8
            r1.setVisibility(r0)
            goto L4e
        L6e:
            if (r6 == 0) goto L66
            java.lang.String r0 = "episodeInteractiveContext is not null"
            X.C1636640saB.LIZ(r0)
            X.04Zt r0 = r6.bl1()
            io.reactivex.Observable r3 = r0.onValueChanged()
            Y.AConsumerS119S0100000_32 r2 = new Y.AConsumerS119S0100000_32
            r0 = 344(0x158, float:4.82E-43)
            r2.<init>(r5, r0)
            Y.AConsumerS189S0000000_32 r1 = new Y.AConsumerS189S0000000_32
            r0 = 6
            r1.<init>(r0)
            r3.subscribe(r2, r1)
            X.04Zt r0 = r6.bl1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            r0 = 1
            if (r1 != r0) goto L66
            java.lang.String r0 = "isInteractConfigExist: true"
            X.C1636640saB.LIZ(r0)
            java.lang.String r0 = "isInteractConfigExist lazy"
            r5.Kg(r4, r0)
            goto L66
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS323S0100000_32.invoke$11(Y.AObjectS323S0100000_32, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$15(Y.AObjectS323S0100000_32 r6, java.lang.Object r7) throws org.json.JSONException {
        /*
            java.lang.Object r5 = r6.l0
            X.0sa0 r5 = (X.C1636530sa0) r5
            com.bytedance.android.livesdkapi.depend.model.live.IBannerInfo r7 = (com.bytedance.android.livesdkapi.depend.model.live.IBannerInfo) r7
            r5.d = r7
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
            X.07JV r0 = X.AnonymousClass0701.LJIJI(r0, r5)
            androidx.lifecycle.ViewModel r6 = r0.LIZ()
            r4 = 0
            if (r6 == 0) goto L5c
            boolean r0 = r6 instanceof com.bytedance.android.livesdk.interactivity.interactive.EpisodeInteractiveContext
            if (r0 == 0) goto L5c
            com.bytedance.android.livesdk.interactivity.interactive.EpisodeInteractiveContext r6 = (com.bytedance.android.livesdk.interactivity.interactive.EpisodeInteractiveContext) r6
            if (r6 == 0) goto L5d
            X.04Zt r0 = r6.bl1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5d
            kotlin.Lazy r0 = com.bytedance.android.livesdk.chatroom.vs_base.base.util.VSOptimizeUtils.LIZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.model.VSOptimizeConfig r0 = (com.bytedance.android.livesdkapi.model.VSOptimizeConfig) r0
            boolean r0 = r0.getInteractionLazy()
            if (r0 == 0) goto L56
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r5.dataCenter
            Y.AObjectS511S0100000_32 r1 = new Y.AObjectS511S0100000_32
            r0 = 6
            r1.<init>(r5, r0)
            io.reactivex.disposables.Disposable r1 = com.bytedance.android.livesdk.interactivity.interactive.utils.LiveInteractiveUtils.LJ(r2, r1)
            if (r1 == 0) goto L4e
            io.reactivex.disposables.CompositeDisposable r0 = r5.a
            r0.add(r1)
        L4e:
            com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper r0 = r5.b
            if (r0 == 0) goto L55
            r0.LJIIJJI(r7)
        L55:
            return r4
        L56:
            java.lang.String r0 = "isInteractConfigExist"
            r5.Kg(r4, r0)
            goto L4e
        L5c:
            r6 = r4
        L5d:
            com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper r0 = r5.b
            if (r0 == 0) goto L6e
            java.lang.String r0 = "update Landscape Status"
            r5.Kg(r4, r0)
        L66:
            android.view.View r1 = r5.contentView
            r0 = 8
            r1.setVisibility(r0)
            goto L4e
        L6e:
            if (r6 == 0) goto L66
            java.lang.String r0 = "episodeInteractiveContext is not null"
            X.C1636640saB.LIZ(r0)
            X.04Zt r0 = r6.bl1()
            io.reactivex.Observable r3 = r0.onValueChanged()
            Y.AConsumerS119S0100000_32 r2 = new Y.AConsumerS119S0100000_32
            r0 = 345(0x159, float:4.83E-43)
            r2.<init>(r5, r0)
            Y.AConsumerS189S0000000_32 r1 = new Y.AConsumerS189S0000000_32
            r0 = 7
            r1.<init>(r0)
            r3.subscribe(r2, r1)
            X.04Zt r0 = r6.bl1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            r0 = 1
            if (r1 != r0) goto L66
            java.lang.String r0 = "isInteractConfigExist: true"
            X.C1636640saB.LIZ(r0)
            java.lang.String r0 = "isInteractConfigExist lazy"
            r5.Kg(r4, r0)
            goto L66
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS323S0100000_32.invoke$15(Y.AObjectS323S0100000_32, java.lang.Object):java.lang.Object");
    }

    public static final Object invoke$4(AObjectS323S0100000_32 aObjectS323S0100000_32, Object obj) {
        BottomRightBannerWidget bottomRightBannerWidget = (BottomRightBannerWidget) aObjectS323S0100000_32.l0;
        Map map = (Map) obj;
        if (bottomRightBannerWidget.contentView == null) {
            return Unit.INSTANCE;
        }
        Integer num = (Integer) map.get(BottomRightBannerWidget.VisibilitySource.LANDSCAPE_SWITCH_CONTROLLER);
        boolean z = false;
        if (num != null) {
            bottomRightBannerWidget.contentView.setVisibility(num.intValue());
        } else {
            Integer num2 = (Integer) map.get(BottomRightBannerWidget.VisibilitySource.URL_PARAMETER);
            if (num2 != null) {
                bottomRightBannerWidget.contentView.setVisibility(num2.intValue());
            } else {
                Integer num3 = (Integer) map.get(BottomRightBannerWidget.VisibilitySource.HIDE_BEFORE_LOADED);
                if (num3 != null) {
                    bottomRightBannerWidget.contentView.setVisibility(num3.intValue());
                } else {
                    Integer num4 = (Integer) map.get(BottomRightBannerWidget.VisibilitySource.UNCLASSIFIED);
                    if (num4 != null) {
                        bottomRightBannerWidget.contentView.setVisibility(num4.intValue());
                    } else {
                        bottomRightBannerWidget.contentView.setVisibility(0);
                    }
                }
            }
        }
        if (bottomRightBannerWidget.contentView.getVisibility() != 0) {
            z = true;
        }
        bottomRightBannerWidget.o.LIZJ(Boolean.valueOf(z));
        if (C1689206ch.LIZLLL(bottomRightBannerWidget.dataContext) != null) {
            C1689206ch.LIZLLL(bottomRightBannerWidget.dataContext).LJJ();
        }
        InterfaceC1615320s1n interfaceC1615320s1n = bottomRightBannerWidget.g;
        if (interfaceC1615320s1n != null) {
            if (z) {
                interfaceC1615320s1n.hide();
            } else {
                interfaceC1615320s1n.show();
            }
        }
        return Unit.INSTANCE;
    }
}
