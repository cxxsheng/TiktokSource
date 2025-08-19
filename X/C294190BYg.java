package X;

import Y.AActionS572S0100000_6;
import Y.ACListenerS43S0100000_6;
import Y.AFunctionS440S0100000_6;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.ProfileStyleParams;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.core.widget.bubble.LiveBubbleView;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294190BYg {
    public final InterfaceC1591810rPs LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public Disposable LIZLLL;
    public final CompositeDisposable LJ;

    public C294190BYg(InterfaceC1591810rPs roomContext) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.LIZ = roomContext;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJ = compositeDisposable;
        Completable completablePb = roomContext.Pb();
        if (completablePb != null && (disposableSubscribe = completablePb.subscribe(new AActionS572S0100000_6(this, 5))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
    }

    public final void LIZ(final HSImageView hSImageView) {
        String secUid;
        String secUid2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Single<C1430760nE7<IBaseUser, UserExtra>> singleQueryUserWithParamsMapExt;
        Single<C1430760nE7<IBaseUser, UserExtra>> singleSubscribeOn;
        Single<C1430760nE7<IBaseUser, UserExtra>> singleObserveOn;
        SingleSource map;
        if (!this.LIZIZ) {
            Disposable disposable = this.LIZLLL;
            if (disposable == null || disposable.isDisposed()) {
                C0B4O c0b4oLIZ = C0BCM.LIZ.LIZ();
                if (!c0b4oLIZ.LIZ() && c0b4oLIZ.LIZIZ() < 5) {
                    HashMap<String, String> map2 = new HashMap<>();
                    InterfaceC1162204Zt<IRoom> room = this.LIZ.getRoom();
                    if (room != null) {
                        map2.put("anchor_id", room.getValue().getOwnerUserIdString());
                        IBaseUser owner = room.getValue().getOwner();
                        String str = "";
                        if (owner == null || (secUid = owner.getSecUid()) == null) {
                            secUid = "";
                        }
                        map2.put("sec_anchor_id", secUid);
                        map2.put("target_uid", room.getValue().getOwnerUserIdString());
                        IBaseUser owner2 = room.getValue().getOwner();
                        if (owner2 == null || (secUid2 = owner2.getSecUid()) == null) {
                            secUid2 = "";
                        }
                        map2.put("sec_target_uid", secUid2);
                        map2.put("packed_level", "2");
                        String idStr = room.getValue().getIdStr();
                        if (idStr != null) {
                            str = idStr;
                        }
                        map2.put("current_room_id", str);
                        map2.put("request_from", "data_life_component");
                        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (singleQueryUserWithParamsMapExt = iMiddlewareUserCenterUser.queryUserWithParamsMapExt(map2)) != null && (singleSubscribeOn = singleQueryUserWithParamsMapExt.subscribeOn(Schedulers.io())) != null && (singleObserveOn = singleSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (map = singleObserveOn.map(new AFunctionS440S0100000_6(AFLambdaS357S0000000_5.get$arr$(39), 29))) != null) {
                            map.subscribe(new SingleObserver<IBaseUser>() { // from class: X.0BYf
                                @Override // io.reactivex.SingleObserver
                                public final void onSubscribe(Disposable d) {
                                    Intrinsics.checkNotNullParameter(d, "d");
                                    this.a.LIZLLL = d;
                                }

                                @Override // io.reactivex.SingleObserver
                                public final void onError(Throwable e) {
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    Disposable disposable2 = this.a.LIZLLL;
                                    if (disposable2 != null) {
                                        disposable2.dispose();
                                    }
                                    this.a.LIZLLL = null;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("query anchor profile style error: ");
                                    sb.append(e.getMessage());
                                    ALogger.e("AnchorGroupPurchaseTipManager", StringBuilderCache.release(sb));
                                }

                                @Override // io.reactivex.SingleObserver
                                public final void onSuccess(IBaseUser iBaseUser) {
                                    Context context;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                    IBaseUser user = iBaseUser;
                                    Intrinsics.checkNotNullParameter(user, "user");
                                    Disposable disposable2 = this.a.LIZLLL;
                                    if (disposable2 != null) {
                                        disposable2.dispose();
                                    }
                                    this.a.LIZLLL = null;
                                    C0AL9 profileStyleParams = user.getProfileStyleParams();
                                    if (profileStyleParams != null && profileStyleParams.LIZIZ == 1) {
                                        return;
                                    }
                                    C0AL9 profileStyleParams2 = user.getProfileStyleParams();
                                    if (profileStyleParams2 != null && profileStyleParams2.LIZ == ProfileStyleParams.LOCAL_LIFE) {
                                        return;
                                    }
                                    C294190BYg c294190BYg = this.a;
                                    View view = hSImageView;
                                    c294190BYg.getClass();
                                    if (view != null) {
                                        context = view.getContext();
                                    } else {
                                        context = null;
                                    }
                                    Activity activityLIZ = C1295704vQ.LIZ(context);
                                    if (activityLIZ == null) {
                                        return;
                                    }
                                    View view2 = LayoutInflater.from(activityLIZ).inflate(R.layout.__res_0x7f0d37ab, (ViewGroup) null);
                                    if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0k8_res_0x7f0aad28)) != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(c294190BYg, 648));
                                    }
                                    c294190BYg.LIZIZ = true;
                                    LiveBubbleView.Builder builder = new LiveBubbleView.Builder(activityLIZ);
                                    builder.LJI = false;
                                    Intrinsics.checkNotNull(view2);
                                    Intrinsics.checkNotNullParameter(view2, "view");
                                    builder.LJII = view2;
                                    builder.LJFF = 5000L;
                                    builder.LIZJ = false;
                                    builder.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44");
                                    builder.LIZLLL = UtilityKotlinExtentionsKt.LJIIJ(-5);
                                    builder.LJ = UtilityKotlinExtentionsKt.LJIIJ(-13);
                                    new LiveBubbleView(builder).LJIIJJI(view, 80, false);
                                    MiddlewareLiveLogger.inst().sendLog("livesdk_showcase_notice_show", MapsKt__MapsKt.emptyMap(), IRoom.class);
                                    PluginProperty<C0B4O> pluginProperty = C0BCM.LIZ;
                                    C0B4O c0b4oLIZ2 = pluginProperty.LIZ();
                                    c0b4oLIZ2.LIZLLL(false);
                                    c0b4oLIZ2.LJ(c0b4oLIZ2.LIZIZ() + 1);
                                    C289910BHu.LJ(pluginProperty, c0b4oLIZ2);
                                }
                            });
                        }
                    }
                }
            }
        }
    }
}
