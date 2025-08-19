package com.bytedance.android.gamecp.business.props;

import X.AbstractC19782212Lh;
import X.AnonymousClass1208;
import X.C0A9T;
import X.C0WPI;
import X.C0WPS;
import X.C1478570oTE;
import X.C1921430zzW;
import X.C19610911hI;
import X.C2501509kQ;
import X.C646030PFm;
import X.C826890WPc;
import X.InterfaceC19608711gw;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.business.props.info.BuyGoodsInfo;
import com.bytedance.android.gamecp.business.props.info.GamePropInfo;
import com.bytedance.android.gamecp.business.props.info.PropDetailInfo;
import com.bytedance.android.gamecp.common.ui.LiveLoadingDialog;
import com.bytedance.android.gamecp.common.utils.LiveBroadcastBaseClient;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.service.IHostLiveService;
import com.bytedance.android.gamecp.host_api.service.OrientationType;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS52S2100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class PropDetailPresenter {
    public static final /* synthetic */ int LJIIL = 0;
    public final Context LIZ;
    public final InterfaceC19608711gw LIZIZ;
    public final LiveLoadingDialog LIZJ;
    public final CompositeDisposable LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final long LJI;
    public final String LJII;
    public PropDetailInfo LJIIIIZZ;
    public long LJIIIZ;
    public String LJIIJ;
    public Long LJIIJJI;

    public final void LJ() {
        this.LIZJ.dismiss();
    }

    public final JSONObject LIZLLL() {
        String str;
        String str2;
        String str3;
        GamePropInfo gamePropInfo;
        GamePropInfo gamePropInfo2;
        JSONObject jSONObject = new JSONObject();
        PropDetailInfo propDetailInfo = this.LJIIIIZZ;
        String str4 = null;
        if (propDetailInfo != null) {
            str = propDetailInfo.a;
        } else {
            str = null;
        }
        jSONObject.put("game_id", str);
        PropDetailInfo propDetailInfo2 = this.LJIIIIZZ;
        if (propDetailInfo2 != null) {
            str2 = propDetailInfo2.b;
        } else {
            str2 = null;
        }
        jSONObject.put("game_name", str2);
        PropDetailInfo propDetailInfo3 = this.LJIIIIZZ;
        if (propDetailInfo3 != null && (gamePropInfo2 = propDetailInfo3.e) != null) {
            str3 = gamePropInfo2.a;
        } else {
            str3 = null;
        }
        jSONObject.put("prop_id", str3);
        PropDetailInfo propDetailInfo4 = this.LJIIIIZZ;
        if (propDetailInfo4 != null && (gamePropInfo = propDetailInfo4.e) != null) {
            str4 = gamePropInfo.c;
        }
        jSONObject.put("prod_name", str4);
        return jSONObject;
    }

    public final void LJI() {
        long j = this.LJ;
        if (j != 1 && j != 3 && !Intrinsics.areEqual(C1921430zzW.LIZ.getValue(), Boolean.FALSE) && C826890WPc.LIZIZ().getInt("live.pref.SHOW_PLAYER_RANK_SETTING_PROP_DIALOG", 1) == 1) {
            C826890WPc.LIZ().putInt("live.pref.SHOW_PLAYER_RANK_SETTING_PROP_DIALOG", 0).apply();
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null) {
                iGameCPService.LLZZZZ("live_prop", new C0WPI() { // from class: X.11gs
                    @Override // X.C0WPI
                    public final void LIZ(boolean z) {
                    }

                    @Override // X.C0WPI
                    public final void onStatusChanged(int i) {
                        IGameCPService iGameCPService2;
                        if (i == 1 && (iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class)) != null) {
                            iGameCPService2.H(this.LIZ.LIZ, "live_prop", null);
                        }
                    }
                });
            }
        }
    }

    public final void LIZIZ() {
        Long l;
        Long roomId;
        Disposable disposableSubscribe;
        GamePropInfo gamePropInfo;
        GamePropInfo gamePropInfo2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.LIZJ);
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        Lazy lazy = LiveBroadcastBaseClient.LIZ;
        GamePromoteApi gamePromoteApi = (GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class);
        String str = this.LJFF;
        PropDetailInfo propDetailInfo = this.LJIIIIZZ;
        Long l2 = null;
        if (propDetailInfo != null && (gamePropInfo2 = propDetailInfo.e) != null) {
            l = gamePropInfo2.b;
        } else {
            l = null;
        }
        if (roomLIZJ != null) {
            roomId = roomLIZJ.getRoomId();
        } else {
            roomId = null;
        }
        PropDetailInfo propDetailInfo2 = this.LJIIIIZZ;
        if (propDetailInfo2 != null && (gamePropInfo = propDetailInfo2.e) != null) {
            l2 = gamePropInfo.f5484m;
        }
        Observable<AbstractC19782212Lh<BuyGoodsInfo>> observableObserveOn = gamePromoteApi.buyGoods(str, l, roomId, 1L, l2, Long.valueOf(this.LJI), this.LJIIJ, this.LJIIJJI).observeOn(AndroidSchedulers.mainThread());
        if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, roomLIZJ, 108), 66), new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, roomLIZJ, 109), 66))) != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, this.LIZLLL);
        }
    }

    public final void LIZJ(String str, String str2) {
        Long roomId;
        Disposable disposableSubscribe;
        this.LJIIIZ = System.currentTimeMillis();
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        Lazy lazy = LiveBroadcastBaseClient.LIZ;
        GamePromoteApi gamePromoteApi = (GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class);
        String str3 = this.LJFF;
        if (roomLIZJ != null) {
            roomId = roomLIZJ.getRoomId();
        } else {
            roomId = null;
        }
        Observable<AbstractC19782212Lh<PropDetailInfo>> observableObserveOn = gamePromoteApi.getPropDetail(str3, str, roomId, str2, Long.valueOf(this.LJ)).observeOn(AndroidSchedulers.mainThread());
        if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 291), 66), new AConsumerS126S0100000_39((Function1) new ALambdaS52S2100000_39(this, str2, str, 0), 66))) != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, this.LIZLLL);
        }
    }

    public final void LJFF(boolean z, BuyGoodsInfo buyGoodsInfo) throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        GamePropInfo gamePropInfo;
        GamePropInfo gamePropInfo2;
        int i = 1;
        if (z) {
            C1478570oTE.LIZ().LIZIZ(new Object() { // from class: X.11h0
            });
            C1478570oTE.LIZ().LIZIZ(new Object() { // from class: X.11gy
            });
            C1478570oTE.LIZ().LIZIZ(new Object() { // from class: X.11gz
            });
            if (!(!C0WPS.LIZ())) {
                IHostLiveService liveService = HostProxy.getHostService().getLiveService();
                OrientationType.LIZ.getClass();
                liveService.setOrientation(OrientationType.LIZIZ);
            }
            if (GameCpTargetUtils.isDouyin()) {
                Observable<GamecpSubscriberJsEvent> observableObserveOn = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("ticket_buy_result_jump_room").observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                AnonymousClass1208.LIZJ(observableObserveOn, new ALambdaS923S0100000_39(this, 292));
                Observable<GamecpSubscriberJsEvent> observableObserveOn2 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("ticket_buy_result_close").observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
                AnonymousClass1208.LIZJ(observableObserveOn2, new ALambdaS923S0100000_39(this, 293));
                Observable<GamecpSubscriberJsEvent> observableObserveOn3 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("ticket_order_detail_close").observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn3, "observeOn(...)");
                AnonymousClass1208.LIZJ(observableObserveOn3, new ALambdaS923S0100000_39(this, 294));
            }
            HostProxy.getHostService().getActionHandleService().handle(this.LIZ, buyGoodsInfo.f);
            InterfaceC19608711gw interfaceC19608711gw = this.LIZIZ;
            if (interfaceC19608711gw != null) {
                interfaceC19608711gw.dismissPropDetailDialog();
            }
        } else {
            HostProxy.getHostService().getActionHandleService().handle(this.LIZ, buyGoodsInfo.g);
        }
        JSONObject jSONObject = new JSONObject();
        PropDetailInfo propDetailInfo = this.LJIIIIZZ;
        String str5 = null;
        if (propDetailInfo != null) {
            str = propDetailInfo.a;
        } else {
            str = null;
        }
        jSONObject.put("game_id", str);
        PropDetailInfo propDetailInfo2 = this.LJIIIIZZ;
        if (propDetailInfo2 != null) {
            str2 = propDetailInfo2.b;
        } else {
            str2 = null;
        }
        jSONObject.put("game_name", str2);
        PropDetailInfo propDetailInfo3 = this.LJIIIIZZ;
        if (propDetailInfo3 != null && (gamePropInfo2 = propDetailInfo3.e) != null) {
            str3 = gamePropInfo2.a;
        } else {
            str3 = null;
        }
        jSONObject.put("prop_id", str3);
        PropDetailInfo propDetailInfo4 = this.LJIIIIZZ;
        if (propDetailInfo4 != null && (gamePropInfo = propDetailInfo4.e) != null) {
            str5 = gamePropInfo.c;
        }
        jSONObject.put("prop_name", str5);
        if (!z) {
            i = 2;
        }
        jSONObject.put("jump_type", i);
        JSONObject jSONObject2 = new JSONObject();
        if (z) {
            str4 = buyGoodsInfo.f;
        } else {
            str4 = buyGoodsInfo.g;
        }
        jSONObject2.put("jump_link", str4);
        C19610911hI.LIZJ(1334, jSONObject, jSONObject2);
    }

    public final void LIZ(C0A9T info, Boolean bool, String str) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(info, "info");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.LIZJ);
        Lazy lazy = LiveBroadcastBaseClient.LIZ;
        Observable<AbstractC19782212Lh<C2501509kQ>> observableObserveOn = ((GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class)).bindAccountInfo(info.a, info.b, info.c, info.f, info.d, info.e, info.g, str).observeOn(AndroidSchedulers.mainThread());
        if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS262S0300000_39(this, info, bool, 13), 66), new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, info, 107), 66))) != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, this.LIZLLL);
        }
    }

    public PropDetailPresenter(Context mContext, InterfaceC19608711gw interfaceC19608711gw, LiveLoadingDialog mLoadingDialog, CompositeDisposable mCompositeDisposable, long j, String mAnchorId, long j2) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mLoadingDialog, "mLoadingDialog");
        Intrinsics.checkNotNullParameter(mCompositeDisposable, "mCompositeDisposable");
        Intrinsics.checkNotNullParameter(mAnchorId, "mAnchorId");
        this.LIZ = mContext;
        this.LIZIZ = interfaceC19608711gw;
        this.LIZJ = mLoadingDialog;
        this.LIZLLL = mCompositeDisposable;
        this.LJ = j;
        this.LJFF = mAnchorId;
        this.LJI = j2;
        this.LJII = "PropDetailPresenter";
        this.LJIIJJI = 0L;
    }
}
