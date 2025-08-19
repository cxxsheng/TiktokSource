package X;

import X.C1921440zzX;
import X.C19698911vU;
import X.C19699011vV;
import X.C19700211vh;
import X.C19701911vy;
import X.C19713611xr;
import X.C19759412Cn;
import X.C1EWE;
import X.C646030PFm;
import X.InterfaceC1162204Zt;
import X.InterfaceC19606011gV;
import Y.AConsumerS126S0100000_39;
import android.app.Application;
import android.os.SystemClock;
import android.util.LruCache;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import com.bytedance.android.gamecp.common.utils.PkgInstallChecker;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardDisplayInfo;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceRequestType;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceShowType;
import com.bytedance.android.gamecp.host_api.service.IHostLiveService;
import com.bytedance.android.gamecp.live_impl.GamePromoteRoomController;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteServiceApi;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS66S1300000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.11vU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19698911vU {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJFF(String str) {
        if (!Intrinsics.areEqual(str, "card_update_from_enter") && !Intrinsics.areEqual(str, "card_update_from_enter_backend") && !Intrinsics.areEqual(str, "card_update_from_enter_preload")) {
            return false;
        }
        return true;
    }

    public static Room LIZLLL(String str, String str2, ILiveRoomControllerProvider.ProviderSource providerSource) throws NumberFormatException {
        long j;
        if (C19650311ne.LIZIZ(providerSource)) {
            IHostLiveService liveService = HostProxy.getHostService().getLiveService();
            if (str != null) {
                j = Long.parseLong(str);
            } else {
                j = 0;
            }
            if (str2 == null) {
                str2 = "";
            }
            return liveService.LJJJJZ(j, str2, providerSource.name());
        }
        return HostProxy.getHostService().getLiveService().LIZJ();
    }

    public static void LIZJ(Function2 onSuccess, C19699211vX dataContext, String roomID, Function2 onFail) {
        Intrinsics.checkNotNullParameter(roomID, "roomID");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        RoomContext.g1.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(roomID, "", "DEFAULT");
        if (roomContextLIZIZ == null) {
            onFail.invoke(10007, "room context is null.");
            return;
        }
        ALambdaS66S1300000_39 aLambdaS66S1300000_39 = new ALambdaS66S1300000_39(onFail, (Function2<? super Integer, ? super String, Unit>) dataContext, (C19699211vX) roomID, (String) onSuccess, (Function2<? super GameIntroduceCardItem, ? super Boolean, Unit>) 0);
        C19701911vy c19701911vy = roomContextLIZIZ.P;
        if (c19701911vy == null && !roomContextLIZIZ.N) {
            roomContextLIZIZ.Q = aLambdaS66S1300000_39;
        } else {
            roomContextLIZIZ.G = true;
            aLambdaS66S1300000_39.invoke(c19701911vy);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final long r24, final long r26, final com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider.ProviderSource r28, final io.reactivex.disposables.CompositeDisposable r29, java.lang.String r30, java.lang.String r31, final java.lang.String r32, final java.lang.String r33, final kotlin.jvm.functions.Function2 r34, final kotlin.jvm.functions.Function2 r35, boolean r36) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19698911vU.LIZ(long, long, com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider$ProviderSource, io.reactivex.disposables.CompositeDisposable, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, com.bytedance.android.gamecp.live_impl.RoomContext] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, com.bytedance.android.gamecp.live_impl.RoomContext] */
    public static Disposable LJ(final long j, final long j2, final ILiveRoomControllerProvider.ProviderSource source, final CompositeDisposable disposable, final String str, final String str2, final String str3, final String str4, final Function2 onSuccess, final Function2 onFail, final boolean z) {
        long type;
        String str5;
        String str6;
        String str7;
        String str8;
        int i;
        final IntroduceShowType introduceShowType;
        InterfaceC1162204Zt<ArrayList<C0AED>> interfaceC1162204ZtCl1;
        String str9;
        String str10;
        String str11;
        String str12;
        Unit unit;
        long j3;
        String str13;
        GamePromoteRoomController gamePromoteRoomController;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        int i2 = 0;
        FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), FMPMonitorTracker.LJI, "net_begin", "net_duration", false);
        if (IntroduceRequestType.RULE.getType() != j2 && IntroduceRequestType.AUTO.getType() != j2) {
            type = j2;
        } else {
            type = IntroduceRequestType.AUTO.getType();
        }
        if (C19650311ne.LIZIZ(source)) {
            str5 = "preview";
        } else {
            str5 = "room";
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C19650511ng c19650511ng = RoomContext.g1;
        String str14 = "";
        if (str == null) {
            str6 = "";
        } else {
            str6 = str;
        }
        if (str4 == null) {
            str7 = "";
        } else {
            str7 = str4;
        }
        String strName = source.name();
        c19650511ng.getClass();
        ?? LIZIZ = C19650511ng.LIZIZ(str6, str7, strName);
        objectRef.element = LIZIZ;
        ArrayList<C0AED> value = null;
        if (LIZIZ == 0) {
            C19699911ve c19699911ve = C19699911ve.LIZIZ;
            if (str == null) {
                str9 = "";
            } else {
                str9 = str;
            }
            if (str4 == null) {
                str10 = "";
            } else {
                str10 = str4;
            }
            ILiveRoomController iLiveRoomControllerLJI = c19699911ve.LJI(str9, str10, source);
            if ((iLiveRoomControllerLJI instanceof GamePromoteRoomController) && (gamePromoteRoomController = (GamePromoteRoomController) iLiveRoomControllerLJI) != null) {
                gamePromoteRoomController.LJIILLIIL();
            }
            try {
                IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                if (iGameCPService != null) {
                    if (str != null) {
                        j3 = Long.parseLong(str);
                    } else {
                        j3 = 0;
                    }
                    if (str4 == null) {
                        str13 = "";
                    } else {
                        str13 = str4;
                    }
                    iGameCPService.I(j3, str13, source.name());
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.liv8.ut.IntroduceCardDataUtils", "innerFetchExplanationCardData", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            C19650511ng c19650511ng2 = RoomContext.g1;
            if (str == null) {
                str11 = "";
            } else {
                str11 = str;
            }
            if (str4 == null) {
                str12 = "";
            } else {
                str12 = str4;
            }
            String strName2 = source.name();
            c19650511ng2.getClass();
            objectRef.element = C19650511ng.LIZIZ(str11, str12, strName2);
        }
        RoomContext roomContext = (RoomContext) objectRef.element;
        if (roomContext != null && (interfaceC1162204ZtCl1 = roomContext.cl1()) != null) {
            value = interfaceC1162204ZtCl1.getValue();
        }
        C0AED c0aedLIZLLL = C19650211nd.LIZLLL(str3, value);
        if (c0aedLIZLLL == null || (str8 = c0aedLIZLLL.p) == null) {
            str8 = "";
        }
        LruCache<String, C1296280jjD> lruCache = PkgInstallChecker.LIZ;
        C1296280jjD c1296280jjDLIZJ = PkgInstallChecker.LIZJ(HostProxy.getHostService().getHostContext().getApplication(), str8);
        if (c1296280jjDLIZJ != null && c1296280jjDLIZJ.LIZIZ) {
            i = 1;
        } else {
            i = 0;
        }
        RoomContext roomContext2 = (RoomContext) objectRef.element;
        if (roomContext2 != null) {
            i2 = roomContext2.p;
        }
        if (j2 == IntroduceRequestType.MANUAL.getType()) {
            introduceShowType = IntroduceShowType.MANUAL;
        } else if (j2 == IntroduceRequestType.AUTO.getType()) {
            introduceShowType = IntroduceShowType.AUTO;
        } else if (j2 == IntroduceRequestType.TIMER.getType()) {
            introduceShowType = IntroduceShowType.TIMER;
        } else if (j2 == IntroduceRequestType.RULE.getType()) {
            introduceShowType = IntroduceShowType.RULE;
        } else {
            introduceShowType = IntroduceShowType.MANUAL;
        }
        GamePromoteServiceApi gamePromoteServiceApi = (GamePromoteServiceApi) C12CK.LIZ().LIZIZ(GamePromoteServiceApi.class);
        if (str != null) {
            str14 = str;
        }
        Observable<C19759412Cn<C19701911vy>> observableDoFinally = gamePromoteServiceApi.fetchIntroduceCardNew(str14, str2, str3, j, str5, i, i2, Long.valueOf(type)).doFinally(new Action() { // from class: X.11oF
            @Override // io.reactivex.functions.Action
            public final void run() {
                FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), FMPMonitorTracker.LJI, "net_begin");
            }
        });
        final int i3 = i2;
        final IntroduceShowType introduceShowType2 = introduceShowType;
        Disposable disposableSubscribe = observableDoFinally.subscribe(new AConsumerS126S0100000_39((Function1) new Function1<C19759412Cn<C19701911vy>, Unit>() { // from class: com.bytedance.android.gamecp.live_impl.utils.IntroduceCardDataUtils$innerFetchExplanationCardData$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v5, types: [T, com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C19759412Cn<C19701911vy> c19759412Cn) throws NumberFormatException {
                RoomContext roomContext3;
                InterfaceC1162204Zt<IntroduceCardDisplayInfo> interfaceC1162204ZtEl1;
                IntroduceCardDisplayInfo value2;
                long j4;
                C19701911vy c19701911vy = c19759412Cn.LIZIZ;
                if (c19701911vy != null) {
                    Ref.ObjectRef<RoomContext> objectRef2 = objectRef;
                    int i4 = i3;
                    long j5 = j2;
                    Function2<GameIntroduceCardItem, Boolean, Unit> function2 = onSuccess;
                    String str15 = str4;
                    ILiveRoomControllerProvider.ProviderSource providerSource = source;
                    String str16 = str;
                    IntroduceShowType introduceShowType3 = introduceShowType2;
                    RoomContext roomContext4 = objectRef2.element;
                    if (roomContext4 != null && !roomContext4.isCleared()) {
                        objectRef2.element.p = i4 + 1;
                    }
                    IntroduceCardDisplayInfo introduceCardDisplayInfo = c19701911vy.LJ;
                    if (introduceCardDisplayInfo != null) {
                        C19700211vh.LIZ(introduceCardDisplayInfo, str15, providerSource);
                        if (C1921440zzX.LIZ.getValue().booleanValue()) {
                            RoomContext roomContext5 = objectRef2.element;
                            if (roomContext5 != null && (interfaceC1162204ZtEl1 = roomContext5.el1()) != null && (value2 = interfaceC1162204ZtEl1.getValue()) != null && value2.a) {
                                IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                                if (iGameCPService2 != null) {
                                    Application application = HostProxy.getHostService().getHostContext().getApplication();
                                    if (str16 != null) {
                                        j4 = Long.parseLong(str16);
                                    } else {
                                        j4 = 0;
                                    }
                                    if (str15 == null) {
                                        str15 = "";
                                    }
                                    iGameCPService2.LLZILL(application, j4, str15, providerSource.name());
                                }
                            } else {
                                IGameCPService iGameCPService3 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                                if (iGameCPService3 != null) {
                                    iGameCPService3.u();
                                }
                            }
                        }
                    }
                    if (IntroduceRequestType.MANUAL.getType() == j5 && (roomContext3 = objectRef2.element) != null && !roomContext3.isCleared()) {
                        objectRef2.element.hl1().setValue(Boolean.valueOf(c19701911vy.LIZLLL));
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isIntroducing : ");
                    sb.append(c19701911vy.LIZLLL);
                    GameCPLogger.LIZJ("CardLoadOpt", StringBuilderCache.release(sb));
                    Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                    if (c19701911vy.LIZLLL) {
                        ?? LIZIZ2 = C19699011vV.LIZIZ(c19701911vy, j5);
                        LIZIZ2.setRoomID(str16);
                        objectRef3.element = LIZIZ2;
                        function2.invoke(LIZIZ2, Boolean.TRUE);
                    } else {
                        function2.invoke(null, Boolean.FALSE);
                    }
                    InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                    if (interfaceC19606011gV != null) {
                        HashMap map = new HashMap();
                        map.put("status", "request success");
                        map.put("show_type", introduceShowType3.getType());
                        GameIntroduceCardItem gameIntroduceCardItem = (GameIntroduceCardItem) objectRef3.element;
                        if (gameIntroduceCardItem != null) {
                            map.put("introduce_type", String.valueOf(gameIntroduceCardItem.e));
                        }
                        interfaceC19606011gV.reportFullLinkEvent(map);
                    }
                } else {
                    onFail.invoke(10003, "服务端未返回Data结构");
                }
                return Unit.INSTANCE;
            }
        }, 86), new AConsumerS126S0100000_39((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.gamecp.live_impl.utils.IntroduceCardDataUtils$innerFetchExplanationCardData$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                Throwable th3 = th2;
                Intrinsics.checkNotNull(th3);
                if (10037 == C19713611xr.LIZ(th3) && z) {
                    disposable.clear();
                    String str15 = str;
                    String str16 = str2;
                    String str17 = str3;
                    String str18 = str4;
                    C19698911vU.LIZ(j + 1, j2, source, disposable, str15, str16, str17, str18, onSuccess, onFail, true);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("请求-失败,error=");
                    sb.append(C19713611xr.LIZ(th3));
                    sb.append(",msg=");
                    sb.append(C19713611xr.LIZIZ(th3));
                    String strRelease = StringBuilderCache.release(sb);
                    C1EWE.LIZIZ(6, "IntroduceCardDataUtils", strRelease);
                    onFail.invoke(Integer.valueOf(C19713611xr.LIZ(th3)), strRelease);
                }
                InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                if (interfaceC19606011gV != null) {
                    HashMap map = new HashMap();
                    IntroduceShowType introduceShowType3 = introduceShowType;
                    map.put("status", "request fail");
                    map.put("show_type", introduceShowType3.getType());
                    String strLIZIZ = C19713611xr.LIZIZ(th3);
                    if (strLIZIZ != null) {
                        map.put(MiPushCommandMessage.KEY_REASON, strLIZIZ);
                    }
                    interfaceC19606011gV.reportFullLinkEvent(map);
                }
                return Unit.INSTANCE;
            }
        }, 86));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
