package X;

import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.FullDialogHoverEvent;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$MessageModelType;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.user.UnFollowParams;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomScene;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessSession;
import com.bytedance.android.livesdkapi.room.handler.enterroom.PreviewReportBuilder;
import com.bytedance.android.livesdkapi.room.handler.enterroom.PreviewReportData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.livesdk.preview.event.VHEvent;
import com.bytedance.livesdk.preview.merge.MergeDataContext;
import com.bytedance.livesdk.preview.merge.PreviewViewHolderStatus;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0s4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1617280s4x implements InterfaceC1529105ry {
    public final DataCenter LIZ;
    public final C1606520rnb<Boolean> LIZIZ;
    public final C1606520rnb<Boolean> LIZJ;
    public final CompositeDisposable LIZLLL;
    public MergeDataContext LJ;
    public C1748106mC LJFF;
    public final C1617310s50 LJI;

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final Observable<Boolean> LIZ() {
        return this.LIZJ.LIZIZ();
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final Observable<Boolean> previewCompShowEvent() {
        return this.LIZIZ.LIZIZ();
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final void onPurchasingIntentionAction() {
        ALogger.d("LiveRoomFunctionHandler", "onPurchasingIntentionAction");
        RxBus.LIZJ().LIZ(new Object() { // from class: X.0ZS0
        });
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final boolean isLinkmic() {
        ILinkServiceExternal iLinkServiceExternal;
        Long lValueOf;
        Map<String, Long> linkMap;
        try {
            Integer num = (Integer) this.LIZ.get("data_link_state", (String) 0);
            if (num != null && num.intValue() == 0 && (iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)) != null && (lValueOf = Long.valueOf(iLinkServiceExternal.getRevLinkControlLoadTs())) != null && lValueOf.longValue() == 0) {
                String str = (String) this.LIZ.get("data_first_frame_sei", "");
                Map<String, Long> linkMap2 = DataCenterExtensionsKt.room(this.LIZ).getLinkMap();
                if ((linkMap2 == null || linkMap2.get(ProfileManager.VERSION) == null) && ((linkMap = DataCenterExtensionsKt.room(this.LIZ).getLinkMap()) == null || linkMap.get("7") == null)) {
                    Intrinsics.checkNotNull(str);
                    if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\\"ver\\\":2,", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\\"ver\\\":6", false, 2, (Object) null)) {
                        return false;
                    }
                }
                return true;
            }
            Intrinsics.checkNotNull(num);
            if (!C270180Abd.LIZ(num.intValue(), 64) && !C270180Abd.LIZ(num.intValue(), 4)) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.r.ha.sim45", "islin5", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("Error parsing json", e);
            return false;
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final void takeLiveRoomScreenshot(InterfaceC2351701Gur<String, String> bitmapObserver) {
        Intrinsics.checkNotNullParameter(bitmapObserver, "bitmapObserver");
        this.LIZ.lambda$put$1("cmd_screenshot_live_room", bitmapObserver);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final void startVBoost(int i) {
        if (i == 0) {
            C937340aOH.LIZ(3, C918000Zt5.LIZ.getValue().LJ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0s50] */
    public C1617280s4x(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = new C1606520rnb<>((Object) null);
        this.LIZJ = new C1606520rnb<>(Boolean.FALSE);
        this.LIZLLL = new CompositeDisposable();
        this.LJI = new ILivePreviewBusinessSession(this) { // from class: X.0s50
            public final ILiveEnterRoomScene.RoomFunction LIZ = ILiveEnterRoomScene.RoomFunction.INSTANCE;
            public final DataCenter LIZIZ;

            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessSession
            public final DataCenter getDataCenter() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessSession
            public final ILiveEnterRoomScene getScene() {
                return this.LIZ;
            }

            {
                this.LIZIZ = this.LIZ;
            }
        };
    }

    public final void LIZIZ(VHPreviewContext vHPreviewContext) {
        PreviewViewHolderStatus viewHolderStatus;
        InterfaceC1616790s4A<VHEvent> vhEvent;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        this.LJ = vHPreviewContext;
        if (vHPreviewContext != null) {
            Completable completableYk1 = vHPreviewContext.Yk1();
            if (completableYk1 != null && (disposableSubscribe2 = completableYk1.subscribe(new AActionS592S0100000_32(this, 40))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.LIZLLL);
            }
            viewHolderStatus = vHPreviewContext.getViewHolderStatus();
        } else {
            viewHolderStatus = null;
        }
        if (viewHolderStatus == PreviewViewHolderStatus.ON_SELECT) {
            this.LIZIZ.LIZJ(Boolean.TRUE);
        }
        if (vHPreviewContext != null && (vhEvent = vHPreviewContext.getVhEvent()) != null && (publishSubjectOnEvent = vhEvent.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 954), 425))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZLLL);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final void enterRoom(ILiveEnterRoomCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ILiveEnterRoomParams enterParams = callback.getEnterParams(this.LJI);
        String name = enterParams.getEnterKey().getName();
        Bundle businessBundle = enterParams.getBusinessBundle();
        String clickMethod = enterParams.getClickMethod();
        Bundle firstRoomLogParams = enterParams.getFirstRoomLogParams();
        Map<String, String> commonLogParams = enterParams.getCommonLogParams();
        callback.onBeforeEnterRoom(this.LJI);
        enterRoom(name, businessBundle, clickMethod, firstRoomLogParams, commonLogParams);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.06mC] */
    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final <T extends InterfaceC1617370s56> T getLogger(Class<T> loggerClass) {
        final Map map;
        Intrinsics.checkNotNullParameter(loggerClass, "loggerClass");
        if (Intrinsics.areEqual(loggerClass, InterfaceC1617480s5H.class)) {
            if (this.LJFF == null) {
                Room room = (Room) this.LIZ.get("data_room");
                final boolean zLIZJ = DouPlusUtil.LIZJ(this.LIZ);
                final boolean zLIZLLL = DouPlusUtil.LIZLLL(this.LIZ);
                DataCenter dataCenter = this.LIZ;
                if (dataCenter != null) {
                    ((Boolean) dataCenter.get("enter_from_hybrid_ad", (String) Boolean.FALSE)).booleanValue();
                }
                final boolean zEnterRoomNeedClick = DouPlusUtil.enterRoomNeedClick(this.LIZ);
                final Map<String, String> mapLJ = DouPlusUtil.LJ(this.LIZ);
                final Map<String, String> mapLJFF = DouPlusUtil.LJFF(this.LIZ);
                DataCenter dataCenter2 = this.LIZ;
                if (dataCenter2 == null || (map = (Map) dataCenter2.get("live_hybrid_ad_log_extra_map", (String) new HashMap())) == null) {
                    map = new HashMap();
                }
                final Map<String, String> mapLIZ = C1138004Ql.LIZ(this.LIZ);
                if (room != null) {
                    room.getId();
                }
                this.LJFF = new InterfaceC1617480s5H(zLIZJ, zLIZLLL, zEnterRoomNeedClick, mapLJ, mapLJFF, map, mapLIZ) { // from class: X.06mC
                    public final boolean LIZ;
                    public final boolean LIZIZ;
                    public final Map<String, String> LIZJ;
                    public final Map<String, String> LIZLLL;
                    public final Map<String, String> LJ;
                    public final Map<String, String> LJFF;
                    public final boolean LJI;

                    public static Mob.Extra LIZ(String str, Map map2, JSONObject jSONObject) {
                        Mob.Extra extraObtain = Mob.Extra.obtain();
                        extraObtain.putAdExtra(jSONObject);
                        extraObtain.putAll(map2);
                        if (!TextUtils.isEmpty(str)) {
                            extraObtain.put("refer", str);
                        }
                        return extraObtain;
                    }

                    @Override // X.InterfaceC1617480s5H
                    public final void onClickPromotion(String str, String str2, String str3, JSONObject jSONObject) {
                        if (this.LIZ) {
                            ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).logEvent(true, str, str2, LIZ(str3, this.LIZJ, jSONObject).map());
                        }
                        if (this.LIZIZ) {
                            ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).logEvent(true, str, str2, LIZ(str3, this.LIZLLL, jSONObject).map());
                            if (this.LJI) {
                                if (TextUtils.equals("slidecart_click", str2) || TextUtils.equals("click_product", str2)) {
                                    Map<String, String> map2 = LIZ(str3, this.LJ, jSONObject).map();
                                    map2.put("refer", "live_automatic");
                                    ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).logEvent(true, str, "click", map2);
                                }
                            }
                        }
                    }

                    {
                        this.LIZ = zLIZJ;
                        this.LIZIZ = zLIZLLL;
                        this.LIZJ = mapLJ;
                        this.LIZLLL = mapLJFF;
                        this.LJ = mapLIZ;
                        this.LJFF = map;
                        this.LJI = zEnterRoomNeedClick;
                    }
                };
            }
            C1748106mC c1748106mC = this.LJFF;
            Intrinsics.checkNotNull(c1748106mC, "null cannot be cast to non-null type T of com.bytedance.android.livesdk.room.handler.SimpleLiveRoomFunctionHandler.getLogger");
            return c1748106mC;
        }
        Object objLIZ = C687302fU.LIZ(loggerClass, new Object());
        Intrinsics.checkNotNull(objLIZ);
        return (T) objLIZ;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final Observable<? extends IBaseUser> loginIn(Context context, MiddlewareLoginParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Observable<IBaseUser> observableLogin = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().login(context, params);
        Intrinsics.checkNotNullExpressionValue(observableLogin, "login(...)");
        return observableLogin;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final void onPermissionChange(int i, boolean z) {
        if (i == 0) {
            C1460190nza c1460190nza = (C1460190nza) this.LIZ.get("data_live_mini_app_commerce_status", (String) new C1460190nza());
            boolean z2 = !z;
            c1460190nza.LIZIZ = z2;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null) {
                roomContextLIZLLL.getUser().getValue().setEnableShowCommerceSale(z2);
            }
            this.LIZ.lambda$put$1("data_live_mini_app_commerce_status", c1460190nza);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final void sendLogger(String eventName, Map<String, String> logExtra) {
        Function2<String, HashMap<String, String>, Unit> previewMobAction;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        MergeDataContext mergeDataContext = this.LJ;
        if (mergeDataContext != null && (previewMobAction = mergeDataContext.getPreviewMobAction()) != 0) {
            if (logExtra instanceof HashMap) {
                map = logExtra;
            } else {
                map = new HashMap<>(logExtra);
            }
            previewMobAction.invoke(eventName, map);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final void sendLogger(String eventName, Function1<? super PreviewReportBuilder, Unit> builder) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(builder, "builder");
        PreviewReportBuilder previewReportBuilder = new PreviewReportBuilder(this.LIZ);
        builder.invoke(previewReportBuilder);
        PreviewReportData previewReportDataBuild = previewReportBuilder.build();
        previewReportDataBuild.setDataCenter(previewReportDataBuild.getDataCenter());
        sendLogger(eventName, previewReportDataBuild.getReportMap());
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final void fullDialogHoverStateChange(int i, boolean z) {
        boolean z2;
        Integer numValueOf;
        if (i != 1 && i != 2 && i != 3 && i != 6) {
            z2 = false;
        } else {
            z2 = true;
        }
        FullDialogHoverEvent fullDialogHoverEvent = new FullDialogHoverEvent(z2, z);
        if (new SSettingKey<Boolean>() { // from class: X.0s52
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fullDialogHoverStateChange new state:");
            sb.append(i);
            sb.append(", translucent:");
            sb.append(z);
            ALogger.i("SimpleLiveRoomFunctionHandler", StringBuilderCache.release(sb));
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
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fullDialogHoverStateChange old state:");
            sb2.append(i);
            sb2.append(", translucent:");
            sb2.append(z);
            ALogger.i("SimpleLiveRoomFunctionHandler", StringBuilderCache.release(sb2));
            RxBus.LIZJ().LIZ(fullDialogHoverEvent);
        }
        DataCenter dataCenter = this.LIZ;
        if (dataCenter != null) {
            numValueOf = Integer.valueOf(dataCenter.hashCode());
        } else {
            numValueOf = null;
        }
        C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(numValueOf);
        if (c1631206KdLIZ != null) {
            c1631206KdLIZ.LIZIZ(fullDialogHoverEvent);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final void detachWindow(Activity activity, String str, Window window) {
        C21694319oY.LJI().LIZLLL(activity, str, window);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final void toFullScreen(Activity activity, String str, Window window) {
        C21694319oY.LJI().LJIIIZ(activity, str, window);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final void toHalfScreen(Activity activity, String str, Window window) {
        C21694319oY.LJI().LJIIJ(activity, str, window);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final boolean insertLegalMessage(long j, String content, boolean z) {
        RoomContext roomContextLIZLLL;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZJ;
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epQf;
        InterfaceC1585630rFu value;
        Intrinsics.checkNotNullParameter(content, "content");
        if (DataCenterExtensionsKt.room(this.LIZ).getId() != j || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZ, 0L, 2)) == null || (interfaceC1583400rCJLIZJ = C1674706aM.LIZJ(roomContextLIZLLL)) == null || (interfaceC1702406epQf = interfaceC1583400rCJLIZJ.Qf()) == null || (value = interfaceC1702406epQf.getValue()) == null) {
            return false;
        }
        value.Y8(C1578450r4K.LIZ(null, PSMessageAction.SYSTEM, PublicScreenConfig$MessageModelType.COMMERCE_NOTICE, null, null, content, false, z, false));
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final void attachWindow(Activity activity, String str, Window window, Function2<? super Boolean, ? super Integer, Unit> function2) {
        C21694319oY.LJI().LIZIZ(activity, str, window, function2);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final void jetDanmaku(String str, long j, String str2, String str3) {
        this.LIZ.lambda$put$1("data_live_ecom_message", new C1593160rS3(j, str, str2, str3));
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final Observable<C1485210odw> follow(Context context, String userId, String str, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
        FollowParams.Builder builder = new FollowParams.Builder();
        builder.setUserId(userId);
        builder.setSecUserId(str);
        FollowParams.Builder builder2 = builder;
        builder2.setRoomId(j);
        Observable<C1485210odw> observableFollow = interfaceC1485280oe3LJIIIIZZ.follow(builder2.build());
        Intrinsics.checkNotNullExpressionValue(observableFollow, "follow(...)");
        return observableFollow;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final Observable<C1485210odw> unFollow(Context context, String userId, String str, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
        UnFollowParams.Builder builder = new UnFollowParams.Builder();
        builder.setUserId(userId);
        builder.setSecUserId(str);
        UnFollowParams.Builder builder2 = builder;
        builder2.setRoomId(j);
        Observable<C1485210odw> observableUnFollow = interfaceC1485280oe3LJIIIIZZ.unFollow(builder2.build());
        Intrinsics.checkNotNullExpressionValue(observableUnFollow, "unFollow(...)");
        return observableUnFollow;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final void onCouponMessage(int i, long j, String str, int i2, long j2) {
        this.LIZ.lambda$put$1("DATA_COMMERCE_ECOM_MESSAGE", new C1617520s5L(i, j, i2, j2, str));
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler
    public final void enterRoom(String businesskey, Bundle businessBundle, String clickMethod, Bundle bundle, Map<String, String> map) {
        Function5<String, Bundle, String, Bundle, Map<String, String>, Unit> mergeEnterAction;
        Intrinsics.checkNotNullParameter(businesskey, "businesskey");
        Intrinsics.checkNotNullParameter(businessBundle, "businessBundle");
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        MergeDataContext mergeDataContext = this.LJ;
        if (mergeDataContext != null && (mergeEnterAction = mergeDataContext.getMergeEnterAction()) != null) {
            mergeEnterAction.invoke(businesskey, businessBundle, clickMethod, bundle, map);
        }
    }
}
