package X;

import X.C332240CtX;
import X.C343870DTi;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.abilities.CollectCallback;
import com.bytedance.android.ec.common.api.abilities.CollectOptional;
import com.bytedance.android.ec.common.api.abilities.CollectRequired;
import com.bytedance.android.ec.common.api.abilities.ECShareResources;
import com.bytedance.android.ec.common.api.abilities.IMCallback;
import com.bytedance.android.ec.common.api.abilities.IMOptional;
import com.bytedance.android.ec.common.api.abilities.IMRequired;
import com.bytedance.android.ec.common.api.abilities.IShoppingAbilities;
import com.bytedance.android.ec.common.api.abilities.ShareCallback;
import com.bytedance.android.ec.common.api.abilities.ShareOptional;
import com.bytedance.android.ec.common.api.abilities.ShareRequired;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.opt.ab.ShoppingAbilitiesAB;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.collect.CollectionChangedEvent;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv4.bottom.CollectComponent;
import com.bytedance.android.shopping.anchorv4.bottom.CollectMeta;
import com.bytedance.android.shopping.anchorv4.bottom.IMComponent;
import com.bytedance.android.shopping.anchorv4.bottom.IMMeta;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.business.EmptyShopGuideInfoResponse;
import com.bytedance.android.shopping.anchorv4.dto.business.ShopGuideInfoResponse;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.nav.AnchorV4SearchEditView;
import com.bytedance.android.shopping.anchorv4.nav.ShareComponent;
import com.bytedance.android.shopping.anchorv4.nav.ShareMeta;
import com.bytedance.android.shopping.anchorv4.nav.controls.CustomMeta;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsMeta;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsVO;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.TagsScrollBoxComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CtX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332240CtX implements InterfaceC319430CXi, InterfaceC327120ClH, InterfaceC317730CQu {
    public final AnchorV4VM a;
    public final ViewGroup b;
    public final TagsScrollBoxComponentView c;
    public final TagsScrollBoxComponentView d;
    public final ViewGroup e;
    public final TagsScrollBoxComponentView f;
    public final C323260Cf3 g;
    public final TextView h;
    public final ViewGroup i;
    public final IDisposableScope j;
    public final Lifecycle k;
    public TopRightControlsVO l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC327460Clp f1475m;

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    @Override // X.InterfaceC327120ClH
    public final View LJJIIZ() {
        return null;
    }

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return 0;
    }

    @Override // X.InterfaceC327120ClH
    public final void onVisible() {
    }

    @Override // X.InterfaceC317730CQu
    public final void LJJJJJ() {
        C323260Cf3 c323260Cf3 = this.g;
        if (c323260Cf3 != null) {
            c323260Cf3.setEnabled(true);
        }
    }

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
        ViewGroup viewGroup;
        if (C337140D3l.LIZJ()) {
            C333840Cw7.LIZ.getClass();
            if (C333840Cw7.LIZ()) {
                viewGroup = this.b;
            } else {
                viewGroup = this.e;
            }
        } else {
            viewGroup = this.e;
        }
        if (viewGroup != null && this.a.pl1().LJFF) {
            ExtensionsKt.LIZIZ(viewGroup, this);
        }
    }

    @Override // X.InterfaceC317730CQu
    public final void LJJJJJL(int i) {
        C323260Cf3 c323260Cf3 = this.g;
        if (c323260Cf3 != null) {
            c323260Cf3.setEnabled(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsVO r20) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C332240CtX.LIZ(com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsVO):void");
    }

    public final void LIZIZ(boolean z, boolean z2) {
        String entranceInfo;
        JSONObject jSONObjectLJIJI;
        String strOptString;
        Map<String, ? extends Object> mapLIZ;
        String strOptString2;
        String entranceInfo2;
        JSONObject jSONObjectLJIJI2;
        ECAdLogExtra adLogExtra;
        CommonMeta commonMetaBl1 = this.a.bl1();
        if (commonMetaBl1 == null || (adLogExtra = commonMetaBl1.getAdLogExtra()) == null || (strOptString = adLogExtra.getCreativeId()) == null) {
            CommonMeta commonMetaBl12 = this.a.bl1();
            if (commonMetaBl12 != null && (entranceInfo = commonMetaBl12.getEntranceInfo()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null) {
                strOptString = jSONObjectLJIJI.optString("creative_id");
            } else {
                return;
            }
        }
        if (strOptString != null) {
            CommonMeta commonMetaBl13 = this.a.bl1();
            if (commonMetaBl13 != null) {
                mapLIZ = C328180Cmz.LIZ(commonMetaBl13);
            } else {
                mapLIZ = null;
            }
            CommonMeta commonMetaBl14 = this.a.bl1();
            if (commonMetaBl14 != null && (entranceInfo2 = commonMetaBl14.getEntranceInfo()) != null && (jSONObjectLJIJI2 = C337620D5h.LJIJI(entranceInfo2)) != null) {
                strOptString2 = jSONObjectLJIJI2.optString("log_extra");
            } else {
                strOptString2 = null;
            }
            if (z) {
                AdLogUtils.LIZ.getClass();
                AdLogUtils.LJIILJJIL(strOptString, strOptString2, mapLIZ);
                return;
            }
            if (!z2) {
                AdLogUtils.LIZ.getClass();
                AdLogUtils.LJIIIZ(strOptString, strOptString2, mapLIZ);
                return;
            }
            AdLogUtils.LIZ.getClass();
            if (strOptString.length() == 0) {
                return;
            }
            ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
            if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
                IEShoppingHostService iEShoppingHostService = AdLogUtils.LIZIZ;
                if (iEShoppingHostService == null) {
                    return;
                }
                iEShoppingHostService.postAdEvent("product_detail_ad", "collect_cancel", "product_detail", strOptString, strOptString2, mapLIZ, null, "umeng");
                return;
            }
            AdLogUtils.LIZ().logAdTrack("collect_cancel", null, Long.valueOf(Long.parseLong(strOptString)), strOptString2);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
        String id;
        if (action == null || (id = action.getId()) == null) {
            return;
        }
        switch (id.hashCode()) {
            case -966266847:
                if (id.equals("action_collect")) {
                    C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                    AnchorV4VM anchorV4VM = this.a;
                    c326810Ckm.getClass();
                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                    if (anchorV4TrackerImplLIZIZ != null) {
                        anchorV4TrackerImplLIZIZ.LIZ("show_wish_button", false, "", false, null);
                        break;
                    }
                }
                break;
            case 198295501:
                if (id.equals("action_im")) {
                    C326810Ckm c326810Ckm2 = C326810Ckm.LIZ;
                    AnchorV4VM anchorV4VM2 = this.a;
                    c326810Ckm2.getClass();
                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VM2);
                    if (anchorV4TrackerImplLIZIZ2 != null) {
                        anchorV4TrackerImplLIZIZ2.LIZ("show_consultation", false, "", false, null);
                        break;
                    }
                }
                break;
            case 1497533277:
                if (id.equals("action_report")) {
                    C326810Ckm c326810Ckm3 = C326810Ckm.LIZ;
                    AnchorV4VM anchorV4VM3 = this.a;
                    c326810Ckm3.getClass();
                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ3 = C326810Ckm.LIZIZ(anchorV4VM3);
                    if (anchorV4TrackerImplLIZIZ3 != null) {
                        anchorV4TrackerImplLIZIZ3.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btn_name", "report"));
                        anchorV4TrackerImplLIZIZ3.LIZ("pd_more_btn_show", false, "", false, null);
                        break;
                    }
                }
                break;
            case 1525717969:
                if (id.equals("action_search")) {
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c9263.d4884", Boolean.FALSE);
                    btmItemBuilder.withView(this.g);
                    String strCreateBtmId = btmItemBuilder.createBtmId();
                    C326810Ckm c326810Ckm4 = C326810Ckm.LIZ;
                    AnchorV4VM anchorV4VM4 = this.a;
                    c326810Ckm4.getClass();
                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ4 = C326810Ckm.LIZIZ(anchorV4VM4);
                    if (anchorV4TrackerImplLIZIZ4 != null) {
                        anchorV4TrackerImplLIZIZ4.LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "search_product_detail"), TuplesKt.to("btm_id", strCreateBtmId));
                        anchorV4TrackerImplLIZIZ4.LIZ("show_search", false, "", false, null);
                        break;
                    }
                }
                break;
            case 1583526525:
                if (id.equals("action_mall")) {
                    C326810Ckm c326810Ckm5 = C326810Ckm.LIZ;
                    AnchorV4VM anchorV4VM5 = this.a;
                    c326810Ckm5.getClass();
                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ5 = C326810Ckm.LIZIZ(anchorV4VM5);
                    if (anchorV4TrackerImplLIZIZ5 != null) {
                        anchorV4TrackerImplLIZIZ5.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("icon_name", "mall"));
                        anchorV4TrackerImplLIZIZ5.LIZ("product_detail_icon_show", false, "", false, null);
                        break;
                    }
                }
                break;
            case 1583540158:
                if (id.equals("action_more")) {
                    C326810Ckm c326810Ckm6 = C326810Ckm.LIZ;
                    AnchorV4VM anchorV4VM6 = this.a;
                    c326810Ckm6.getClass();
                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ6 = C326810Ckm.LIZIZ(anchorV4VM6);
                    if (anchorV4TrackerImplLIZIZ6 != null) {
                        anchorV4TrackerImplLIZIZ6.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("icon_name", "guide"));
                        anchorV4TrackerImplLIZIZ6.LIZ("product_detail_icon_show", false, "", false, null);
                        break;
                    }
                }
                break;
            case 1850421398:
                if (id.equals("action_share")) {
                    C326810Ckm c326810Ckm7 = C326810Ckm.LIZ;
                    AnchorV4VM anchorV4VM7 = this.a;
                    c326810Ckm7.getClass();
                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ7 = C326810Ckm.LIZIZ(anchorV4VM7);
                    if (anchorV4TrackerImplLIZIZ7 != null) {
                        anchorV4TrackerImplLIZIZ7.LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("button_location", "top"));
                        anchorV4TrackerImplLIZIZ7.LIZ("ecom_share_button_show", false, "", false, null);
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC319430CXi
    public final void h0(final View view, Action action, Object obj) throws JSONException, Resources.NotFoundException {
        TopRightControlsMeta topRightMeta;
        final CollectMeta collectMeta;
        boolean z;
        TopRightControlsMeta topRightMeta2;
        IMMeta imMeta;
        IShoppingAbilities iShoppingAbilities;
        ViewGroup viewGroup;
        Context context;
        TopRightControlsMeta topRightMeta3;
        C084U reportMeta;
        C323260Cf3 c323260Cf3;
        CustomMeta mallMeta;
        CustomMeta moreMeta;
        Object objCreateFailure;
        JSONObject jSONObject;
        final ShareMeta shareMeta;
        boolean z2;
        Observable<ShopGuideInfoResponse> observableOnErrorReturnItem;
        Disposable disposableSubscribe;
        C325280CiJ c325280CiJLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        TopRightControlsVO topRightControlsVO = this.l;
        if (topRightControlsVO != null && (topRightMeta = topRightControlsVO.getTopRightMeta()) != null) {
            boolean z3 = this.a.pl1().LJFF;
            long j = this.a.pl1().LIZ;
            String id = action.getId();
            if (id != null) {
                String str = "";
                String strLIZ = null;
                Context context2 = null;
                Context context3 = null;
                Context context4 = null;
                strLIZ = null;
                strLIZ = null;
                switch (id.hashCode()) {
                    case -966266847:
                        if (id.equals("action_collect") && (collectMeta = topRightMeta.getCollectMeta()) != null) {
                            ECProcessMonitor.LIZ.getClass();
                            C335990Cza c335990CzaLIZIZ = ECProcessMonitor.LIZIZ("ec_product_detail", "collect");
                            String strLIZ2 = C331310Cs2.LIZ(this.a);
                            if (strLIZ2 == null) {
                                strLIZ2 = "";
                            }
                            c335990CzaLIZIZ.LJFF(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("product_type", strLIZ2)));
                            final TagsScrollBoxComponentView tagsScrollBoxComponentView = this.f;
                            final TagsScrollBoxComponentView tagsScrollBoxComponentView2 = this.c;
                            final TagsScrollBoxComponentView tagsScrollBoxComponentView3 = this.d;
                            CommonMeta commonMetaBl1 = this.a.bl1();
                            final C332260CtZ c332260CtZ = new C332260CtZ(j, z3, this.a.compositeDisposable(), obj);
                            collectMeta.fillCommonMeta(commonMetaBl1);
                            if (ShoppingAbilitiesAB.getPDP_COLLECT() == 1) {
                                IShoppingAbilities iShoppingAbilities2 = (IShoppingAbilities) ECSdk.INSTANCE.getService(IShoppingAbilities.class);
                                if (iShoppingAbilities2 != null) {
                                    Context context5 = view.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                                    boolean collected = collectMeta.getCollected();
                                    String promotionId = collectMeta.getPromotionId();
                                    if (promotionId == null) {
                                        promotionId = "";
                                    }
                                    String sourcePage = collectMeta.getSourcePage();
                                    if (sourcePage == null) {
                                        sourcePage = "";
                                    }
                                    String productId = collectMeta.getProductId();
                                    if (productId == null) {
                                        productId = "";
                                    }
                                    CollectRequired collectRequired = new CollectRequired(collected, sourcePage, promotionId, productId);
                                    String itemId = collectMeta.getItemId();
                                    if (itemId != null) {
                                        str = itemId;
                                    }
                                    Disposable disposablePdpCollect = iShoppingAbilities2.pdpCollect(context5, collectRequired, new CollectOptional(collectMeta.getPromotionSource(), str, collectMeta.getAuthorId(), collectMeta.getMetaParam(), collectMeta.getSecAuthorId()), new CollectCallback() { // from class: X.0Ctj
                                        @Override // com.bytedance.android.ec.common.api.abilities.CollectCallback
                                        public final void logCallBack() {
                                            IECUserTrackerMarketingService marketingService;
                                            if (!collectMeta.getCollected()) {
                                                IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
                                                if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
                                                    marketingService.postAction("product_detail_add_favoriate", PostActionType.DO, "product_detail");
                                                }
                                                BtmSDK btmSDK = BtmSDK.INSTANCE;
                                                BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c9263.d2093", Boolean.FALSE);
                                                btmItemBuilder.withView(tagsScrollBoxComponentView);
                                                String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
                                                C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                                                AnchorV4VM anchorV4VM = this.a;
                                                c326810Ckm.getClass();
                                                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                                                if (anchorV4TrackerImplLIZIZ != null) {
                                                    anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("btm_id", strCreateBtmId), TuplesKt.to("button_location", c332260CtZ.LIZJ));
                                                    anchorV4TrackerImplLIZIZ.LIZ("click_wish_button", true, "", true, null);
                                                    return;
                                                }
                                                return;
                                            }
                                            C326810Ckm c326810Ckm2 = C326810Ckm.LIZ;
                                            AnchorV4VM anchorV4VM2 = this.a;
                                            c326810Ckm2.getClass();
                                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VM2);
                                            if (anchorV4TrackerImplLIZIZ2 == null) {
                                                return;
                                            }
                                            anchorV4TrackerImplLIZIZ2.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button_location", c332260CtZ.LIZJ));
                                            anchorV4TrackerImplLIZIZ2.LIZ("cancel_wish_button", true, "", true, null);
                                        }

                                        @Override // com.bytedance.android.ec.common.api.abilities.CollectCallback
                                        public final void onSuccess(boolean z4) {
                                            Context context6;
                                            String strLIZJ;
                                            View viewLJIIJ;
                                            TextWithOneIconElementView textWithOneIconElementView;
                                            View viewLJIIJ2;
                                            TextWithOneIconElementView textWithOneIconElementView2;
                                            TextWithOneIconElementView textWithOneIconElementView3;
                                            String str2;
                                            String str3;
                                            C346720Dbn.LIZIZ.notifyCollectionChanged();
                                            TagsScrollBoxComponentView tagsScrollBoxComponentView4 = tagsScrollBoxComponentView2;
                                            if (tagsScrollBoxComponentView4 == null) {
                                                tagsScrollBoxComponentView4 = tagsScrollBoxComponentView;
                                            }
                                            View viewLJIIJ3 = null;
                                            if (tagsScrollBoxComponentView4 != null) {
                                                context6 = tagsScrollBoxComponentView4.getContext();
                                            } else {
                                                context6 = null;
                                            }
                                            if (z4) {
                                                strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f1115d0);
                                            } else {
                                                strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f11274a);
                                            }
                                            UIUtils.displayToast(context6, strLIZJ);
                                            collectMeta.setCollected(z4);
                                            TagsScrollBoxComponentView tagsScrollBoxComponentView5 = tagsScrollBoxComponentView;
                                            if (tagsScrollBoxComponentView5 != null) {
                                                viewLJIIJ = ExtensionsKt.LJIIJ(tagsScrollBoxComponentView5, "ref_dark_icon");
                                            } else {
                                                viewLJIIJ = null;
                                            }
                                            if (viewLJIIJ instanceof TextWithOneIconElementView) {
                                                textWithOneIconElementView = (TextWithOneIconElementView) viewLJIIJ;
                                            } else {
                                                textWithOneIconElementView = null;
                                            }
                                            String str4 = "status_collected";
                                            if (textWithOneIconElementView != null) {
                                                if (z4) {
                                                    str3 = "status_collected";
                                                } else {
                                                    str3 = "status_collect";
                                                }
                                                textWithOneIconElementView.LIZIZ(str3);
                                            }
                                            TagsScrollBoxComponentView tagsScrollBoxComponentView6 = tagsScrollBoxComponentView2;
                                            if (tagsScrollBoxComponentView6 != null) {
                                                viewLJIIJ2 = ExtensionsKt.LJIIJ(tagsScrollBoxComponentView6, "ref_light_icon");
                                            } else {
                                                viewLJIIJ2 = null;
                                            }
                                            if ((viewLJIIJ2 instanceof TextWithOneIconElementView) && (textWithOneIconElementView3 = (TextWithOneIconElementView) viewLJIIJ2) != null) {
                                                if (z4) {
                                                    str2 = "status_collected";
                                                } else {
                                                    str2 = "status_collect";
                                                }
                                                textWithOneIconElementView3.LIZIZ(str2);
                                            }
                                            TagsScrollBoxComponentView tagsScrollBoxComponentView7 = tagsScrollBoxComponentView3;
                                            if (tagsScrollBoxComponentView7 != null) {
                                                viewLJIIJ3 = ExtensionsKt.LJIIJ(tagsScrollBoxComponentView7, "ref_light_icon");
                                            }
                                            if ((viewLJIIJ3 instanceof TextWithOneIconElementView) && (textWithOneIconElementView2 = (TextWithOneIconElementView) viewLJIIJ3) != null) {
                                                if (!z4) {
                                                    str4 = "status_collect";
                                                }
                                                textWithOneIconElementView2.LIZIZ(str4);
                                            }
                                            String promotionId2 = collectMeta.getPromotionId();
                                            if (promotionId2 == null) {
                                                promotionId2 = "";
                                            }
                                            EventBusWrapper.post(new CollectionChangedEvent(z4, promotionId2));
                                        }

                                        @Override // com.bytedance.android.ec.common.api.abilities.CollectCallback
                                        public final void onError(Throwable e, boolean z4) throws JSONException {
                                            Exception exc;
                                            Intrinsics.checkNotNullParameter(e, "e");
                                            C332400Ctn c332400Ctn = new C332400Ctn();
                                            c332400Ctn.a.put("api_path", "https://ecom.snssdk.com/aweme/v2/shop/want");
                                            c332400Ctn.e = "https://ecom.snssdk.com/aweme/v2/shop/want";
                                            c332400Ctn.a.put("type", "server_error");
                                            c332400Ctn.f = "server_error";
                                            c332400Ctn.LIZ();
                                            ECEventService eCEventService = ECEventService.INSTANCE;
                                            if (e instanceof Exception) {
                                                exc = (Exception) e;
                                            } else {
                                                exc = null;
                                            }
                                            eCEventService.monitorALog(exc);
                                            C0D9M.LIZ.getClass();
                                            C0D9M.LJ(z4);
                                        }
                                    });
                                    if (disposablePdpCollect != null) {
                                        c332260CtZ.LIZLLL.add(disposablePdpCollect);
                                    }
                                    z = false;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = false;
                                new CollectComponent(this.a, view.getContext(), tagsScrollBoxComponentView, tagsScrollBoxComponentView2, tagsScrollBoxComponentView3, collectMeta, c332260CtZ).LIZIZ();
                            }
                            LIZIZ(z, collectMeta.getCollected());
                            break;
                        }
                        break;
                    case 198295501:
                        if (id.equals("action_im")) {
                            final AnchorV4VM anchorV4VM = this.a;
                            CommonMeta commonMetaBl12 = anchorV4VM.bl1();
                            TopRightControlsVO topRightControlsVO2 = this.l;
                            if (topRightControlsVO2 != null && (topRightMeta2 = topRightControlsVO2.getTopRightMeta()) != null && (imMeta = topRightMeta2.getImMeta()) != null) {
                                imMeta.fillCommonMeta(commonMetaBl12);
                                if (ShoppingAbilitiesAB.getOPEN_IM() == 1) {
                                    String imUrl = imMeta.getImUrl();
                                    if (imUrl != null && (iShoppingAbilities = (IShoppingAbilities) ECSdk.INSTANCE.getService(IShoppingAbilities.class)) != null) {
                                        Context context6 = view.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                                        iShoppingAbilities.openIM(context6, new IMRequired(imUrl, view, "a1.b8094.c9263.d197106"), new IMOptional(imMeta.getPromotionSource(), imMeta.getSourcePage(), imMeta.getEnterMethod()), new IMCallback() { // from class: X.0CtY
                                            @Override // com.bytedance.android.ec.common.api.abilities.IMCallback
                                            public final void logCallBack() {
                                                Boolean boolValueOf;
                                                ECAdLogExtra adLogExtra;
                                                String promotionId2;
                                                Integer numValueOf;
                                                C334620CxN c334620CxN = C334620CxN.LIZ;
                                                CommonMeta commonMetaBl13 = anchorV4VM.bl1();
                                                Long productMinPrice = null;
                                                if (commonMetaBl13 != null) {
                                                    boolValueOf = Boolean.valueOf(commonMetaBl13.isLuban());
                                                } else {
                                                    boolValueOf = null;
                                                }
                                                boolean zLJIIIIZZ = C337620D5h.LJIIIIZZ(boolValueOf);
                                                CommonMeta commonMetaBl14 = anchorV4VM.bl1();
                                                if (commonMetaBl14 != null) {
                                                    adLogExtra = commonMetaBl14.getAdLogExtra();
                                                } else {
                                                    adLogExtra = null;
                                                }
                                                CommonMeta commonMetaBl15 = anchorV4VM.bl1();
                                                if (commonMetaBl15 == null || (promotionId2 = commonMetaBl15.getPromotionId()) == null) {
                                                    promotionId2 = "";
                                                }
                                                CommonMeta commonMetaBl16 = anchorV4VM.bl1();
                                                if (commonMetaBl16 != null) {
                                                    numValueOf = Integer.valueOf((int) commonMetaBl16.getPromotionSource());
                                                } else {
                                                    numValueOf = null;
                                                }
                                                CommonMeta commonMetaBl17 = anchorV4VM.bl1();
                                                if (commonMetaBl17 != null) {
                                                    productMinPrice = commonMetaBl17.getProductMinPrice();
                                                }
                                                long jKl1 = anchorV4VM.kl1();
                                                c334620CxN.getClass();
                                                C334620CxN.LIZJ(zLJIIIIZZ, adLogExtra, promotionId2, numValueOf, productMinPrice, jKl1);
                                                BtmSDK btmSDK = BtmSDK.INSTANCE;
                                                BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c9263.d197106", Boolean.FALSE);
                                                btmItemBuilder.withView(view);
                                                String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
                                                C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                                                AnchorV4VM anchorV4VM2 = anchorV4VM;
                                                c326810Ckm.getClass();
                                                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM2);
                                                if (anchorV4TrackerImplLIZIZ != null) {
                                                    anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm_id", strCreateBtmId));
                                                    anchorV4TrackerImplLIZIZ.LIZ("click_consultation", true, "", true, null);
                                                }
                                            }
                                        });
                                        break;
                                    }
                                } else {
                                    new IMComponent(anchorV4VM, view, imMeta, "a1.b8094.c9263.d197106").LIZIZ();
                                    break;
                                }
                            }
                        }
                        break;
                    case 1497533277:
                        if (id.equals("action_report") && (viewGroup = this.i) != null && (context = viewGroup.getContext()) != null) {
                            ECRouterService eCRouterService = ECRouterService.INSTANCE;
                            TopRightControlsVO topRightControlsVO3 = this.l;
                            if (topRightControlsVO3 != null && (topRightMeta3 = topRightControlsVO3.getTopRightMeta()) != null && (reportMeta = topRightMeta3.getReportMeta()) != null) {
                                strLIZ = reportMeta.LIZ();
                            }
                            eCRouterService.openSchema(context, strLIZ);
                            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM2 = this.a;
                            c326810Ckm.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM2);
                            if (anchorV4TrackerImplLIZIZ != null) {
                                anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btn_name", "report"));
                                anchorV4TrackerImplLIZIZ.LIZ("pd_more_btn_click", false, "", false, null);
                                break;
                            }
                        }
                        break;
                    case 1525717969:
                        if (id.equals("action_search") && (c323260Cf3 = this.g) != null) {
                            c323260Cf3.LIZ(view);
                            break;
                        }
                        break;
                    case 1583526525:
                        if (id.equals("action_mall") && (mallMeta = topRightMeta.getMallMeta()) != null) {
                            ViewGroup viewGroup2 = this.i;
                            if (viewGroup2 != null) {
                                context4 = viewGroup2.getContext();
                            }
                            String schema = mallMeta.getSchema();
                            if (context4 != null && schema != null) {
                                ECRouterService.INSTANCE.openSchema(context4, schema);
                                C326810Ckm c326810Ckm2 = C326810Ckm.LIZ;
                                AnchorV4VM anchorV4VM3 = this.a;
                                c326810Ckm2.getClass();
                                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VM3);
                                if (anchorV4TrackerImplLIZIZ2 != null) {
                                    anchorV4TrackerImplLIZIZ2.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("icon_name", "mall"));
                                    anchorV4TrackerImplLIZIZ2.LIZ("product_detail_icon_click", true, "", false, null);
                                    break;
                                }
                            }
                        }
                        break;
                    case 1583540158:
                        if (id.equals("action_more") && (moreMeta = topRightMeta.getMoreMeta()) != null) {
                            C326810Ckm c326810Ckm3 = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM4 = this.a;
                            c326810Ckm3.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ3 = C326810Ckm.LIZIZ(anchorV4VM4);
                            if (anchorV4TrackerImplLIZIZ3 != null) {
                                anchorV4TrackerImplLIZIZ3.LIZ("pd_more_bar_click", true, "", false, null);
                            }
                            try {
                                String data = moreMeta.getData();
                                if (data != null) {
                                    jSONObject = new JSONObject(data);
                                } else {
                                    jSONObject = new JSONObject();
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.nav2.con28.top35", "hanmorwmet1", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (jSONObject.optBoolean("handle_schema_by_host", false)) {
                                ECRouterService eCRouterService2 = ECRouterService.INSTANCE;
                                ViewGroup viewGroup3 = this.i;
                                if (viewGroup3 != null) {
                                    context2 = viewGroup3.getContext();
                                }
                                eCRouterService2.openSchema(context2, moreMeta.getSchema());
                                break;
                            } else {
                                ViewGroup viewGroup4 = this.i;
                                if (viewGroup4 != null) {
                                    context3 = viewGroup4.getContext();
                                }
                                String schema2 = moreMeta.getSchema();
                                AnchorV4DataManager.LIZ.getClass();
                                jSONObject.put("identifier", AnchorV4DataManager.LJ);
                                C334650CxQ.LIZIZ(context3, schema2, jSONObject);
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                if (thM1869exceptionOrNullimpl != null) {
                                    ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                                    break;
                                }
                            }
                        }
                        break;
                    case 1850421398:
                        if (id.equals("action_share") && (shareMeta = topRightMeta.getShareMeta()) != null) {
                            final String str2 = "top";
                            shareMeta.fillCommonMeta(this.a.bl1());
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(shareMeta.getProductId());
                            sb.append('_');
                            sb.append(System.currentTimeMillis());
                            String strRelease = StringBuilderCache.release(sb);
                            final ShareMeta shareMetaCopy = shareMeta.copy(shareMeta.productId, shareMeta.promotionId, shareMeta.itemId, shareMeta.authorId, shareMeta.secAuthorId, shareMeta.promotionSource, shareMeta.shopId, shareMeta.liveRoomId, shareMeta.followStatus, shareMeta.sourcePage, shareMeta.enterMethod, shareMeta.sourceMethod, shareMeta.carrierSource, shareMeta.adLogExtra, shareMeta.isLuban, shareMeta.marketChannel, shareMeta.requestAdditions, shareMeta.productMinPrice, shareMeta.channelId, shareMeta.channelType, shareMeta.title, shareMeta.shareTemplate, shareMeta.firstImage, shareMeta.visitorCount, shareMeta.metaParamWithoutSceneId, shareMeta.millionDiscount, shareMeta.detailUrlWithoutSceneId, shareMeta.shareButtonAnimation, shareMeta.ngroupBuyToken, shareMeta.displayShareTouchPoint, shareMeta.sharePanelSchema, strRelease, "product_detail", shareMeta.ecomSceneId);
                            C343870DTi c343870DTi = C343870DTi.LIZIZ;
                            c343870DTi.createDurationMonitor(strRelease, "product_detail");
                            c343870DTi.beginMetric(strRelease, "duration");
                            InterfaceC327460Clp interfaceC327460Clp = this.f1475m;
                            if (interfaceC327460Clp != null && (c325280CiJLIZ = interfaceC327460Clp.LIZ()) != null) {
                                c325280CiJLIZ.j = true;
                            }
                            if (ShoppingAbilitiesAB.getPDP_SHARE() == 1) {
                                String shareMonitorName = shareMetaCopy.getShareMonitorName();
                                if (shareMonitorName != null) {
                                    str = shareMonitorName;
                                }
                                c343870DTi.beginMetric(str, "get_shop_guide_info_api_duration");
                                C326810Ckm c326810Ckm4 = C326810Ckm.LIZ;
                                AnchorV4VM anchorV4VM5 = this.a;
                                c326810Ckm4.getClass();
                                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ4 = C326810Ckm.LIZIZ(anchorV4VM5);
                                if (anchorV4TrackerImplLIZIZ4 != null) {
                                    anchorV4TrackerImplLIZIZ4.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm", "a1.b8094.c9263.d67419"));
                                    anchorV4TrackerImplLIZIZ4.LIZ("share_product", true, "", true, PageFinder.via(view));
                                }
                                Observable<ShopGuideInfoResponse> observableWl1 = this.a.wl1();
                                if (observableWl1 != null && (observableOnErrorReturnItem = observableWl1.onErrorReturnItem(EmptyShopGuideInfoResponse.INSTANCE)) != null && (disposableSubscribe = observableOnErrorReturnItem.subscribe(new AConsumerS95S0100000_7((Function1) new Function1<ShopGuideInfoResponse, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsComponent$handleShareWithMeta$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(ShopGuideInfoResponse shopGuideInfoResponse) {
                                        String detailUrlWithoutSceneId;
                                        ShopGuideInfoResponse shopGuideInfoResponse2 = shopGuideInfoResponse;
                                        C343870DTi c343870DTi2 = C343870DTi.LIZIZ;
                                        String shareMonitorName2 = shareMetaCopy.getShareMonitorName();
                                        String str3 = "";
                                        if (shareMonitorName2 == null) {
                                            shareMonitorName2 = "";
                                        }
                                        c343870DTi2.endMetric(shareMonitorName2, "get_shop_guide_info_api_duration");
                                        IShoppingAbilities iShoppingAbilities3 = (IShoppingAbilities) ECSdk.INSTANCE.getService(IShoppingAbilities.class);
                                        if (iShoppingAbilities3 != null) {
                                            Context context7 = view.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                                            ECShareResources eCShareResources = new ECShareResources(context7, view);
                                            String sourcePage2 = shareMetaCopy.getSourcePage();
                                            if (sourcePage2 == null) {
                                                sourcePage2 = "";
                                            }
                                            String detailUrlWithoutSceneId2 = shareMeta.getDetailUrlWithoutSceneId();
                                            if ((detailUrlWithoutSceneId2 == null || !shopGuideInfoResponse2.isShopGuide() || (detailUrlWithoutSceneId = ECUrlUtil.INSTANCE.replaceOrAppendUriParameter(detailUrlWithoutSceneId2, "shop_guide_id", shopGuideInfoResponse2.getShopGuideId())) == null) && (detailUrlWithoutSceneId = shareMeta.getDetailUrlWithoutSceneId()) == null) {
                                                detailUrlWithoutSceneId = "";
                                            }
                                            String shareTemplate = shareMetaCopy.getShareTemplate();
                                            if (shareTemplate == null) {
                                                shareTemplate = "";
                                            }
                                            String title = shareMetaCopy.getTitle();
                                            if (title == null) {
                                                title = "";
                                            }
                                            long productMinPrice = shareMetaCopy.getProductMinPrice();
                                            ECUrlModel firstImage = shareMetaCopy.getFirstImage();
                                            if (firstImage == null) {
                                                firstImage = new ECUrlModel();
                                            }
                                            String promotionId2 = shareMetaCopy.getPromotionId();
                                            if (promotionId2 == null) {
                                                promotionId2 = "";
                                            }
                                            String productId2 = shareMetaCopy.getProductId();
                                            if (productId2 == null) {
                                                productId2 = "";
                                            }
                                            String shopId = shareMetaCopy.getShopId();
                                            if (shopId == null) {
                                                shopId = "";
                                            }
                                            ShareRequired shareRequired = new ShareRequired(sourcePage2, detailUrlWithoutSceneId, shareTemplate, title, productMinPrice, firstImage, promotionId2, productId2, shopId, "click", shareMetaCopy.getVisitorCount(), shareMetaCopy.getPromotionSource(), 1, null, 0);
                                            ShareOptional.Companion companion = ShareOptional.Companion;
                                            boolean millionDiscount = shareMetaCopy.getMillionDiscount();
                                            String marketChannel = shareMetaCopy.getMarketChannel();
                                            String enterMethod = shareMetaCopy.getEnterMethod();
                                            if (enterMethod == null) {
                                                enterMethod = "";
                                            }
                                            String metaParamWithoutSceneId = shareMetaCopy.getMetaParamWithoutSceneId();
                                            if (metaParamWithoutSceneId != null) {
                                                str3 = metaParamWithoutSceneId;
                                            }
                                            String shopGuideId = shopGuideInfoResponse2.getShopGuideId();
                                            ShareOptional shareOptionalBuildPDPShare$default = ShareOptional.Companion.buildPDPShare$default(companion, shareMetaCopy.getItemId(), shareMetaCopy.getLiveRoomId(), shareMetaCopy.getAuthorId(), shareMetaCopy.getCarrierSource(), shopGuideId, marketChannel, millionDiscount, shopGuideInfoResponse2.isShopGuide(), shareMetaCopy.getSecAuthorId(), enterMethod, str3, str2, shareMetaCopy.getRequestAdditions(), null, null, null, null, 122880, null);
                                            final C332240CtX c332240CtX = this;
                                            final ShareMeta shareMeta2 = shareMetaCopy;
                                            iShoppingAbilities3.pdpShare(eCShareResources, shareRequired, shareOptionalBuildPDPShare$default, new ShareCallback() { // from class: X.0Ctg
                                                @Override // com.bytedance.android.ec.common.api.abilities.ShareCallback
                                                public final void logCallback() {
                                                    ShareCallback.DefaultImpls.logCallback(this);
                                                }

                                                /* JADX WARN: Removed duplicated region for block: B:10:0x0046  */
                                                @Override // com.bytedance.android.ec.common.api.abilities.ShareCallback
                                                /*
                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                    To view partially-correct add '--show-bad-code' argument
                                                */
                                                public final void logWithEventParams(android.os.Bundle r6) {
                                                    /*
                                                        r5 = this;
                                                        java.lang.String r0 = "bundle"
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                                                        X.0CtX r0 = r1
                                                        com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r0.a
                                                        com.google.gson.internal.LinkedTreeMap r1 = r0.im1()
                                                        if (r1 == 0) goto L46
                                                        java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
                                                        int r0 = r1.size()
                                                        int r0 = kotlin.collections.MapsKt.mapCapacity(r0)
                                                        r3.<init>(r0)
                                                        java.util.Set r0 = r1.entrySet()
                                                        java.util.Iterator r2 = r0.iterator()
                                                    L24:
                                                        boolean r0 = r2.hasNext()
                                                        if (r0 == 0) goto L40
                                                        java.lang.Object r0 = r2.next()
                                                        java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                                                        java.lang.Object r1 = r0.getKey()
                                                        java.lang.Object r0 = r0.getValue()
                                                        java.lang.String r0 = java.lang.String.valueOf(r0)
                                                        r3.put(r1, r0)
                                                        goto L24
                                                    L40:
                                                        java.util.Map r2 = kotlin.collections.MapsKt.toMutableMap(r3)
                                                        if (r2 != 0) goto L4b
                                                    L46:
                                                        java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
                                                        r2.<init>()
                                                    L4b:
                                                        java.lang.String r1 = "carrier_type"
                                                        java.lang.String r0 = "full_screen_card"
                                                        r2.put(r1, r0)
                                                        com.bytedance.android.shopping.model.ProductDetailGoodShareParams r4 = new com.bytedance.android.shopping.model.ProductDetailGoodShareParams
                                                        r4.<init>(r6, r2)
                                                        X.0DTi r3 = X.C343870DTi.LIZIZ
                                                        com.bytedance.android.shopping.anchorv4.nav.ShareMeta r0 = r2
                                                        java.lang.String r2 = r0.getSourcePage()
                                                        X.0CtX r0 = r1
                                                        X.0Clp r0 = r0.f1475m
                                                        if (r0 == 0) goto L79
                                                        X.0CiJ r0 = r0.LIZ()
                                                        if (r0 == 0) goto L79
                                                        boolean r0 = r0.LIZLLL()
                                                        java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                                                    L73:
                                                        java.lang.String r0 = "click"
                                                        r3.reportAnchorV4ShareClick(r4, r0, r2, r1)
                                                        return
                                                    L79:
                                                        r1 = 0
                                                        goto L73
                                                    */
                                                    throw new UnsupportedOperationException("Method not decompiled: X.C332330Ctg.logWithEventParams(android.os.Bundle):void");
                                                }
                                            });
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, 31), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsComponent$handleShareWithMeta$2
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                                        return Unit.INSTANCE;
                                    }
                                }, 31))) != null) {
                                    DisposableScopeKt.addTo(disposableSubscribe, this.j);
                                }
                                z2 = true;
                            } else {
                                z2 = true;
                                new ShareComponent(this.a, view, shareMetaCopy, "top", this.j, this.f1475m, 64).LIZ();
                            }
                            LIZIZ(z2, false);
                            break;
                        }
                        break;
                }
            }
        }
    }

    public C332240CtX(AnchorV4VM anchorV4VM, ViewGroup viewGroup, TagsScrollBoxComponentView tagsScrollBoxComponentView, TagsScrollBoxComponentView tagsScrollBoxComponentView2, ViewGroup viewGroup2, TagsScrollBoxComponentView tagsScrollBoxComponentView3, AnchorV4SearchEditView anchorV4SearchEditView, TextView textView, ViewGroup viewGroup3, IDisposableScope disposableScope, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.a = anchorV4VM;
        this.b = viewGroup;
        this.c = tagsScrollBoxComponentView;
        this.d = tagsScrollBoxComponentView2;
        this.e = viewGroup2;
        this.f = tagsScrollBoxComponentView3;
        this.g = anchorV4SearchEditView;
        this.h = textView;
        this.i = viewGroup3;
        this.j = disposableScope;
        this.k = lifecycle;
        anchorV4VM.um1(this);
    }
}
