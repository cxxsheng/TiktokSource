package com.bytedance.android.ec.window.base.shop;

import X.C06TT;
import X.C0NT8;
import X.C0NTD;
import X.C0NTH;
import X.C0NTK;
import X.C612650Ntk;
import Y.AObjectS152S0100000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.window.shop.search.presenter.WindowSearchResultOrderTypePresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public abstract class ECWindowSortBarBasePresenter extends QFragmentPresenter implements View.OnClickListener {
    public final Lazy a;
    public final Lazy b;
    public boolean c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ((WindowSearchResultOrderTypePresenter) this).f.LIZ.LLJL().e.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 1), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowSortBarBasePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 96));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 95));
    }

    public final void LLJJL(WindowLayoutTypes windowLayoutTypes) {
        View view = getQuery().find(R.id.i9b).view();
        WindowSearchResultOrderTypePresenter windowSearchResultOrderTypePresenter = (WindowSearchResultOrderTypePresenter) this;
        windowSearchResultOrderTypePresenter.f.getClass();
        if (windowLayoutTypes.getType() == WindowLayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.getType()) {
            windowSearchResultOrderTypePresenter.f.getClass();
            view.setBackgroundResource(R.drawable.__res_0x7f081b98);
        } else {
            windowSearchResultOrderTypePresenter.f.getClass();
            view.setBackgroundResource(R.drawable.__res_0x7f081b96);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer numValueOf;
        ViewEventTracker.onViewClick(view);
        String str = null;
        if (view == null || (numValueOf = Integer.valueOf(view.getId())) == null || numValueOf.intValue() != R.id.i9b || C06TT.LIZ(R.id.i9b)) {
            return;
        }
        WindowSearchResultOrderTypePresenter windowSearchResultOrderTypePresenter = (WindowSearchResultOrderTypePresenter) this;
        windowSearchResultOrderTypePresenter.f.LIZ.LLJL().u = true;
        C0NTH c0nth = windowSearchResultOrderTypePresenter.h;
        C0NT8 c0nt8LLJL = c0nth.LIZ.LLJL();
        Pair<String, String>[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("author_id", c0nth.LIZ.LLJL().Yk1().getStoreAccountParam().getUserId());
        pairArr[1] = TuplesKt.to("store_type", "shop");
        String shopId = c0nth.LIZ.LLJL().Yk1().getShopId();
        if (shopId == null) {
            shopId = "";
        }
        pairArr[2] = TuplesKt.to("shop_id", shopId);
        pairArr[3] = TuplesKt.to("follow_status", String.valueOf(c0nth.LIZ.LLJL().Yk1().getFollowStatus()));
        pairArr[4] = TuplesKt.to("entrance_location", c0nth.LIZ.LLJL().Yk1().getEntranceLocation());
        pairArr[5] = TuplesKt.to("store_source_page", c0nth.LIZ.LLJL().Yk1().getStoreSourcePage());
        pairArr[6] = TuplesKt.to("store_source_method", c0nth.LIZ.LLJL().Yk1().getStoreSourceMethod());
        pairArr[7] = TuplesKt.to("store_group_type", c0nth.LIZ.LLJL().Yk1().getStoreGroupType());
        WindowLayoutTypes value = c0nth.LIZ.LLJL().s.getValue();
        if (value != null) {
            int i = C0NTD.LIZ[value.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    str = "double_product";
                }
            } else {
                str = "single_product";
            }
        }
        pairArr[8] = TuplesKt.to("switch_type", str);
        pairArr[9] = TuplesKt.to("tab_name", "search_result");
        c0nt8LLJL.doEventAction("store_product_form_switch_click", pairArr);
        WindowLayoutTypes value2 = windowSearchResultOrderTypePresenter.f.LIZ.LLJL().s.getValue();
        WindowLayoutTypes layoutType = WindowLayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
        if (value2 == layoutType) {
            layoutType = WindowLayoutTypes.RECYCLER_VIEW_ITEM_SINGLE;
        }
        LLJJL(layoutType);
        C0NTK c0ntk = windowSearchResultOrderTypePresenter.f;
        c0ntk.getClass();
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        C612650Ntk<WindowLayoutTypes> c612650Ntk = c0ntk.LIZ.LLJL().s;
        if (c612650Ntk.getValue() != layoutType) {
            c612650Ntk.setValue(layoutType);
        }
        windowSearchResultOrderTypePresenter.f.getClass();
        TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0NTG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventBusWrapper.post(new Object() { // from class: X.01Gi
                    public final int LIZ = 1;

                    public final Object[] LIZ() {
                        return new Object[]{Integer.valueOf(this.LIZ)};
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (obj instanceof C347301Gi) {
                            return CheckNpe.checkEqual(((C347301Gi) obj).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("WindowImagePlayEvent:%s", LIZ());
                    }
                });
            }
        });
    }
}
