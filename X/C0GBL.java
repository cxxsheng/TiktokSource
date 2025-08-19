package X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.profile.experiment.OrderCenterSideBarSubtitleSettings;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GBL, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GBL extends C852090XOa {
    public final C849860XFl q;
    public boolean r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public C0GB0 f1564t;
    public String u;

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJL() {
        super.LJJIJL();
        C0GB0 c0gb0 = this.f1564t;
        if (c0gb0 != null) {
            c0gb0.c = false;
            c0gb0.b = false;
            c0gb0.d = false;
            c0gb0.e = "";
            c0gb0.f = null;
            c0gb0.g = null;
        }
        this.u = "";
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        Boolean bool;
        Object obj = this.a.LJ.get("need_login");
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null && !bool.booleanValue()) {
            return true;
        }
        return AccountProxyService.userService().isLogin();
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        MutableLiveData<C415540GAz> mutableLiveData;
        super.LJJIL();
        if (OrderCenterSideBarSubtitleSettings.LIZ()) {
            FragmentActivity activity = this.a.LIZ.getActivity();
            if (activity != null) {
                this.f1564t = (C0GB0) ViewModelProviders.of(activity).get(C0GB0.class);
            }
            C0GB0 c0gb0 = this.f1564t;
            if (c0gb0 != null && (mutableLiveData = c0gb0.a) != null) {
                mutableLiveData.observe(this, new C03E9(new ALambdaS893S0100000_9(this, 281)));
            }
        }
    }

    @Override // X.C852090XOa
    public final Map<String, String> LJJJJL() {
        String strCurrentShowTab;
        String str;
        Pair[] pairArr = new Pair[2];
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "homepage_home";
        }
        pairArr[0] = TuplesKt.to("show_page", strCurrentShowTab);
        if (this.r) {
            str = "guide";
        } else {
            str = "navigation";
        }
        pairArr[1] = TuplesKt.to("enter_method", str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (StringExtKt.isNotNullOrEmpty(this.s)) {
            mapMutableMapOf.put("guide_type", this.s);
        }
        return mapMutableMapOf;
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        Bundle routeParams;
        Intent intent;
        Uri data;
        FragmentActivity activity;
        Intent intent2;
        C0GB0 c0gb0;
        super.LJJIIZ();
        if (OrderCenterSideBarSubtitleSettings.LIZ() && (c0gb0 = this.f1564t) != null) {
            if (c0gb0.b) {
                PandaLog.LIZLLL("OrderCenterSideBarViewModel", "already request subtitle info");
            } else {
                PandaNetworkKt.LIZ(new C411430Fxy("profile_order_center_subtitle"), PandaNetApi.OrderCenterSubtitle, new ALambdaS893S0100000_9(c0gb0, 282));
            }
        }
        this.r = false;
        String str = "";
        this.s = "";
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        InterfaceC1146810fq8 homeRouteAbility = ezHomePage.getHomeRouteAbility();
        if (homeRouteAbility != null && (routeParams = homeRouteAbility.getRouteParams()) != null && Intrinsics.areEqual(routeParams.getString("business_id"), "order_center")) {
            final String string = routeParams.getString("bubble_text");
            String string2 = routeParams.getString("guide_type");
            if (string2 != null) {
                str = string2;
            }
            this.s = str;
            InterfaceC1146810fq8 homeRouteAbility2 = ezHomePage.getHomeRouteAbility();
            if (homeRouteAbility2 != null) {
                homeRouteAbility2.yk0();
            }
            FragmentActivity activity2 = this.q.LIZ.getActivity();
            if (activity2 != null && (intent = activity2.getIntent()) != null && (data = intent.getData()) != null && Intrinsics.areEqual(data.getQueryParameter("tabid"), "homepage_left_sidebar") && Intrinsics.areEqual(data.getQueryParameter("business_id"), "order_center") && (activity = this.q.LIZ.getActivity()) != null && (intent2 = activity.getIntent()) != null) {
                intent2.setData(null);
            }
            InterfaceC1146810fq8 homeRouteAbility3 = ezHomePage.getHomeRouteAbility();
            if (homeRouteAbility3 != null) {
                homeRouteAbility3.yk0();
            }
            if (string != null && string.length() != 0) {
                this.r = true;
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0WaW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = this.a.LJJIII();
                        if (interfaceC829820Wa9LJJIII != null) {
                            interfaceC829820Wa9LJJIII.LJJIJLIJ(this.a.a.LIZJ, string, new IHomePageBubbleListener() { // from class: X.0WaX
                                @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
                                public final void onClick() {
                                }

                                @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
                                public final void onDismiss() {
                                }

                                @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
                                public final void onResult(int i) {
                                }
                            }, null);
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GBL(C849860XFl context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.q = context;
        this.s = "";
        this.u = "";
    }

    @Override // X.C852090XOa
    public final String LJJJJLL(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (OrderCenterSideBarSubtitleSettings.LIZ() && this.u.length() > 0 && StringExtKt.isNotNullOrEmpty(LJJJJZ())) {
            return super.LJJJJLL(this.u);
        }
        return super.LJJJJLL(schema);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005b  */
    @Override // X.C852090XOa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLL(X.InterfaceC828980WXd<X.C0XF7> r12, X.C0XF7 r13) {
        /*
            r11 = this;
            java.lang.String r0 = r11.LJJJJZ()
            boolean r1 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            boolean r0 = com.ss.android.ugc.aweme.profile.experiment.OrderCenterSideBarSubtitleSettings.LIZ()
            if (r0 == 0) goto L59
            if (r1 == 0) goto L5b
            X.0GB0 r1 = r11.f1564t
            if (r1 == 0) goto L68
            X.0G9s r5 = new X.0G9s
            java.lang.String r0 = "order_service_record"
            r5.<init>(r0)
            java.util.Map<java.lang.String, java.lang.Object> r7 = r5.LIZJ
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            java.lang.String r4 = "service_record_list"
            java.lang.String r3 = r1.e     // Catch: java.lang.Throwable -> L33
            java.lang.Integer r2 = r1.f     // Catch: java.lang.Throwable -> L33
            java.lang.Integer r1 = r1.g     // Catch: java.lang.Throwable -> L33
            r0 = 1
            org.json.JSONArray r0 = X.C0GB0.Yk1(r2, r1, r3, r0)     // Catch: java.lang.Throwable -> L33
            r6.put(r4, r0)     // Catch: java.lang.Throwable -> L33
            goto L46
        L33:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.pr.ord37.OrderCenterSideBarViewModel"
            java.lang.String r0 = "reportSubtitleClick"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "OrderCenter"
            java.lang.String r0 = "record report error"
            com.ss.android.ugc.aweme.profile.panda.utils.PandaLog.LIZJ(r1, r0, r4)
        L46:
            java.lang.String r0 = "order_service_record_reach"
            r7.put(r0, r6)
            com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi r1 = com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi.RecordEnterProfile
            r0 = 188(0xbc, float:2.63E-43)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r0
            com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt.LIZ(r5, r1, r0)
            goto L68
        L59:
            if (r1 != 0) goto L68
        L5b:
            X.0GB0 r1 = r11.f1564t
            if (r1 == 0) goto L68
            java.lang.String r0 = ""
            r1.e = r0
            r0 = 0
            r1.f = r0
            r1.g = r0
        L68:
            X.0GB0 r3 = r11.f1564t
            if (r3 == 0) goto Lab
            java.lang.String r4 = "order_center_entrance_click"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "tag_type"
            java.lang.Integer r0 = r3.f
            r2.appendParam(r1, r0)
            java.lang.String r1 = "biz_id"
            java.lang.Integer r0 = r3.g
            r2.appendParam(r1, r0)
            java.lang.String r1 = "order_id"
            java.lang.String r0 = r3.e
            r2.appendParam(r1, r0)
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto L93
            java.lang.String r1 = r0.currentShowTab()
            if (r1 != 0) goto L95
        L93:
            java.lang.String r1 = "homepage_home"
        L95:
            java.lang.String r0 = "show_page"
            r2.appendParam(r0, r1)
            java.util.Map r5 = r2.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterSideBarViewModel"
            java.lang.String r7 = "com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterSideBarViewModel"
            java.lang.String r8 = "mobOrderCenterClick"
            java.lang.String r9 = "()V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
        Lab:
            super.LJJJLL(r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0GBL.LJJJLL(X.0WXd, X.0XF7):void");
    }
}
