package X;

import Y.AObjectS159S0100000_21;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.discover.absettings.OptimizePullRefreshExperiment;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.SearchRefreshMobEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.helper.SearchRefreshHintHelper;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Z8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899100Z8v extends BaseModule implements C0ZCK {
    public C0Z91 d;
    public SearchRefreshHintHelper e;
    public Function0<Unit> f;

    @Override // X.C0ZCK
    public final C0Z91 O() {
        return this.d;
    }

    @Override // X.C0ZCK
    public final void A0() {
        SearchRefreshHintHelper searchRefreshHintHelper = this.e;
        if (searchRefreshHintHelper != null) {
            searchRefreshHintHelper.LIZIZ();
        }
    }

    @Override // X.C0ZCK
    public final void LLJJIJI() {
        C0Z91 c0z91 = this.d;
        if (c0z91 != null) {
            c0z91.setRefreshing(false);
        }
    }

    @Override // X.C0ZCK
    public final Boolean X() {
        SearchRefreshHintHelper searchRefreshHintHelper = this.e;
        if (searchRefreshHintHelper != null) {
            return Boolean.valueOf(searchRefreshHintHelper.LIZLLL);
        }
        return null;
    }

    public C899100Z8v(C747002p7 c747002p7) {
    }

    @Override // X.C0ZCK
    public final void LLIIJLIL(Function0<Unit> function0) {
        this.f = function0;
    }

    @Override // X.C0ZCK
    public final void LLLZI(GlobalDoodleConfig globalDoodleConfig) {
        Boolean bool;
        if (globalDoodleConfig != null && (bool = globalDoodleConfig.refreshHasNewContent) != null) {
            boolean zBooleanValue = bool.booleanValue();
            SearchRefreshHintHelper searchRefreshHintHelper = this.e;
            if (searchRefreshHintHelper != null) {
                SearchRefreshHintHelper.LIZ(searchRefreshHintHelper, Boolean.valueOf(zBooleanValue));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        if (!C012C.LIZ) {
            return;
        }
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z12) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z12)) {
            next = null;
        }
        C0Z12 c0z12 = (C0Z12) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0Z4H) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        boolean z = next2 instanceof C0Z4H;
        C0Z91 c0z91 = this.d;
        if (c0z91 != null) {
            c0z91.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0Z8x
                @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    C899100Z8v c899100Z8v = this.a;
                    Function0<Unit> function0 = c899100Z8v.f;
                    if (function0 == null) {
                        c899100Z8v.LLLLLILLIL(null);
                    } else {
                        function0.invoke();
                    }
                }
            });
        }
        if (c0z12 != null) {
            c0z12.LJLLILLLL(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 396));
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0Z8w] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        LinearLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        if (!C012C.LIZ) {
            return;
        }
        this.d = new C0Z91(moduleContext.LIZ);
        if (OptimizePullRefreshExperiment.LIZ()) {
            I0(null, null, null, true);
        } else {
            C0Z91 c0z91 = this.d;
            if (c0z91 != null) {
                c0z91.setEnabled(false);
            }
        }
        DmtTextView dmtTextView = new DmtTextView(moduleContext.LIZ, null, R.style.__res_0x7f120602);
        C0Z91 c0z912 = this.d;
        if (c0z912 != null) {
            c0z912.W.addView(dmtTextView, new ViewGroup.LayoutParams(-2, -2));
        }
        dmtTextView.setVisibility(8);
        ViewGroup.LayoutParams layoutParams2 = dmtTextView.getLayoutParams();
        if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams.topMargin = iRoundToInt;
            layoutParams.bottomMargin = iRoundToInt;
            layoutParams.gravity = 1;
        }
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        dmtTextView.setPadding(iRoundToInt2, iRoundToInt3, iRoundToInt2, iRoundToInt3);
        dmtTextView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(moduleContext.LIZ, R.color.BGInput));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(moduleContext.LIZ, R.color.TextPrimary));
        SearchRefreshHintHelper searchRefreshHintHelper = new SearchRefreshHintHelper(moduleContext.LIZJ, dmtTextView);
        C0ZIJ.LIZIZ(moduleContext.LIZJ);
        this.e = searchRefreshHintHelper;
        FragmentActivity activity = moduleContext.LIZJ;
        ?? r2 = new InterfaceC899130Z8y() { // from class: X.0Z8w
            @Override // X.InterfaceC899130Z8y
            public final void LIZ() {
                C899100Z8v c899100Z8v = this.LIZ;
                C0Z91 c0z913 = c899100Z8v.d;
                if (c0z913 != null) {
                    c899100Z8v.I0(null, null, null, c0z913.isEnabled());
                }
            }
        };
        C0Z91 c0z913 = this.d;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C1170560gSR.LIZIZ(activity)) {
            new C0Z93(activity, r2, c0z913);
        }
    }

    @Override // X.C0ZCK
    public final void LLLLLILLIL(String str) {
        C0Z12 c0z12;
        InterfaceC887880Ylb interfaceC887880Ylb;
        Fragment fragment;
        C898510Z6o c898510Z6oH;
        JsonObject businessConfigJson;
        JsonElement jsonElement;
        SearchResultParam searchResultParam;
        SearchResultParam searchResultParam2;
        C874120YAt c874120YAt;
        Object next;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        C874120YAt c874120YAt2;
        Object next2;
        C874120YAt c874120YAt3;
        Object next3;
        C0ZHL c0zhlB0 = B0();
        Fragment fragment2 = null;
        if (c0zhlB0 != null && (c874120YAt3 = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt3.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next3 = it.next();
                    if (next3 instanceof C0Z12) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            if (!(next3 instanceof C0Z12)) {
                next3 = null;
            }
            c0z12 = (C0Z12) next3;
        } else {
            c0z12 = null;
        }
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null && (c874120YAt2 = c0zhlB02.LIZLLL) != null) {
            Iterator<T> it2 = c874120YAt2.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (next2 instanceof InterfaceC887880Ylb) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof InterfaceC887880Ylb)) {
                next2 = null;
            }
            interfaceC887880Ylb = (InterfaceC887880Ylb) next2;
        } else {
            interfaceC887880Ylb = null;
        }
        SearchRefreshHintHelper searchRefreshHintHelper = this.e;
        if (searchRefreshHintHelper != null) {
            searchRefreshHintHelper.LIZIZ();
        }
        if (OptimizePullRefreshExperiment.LIZ()) {
            SearchRefreshMobEvent searchRefreshMobEvent = new SearchRefreshMobEvent();
            searchRefreshMobEvent.LJJI("method", "doPullRefresh");
            searchRefreshMobEvent.post();
        }
        C0ZHL c0zhlB03 = B0();
        int asInt = 0;
        if (c0zhlB03 != null && (c874120YAt = c0zhlB03.LIZLLL) != null) {
            Iterator<T> it3 = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys0 != null && (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ()) != null) {
                interfaceC884120YfXLJJLIIIJJIZ.scrollToPositionWithOffset(0, 0);
            }
        }
        C0ZHL c0zhlB04 = B0();
        if (c0zhlB04 != null) {
            fragment = c0zhlB04.LIZIZ;
        } else {
            fragment = null;
        }
        C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
        if (c0z14LIZ != null && (searchResultParam2 = c0z14LIZ.a) != null) {
            searchResultParam2.setSearchFrom("pull_fresh");
        }
        if (C888560Ymh.LIZ) {
            C0ZHL c0zhlB05 = B0();
            if (c0zhlB05 != null) {
                fragment2 = c0zhlB05.LIZIZ;
            }
            C0Z14 c0z14LIZ2 = C0YSH.LIZ(fragment2);
            if (c0z14LIZ2 != null && (searchResultParam = c0z14LIZ2.a) != null) {
                searchResultParam.setEnterMethod("pull_fresh");
            }
        }
        C1182980gmT.LIZ.getClass();
        C1182980gmT.LJIIJJI(21, null, null, 0L);
        if (c0z12 != null) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("search_source", "pull_fresh");
            map.put("is_pull_refresh", 1);
            if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && (businessConfigJson = c898510Z6oH.getBusinessConfigJson()) != null && (jsonElement = businessConfigJson.get("is_challenge_page")) != null) {
                asInt = jsonElement.getAsInt();
            }
            map.put("is_challenge_page", Integer.valueOf(asInt));
            C1172030gUo c1172030gUo = new C1172030gUo(SearchRequestTrigger.PULL_REFRESH);
            c1172030gUo.LJII = NewRequestType.PULL_REFRESH;
            ResponseType responseType = ResponseType.COMMON;
            Intrinsics.checkNotNullParameter(responseType, "responseType");
            c1172030gUo.LJIIIZ = responseType;
            c1172030gUo.LJ("pull_fresh");
            c1172030gUo.LJIILIIL = str;
            c0z12.c(map, c1172030gUo.LIZIZ());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I0(X.C898510Z6o r6, java.util.Map<java.lang.String, ? extends java.lang.Object> r7, com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig r8, boolean r9) {
        /*
            r5 = this;
            X.0Z91 r3 = r5.d
            java.lang.String r1 = "1"
            r2 = 1
            if (r3 == 0) goto L15
            boolean r0 = X.C012C.LIZ
            if (r0 == 0) goto L11
            if (r8 == 0) goto L37
            int r0 = r8.disableDropDownRefresh
            if (r0 != r2) goto L37
        L11:
            r9 = 0
        L12:
            r3.setEnabled(r9)
        L15:
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.SearchRefreshMobEvent r4 = new com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.SearchRefreshMobEvent
            r4.<init>()
            java.lang.String r3 = "method"
            java.lang.String r0 = "setEnableDropDownRefresh"
            r4.LJJI(r3, r0)
            X.0Z91 r0 = r5.d
            if (r0 == 0) goto L34
            boolean r0 = r0.isEnabled()
            if (r0 != r2) goto L34
        L2b:
            java.lang.String r0 = "is_enable"
            r4.LJJI(r0, r1)
            r4.post()
            return
        L34:
            java.lang.String r1 = "0"
            goto L2b
        L37:
            if (r7 == 0) goto L54
            java.lang.String r0 = "is_filter_search"
            java.lang.Object r0 = r7.get(r0)
            if (r0 == 0) goto L54
            java.lang.String r0 = r0.toString()
        L45:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L11
            if (r6 == 0) goto L12
            boolean r0 = X.C898070Z4w.LJIIJ(r6)
            if (r0 != r2) goto L12
            goto L11
        L54:
            r0 = 0
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C899100Z8v.I0(X.0Z6o, java.util.Map, com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig, boolean):void");
    }
}
