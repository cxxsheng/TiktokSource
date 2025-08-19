package Y;

import X.C0VYC;
import X.C0VZ8;
import X.C0W6I;
import X.C0W6M;
import X.C0X1W;
import X.C1347880l4R;
import X.C1621630sBy;
import X.C19889412l7;
import X.C20234513zg;
import X.C20234613zh;
import X.C21164317lG;
import X.C808400Vgh;
import X.C808680Vh9;
import X.C814890VrA;
import X.C821320W3r;
import X.InterfaceC808780VhJ;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.service.PayMsg;
import com.bytedance.android.live.revlink.impl.pk.scopeservice.PkLynxInfoImpl;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RefreshTrigger;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.accountmanager.AccountManagerActivity;
import com.ss.android.ugc.aweme.account.business.login.authorize.AuthorizeActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.widget.MarqueeView;
import com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity;
import com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity;
import com.ss.android.ugc.vcd.Vcd;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class AObjectS310S0100000_19 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            default:
                return null;
        }
    }

    public AObjectS310S0100000_19(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$24(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        ((C821320W3r) obj).LIZLLL = ((C0W6I) aObjectS310S0100000_19.l0).a;
        return null;
    }

    public static final Object invoke$0(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        C0VZ8 c0vz8 = (C0VZ8) aObjectS310S0100000_19.l0;
        Boolean bool = (Boolean) obj;
        c0vz8.getClass();
        C0VYC.LIZLLL("TokenFactory", "triggerTicketInitNew -- ticket init finish");
        c0vz8.x = bool;
        c0vz8.LIZLLL(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        AccountManagerActivity accountManagerActivity = (AccountManagerActivity) aObjectS310S0100000_19.l0;
        CallScope callScope = (CallScope) obj;
        accountManagerActivity.getClass();
        callScope.on(1, new ARunnableS355S0100000_19(accountManagerActivity, 1));
        return callScope.onDefault(new ARunnableS151S0000000_19(0));
    }

    public static final Object invoke$12(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        C20234513zg c20234513zg = (C20234513zg) aObjectS310S0100000_19.l0;
        CallScope callScope = (CallScope) obj;
        c20234513zg.getClass();
        callScope.on(3, new ARunnableS355S0100000_19(c20234513zg, 15));
        return callScope.onDefault(new ARunnableS355S0100000_19(c20234513zg, 16));
    }

    public static final Object invoke$13(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        InterfaceC808780VhJ interfaceC808780VhJ = (InterfaceC808780VhJ) aObjectS310S0100000_19.l0;
        if (((C808680Vh9) obj).LIZIZ) {
            interfaceC808780VhJ.LIZ();
            return null;
        }
        interfaceC808780VhJ.LIZIZ();
        return null;
    }

    public static final Object invoke$14(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        InterfaceC808780VhJ interfaceC808780VhJ = (InterfaceC808780VhJ) aObjectS310S0100000_19.l0;
        if (((C808680Vh9) obj).LIZ) {
            interfaceC808780VhJ.onAuthorized();
            return null;
        }
        interfaceC808780VhJ.LIZ();
        return null;
    }

    public static final Object invoke$15(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        InterfaceC808780VhJ interfaceC808780VhJ = (InterfaceC808780VhJ) aObjectS310S0100000_19.l0;
        if (((C808680Vh9) obj).LIZIZ) {
            interfaceC808780VhJ.LIZ();
            return null;
        }
        interfaceC808780VhJ.LIZIZ();
        return null;
    }

    public static final Object invoke$16(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        InterfaceC808780VhJ interfaceC808780VhJ = (InterfaceC808780VhJ) aObjectS310S0100000_19.l0;
        if (((C808680Vh9) obj).LIZ) {
            interfaceC808780VhJ.onAuthorized();
            return null;
        }
        interfaceC808780VhJ.LIZ();
        return null;
    }

    public static final Object invoke$18(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = (SettingAccountAndSafetyActivity) aObjectS310S0100000_19.l0;
        settingAccountAndSafetyActivity.getClass();
        if (((Boolean) obj).booleanValue()) {
            settingAccountAndSafetyActivity.v4(settingAccountAndSafetyActivity.f12303t, 0);
        }
        settingAccountAndSafetyActivity.n4(settingAccountAndSafetyActivity.T);
        return null;
    }

    public static final Object invoke$2(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        AccountManagerActivity accountManagerActivity = (AccountManagerActivity) aObjectS310S0100000_19.l0;
        CallScope callScope = (CallScope) obj;
        accountManagerActivity.getClass();
        callScope.on(1, new ARunnableS355S0100000_19(accountManagerActivity, 2));
        return callScope.onDefault(new ARunnableS355S0100000_19(accountManagerActivity, 3));
    }

    public static final Object invoke$22(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = (SettingAccountAndSafetyActivity) aObjectS310S0100000_19.l0;
        settingAccountAndSafetyActivity.getClass();
        int iIntValue = ((Integer) obj).intValue();
        settingAccountAndSafetyActivity.f12300J = iIntValue;
        CommonItemView commonItemView = settingAccountAndSafetyActivity.j;
        boolean z = true;
        if (iIntValue != 1) {
            z = false;
        }
        commonItemView.setChecked(z);
        return null;
    }

    public static final Object invoke$26(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) throws JSONException {
        PkLynxInfoImpl pkLynxInfoImpl = (PkLynxInfoImpl) aObjectS310S0100000_19.l0;
        pkLynxInfoImpl.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "remain_time");
        jSONObject.put("data", 0L);
        pkLynxInfoImpl.LJFF(jSONObject);
        return Unit.INSTANCE;
    }

    public static final Object invoke$27(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        int i;
        C821320W3r c821320W3r = (C821320W3r) obj;
        if (((C0W6M) aObjectS310S0100000_19.l0).a == 0) {
            i = 1;
        } else {
            i = 0;
        }
        c821320W3r.LIZLLL = i;
        return null;
    }

    public static final Object invoke$3(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            bundle = new Bundle();
        }
        Intent intent = new Intent();
        intent.putExtras(bundle);
        ((AuthorizeActivity) aObjectS310S0100000_19.l0).Y3(-1, intent);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            bundle = new Bundle();
        }
        Intent intent = new Intent();
        intent.putExtras(bundle);
        ((AuthorizeActivity) aObjectS310S0100000_19.l0).Y3(0, intent);
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        Function1 function1 = (Function1) aObjectS310S0100000_19.l0;
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new ARunnableS355S0100000_19(function1, 5));
        return callScope.onDefault(new ARunnableS355S0100000_19(function1, 7));
    }

    public static final Object invoke$6(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        Function1 function1 = (Function1) aObjectS310S0100000_19.l0;
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new ARunnableS355S0100000_19(function1, 6));
        return callScope.onDefault(new ARunnableS355S0100000_19(function1, 8));
    }

    public static final Object invoke$7(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        C19889412l7 c19889412l7 = (C19889412l7) aObjectS310S0100000_19.l0;
        CallScope callScope = (CallScope) obj;
        c19889412l7.getClass();
        callScope.on(5, new ARunnableS355S0100000_19(c19889412l7, 12));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$8(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        C19889412l7 c19889412l7 = (C19889412l7) aObjectS310S0100000_19.l0;
        CallScope callScope = (CallScope) obj;
        c19889412l7.getClass();
        callScope.on(5, new ARunnableS355S0100000_19(c19889412l7, 11));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$9(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        C19889412l7 c19889412l7 = (C19889412l7) aObjectS310S0100000_19.l0;
        CallScope callScope = (CallScope) obj;
        c19889412l7.getClass();
        callScope.on(5, new ARunnableS355S0100000_19(c19889412l7, 13));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$10(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        C808680Vh9 c808680Vh9 = (C808680Vh9) obj;
        if (c808680Vh9.LIZJ == 0) {
            if (c808680Vh9.LIZ) {
                Fragment fragment = ((C20234613zh) ((AObjectS191S0200000_19) aObjectS310S0100000_19.l0).l1).getFragment();
                if (fragment instanceof C20234513zg) {
                    C20234513zg c20234513zg = (C20234513zg) fragment;
                    c20234513zg.getClass();
                    c20234513zg.TV(false, RefreshTrigger.AFTER_VCD_AUTHORIZE);
                    return null;
                }
                return null;
            }
            if (c808680Vh9.LIZIZ) {
            }
            return null;
        }
        return null;
    }

    public static final Object invoke$17(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = (SettingAccountAndSafetyActivity) aObjectS310S0100000_19.l0;
        C808400Vgh c808400Vgh = (C808400Vgh) obj;
        C0X1W.LIZ(settingAccountAndSafetyActivity.R);
        if (c808400Vgh != null && c808400Vgh.LIZ() != null) {
            c808400Vgh.LIZ().LJII = "account_safety";
            Vcd.LIZ().LJII(settingAccountAndSafetyActivity, c808400Vgh.LIZ(), c808400Vgh, new AObjectS310S0100000_19(settingAccountAndSafetyActivity, 19));
            return null;
        }
        DmtToast.makeNeutralToast(settingAccountAndSafetyActivity, R.string.__res_0x7f115484).show();
        return null;
    }

    public static final Object invoke$19(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = (SettingAccountAndSafetyActivity) aObjectS310S0100000_19.l0;
        C808680Vh9 c808680Vh9 = (C808680Vh9) obj;
        settingAccountAndSafetyActivity.getClass();
        if (!c808680Vh9.LIZIZ) {
            if (c808680Vh9.LIZ) {
                settingAccountAndSafetyActivity.w4(AccountProxyService.userService().getCurUser());
                return null;
            }
            DmtToast.makeNeutralToast(settingAccountAndSafetyActivity, R.string.__res_0x7f115484).show();
            return null;
        }
        return null;
    }

    public static final Object invoke$20(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = (SettingAccountAndSafetyActivity) aObjectS310S0100000_19.l0;
        CallScope callScope = (CallScope) obj;
        settingAccountAndSafetyActivity.getClass();
        callScope.on(1, new ARunnableS151S0000000_19(2));
        callScope.on(7, new ARunnableS151S0000000_19(2));
        callScope.on(2, new ARunnableS151S0000000_19(2));
        callScope.on(4, new ARunnableS151S0000000_19(2));
        return callScope.onDefault(new ARunnableS355S0100000_19(settingAccountAndSafetyActivity, 22));
    }

    public static final Object invoke$21(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = (SettingAccountAndSafetyActivity) aObjectS310S0100000_19.l0;
        Integer num = (Integer) obj;
        settingAccountAndSafetyActivity.getClass();
        if (num.intValue() != -1) {
            boolean z = true;
            int i = 1;
            if (num.intValue() == 0) {
                if (!settingAccountAndSafetyActivity.N.loginHistoryLegacyEnabled()) {
                    i = 2;
                }
                settingAccountAndSafetyActivity.N.updateLoginHistoryState(settingAccountAndSafetyActivity, i, new AObjectS310S0100000_19(settingAccountAndSafetyActivity, 22));
                return null;
            }
            int iIntValue = num.intValue();
            settingAccountAndSafetyActivity.f12300J = iIntValue;
            CommonItemView commonItemView = settingAccountAndSafetyActivity.j;
            if (iIntValue != 1) {
                z = false;
            }
            commonItemView.setChecked(z);
            return null;
        }
        return null;
    }

    public static final Object invoke$11(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        C1347880l4R c1347880l4R = (C1347880l4R) aObjectS310S0100000_19.l0;
        c1347880l4R.getClass();
        if (((C814890VrA) obj).LIZIZ.isSmall()) {
            ((MarqueeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1347880l4R.c, R.id.rux)).setMaxWidth(c1347880l4R.c.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070304));
            c1347880l4R.b.LJJ(new AObjectS499S0100000_19(c1347880l4R, 9));
        } else {
            ((MarqueeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1347880l4R.c, R.id.rux)).setMaxWidth(c1347880l4R.a.uiManager.rootView().getWidth());
            IMExtKt.LJIILJJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1347880l4R.a.uiManager.rootView(), R.id._4le_res_0x7f0ac675), 0);
        }
        c1347880l4R.LJJJZ(c1347880l4R.f3252t);
        return null;
    }

    public static final Object invoke$23(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        String str;
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            SettingCommonProtocolActivity settingCommonProtocolActivity = (SettingCommonProtocolActivity) aObjectS310S0100000_19.l0;
            settingCommonProtocolActivity.M.setRightText(settingCommonProtocolActivity.getString(R.string.__res_0x7f117f06));
        } else {
            SettingCommonProtocolActivity settingCommonProtocolActivity2 = (SettingCommonProtocolActivity) aObjectS310S0100000_19.l0;
            settingCommonProtocolActivity2.M.setRightText(settingCommonProtocolActivity2.getString(R.string.__res_0x7f117f05));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (bool.booleanValue()) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_page_setting_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity", "com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity$3", "invoke", "(Ljava/lang/Boolean;)Lkotlin/Unit;", "0");
        return null;
    }

    public static final Object invoke$25(AObjectS310S0100000_19 aObjectS310S0100000_19, Object obj) {
        String string;
        String strRelease;
        C21164317lG c21164317lG = (C21164317lG) aObjectS310S0100000_19.l0;
        Map map = (Map) obj;
        Intrinsics.checkNotNull(map);
        c21164317lG.getClass();
        PayMsg payMsg = PayMsg.PAY_AMOUNT;
        if (StringUtils.isEmpty((String) map.get(payMsg))) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            String str = (String) map.get(payMsg);
            if (str != null) {
                string = StringsKt__StringsKt.trim((CharSequence) str).toString();
            } else {
                string = null;
            }
            sb.append(string);
            strRelease = StringBuilderCache.release(sb);
        }
        TextView textView = c21164317lG.q;
        if (textView != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append((char) 20803);
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11acde, StringBuilderCache.release(sb2)));
        }
        return Unit.INSTANCE;
    }
}
