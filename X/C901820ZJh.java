package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchAddressService;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS36S1101000_26;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0ZJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901820ZJh extends SearchGridCommodityFragment implements JsEventSubscriber {
    public C0ZJU F5;
    public C1047503wU G5;
    public DuxPopover H5;
    public XReadableMap I5;
    public boolean J5;

    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
    public final int UW() {
        return R.drawable.__res_0x7f081b82;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
    public final String VW() {
        return "ecom_instant";
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/commodity/fragment/SearchInstantStoreFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchInstantStoreFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
    public final String getTabType() {
        return "ecom_instant";
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
    public final String hX() {
        return "search_instant_store";
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, X.InterfaceC1176160gbT
    public final String o2() {
        return "ecom_instant";
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
    public final Fragment qS() {
        return this;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        EventCenter.unregisterJsEventSubscriber("updateAddress", this);
        EventCenter.unregisterJsEventSubscriber("ecToastAddress", this);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
    public final void zX() {
        C1193130h2q.a.getClass();
        C1193130h2q.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
    public final void GX() {
        ViewGroup viewGroup = this.r;
        if (viewGroup != null) {
            viewGroup.setBackgroundResource(R.color.__res_0x7f061862);
        }
        View view = this.s;
        if (view != null) {
            C552300Leb.LIZLLL(view, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 192, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        View view2 = this.s;
        if (view2 != null) {
            view2.setBackgroundResource(R.drawable.__res_0x7f0840f5);
        }
        View view3 = this.s;
        if (view3 != null) {
            view3.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment
    public final int JV() {
        int i = 0;
        for (Object obj : WV()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Integer num = ((TabFeedModel) obj).feedType;
            if (num != null && num.intValue() == 23) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment
    public final void initAdapter() {
        super.initAdapter();
        RecyclerView mRecyclerView = getMRecyclerView();
        EcommerceService.LIZ.getClass();
        mRecyclerView.addItemDecoration(C895310Yxa.LIZ().createStaggeredGridDoubleColumnDecoration(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
    public final List<Integer> kX() {
        List<SearchAggregateCommodity> items;
        ArrayList arrayList = new ArrayList();
        C0ZJU c0zju = this.F5;
        if (c0zju != null && (items = c0zju.getItems()) != null) {
            int size = items.size();
            for (int i = 0; i < size; i++) {
                Integer resultType = items.get(i).getResultType();
                if (resultType != null && resultType.intValue() == 48) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment
    public final void preloadLynxCard() {
        boolean z;
        Context context = getContext();
        if (context != null) {
            C1193130h2q c1193130h2q = C1193130h2q.a;
            if (!this.t4 && !this.u4) {
                z = false;
            } else {
                z = true;
            }
            c1193130h2q.LIZLLL(173, context, z);
        }
        if (C01B0.LIZ()) {
            if (this.t4) {
                this.u4 = true;
                this.t4 = false;
                return;
            } else if (this.u4) {
                this.u4 = false;
                return;
            } else {
                this.t4 = false;
                return;
            }
        }
        this.t4 = false;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment
    public final void initPresenter() {
        FilterViewModel filterViewModelLIZIZ = C1187770guC.LIZIZ(this);
        this.J4 = filterViewModelLIZIZ;
        if (filterViewModelLIZIZ != null) {
            filterViewModelLIZIZ.C = true;
        }
        this.u = new C1181900gkj() { // from class: X.0gkk
            @Override // X.C0Z55, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                super.onSuccess();
            }
        };
        C0ZJU c0zju = new C0ZJU();
        c0zju.q = "ecom_instant_tab";
        c0zju.f2661m = this.I4;
        c0zju.n = this.J4;
        c0zju.o = this;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            c0zju.LJJJIL(activity);
        }
        this.F5 = c0zju;
        C0Z55<?> c0z55PV = PV();
        Intrinsics.checkNotNull(c0z55PV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityPresenter");
        c0z55PV.bindModel(this.F5);
        PV().b = this;
        PV().LJJ(this);
        PV().LJJLIIIJILLIZJL(this);
        IX();
    }

    public final void XX() {
        String string;
        Integer numValueOf;
        String name;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        XReadableMap map;
        XReadableMap xReadableMap = this.I5;
        String string2 = null;
        if (xReadableMap != null) {
            string = xReadableMap.getString("id");
        } else {
            string = null;
        }
        XReadableMap xReadableMap2 = this.I5;
        if (xReadableMap2 != null) {
            numValueOf = Integer.valueOf(xReadableMap2.getInt("address_type"));
        } else {
            numValueOf = null;
        }
        XReadableMap xReadableMap3 = this.I5;
        if (xReadableMap3 != null) {
            name = xReadableMap3.getString("detail");
        } else {
            name = null;
        }
        XReadableMap xReadableMap4 = this.I5;
        if (xReadableMap4 != null && (map = xReadableMap4.getMap("poi_info")) != null) {
            string2 = map.getString("poi_name");
        }
        if (string2 != null && string2.length() != 0) {
            name = string2;
        }
        if (string != null && numValueOf != null && name != null && name.length() != 0) {
            if (this.F5 != null) {
                ECSearchAddressService.INSTANCE.showAddressDialog("a1128.b97426.c0.d0");
            }
            int iIntValue = numValueOf.intValue();
            Intrinsics.checkNotNullParameter(name, "name");
            ViewGroup viewGroup = this.r;
            if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.l0z)) != null) {
                this.H5 = C2210708ec.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, getActivity(), name, new ALambdaS36S1101000_26(this, string, iIntValue, 0));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        DuxPopover duxPopover;
        super.setUserVisibleHint(z);
        if (!z && (duxPopover = this.H5) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        EventCenter.registerJsEventSubscriber("updateAddress", this);
        EventCenter.registerJsEventSubscriber("ecToastAddress", this);
        C1162650gFg.LIZ(getActivity()).a.observe(this, new C509740Js9(new ALambdaS907S0100000_23(this, 359)));
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        XReadableMap params;
        String string;
        XReadableArray array;
        XDynamic xDynamic;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        String eventName = jsEvent.getEventName();
        Integer numValueOf = null;
        xReadableMapAsMap = null;
        XReadableMap xReadableMapAsMap = null;
        if (Intrinsics.areEqual(eventName, "ecToastAddress")) {
            XReadableMap params2 = jsEvent.getParams();
            if (params2 != null && Intrinsics.areEqual("a1128.b97426.c0.d0", params2.getString("btm")) && (array = params2.getArray("address_list")) != null && array.size() > 0) {
                XReadableMap xReadableMapAsMap2 = array.get(0).asMap();
                if (xReadableMapAsMap2 != null && (xDynamic = xReadableMapAsMap2.get("address")) != null) {
                    xReadableMapAsMap = xDynamic.asMap();
                }
                this.I5 = xReadableMapAsMap;
                if (this.L0) {
                    this.J5 = true;
                    return;
                } else {
                    this.J5 = false;
                    XX();
                    return;
                }
            }
            return;
        }
        if (!Intrinsics.areEqual(eventName, "updateAddress") || (params = jsEvent.getParams()) == null) {
            return;
        }
        String string2 = params.getString("action");
        XReadableMap map = params.getMap("data");
        if (map != null) {
            string = map.getString("id");
            numValueOf = Integer.valueOf(map.getInt("address_type"));
        } else {
            string = null;
        }
        if (params.getInt("source_type") == 1) {
            return;
        }
        if (!TextUtils.equals(string2, "select") && !TextUtils.equals(string2, "update")) {
            return;
        }
        C0ZJU c0zju = this.F5;
        if (c0zju != null) {
            c0zju.LJJJJJ(numValueOf, string, false);
        }
        this.h = "by_change_address";
        rW(0);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment, com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment, X.C0XH9
    public final void onRefreshResult(List<SearchAggregateCommodity> list, boolean z) {
        Integer resultType;
        Integer resultType2;
        int childCount;
        FrameLayout frameLayout;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(list, "list");
        C1047503wU c1047503wU = this.G5;
        if (c1047503wU != null) {
            ViewExtensionsKt.makeGone(c1047503wU);
        }
        C1047503wU c1047503wU2 = this.G5;
        ViewParent parent = null;
        if (c1047503wU2 != null) {
            ViewParent parent2 = c1047503wU2.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.G5);
            }
        }
        if (this.J5) {
            this.J5 = false;
            XX();
        }
        super.onRefreshResult(list, z);
        if (list.size() == 2 && (resultType = list.get(0).getResultType()) != null && resultType.intValue() == 9999 && (resultType2 = list.get(1).getResultType()) != null && resultType2.intValue() == 48) {
            C1047503wU c1047503wU3 = this.G5;
            if (c1047503wU3 == null) {
                Context context = getContext();
                if (context != null) {
                    this.G5 = new C1047503wU(context);
                }
            } else {
                ViewExtensionsKt.LJIIIIZZ(c1047503wU3);
            }
            C1047503wU c1047503wU4 = this.G5;
            if (c1047503wU4 != null && c1047503wU4.getParent() != null) {
                C1047503wU c1047503wU5 = this.G5;
                if (c1047503wU5 != null) {
                    parent = c1047503wU5.getParent();
                }
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.G5);
                }
            }
            if (this.g2 != null && r0.getChildCount() - 1 >= 0 && (frameLayout = this.g2) != null) {
                frameLayout.addView(this.G5, childCount, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }
}
