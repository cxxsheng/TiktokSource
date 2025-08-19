package X;

import Y.AObjectS123S0000000_30;
import Y.AObjectS134S0000000_43;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0of9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485960of9 extends BaseStatelessMethod<JSONObject, Object> {
    public final DataCenter a;

    public C1485960of9(DataCenter dataCenter) {
        this.a = dataCenter;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0ogS] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject jSONObject, CallContext callContext) {
        final Context context = callContext.getContext();
        final DataCenter dataCenter = this.a;
        final String strOptString = jSONObject.optString("live_list_channel");
        new View.OnClickListener(context, dataCenter, strOptString) { // from class: X.0ogS
            public final Context a;
            public final DataCenter b;
            public final String c;

            public final void LIZIZ() {
                AObjectS134S0000000_43 aObjectS134S0000000_43 = new AObjectS134S0000000_43(192);
                C1148580fsz c1148580fsz = new C1148580fsz();
                aObjectS134S0000000_43.invoke(c1148580fsz);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_sale_rank_product_entrance_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin() && (this.a instanceof FragmentActivity)) {
                        ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).i1(this.a, new AObjectS123S0000000_30(7));
                        return;
                    }
                    if (C1673506aA.LJFF().LJIJJLI(ToolbarButton.COMMERCE)) {
                        InterfaceC1486780ogT interfaceC1486780ogT = (InterfaceC1486780ogT) C1486680ogJ.LIZ(InterfaceC1486780ogT.class);
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("entry_name", this.c);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ra.j.lis2.ope84", "opcar1", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        ((InterfaceC1639870sfO) C1486680ogJ.LIZ(InterfaceC1639870sfO.class)).Ak0(interfaceC1486780ogT.showLivePromotionListFragment(this.a, jSONObject2));
                    } else {
                        ToastUtil.centerToast("当前直播间已停止分享商品");
                    }
                    DataCenter dataCenter2 = this.b;
                    dataCenter2.getClass();
                    dataCenter2.lambda$put$1("cmd_dismiss_dialog_end", new Object());
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1486770ogS.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1486770ogS viewOnClickListenerC1486770ogS, View view) {
                String simpleName;
                viewOnClickListenerC1486770ogS.LIZIZ();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1486770ogS.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ra.j.lis2.ope84", "com_bytedance_android_livesdk_rank_jsbridge_listener_OpenCartClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                this.c = "sale_rank_bottom_entrance";
                this.a = context;
                this.b = dataCenter;
                if (!TextUtils.isEmpty(strOptString)) {
                    this.c = strOptString;
                }
            }
        }.LIZIZ();
        return null;
    }
}
