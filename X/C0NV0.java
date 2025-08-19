package X;

import Y.ACListenerS27S0200000_14;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.view.ECShopLabelTextView;
import com.bytedance.android.shopping.store.home.datasource.ECShopDataStorageForRemote;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.repository.vo.ShopRemoteStruct;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0NV0, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NV0 extends QFragmentPresenter {
    public final ViewGroup a;
    public final Lazy b;
    public final C1886380z4z c;
    public SimpleDraweeView d;
    public ECShopLabelTextView e;
    public ECShopLabelTextView f;
    public ECShopLabelTextView g;
    public View h;
    public SimpleDraweeView i;
    public SimpleDraweeView j;
    public View k;
    public boolean l;

    public final ECShopHybridProductViewModel LLJJL() {
        return (ECShopHybridProductViewModel) this.b.getValue();
    }

    public final void LLJL(C0NV3 c0nv3) {
        if (Intrinsics.areEqual(c0nv3.LIZJ().get("coupon_range"), "products")) {
            LLJJL().fl1(c0nv3.LIZJ().get("product_tab_params"), null);
        } else {
            ECToast.INSTANCE.showToast(getQContext().context(), "优惠券全店可用", null);
            LLJJL().el1();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C0NV4 c0nv4;
        String str;
        ECUrlModel eCUrlModel;
        int i;
        C0NV8 c0nv8LJFF;
        C0NV8 c0nv8;
        this.i = (SimpleDraweeView) C0NMO.LIZ(getQuery().find(R.id.x89));
        this.d = (SimpleDraweeView) C0NMO.LIZ(getQuery().find(R.id.x9c));
        this.e = (ECShopLabelTextView) C0NMO.LIZ(getQuery().find(R.id.x9f));
        this.f = (ECShopLabelTextView) C0NMO.LIZ(getQuery().find(R.id.x9e));
        this.g = (ECShopLabelTextView) C0NMO.LIZ(getQuery().find(R.id.x8_));
        this.h = C0NMO.LIZ(getQuery().find(R.id.x8__res_0x7f0a9e06));
        this.j = (SimpleDraweeView) C0NMO.LIZ(getQuery().find(R.id.x8__res_0x7f0a9e09));
        this.k = C0NMO.LIZ(getQuery().find(R.id.x9a));
        ECUrlModel eCUrlModelLIZIZ = null;
        if (qModel instanceof C0NV4) {
            c0nv4 = (C0NV4) qModel;
        } else {
            c0nv4 = null;
        }
        int i2 = 8;
        if (c0nv4 != null) {
            SimpleDraweeView simpleDraweeView = this.d;
            if (simpleDraweeView != null) {
                ImageHelper.LIZIZ(simpleDraweeView, c0nv4.f, this.c, null, null, null, null);
            }
            ECShopLabelTextView eCShopLabelTextView = this.e;
            if (eCShopLabelTextView != null) {
                eCShopLabelTextView.LIZ(c0nv4.c, false);
            }
            ECShopLabelTextView eCShopLabelTextView2 = this.f;
            if (eCShopLabelTextView2 != null) {
                if (LLJJL().k.getValue() == LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE) {
                    c0nv8 = c0nv4.e;
                } else {
                    c0nv8 = c0nv4.d;
                }
                eCShopLabelTextView2.LIZ(c0nv8, true);
            }
            ECShopLabelTextView eCShopLabelTextView3 = this.g;
            if (eCShopLabelTextView3 != null) {
                C0NV3 c0nv3 = c0nv4.g;
                if (c0nv3 != null) {
                    c0nv8LJFF = c0nv3.LJFF();
                } else {
                    c0nv8LJFF = null;
                }
                eCShopLabelTextView3.LIZ(c0nv8LJFF, false);
            }
            View view = this.h;
            if (view != null) {
                C0NV3 c0nv32 = c0nv4.g;
                if (c0nv32 != null && c0nv32.LIZ() != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                view.setVisibility(i);
            }
            SimpleDraweeView simpleDraweeView2 = this.i;
            if (simpleDraweeView2 != null) {
                if (LLJJL().k.getValue() == LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE) {
                    eCUrlModel = c0nv4.b;
                } else {
                    eCUrlModel = c0nv4.a;
                }
                ImageHelper.LIZIZ(simpleDraweeView2, eCUrlModel, this.c, null, null, null, null);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS27S0200000_14(c0nv4, this, 11));
            SimpleDraweeView simpleDraweeView3 = this.j;
            if (simpleDraweeView3 != null) {
                C0NV3 c0nv33 = c0nv4.g;
                if (c0nv33 != null) {
                    eCUrlModelLIZIZ = c0nv33.LIZIZ();
                }
                ImageHelper.LIZIZ(simpleDraweeView3, eCUrlModelLIZIZ, this.c, null, null, null, null);
            }
            if (!this.l) {
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJJL = LLJJL();
                PageFinder pageFinderVia = PageFinder.via(getView());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                eCShopHybridProductViewModelLLJJL.doAnyEventActionWithBtm("a1.b6269.c2429.d73420", pageFinderVia, "show_ecom_component", c0nv4.h, TuplesKt.to("tab_name", "products"));
                this.l = true;
            }
            Map<String, String> map = c0nv4.i;
            if (map != null && (str = map.get("native_storage")) != null) {
                ShopRemoteStruct shopRemoteStruct = (ShopRemoteStruct) GsonProtectorUtils.fromJson(new Gson(), str, new TypeToken<ShopRemoteStruct>() { // from class: X.0NV5
                }.getType());
                Intrinsics.checkNotNull(shopRemoteStruct);
                String businessId = shopRemoteStruct.getBusinessId();
                if (businessId != null && !StringsKt__StringsKt.isBlank(businessId) && (shopRemoteStruct.getActionType() == 0 || shopRemoteStruct.getActionType() == 1 || shopRemoteStruct.getActionType() == 2 || shopRemoteStruct.getActionType() == 3)) {
                    ECShopDataStorageForRemote.LIZ.LIZJ(shopRemoteStruct.getActionType(), shopRemoteStruct.getSecShopId(), shopRemoteStruct.getUserId(), shopRemoteStruct.getBusinessId(), shopRemoteStruct.getData());
                    TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0NUz
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            this.a.LLJJL().f.updateSqlClientData();
                            this.a.LLJJL().il1();
                        }
                    });
                }
            }
            if (C0NV7.LIZJ) {
                SimpleDraweeView simpleDraweeView4 = this.d;
                if (simpleDraweeView4 != null) {
                    simpleDraweeView4.setVisibility(8);
                }
                if (LLJJL().k.getValue() != LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE) {
                    i2 = 10;
                }
                ECShopLabelTextView eCShopLabelTextView4 = this.e;
                if (eCShopLabelTextView4 != null) {
                    C0DU9.LJ(eCShopLabelTextView4, false, C357840Dtj.LIZIZ(Integer.valueOf(i2)), C357840Dtj.LIZIZ(9), 0, C357840Dtj.LIZIZ(9));
                    return;
                }
                return;
            }
            return;
        }
        getView().setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NV0(ViewGroup rootViewGroup, Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootViewGroup, "rootViewGroup");
        this.a = rootViewGroup;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 457));
        C1886380z4z.LJII.getClass();
        this.c = C612440NtP.LIZLLL("ec_shop_member_card_image");
    }
}
