package com.bytedance.android.format.service;

import O.O;
import X.C0B6I;
import X.C0LPT;
import X.C0MAO;
import X.C0MAP;
import X.C12M5;
import X.C1408470meA;
import X.C1445005eP;
import X.C1486070ofK;
import X.C1637570sbg;
import X.C1918550zus;
import X.C1919110zvm;
import X.C1E0C;
import X.C1E0I;
import X.C1E0S;
import X.C1E0V;
import X.C1E0W;
import X.C1J3K;
import X.C21287318Ce;
import X.C2277471DyQ;
import X.C2277901Dz7;
import X.C2277931DzA;
import X.C2277941DzB;
import X.C2359291HGy;
import X.C284290AyO;
import X.C785720UlD;
import X.C928500aA1;
import X.C928610aAC;
import X.C945080aal;
import X.InterfaceC1297250jkm;
import X.InterfaceC1485280oe3;
import X.InterfaceC1500105nI;
import X.InterfaceC1707870uR4;
import X.InterfaceC1751700vZl;
import X.InterfaceC2269211Dl6;
import X.InterfaceC928400a9r;
import X.InterfaceC928620aAD;
import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.format.api.FormatApi;
import com.bytedance.android.format.audioservice.FormatAudioManagerV2;
import com.bytedance.android.format.live.FormatLiveEvent$FormatCommonEvent;
import com.bytedance.android.format.live.FormatLiveFragment;
import com.bytedance.android.format.live.feedcard.FormatLiveAiProductTopicFeedCard;
import com.bytedance.android.format.live.feedcard.FormatLiveSharedFeedCard;
import com.bytedance.android.format.live.feedcard.FormatLiveSingleFeedCard;
import com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveCloudFeedCard;
import com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveCloudPlayManager;
import com.bytedance.android.format.live.preview.FormatLivePreviewRoomRootUI;
import com.bytedance.android.format.live.rips.FormatLiveRoomRootLogic;
import com.bytedance.android.format.model.AiPlayGenerateRequest;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLivePlayType;
import com.bytedance.android.format.model.FormatLiveRoomType;
import com.bytedance.android.format.profit.FormatProfitService;
import com.bytedance.android.format.revenue.IFormatRevenueService;
import com.bytedance.android.format.utils.AiPlayUtils;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.formatapi.roomenter.FormatLivePreviewType;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS18S2200000_13;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS91S0400000_13;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class FormatSDKService implements IFormatSDKService {
    @Override // com.bytedance.android.format.service.IFormatSDKService
    public InterfaceC1500105nI getFormatProfitService() {
        return FormatProfitService.LIZ;
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public InterfaceC928620aAD getFormatTraceMonitor() {
        return C928610aAC.LIZ;
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public InterfaceC1751700vZl createFormatAudioManager() {
        return new FormatAudioManagerV2();
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public InterfaceC1707870uR4 createGiftService() {
        return new InterfaceC1707870uR4() { // from class: X.0sX3
            public InterfaceC1634710sX4 LIZ;

            @Override // X.InterfaceC1707870uR4
            public final void LIZIZ() {
                InterfaceC1634710sX4 interfaceC1634710sX4 = this.LIZ;
                if (interfaceC1634710sX4 != null) {
                    interfaceC1634710sX4.LIZIZ();
                }
            }

            @Override // X.InterfaceC1707870uR4
            public final void stop() {
                InterfaceC1634710sX4 interfaceC1634710sX4 = this.LIZ;
                if (interfaceC1634710sX4 != null) {
                    interfaceC1634710sX4.stop();
                }
            }

            @Override // X.InterfaceC1707870uR4
            public final void LIZJ(Map<String, String> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC1634710sX4 interfaceC1634710sX4 = this.LIZ;
                if (interfaceC1634710sX4 != null) {
                    interfaceC1634710sX4.LIZ(params);
                }
            }

            @Override // X.InterfaceC1707870uR4
            public final void LIZ(Context context) {
                InterfaceC1634710sX4 interfaceC1634710sX4CreateRevenueInstance;
                IUser currentUser;
                InterfaceC1485280oe3 interfaceC1485280oe3User;
                Intrinsics.checkNotNullParameter(context, "context");
                IFormatRevenueService iFormatRevenueService = (IFormatRevenueService) ServiceManager.getService(IFormatRevenueService.class);
                if (iFormatRevenueService != null && (interfaceC1634710sX4CreateRevenueInstance = iFormatRevenueService.createRevenueInstance(context)) != null) {
                    this.LIZ = interfaceC1634710sX4CreateRevenueInstance;
                    RoomContext roomContext = new RoomContext();
                    IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                    InterfaceC1539505te interfaceC1539505te = null;
                    if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                        currentUser = interfaceC1485280oe3User.getCurrentUser();
                    } else {
                        currentUser = null;
                    }
                    if ((currentUser instanceof User) && currentUser != null) {
                        roomContext.getUser().setValue(currentUser);
                    }
                    InterfaceC1634710sX4 interfaceC1634710sX4 = this.LIZ;
                    if (interfaceC1634710sX4 != null) {
                        interfaceC1634710sX4.LIZJ().LIZIZ(C1936007bP.LIZ, roomContext);
                        interfaceC1634710sX4.LIZJ().LIZIZ(C1936007bP.LIZLLL, new DataCenter());
                        interfaceC1634710sX4.LIZJ().LIZIZ(C1936007bP.LJ, context);
                    }
                    InterfaceC1634710sX4 interfaceC1634710sX42 = this.LIZ;
                    if (interfaceC1634710sX42 != null) {
                        interfaceC1634710sX42.start();
                    }
                    InterfaceC1634710sX4 interfaceC1634710sX43 = this.LIZ;
                    if (interfaceC1634710sX43 != null) {
                        interfaceC1539505te = (InterfaceC1539505te) interfaceC1634710sX43.getService(InterfaceC1539505te.class);
                    }
                    Intrinsics.checkNotNull(interfaceC1539505te);
                    interfaceC1539505te.vC0();
                }
            }
        };
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public C0LPT getFormatLiveCloudPlayManager() {
        return new FormatLiveCloudPlayManager();
    }

    public FormatSDKService() {
        ServiceManager.registerService(IFormatSDKService.class, this);
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public boolean inFormatLiveRoom() {
        C2277931DzA.H1.getClass();
        if (C2277941DzB.LIZ() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public boolean checkFormatImEnterSwitch() {
        if (new SSettingKey<Boolean>() { // from class: X.0Ooq
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public boolean checkFormatLiveEnterSwitch() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OpG
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public boolean enterImChatOptSwitch() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0Op2
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public boolean enterRoomApiOpt() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OpX
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public boolean getTraceEnable() {
        Boolean value = C21287318Ce.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public boolean useNativeProfile() {
        Boolean value = C1408470meA.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public Map<String, String> getFormatSettingMap() {
        HashMap map = new HashMap();
        C1E0W c1e0w = new SSettingKey<C1E0V>() { // from class: X.1E0W
            {
                new C1E0V();
                new C1E0V();
            }
        };
        map.put("top_info_background", c1e0w.getValue().LIZIZ());
        map.put("navigation_background", c1e0w.getValue().LIZ());
        return map;
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public void exitFormatLiveRoom(Function0<Unit> function0) {
        EventBusWrapper.post(new C2277471DyQ(function0));
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public View getSearchAvatarListCardView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C0B6I(context);
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public String getCopyContent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(view instanceof C0B6I)) {
            return "";
        }
        return ((C0B6I) view).getCopyContent();
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public void launchPrivacyPage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        String str = FormatUtil.LIZJ;
        if (str == null || str.length() == 0) {
            str = FormatUtil.LIZIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://webview?&hide_nav_bar=1&url=");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
        if (iHostAction != null) {
            iHostAction.handleSchema(context, strRelease, new Bundle());
        }
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public InterfaceC1297250jkm createFormatLiveFragment(Bundle bundle) {
        Integer numValueOf;
        if (bundle != null) {
            numValueOf = Integer.valueOf(bundle.getInt("format_live_preview_type"));
        } else {
            numValueOf = null;
        }
        int type = FormatLivePreviewType.INTERACT_LIVE.getType();
        if (numValueOf != null && numValueOf.intValue() == type) {
            Bundle bundle2 = new Bundle();
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            FormatLiveFragment formatLiveFragment = new FormatLiveFragment();
            formatLiveFragment.setArguments(bundle2);
            return formatLiveFragment;
        }
        Bundle bundle3 = new Bundle();
        if (bundle != null) {
            bundle3.putAll(bundle);
        }
        FormatLiveFragment formatLiveFragment2 = new FormatLiveFragment() { // from class: X.1DyC
            public static final /* synthetic */ int f = 0;

            @Override // com.bytedance.android.format.live.FormatLiveFragment, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/bytedance/android/format/live/preview/FormatLivePreviewFragment";
            }

            @Override // com.bytedance.android.format.live.FormatLiveFragment, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "FormatLivePreviewFragment";
            }

            @Override // com.bytedance.android.format.live.FormatLiveFragment
            public final void bindRipsUI() {
                C1728470uyI.LIZ(this, new FormatLivePreviewRoomRootUI(getRipsContext(), getArguments()), R.id.jhf, FormatLivePreviewRoomRootUI.class, FormatLiveRoomRootLogic.class, C1708080uRP.class);
            }

            @Override // com.bytedance.android.format.live.FormatLiveFragment, X.InterfaceC1297260jkn
            public final boolean onBackPressed() {
                if (!isAdded()) {
                    return false;
                }
                EventBusWrapper.post(new FormatLiveEvent$FormatCommonEvent(FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_SWIPE));
                return true;
            }

            @Override // com.bytedance.android.format.live.FormatLiveFragment, X.C04YA, androidx.fragment.app.Fragment
            public final void onCreate(Bundle bundle4) {
                Window window;
                super.onCreate(bundle4);
                FragmentActivity activity = getActivity();
                if (activity != null && (window = activity.getWindow()) != null) {
                    window.setBackgroundDrawableResource(R.drawable.__res_0x7f082082);
                }
            }
        };
        formatLiveFragment2.setArguments(bundle3);
        return formatLiveFragment2;
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public void onSearchAvatarListCardViewAttach(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(view instanceof C0B6I)) {
            return;
        }
        C0B6I c0b6i = (C0B6I) view;
        if (!c0b6i.f.isEmpty()) {
            C2359291HGy.LIZLLL().sendLogNoPrefix("search_result_show", c0b6i.f, new Object[0]);
        }
        Iterator<C284290AyO> it = c0b6i.d.iterator();
        while (it.hasNext()) {
            C284290AyO next = it.next();
            if ((!next.f.isEmpty()) && (!next.g.isEmpty())) {
                C2359291HGy.LIZLLL().sendLogNoPrefix("search_result_show", next.f, new Object[0]);
                C2359291HGy.LIZLLL().sendLogNoPrefix("format_entrance_show", next.g, new Object[0]);
            }
        }
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public void sendLog(String eventName, HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        C2359291HGy.LIZLLL().sendLogNoPrefix(eventName, params, new Object[0]);
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public InterfaceC928400a9r getFormatLiveFeedCard(FormatLiveRoomType roomType, FormatLivePlayType playType) {
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(playType, "playType");
        if (playType == FormatLivePlayType.V4) {
            return new FormatLiveAiProductTopicFeedCard();
        }
        if (playType == FormatLivePlayType.V3) {
            return new FormatLiveCloudFeedCard();
        }
        int i = C928500aA1.LIZ[roomType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return new FormatLiveSingleFeedCard();
            }
            return new FormatLiveSharedFeedCard();
        }
        return new FormatLiveSingleFeedCard();
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public void openMyActivatePage(Context context, Map<String, String> map) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(map, "map");
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        if (C785720UlD.LIZ.getValue().booleanValue()) {
            strLIZ = C1E0C.LIZ().LIZIZ();
        } else {
            strLIZ = C1E0C.LIZ().LIZ();
        }
        if (strLIZ == null) {
            return;
        }
        FormatUtil.LIZJ(context, strLIZ, map);
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public void openMyManagerPage(Context context, Map<String, String> map) {
        String strLJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(map, "map");
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        if (C785720UlD.LIZ.getValue().booleanValue()) {
            strLJFF = C1E0C.LIZ().LIZJ();
        } else {
            strLJFF = C1E0C.LIZ().LJFF();
        }
        if (strLJFF == null) {
            return;
        }
        FormatUtil.LIZJ(context, strLJFF, map);
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public void openSugPage(Context context, Map<String, String> map) {
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(map, "map");
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        if (C785720UlD.LIZ.getValue().booleanValue()) {
            strLJIIIZ = C1E0C.LIZ().LJ();
        } else {
            strLJIIIZ = C1E0C.LIZ().LJIIIZ();
        }
        if (strLJIIIZ == null) {
            return;
        }
        FormatUtil.LIZJ(context, strLJIIIZ, map);
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public void checkUserLogin(Context context, C1E0S<C1J3K> consumer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        final C1E0I c1e0i = new C1E0I(context, consumer);
        if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            c1e0i.LIZIZ.onResult(null);
            return;
        }
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        Context context2 = c1e0i.LIZ;
        MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
        builder.setMsg("登录后才可以使用format");
        builder.setSource("digitalman");
        builder.setFromType(0);
        interfaceC1485280oe3User.login(context2, builder.build()).subscribe(new LiveEmptyObserver<IBaseUser>() { // from class: X.1E0J
            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
            public final void onComplete() {
                super.onComplete();
                c1e0i.LIZIZ.onResult(null);
            }

            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                C1E0S<C1J3K> c1e0s = c1e0i.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("login failed, message: ");
                sb.append(e.getMessage());
                c1e0s.onFailure(StringBuilderCache.release(sb));
            }
        });
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public Observable<Pair<Integer, String>> createArtifact(final Context ctx, String str, final String str2) {
        final boolean z;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        final AiPlayGenerateRequest aiPlayGenerateRequest = (AiPlayGenerateRequest) GsonProtectorUtils.fromJson(GsonUtil.getGson(), str, AiPlayGenerateRequest.class);
        if (aiPlayGenerateRequest.getTaskType() == FormatLivePlayInfo.TaskType.TopicInteract.getType()) {
            z = true;
        } else {
            z = false;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        Observable<Pair<Integer, String>> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.format.service.FormatSDKService.createArtifact.1
            /* JADX WARN: Type inference failed for: r1v6, types: [X.0MAM] */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<Pair<Integer, String>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                final CompositeDisposable compositeDisposable = new CompositeDisposable();
                final Ref.IntRef intRef = new Ref.IntRef();
                if (z) {
                    Ref.ObjectRef<C1445005eP> objectRef4 = objectRef;
                    Context context = ctx;
                    final Ref.ObjectRef<C1445005eP> objectRef5 = objectRef;
                    objectRef4.element = (T) new C1445005eP(context, new DuxToast.onLoadingCancelListener() { // from class: X.0MAM
                        @Override // com.bytedance.dux.toast.DuxToast.onLoadingCancelListener
                        public final void LIZ(PopupToast popupToast) {
                            compositeDisposable.clear();
                            if (!emitter.isDisposed()) {
                                emitter.onNext(new Pair<>(-1, "用户取消生成"));
                                emitter.onComplete();
                            }
                            C1445005eP c1445005eP = objectRef5.element;
                            if (c1445005eP != null) {
                                c1445005eP.LIZ.hidePopupToast();
                            }
                        }
                    });
                    C1445005eP c1445005eP = objectRef.element;
                    if (c1445005eP != null) {
                        c1445005eP.LIZLLL.setText("作品生成中");
                    }
                    C1445005eP c1445005eP2 = objectRef.element;
                    if (c1445005eP2 != null) {
                        c1445005eP2.LIZ(0);
                    }
                    C1445005eP c1445005eP3 = objectRef.element;
                    if (c1445005eP3 != null) {
                        c1445005eP3.LIZ.LIZ();
                    }
                    C1445005eP c1445005eP4 = objectRef.element;
                    if (c1445005eP4 != null) {
                        c1445005eP4.LIZ.showToast();
                        DuxToast.lastShownPopup = new WeakReference<>(c1445005eP4.LIZ);
                    }
                    Ref.ObjectRef<Disposable> objectRef6 = objectRef3;
                    Observable<Long> observableInterval = Observable.interval(150L, TimeUnit.MILLISECONDS);
                    final Function1<Long, Boolean> function1 = new Function1<Long, Boolean>() { // from class: com.bytedance.android.format.service.FormatSDKService.createArtifact.1.2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                            boolean z2;
                            Long it = l;
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (intRef.element < 99) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            return Boolean.valueOf(z2);
                        }
                    };
                    objectRef6.element = (T) observableInterval.takeWhile(new Predicate(function1) { // from class: X.0MAN
                        public final /* synthetic */ Function1 a;

                        {
                            Intrinsics.checkNotNullParameter(function1, "function");
                            this.a = function1;
                        }

                        @Override // io.reactivex.functions.Predicate
                        public final /* synthetic */ boolean test(Object obj) {
                            return ((Boolean) this.a.invoke(obj)).booleanValue();
                        }
                    }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(intRef, (Ref.IntRef) objectRef, (Ref.ObjectRef<C1445005eP>) 5), 0));
                    Disposable disposable = objectRef3.element;
                    if (disposable != null) {
                        compositeDisposable.add(disposable);
                    }
                } else {
                    final Ref.ObjectRef<PopupToast> objectRef7 = objectRef2;
                    objectRef7.element = (T) C0MAP.LIZ(ctx, "作品生成中", new DuxToast.onLoadingCancelListener() { // from class: X.0MAL
                        @Override // com.bytedance.dux.toast.DuxToast.onLoadingCancelListener
                        public final void LIZ(PopupToast popupToast) {
                            compositeDisposable.clear();
                            if (!emitter.isDisposed()) {
                                emitter.onNext(new Pair<>(-1, "用户取消生成"));
                                emitter.onComplete();
                            }
                            PopupToast popupToast2 = objectRef7.element;
                            if (popupToast2 != null) {
                                popupToast2.dismiss();
                            }
                        }
                    });
                    PopupToast popupToast = objectRef2.element;
                    if (popupToast != null) {
                        popupToast.allowClickable();
                    }
                    PopupToast popupToast2 = objectRef2.element;
                    if (popupToast2 != null) {
                        popupToast2.LIZ();
                    }
                }
                AiPlayGenerateRequest aiPlayGenerateRequest2 = aiPlayGenerateRequest;
                Intrinsics.checkNotNull(aiPlayGenerateRequest2);
                Observable<T> observableObserveOn = AiPlayUtils.LIZJ(aiPlayGenerateRequest2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                final boolean z2 = z;
                final Ref.ObjectRef<Disposable> objectRef8 = objectRef3;
                final Ref.ObjectRef<C1445005eP> objectRef9 = objectRef;
                final Ref.ObjectRef<PopupToast> objectRef10 = objectRef2;
                final Context context2 = ctx;
                final String str3 = str2;
                compositeDisposable.add(observableObserveOn.flatMap(new AFunctionS446S0100000_13(new Function1<C12M5<C0MAO>, ObservableSource<? extends Pair<? extends Integer, ? extends String>>>() { // from class: com.bytedance.android.format.service.FormatSDKService$createArtifact$1$requestDisposable$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ ObservableSource<? extends Pair<? extends Integer, ? extends String>> invoke(C12M5<C0MAO> c12m5) {
                        C12M5<C0MAO> response = c12m5;
                        Intrinsics.checkNotNullParameter(response, "response");
                        int iLIZ = response.LIZJ.LIZ();
                        String str4 = response.LIZJ.LIZJ;
                        if (iLIZ == 2) {
                            if (str4 != null && str4.length() != 0) {
                                if (z2) {
                                    Disposable disposable2 = objectRef8.element;
                                    if (disposable2 != null) {
                                        disposable2.dispose();
                                    }
                                    C1445005eP c1445005eP5 = objectRef9.element;
                                    if (c1445005eP5 != null) {
                                        c1445005eP5.LIZ(100);
                                    }
                                    return Observable.timer(300L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).flatMap(new AFunctionS446S0100000_13(new ALambdaS18S2200000_13((Ref.ObjectRef) objectRef9, (Ref.ObjectRef<C1445005eP>) context2, (Context) str4, str3, (String) 0), 0));
                                }
                                PopupToast popupToast3 = objectRef10.element;
                                if (popupToast3 != null) {
                                    popupToast3.dismiss();
                                }
                                return AiPlayUtils.LIZ(context2, str4, str3);
                            }
                        } else if (iLIZ == 3) {
                            if (z2) {
                                C1445005eP c1445005eP6 = objectRef9.element;
                                if (c1445005eP6 != null) {
                                    c1445005eP6.LIZ.hidePopupToast();
                                }
                            } else {
                                PopupToast popupToast4 = objectRef10.element;
                                if (popupToast4 != null) {
                                    popupToast4.dismiss();
                                }
                            }
                            ToastUtil.centerToast("生成失败");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("getAiProductGenerationResult failed,");
                            sb.append(iLIZ);
                            return Observable.just(new Pair(-2, StringBuilderCache.release(sb)));
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("收到未知状态 ");
                        sb2.append(iLIZ);
                        sb2.append("，不处理");
                        ALogger.w("createArtifact", StringBuilderCache.release(sb2));
                        return Observable.never();
                    }
                }, 0)).subscribe(new AConsumerS100S0100000_13((Function1) new Function1<Pair<? extends Integer, ? extends String>, Unit>() { // from class: com.bytedance.android.format.service.FormatSDKService$createArtifact$1$requestDisposable$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Integer, ? extends String> pair) {
                        emitter.onNext(pair);
                        emitter.onComplete();
                        compositeDisposable.clear();
                        return Unit.INSTANCE;
                    }
                }, 0), new AConsumerS100S0100000_13((Function1) new ALambdaS91S0400000_13((Ref.ObjectRef) objectRef, (Ref.ObjectRef<C1445005eP>) objectRef2, (Ref.ObjectRef<PopupToast>) emitter, (ObservableEmitter<Pair<Integer, String>>) compositeDisposable, (CompositeDisposable) 0), 0)));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public void launchReportView(Context context, long j, Pair<String, String> reportParams) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        String first = reportParams.getFirst();
        if (first.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            first = ProfileManager.VERSION;
        }
        String second = reportParams.getSecond();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("uid", Long.valueOf(j));
            Result.m1866constructorimpl(jSONObject.putOpt("cid", 0));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.ut.FormatUtil", "launchReportView", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ().bulletHandleSchema(context, Uri.parse(O.C("aweme://webview_popup/?hide_source=1&use_bdx=1&close_by_gesture=1&ignore_keyboard_padding=0&keyboard_adjust=1&show_loading=0&width_percent=100&hybrid_sdk_version=bullet&mask_alpha=0.5&action_source=0&height_percent=100&popup_enter_type=bottom&radius=0&url=https://api.amemv.com/falcon/fe_douyin_security_react/mortise/e306a108-b472-45b9-ab37-fb82f9b3d814?", Uri.encode(O.C("enter_from=format&object_id=", first, "&offset_id=", second, "&avatar_id=", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "&owner_id=", Long.valueOf(j), "&biz_id=format")))).buildUpon().build());
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public void translateFormatEnterParams(long j, long j2, InterfaceC2269211Dl6 callback) {
        Observable<C12M5<C1919110zvm>> observableError;
        Observable<C12M5<C1918550zus>> observableError2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (j <= 0 && j2 <= 0) {
            ALogger.e("FormatSDKServiceImpl", "formatId <= 0L && formatBotId <= 0L");
            callback.onResult(0L);
        }
        if (j > 0) {
            FormatApi formatApi = C2277901Dz7.LIZ;
            FormatApi formatApi2 = C2277901Dz7.LIZ;
            if (formatApi2 == null || (observableError2 = formatApi2.getBotId(j)) == null) {
                observableError2 = Observable.error(new IllegalStateException("formatApi is null"));
                Intrinsics.checkNotNullExpressionValue(observableError2, "error(...)");
            }
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableError2.compose(new C945080aal()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS933S0100000_49(callback, 76), 0), new AConsumerS100S0100000_13((Function1) new ALambdaS933S0100000_49(callback, 77), 0));
        }
        if (j2 > 0) {
            FormatApi formatApi3 = C2277901Dz7.LIZ;
            FormatApi formatApi4 = C2277901Dz7.LIZ;
            if (formatApi4 == null || (observableError = formatApi4.getFormatId(j2)) == null) {
                observableError = Observable.error(new IllegalStateException("formatApi is null"));
                Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            }
            C1637570sbg c1637570sbg2 = RxUtil.LIZ;
            observableError.compose(new C945080aal()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS933S0100000_49(callback, 78), 0), new AConsumerS100S0100000_13((Function1) new ALambdaS933S0100000_49(callback, 79), 0));
        }
    }

    @Override // com.bytedance.android.format.service.IFormatSDKService
    public void launchUserProfile(String avatarUid, Context context, boolean z, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(avatarUid, "avatarUid");
        Intrinsics.checkNotNullParameter(context, "context");
        FormatUtil.LJIILIIL(avatarUid, context, z, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0205  */
    @Override // com.bytedance.android.format.service.IFormatSDKService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void bindSearchAvatarListCardView(android.view.View r21, java.lang.String r22, java.util.ArrayList<java.lang.String> r23, org.json.JSONObject r24) {
        /*
            Method dump skipped, instructions count: 984
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.service.FormatSDKService.bindSearchAvatarListCardView(android.view.View, java.lang.String, java.util.ArrayList, org.json.JSONObject):void");
    }
}
