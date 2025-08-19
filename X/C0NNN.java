package X;

import Y.AObjectS152S0100000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ECUrlBuilder;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NNN, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NNN extends QFragmentPresenter implements View.OnClickListener {
    public ShopAggregatePageProductViewModel a;
    public String b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJJL(this, view);
        } else {
            OperateMonitor.onClick(view, C0NNN.class.getName());
            LLJJL(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel = (ShopAggregatePageProductViewModel) getQContext().vmOfFragment(ShopAggregatePageProductViewModel.class);
        this.a = shopAggregatePageProductViewModel;
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel2 = null;
        if (shopAggregatePageProductViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopAggregatePageProductViewModel = null;
        }
        LLJL(shopAggregatePageProductViewModel.e.getValue());
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel3 = this.a;
        if (shopAggregatePageProductViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopAggregatePageProductViewModel3 = null;
        }
        if (shopAggregatePageProductViewModel3.e.getValue() == LoadStatus.LoadMoreEnd) {
            ShopAggregatePageProductViewModel shopAggregatePageProductViewModel4 = this.a;
            if (shopAggregatePageProductViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopAggregatePageProductViewModel4 = null;
            }
            if (shopAggregatePageProductViewModel4.n) {
                ShopAggregatePageProductViewModel shopAggregatePageProductViewModel5 = this.a;
                if (shopAggregatePageProductViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    shopAggregatePageProductViewModel5 = null;
                }
                if (!shopAggregatePageProductViewModel5.o) {
                    ShopAggregatePageProductViewModel shopAggregatePageProductViewModel6 = this.a;
                    if (shopAggregatePageProductViewModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        shopAggregatePageProductViewModel6 = null;
                    }
                    Pair<String, String>[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("entrance_location", "store_page_bottom");
                    pairArr[1] = TuplesKt.to("enter_from", "store_page_bottom");
                    ShopAggregatePageProductViewModel shopAggregatePageProductViewModel7 = this.a;
                    if (shopAggregatePageProductViewModel7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        shopAggregatePageProductViewModel7 = null;
                    }
                    pairArr[2] = TuplesKt.to("author_id", shopAggregatePageProductViewModel7.Zk1().getStoreAccountParam().getUserId());
                    pairArr[3] = TuplesKt.to("store_type", "window");
                    shopAggregatePageProductViewModel6.doEventAction("show_store_entrance", pairArr);
                    ShopAggregatePageProductViewModel shopAggregatePageProductViewModel8 = this.a;
                    if (shopAggregatePageProductViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        shopAggregatePageProductViewModel8 = null;
                    }
                    shopAggregatePageProductViewModel8.o = true;
                    ShopAggregatePageProductViewModel shopAggregatePageProductViewModel9 = this.a;
                    if (shopAggregatePageProductViewModel9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        shopAggregatePageProductViewModel9 = null;
                    }
                    shopAggregatePageProductViewModel9.n = false;
                }
            }
        }
        ShopAggregatePageProductViewModel shopAggregatePageProductViewModel10 = this.a;
        if (shopAggregatePageProductViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            shopAggregatePageProductViewModel2 = shopAggregatePageProductViewModel10;
        }
        shopAggregatePageProductViewModel2.e.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 179));
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0284  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJL(com.bytedance.android.ec.store.shopping.paging.LoadStatus r15) {
        /*
            Method dump skipped, instructions count: 683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0NNN.LLJL(com.bytedance.android.ec.store.shopping.paging.LoadStatus):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NNN(Fragment fragment, RecyclerView recyclerView) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    public static void LLJJL(C0NNN c0nnn, View view) {
        Integer numValueOf;
        c0nnn.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null && numValueOf.intValue() == R.id.y8j) {
            String str = c0nnn.b;
            if (str != null) {
                ECUrlBuilder eCUrlBuilder = new ECUrlBuilder(str);
                eCUrlBuilder.addParam("enter_from", "store_page_bottom");
                eCUrlBuilder.addParam("entrance_location", "store_page_bottom");
                ShopAggregatePageProductViewModel shopAggregatePageProductViewModel = c0nnn.a;
                if (shopAggregatePageProductViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    shopAggregatePageProductViewModel = null;
                }
                eCUrlBuilder.addParam("pass_through_api", (String) shopAggregatePageProductViewModel.Zk1().getPassThroughParam("pass_through_api"));
                String strBuild = eCUrlBuilder.build();
                ECRouterService eCRouterService = ECRouterService.INSTANCE;
                QContext qContext = c0nnn.getQContext();
                FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
                if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                    fragmentActivityFindFragmentActivity = qContext.activity();
                }
                eCRouterService.openSchema(fragmentActivityFindFragmentActivity, strBuild);
            }
            ShopAggregatePageProductViewModel shopAggregatePageProductViewModel2 = c0nnn.a;
            if (shopAggregatePageProductViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopAggregatePageProductViewModel2 = null;
            }
            Pair<String, String>[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("entrance_location", "store_page_bottom");
            pairArr[1] = TuplesKt.to("enter_from", "store_page_bottom");
            ShopAggregatePageProductViewModel shopAggregatePageProductViewModel3 = c0nnn.a;
            if (shopAggregatePageProductViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                shopAggregatePageProductViewModel3 = null;
            }
            pairArr[2] = TuplesKt.to("author_id", shopAggregatePageProductViewModel3.Zk1().getStoreAccountParam().getUserId());
            pairArr[3] = TuplesKt.to("store_type", "window");
            shopAggregatePageProductViewModel2.doEventAction("click_store_entrance", pairArr);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0nnn.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ShopAggregateProductFooterItemPresenter", "com_bytedance_android_shopping_store_home_presenter_ShopAggregateProductFooterItemPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
