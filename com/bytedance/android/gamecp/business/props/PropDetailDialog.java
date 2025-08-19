package com.bytedance.android.gamecp.business.props;

import X.AnonymousClass1208;
import X.C0A9T;
import X.C1478570oTE;
import X.C1618880s7X;
import X.C19610111hA;
import X.C19610211hB;
import X.C19610911hI;
import X.C19661211pP;
import X.C826900WPd;
import X.InterfaceC19608711gw;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.gamedetail.GamePromoteDetailDialogManager;
import com.bytedance.android.gamecp.business.props.info.BuyGoodsInfo;
import com.bytedance.android.gamecp.business.props.info.GamePropInfo;
import com.bytedance.android.gamecp.business.props.info.PropDetailInfo;
import com.bytedance.android.gamecp.business.view.CommonErrorView;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.ui.DouyinLoadingLayout;
import com.bytedance.android.gamecp.common.ui.LoadingStatusView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class PropDetailDialog extends BaseGamePromoteDialogV2 implements InterfaceC19608711gw {
    public ConstraintLayout couponContainer;
    public final boolean isNewDetailSetting;
    public final boolean isPortrait;
    public AccountInfoDialog mAccountInfoDialog;
    public AccountInputDialog mAccountInputDialog;
    public PropAccountListDialog mAccountListDialog;
    public String mAnchorId;
    public final int mBottomTipColor;
    public PropDetailPresenter mPresenter;
    public int mPromoteScene;
    public LoadingStatusView mStatusView;
    public final Map<String, Object> params;
    public TextView tvCouponMoney;
    public String useCoupon;
    public static final C19610111hA Companion = new Object() { // from class: X.11hA
    };
    public static final TokenCert CLIPBOARD_CERT = TokenCert.Companion.with("bpea-propdetaildialog_clipboard");

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public boolean enableSlide() {
        return true;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public boolean isBgDim() {
        return false;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    @Override // X.InterfaceC19608711gw
    public void onDetailInfoGetFail() {
        LoadingStatusView loadingStatusView = this.mStatusView;
        if (loadingStatusView != null) {
            loadingStatusView.LIZJ();
        }
    }

    private final long getPlaceChannel() {
        int i = this.mPromoteScene;
        if (i == 2) {
            return 3L;
        }
        return i;
    }

    @Override // X.InterfaceC19608711gw
    public void dismissPropDetailDialog() {
        if (isShowing()) {
            dismiss();
        }
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int getLayoutId() {
        if (this.isNewDetailSetting) {
            return R.layout.__res_0x7f0d13b0;
        }
        return R.layout.__res_0x7f0d13ac;
    }

    public final boolean canClick() {
        PropDetailPresenter propDetailPresenter = this.mPresenter;
        if (propDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            propDetailPresenter = null;
        }
        if (propDetailPresenter.LJIIIIZZ == null) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (!getMCompositeDisposable().isDisposed()) {
            getMCompositeDisposable().dispose();
        }
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int[] initDialogSize() {
        return new int[]{-1, (C826900WPd.LJII() * 70) / 100, C826900WPd.LIZIZ(393.0f), -1};
    }

    private final long getOriginEnterFrom() {
        int i = this.mPromoteScene;
        if (i == 0) {
            return 0L;
        }
        if (i != 1) {
            if (i != 2) {
                return 0L;
            }
            if (Intrinsics.areEqual(this.params.get("prop_enter_from"), "activity")) {
                return 3L;
            }
            return 2L;
        }
        return 1L;
    }

    private final void handleDialogLoop() {
        C1478570oTE.LIZ().LIZIZ(new Object() { // from class: X.11hB
        });
        Disposable disposableSubscribe = C1478570oTE.LIZ().LIZJ(C19610211hB.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 290), 65));
        if (disposableSubscribe != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, getMCompositeDisposable());
        }
    }

    private final AccountInputDialog newAccountInputDialog() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean z = this.isPortrait;
        PropDetailPresenter propDetailPresenter = this.mPresenter;
        if (propDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            propDetailPresenter = null;
        }
        AccountInputDialog accountInputDialog = new AccountInputDialog(context, z, propDetailPresenter, this.params);
        this.mAccountInputDialog = accountInputDialog;
        Intrinsics.checkNotNull(accountInputDialog);
        return accountInputDialog;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a A[PHI: r0
      0x004a: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v8 java.lang.String), (r0v13 java.lang.String) binds: [B:24:0x0047, B:19:0x0032, B:11:0x001e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getAnchorId() {
        /*
            r3 = this;
            int r1 = r3.mPromoteScene
            java.lang.String r2 = "0"
            if (r1 == 0) goto L35
            r0 = 1
            if (r1 == r0) goto L21
            r0 = 2
            if (r1 == r0) goto L20
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostLiveService r0 = r0.getLiveService()
            com.bytedance.android.gamecp.host_api.model.Room r0 = r0.LIZJ()
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.getOwnerUserId()
            if (r0 != 0) goto L4a
        L20:
            return r2
        L21:
            java.lang.Class<X.11iM> r0 = X.C19617511iM.class
            X.0sLS r1 = X.C183P.LJFF(r0)
            boolean r0 = r1 instanceof X.C19617511iM
            if (r0 != 0) goto L2c
            r1 = 0
        L2c:
            X.11iM r1 = (X.C19617511iM) r1
            if (r1 == 0) goto L20
            java.lang.String r0 = r1.j
            if (r0 != 0) goto L4a
            return r2
        L35:
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostLiveService r0 = r0.getLiveService()
            com.bytedance.android.gamecp.host_api.model.Room r0 = r0.LIZJ()
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.getOwnerUserId()
            if (r0 != 0) goto L4a
            return r2
        L4a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.props.PropDetailDialog.getAnchorId():java.lang.String");
    }

    public final void jumpGameDetail() {
        String str;
        Long roomId;
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        Bundle bundle = new Bundle();
        PropDetailPresenter propDetailPresenter = this.mPresenter;
        String ownerUserId = null;
        if (propDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            propDetailPresenter = null;
        }
        PropDetailInfo propDetailInfo = propDetailPresenter.LJIIIIZZ;
        if (propDetailInfo != null) {
            str = propDetailInfo.a;
        } else {
            str = null;
        }
        bundle.putString("game_id", str);
        if (roomLIZJ != null) {
            roomId = roomLIZJ.getRoomId();
        } else {
            roomId = null;
        }
        bundle.putString("room_id", String.valueOf(roomId));
        if (roomLIZJ != null) {
            ownerUserId = roomLIZJ.getOwnerUserId();
        }
        bundle.putString("promoter_id", String.valueOf(ownerUserId));
        bundle.putString("enter_from", "props_order");
        bundle.putString("start_page", (String) this.params.get("start_page"));
        HashMap map = new HashMap();
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        View mContentView = getMContentView();
        Intrinsics.checkNotNull(mContentView);
        GamecpTracker.LJFF(mContentView, map);
        bundle.putSerializable("track_previous_route", map);
        Context context = getContext();
        GamePromoteDetailDialogManager.LIZ.getClass();
        GamePromoteDetailDialogManager.LIZLLL(context, bundle, false);
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public void initView() throws JSONException {
        int iIntValue;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("game_id", this.params.get("game_id"));
        jSONObject.put("prop_id", this.params.get("prop_id"));
        jSONObject.put("enter_from", this.params.get("prop_enter_from"));
        C19610911hI.LIZIZ(1320, jSONObject);
        this.tvCouponMoney = (TextView) findViewById(R.id._2z0_res_0x7f0abc23);
        this.couponContainer = (ConstraintLayout) findViewById(R.id.dn8);
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.5f);
        }
        Object obj = this.params.get("promote_scene");
        if (obj != null) {
            if (obj instanceof Integer) {
                iIntValue = ((Number) obj).intValue();
            } else {
                iIntValue = 0;
            }
            this.mPromoteScene = iIntValue;
        }
        this.mAnchorId = getAnchorId();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.mPresenter = new PropDetailPresenter(context, this, getLoadingDialog(), getMCompositeDisposable(), getPlaceChannel(), this.mAnchorId, getOriginEnterFrom());
        LoadingStatusView loadingStatusView = (LoadingStatusView) findViewById(R.id.y1w);
        this.mStatusView = loadingStatusView;
        PropDetailPresenter propDetailPresenter = null;
        if (loadingStatusView != null) {
            C19661211pP c19661211pPLIZ = C19661211pP.LIZ(getMContext());
            c19661211pPLIZ.LIZIZ = new DouyinLoadingLayout(getMContext());
            CommonErrorView commonErrorView = new CommonErrorView(getMContext(), null, 0);
            commonErrorView.setOnRetryClickListener(new ALambdaS870S0100000_39(this, 145));
            c19661211pPLIZ.LIZLLL = commonErrorView;
            loadingStatusView.setBuilder(c19661211pPLIZ);
        }
        View viewFindViewById = findViewById(R.id._21s_res_0x7f0abc6c);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, BuildConfig.VERSION_CODE));
        }
        View viewFindViewById2 = findViewById(R.id.m3j);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 122));
        }
        View viewFindViewById3 = findViewById(R.id._2bj_res_0x7f0ab848);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 123));
        }
        LoadingStatusView loadingStatusView2 = this.mStatusView;
        if (loadingStatusView2 != null) {
            loadingStatusView2.LIZLLL();
        }
        PropDetailPresenter propDetailPresenter2 = this.mPresenter;
        if (propDetailPresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        } else {
            propDetailPresenter = propDetailPresenter2;
        }
        propDetailPresenter.LIZJ((String) this.params.get("prop_id"), (String) this.params.get("game_id"));
    }

    @Override // X.InterfaceC19608711gw
    public void onDetailInfoGet(PropDetailInfo info) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(info, "info");
        setData(info);
    }

    @Override // X.InterfaceC19608711gw
    public void onGameAccountInfoBind(C0A9T info) {
        Intrinsics.checkNotNullParameter(info, "info");
        setAccountInfo(info);
        AccountInfoDialog accountInfoDialog = this.mAccountInfoDialog;
        if (accountInfoDialog != null) {
            accountInfoDialog.dismiss();
        }
        PropAccountListDialog propAccountListDialog = this.mAccountListDialog;
        if (propAccountListDialog != null) {
            propAccountListDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public void initTrack(View pageView) {
        Map linkedHashMap;
        Intrinsics.checkNotNullParameter(pageView, "pageView");
        super.initTrack(pageView);
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        Object obj = this.params.get("page_previous_route");
        if (!(obj instanceof Map) || (linkedHashMap = (Map) obj) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        GamecpTracker.LJIJJLI(this, pageView, "prop_order", mapEmptyMap, linkedHashMap, true, true);
        View viewFindViewById = findViewById(R.id._2u__res_0x7f0abb63);
        if (viewFindViewById != null) {
            GamecpTracker.LJIIZILJ(viewFindViewById, "prop_pay", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11h9
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 4;
                }
            }, true, 32);
        }
        View viewFindViewById2 = findViewById(R.id.drt);
        if (viewFindViewById2 != null) {
            GamecpTracker.LJIIZILJ(viewFindViewById2, "game_account", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11h8
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 3;
                }

                /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.util.Map<java.lang.String, java.lang.String> getShowExtraAttrs() {
                    /*
                        r3 = this;
                        com.bytedance.android.gamecp.business.props.PropDetailDialog r0 = r3.LIZ
                        com.bytedance.android.gamecp.business.props.PropDetailPresenter r0 = r0.mPresenter
                        r1 = 0
                        if (r0 != 0) goto Ld
                        java.lang.String r0 = "mPresenter"
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                        r0 = r1
                    Ld:
                        com.bytedance.android.gamecp.business.props.info.PropDetailInfo r0 = r0.LJIIIIZZ
                        if (r0 == 0) goto L3b
                        X.0A9T r0 = r0.f
                        if (r0 == 0) goto L3b
                        int r0 = r0.i
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                        if (r2 == 0) goto L3b
                        int r1 = r2.intValue()
                        r0 = 1
                        if (r1 != r0) goto L31
                        java.lang.String r1 = "role"
                    L26:
                        java.lang.String r0 = "default_gameid_type"
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                        java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
                        return r0
                    L31:
                        int r1 = r2.intValue()
                        r0 = 2
                        if (r1 != r0) goto L3b
                        java.lang.String r1 = "douyin"
                        goto L26
                    L3b:
                        java.lang.String r1 = "empty"
                        goto L26
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19609911h8.getShowExtraAttrs():java.util.Map");
                }
            }, true, 32);
        }
    }

    private final void setAccountInfo(C0A9T c0a9t) {
        View viewFindViewById = findViewById(R.id._21s_res_0x7f0abc6c);
        if (viewFindViewById != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(viewFindViewById);
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.dru);
        if (viewGroup != null) {
            UtilityKotlinExtentionsKt.LJIIJ(viewGroup);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS4S0300000_2(this, viewGroup, c0a9t, 9));
        }
        TextView textView = (TextView) findViewById(R.id._21t_res_0x7f0abc6d);
        if (!TextUtils.isEmpty(c0a9t.c)) {
            if (!TextUtils.isEmpty(c0a9t.e)) {
                if (textView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c0a9t.e);
                    sb.append('/');
                    sb.append(c0a9t.c);
                    textView.setText(StringBuilderCache.release(sb));
                }
            } else if (textView != null) {
                textView.setText(String.valueOf(c0a9t.c));
            }
        }
        GenericDraweeView genericDraweeView = (GenericDraweeView) findViewById(R.id.nd3);
        String str = c0a9t.f;
        if (str != null && str.length() > 0) {
            if (genericDraweeView != null) {
                UtilityKotlinExtentionsKt.LJIIJ(genericDraweeView);
            }
            C1618880s7X.LJ(genericDraweeView, c0a9t.f);
        } else {
            if (genericDraweeView == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIIIIZZ(genericDraweeView);
        }
    }

    private final void setPaySuccess(BuyGoodsInfo buyGoodsInfo) {
        String str;
        View viewFindViewById = findViewById(R.id._1t9_res_0x7f0ab4f0);
        if (viewFindViewById != null) {
            UtilityKotlinExtentionsKt.LJIIJ(viewFindViewById);
        }
        View viewFindViewById2 = findViewById(R.id._1t__res_0x7f0ab4f1);
        if (viewFindViewById2 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(viewFindViewById2);
        }
        View viewFindViewById3 = findViewById(R.id._10p_res_0x7f0ab5f4);
        if (viewFindViewById3 != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(viewFindViewById3);
        }
        View viewFindViewById4 = findViewById(R.id.oen);
        if (viewFindViewById4 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(viewFindViewById4);
        }
        View viewFindViewById5 = findViewById(R.id.oet);
        if (viewFindViewById5 != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(viewFindViewById5);
        }
        TextView textView = (TextView) findViewById(R.id._2t4_res_0x7f0abb35);
        if (textView != null) {
            textView.setText(C826900WPd.LJIIJJI(R.string.__res_0x7f1198d0, buyGoodsInfo.a));
        }
        TextView textView2 = (TextView) findViewById(R.id._2t5_res_0x7f0abb36);
        if (textView2 != null) {
            Object[] objArr = new Object[1];
            Long l = buyGoodsInfo.b;
            if (l == null) {
                str = "";
            } else {
                str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(l.longValue() * 1000));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            }
            objArr[0] = str;
            textView2.setText(C826900WPd.LJIIJJI(R.string.__res_0x7f1198d1, objArr));
        }
        View viewFindViewById6 = findViewById(R.id._2t3_res_0x7f0abb34);
        if (viewFindViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById6, new ACListenerS40S0100000_2(buyGoodsInfo, 124));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:216:0x038a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setData(final com.bytedance.android.gamecp.business.props.info.PropDetailInfo r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.props.PropDetailDialog.setData(com.bytedance.android.gamecp.business.props.info.PropDetailInfo):void");
    }

    private final AccountInfoDialog newAccountInfoDialog(C0A9T c0a9t, Boolean bool) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean z = this.isPortrait;
        PropDetailPresenter propDetailPresenter = this.mPresenter;
        if (propDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            propDetailPresenter = null;
        }
        AccountInfoDialog accountInfoDialog = new AccountInfoDialog(context, z, c0a9t, propDetailPresenter, bool);
        this.mAccountInfoDialog = accountInfoDialog;
        Intrinsics.checkNotNull(accountInfoDialog);
        return accountInfoDialog;
    }

    public final PropAccountListDialog newAccountListDialog(View view, C0A9T c0a9t) {
        HashMap map = new HashMap();
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJFF(view, map);
        this.params.put("page_previous_route", map);
        Context mContext = getMContext();
        boolean z = this.isPortrait;
        Map<String, Object> map2 = this.params;
        PropDetailPresenter propDetailPresenter = this.mPresenter;
        if (propDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            propDetailPresenter = null;
        }
        String str = c0a9t.a;
        if (str == null) {
            str = "";
        }
        PropAccountListDialog propAccountListDialog = new PropAccountListDialog(mContext, z, map2, propDetailPresenter, str, newAccountInputDialog());
        this.mAccountListDialog = propAccountListDialog;
        Intrinsics.checkNotNull(propAccountListDialog);
        return propAccountListDialog;
    }

    @Override // X.InterfaceC19608711gw
    public void onGameAccountInfoGet(C0A9T c0a9t, Boolean bool) {
        PropDetailPresenter propDetailPresenter = null;
        if (c0a9t != null) {
            AccountInputDialog accountInputDialog = this.mAccountInputDialog;
            if (accountInputDialog != null) {
                accountInputDialog.dismiss();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(newAccountInfoDialog(c0a9t, bool));
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                PropDetailPresenter propDetailPresenter2 = this.mPresenter;
                if (propDetailPresenter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                } else {
                    propDetailPresenter = propDetailPresenter2;
                }
                GamePromoteTrack.LJIIJJI(propDetailPresenter.LJIIIIZZ, "2", this.params);
                return;
            }
            PropDetailPresenter propDetailPresenter3 = this.mPresenter;
            if (propDetailPresenter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            } else {
                propDetailPresenter = propDetailPresenter3;
            }
            GamePromoteTrack.LJIIJJI(propDetailPresenter.LJIIIIZZ, ProfileManager.VERSION, this.params);
            return;
        }
        PropDetailPresenter propDetailPresenter4 = this.mPresenter;
        if (propDetailPresenter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        } else {
            propDetailPresenter = propDetailPresenter4;
        }
        GamePromoteTrack.LJIIJJI(propDetailPresenter.LJIIIIZZ, "0", this.params);
    }

    public final void accountInputDialogShow(String str, String str2) {
        String str3;
        String str4;
        String str5;
        GamePropInfo gamePropInfo;
        GamePropInfo gamePropInfo2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(newAccountInputDialog());
        PropDetailPresenter propDetailPresenter = this.mPresenter;
        String str6 = null;
        if (propDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            propDetailPresenter = null;
        }
        GamePromoteTrack.LJIIL(propDetailPresenter.LJIIIIZZ, str2, this.params);
        JSONObject jSONObject = new JSONObject();
        PropDetailPresenter propDetailPresenter2 = this.mPresenter;
        if (propDetailPresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            propDetailPresenter2 = null;
        }
        PropDetailInfo propDetailInfo = propDetailPresenter2.LJIIIIZZ;
        if (propDetailInfo != null) {
            str3 = propDetailInfo.a;
        } else {
            str3 = null;
        }
        jSONObject.put("game_id", str3);
        PropDetailPresenter propDetailPresenter3 = this.mPresenter;
        if (propDetailPresenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            propDetailPresenter3 = null;
        }
        PropDetailInfo propDetailInfo2 = propDetailPresenter3.LJIIIIZZ;
        if (propDetailInfo2 != null) {
            str4 = propDetailInfo2.b;
        } else {
            str4 = null;
        }
        jSONObject.put("game_name", str4);
        PropDetailPresenter propDetailPresenter4 = this.mPresenter;
        if (propDetailPresenter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            propDetailPresenter4 = null;
        }
        PropDetailInfo propDetailInfo3 = propDetailPresenter4.LJIIIIZZ;
        if (propDetailInfo3 != null && (gamePropInfo2 = propDetailInfo3.e) != null) {
            str5 = gamePropInfo2.a;
        } else {
            str5 = null;
        }
        jSONObject.put("prop_id", str5);
        PropDetailPresenter propDetailPresenter5 = this.mPresenter;
        if (propDetailPresenter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            propDetailPresenter5 = null;
        }
        PropDetailInfo propDetailInfo4 = propDetailPresenter5.LJIIIIZZ;
        if (propDetailInfo4 != null && (gamePropInfo = propDetailInfo4.e) != null) {
            str6 = gamePropInfo.c;
        }
        jSONObject.put("prop_name", str6);
        jSONObject.put("enter_from", str);
        C19610911hI.LIZIZ(1322, jSONObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropDetailDialog(Context context, boolean z, Map<String, Object> params) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.isPortrait = z;
        this.params = params;
        this.mAnchorId = "0";
        this.useCoupon = "0";
        this.isNewDetailSetting = true;
        this.mBottomTipColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823");
    }
}
