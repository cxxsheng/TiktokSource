package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.js.JsBridgeManager;
import com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig;
import com.bytedance.ug.sdk.luckyhost.api.depend.ILuckyHostBridgeConfig;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.campaign_api.api.ICampaignBaseService;
import com.ss.android.ugc.aweme.campaign_impl.CampaignBaseServiceImpl;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivity;
import com.ss.android.ugc.aweme.goldbooster_api.DefaultAdCommentServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi;
import com.ss.android.ugc.aweme.goldbooster_api.IRewardedAdCommentService;
import com.ss.android.ugc.aweme.jsb.LuckyCatJsBridgeModule;
import com.ss.android.ugc.aweme.jsb.xbridge.OpenRedPacketXBridge;
import com.ss.android.ugc.aweme.luckycat.LuckyCatRedDotConfig;
import com.ss.android.ugc.aweme.luckycat.ui.NewInviteCodeDialog;
import com.ss.android.ugc.aweme.luckycat.ui.PolarisMoneyAwardDialog;
import com.ss.android.ugc.aweme.luckycat.ui.PopUpInfoDialog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.PolarisToastUtils;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1144100fll implements ILuckyHostDependApi {
    public InterfaceC1144120fln LIZ;

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi
    public final InterfaceC1159510gAc LIZ() {
        return new C1157910g82();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi
    public final InterfaceC968180bC1 LIZIZ() {
        return new C968160bBz();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi
    public final ILuckyCatUIConfig LIZJ() {
        return new ILuckyCatUIConfig() { // from class: X.0flp
            @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
            public final InterfaceC1144190flu getInviteCodeRecognitionDialog(Activity activity) {
                return null;
            }

            @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
            public final InterfaceC1144180flt getRedPacketDialog(Activity activity) {
                return null;
            }

            @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
            public final boolean showActionSheet(C1144160flr c1144160flr, InterfaceC1144200flv interfaceC1144200flv) {
                return false;
            }

            @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
            public final boolean showDialog(C1144170fls c1144170fls) {
                return false;
            }

            @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
            public final Class<?> getRedPacketActivity() {
                return RedPacketActivity.class;
            }

            @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
            public final InterfaceC824670WGo getPopUpDialog(Activity activity) {
                if (activity != null) {
                    return new PopUpInfoDialog(activity);
                }
                return null;
            }

            @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
            public final InterfaceC1144290fm4 getProfitRemindDialog(Activity activity) {
                if (activity != null) {
                    return new PolarisMoneyAwardDialog(activity);
                }
                return null;
            }

            @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
            public final InterfaceC1156830g6I getErrorView(Context context) {
                if (context != null && SettingsManager.getInstance().getBooleanValue("aweme_lite_luckycat_status_view", true)) {
                    return new C2258108mG(context);
                }
                return null;
            }

            @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
            public final C0WGM getInviteCodeDialog(Activity activity) {
                if (activity != null) {
                    if (!(activity instanceof FragmentActivity)) {
                        ALog.i("StatisticLogger-SDK", "getInviteCodeDialog() newActivity !is FragmentActivity，用mainActivity来代替");
                        activity = ActivityStack.getMainActivity();
                        if (activity == null) {
                            return null;
                        }
                    }
                    return new NewInviteCodeDialog(activity);
                }
                return null;
            }

            @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
            public final void showToast(Context context, String str) {
                if (context != null && str != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str, 0));
                }
            }

            @Override // com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig
            public final void showRewardToast(Context context, C1144150flq c1144150flq) {
                InterfaceC1126030fIc toastService;
                C1126060fIf c1126060fIfLIZ;
                C412400FzX c412400FzX;
                String strLIZ;
                IRewardedAdCommentService iRewardedAdCommentServiceLJII;
                if (context != null && c1144150flq != null) {
                    JSONObject jSONObject = new JSONObject(c1144150flq.LIZJ);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("aggr_info");
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    if (jSONObjectOptJSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    }
                    if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() != 0 && (c412400FzX = (C412400FzX) GsonProtectorUtils.fromJson(new Gson(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C412400FzX.class)) != null && c412400FzX.LIZIZ() && (strLIZ = c412400FzX.LIZ()) != null && strLIZ.length() > 0 && (iRewardedAdCommentServiceLJII = DefaultAdCommentServiceImpl.LJII()) != null) {
                        JSONObject jSONObject2 = c1144150flq.LIZLLL;
                        if (jSONObject2 != null && jSONObject2.optBoolean("inspire_modal_add_modal_manage", false)) {
                            iRewardedAdCommentServiceLJII.LIZ();
                        } else {
                            iRewardedAdCommentServiceLJII.LIZ();
                        }
                        iRewardedAdCommentServiceLJII.LIZIZ();
                        iRewardedAdCommentServiceLJII.LIZJ();
                    }
                    int iOptInt = jSONObject.optInt("experience");
                    if (!jSONObject.optBoolean("hide_toast", false)) {
                        if (iOptInt > 0) {
                            IGoldBoosterService iGoldBoosterService = (IGoldBoosterService) ServiceManagerExt.getOrNull(IGoldBoosterService.class);
                            if (iGoldBoosterService != null && (toastService = iGoldBoosterService.getToastService()) != null && (c1126060fIfLIZ = toastService.LIZ()) != null) {
                                int i = c1144150flq.LIZ;
                                String str = c1144150flq.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(str, "getContent(...)");
                                c1126060fIfLIZ.LIZ(i, iOptInt, str);
                                return;
                            }
                            return;
                        }
                        String str2 = c1144150flq.LIZIZ;
                        int i2 = c1144150flq.LIZ;
                        String string = context.getString(R.string.__res_0x7f113650);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str3 = String.format(string, Arrays.copyOf(new Object[]{str2, Integer.valueOf(i2)}, 2));
                        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                        PolarisToastUtils.LIZJ(1, context, str3);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi
    public final ILuckyHostBridgeConfig LIZLLL() {
        return new ILuckyHostBridgeConfig() { // from class: X.0flg
            @Override // com.bytedance.ug.sdk.luckyhost.api.depend.ILuckyHostBridgeConfig
            public final List getXBridge() {
                List<Class<? extends XBridgeMethod>> listLIZ;
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(C1126460fJJ.class, C538840Kxz.class, C1144080flj.class, C1144090flk.class, C1126470fJK.class, C541470L5i.class, C522340KTt.class, C540490L1o.class, C1143470fkk.class, C1143820flJ.class, OpenRedPacketXBridge.class, C538810Kxw.class, C538770Kxs.class, C1143400fkd.class, C1144060flh.class, C1143420fkf.class, C1145800foV.class, C0L70.class, C538790Kxu.class, C1127070fKI.class, C1144270fm2.class, C1145790foU.class, C1145290fng.class, C1106070emQ.class, C1106110emU.class, C1106120emV.class, C1143090fk8.class, C538750Kxq.class, C1145620foD.class, C1145780foT.class, C1145770foS.class, C1145750foQ.class, C1145650foG.class, C1126110fIk.class, C1138050fc0.class, C1138080fc3.class, C538740Kxp.class, C1145810foW.class);
                ICampaignBaseService iCampaignBaseServiceLJFF = CampaignBaseServiceImpl.LJFF();
                if (iCampaignBaseServiceLJFF != null && (listLIZ = iCampaignBaseServiceLJFF.LIZ()) != null) {
                    for (Class<? extends XBridgeMethod> cls : listLIZ) {
                        if (cls != null) {
                            listMutableListOf.add(cls);
                        }
                    }
                }
                return listMutableListOf;
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.depend.ILuckyHostBridgeConfig
            public final void LIZ(WebView webView) {
                if (webView != null) {
                    JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new LuckyCatJsBridgeModule(), webView);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi
    public final InterfaceC1159620gAn LJFF() {
        return new LuckyCatRedDotConfig();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi
    public final void LJ(Activity activity, String str, Bundle bundle, InterfaceC1144120fln interfaceC1144120fln) {
        String str2;
        if (activity == null) {
            return;
        }
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        } else if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("themeId")) {
                    bundle2.putString("themeId", jSONObject.optString("themeId"));
                }
                if (jSONObject.has("enterFrom")) {
                    bundle2.putString("enterFrom", jSONObject.optString("enterFrom"));
                }
                String strOptString = jSONObject.optString("origin_enter_from");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                str2 = strOptString;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lu.luc41", "log", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        this.LIZ = interfaceC1144120fln;
        final boolean zAreEqual = Intrinsics.areEqual("click_big_red_packet", str2);
        final boolean zAreEqual2 = Intrinsics.areEqual("red_packet_task_page", str2);
        AccountProxyService.showLogin(activity, str2, "red_packet_page", bundle2, new AccountProxyService.OnLoginCallback() { // from class: X.0flm
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                InterfaceC1144120fln interfaceC1144120fln2;
                if (zAreEqual) {
                    this.getClass();
                    if (!AccountProxyService.userService().isLogin() && (interfaceC1144120fln2 = this.LIZ) != null) {
                        interfaceC1144120fln2.loginFailed(0, "login failed");
                        return;
                    }
                    return;
                }
                this.getClass();
                if (AccountProxyService.userService().isLogin()) {
                    InterfaceC1144120fln interfaceC1144120fln3 = this.LIZ;
                    if (interfaceC1144120fln3 != null) {
                        interfaceC1144120fln3.loginSuccess();
                    }
                    if (!zAreEqual2) {
                        return;
                    }
                    PendantConfigImpl.LIZ().setPendantHideStatus(false);
                    return;
                }
                InterfaceC1144120fln interfaceC1144120fln4 = this.LIZ;
                if (interfaceC1144120fln4 == null) {
                    return;
                }
                interfaceC1144120fln4.loginFailed(0, "login failed");
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle3) {
                InterfaceC1144120fln interfaceC1144120fln2 = this.LIZ;
                if (interfaceC1144120fln2 != null) {
                    interfaceC1144120fln2.loginFailed(2, "login cancel");
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.goldbooster_api.ILuckyHostDependApi
    public final void LJI(Context context, String str, String str2, JSONObject jSONObject, InterfaceC1145480fnz interfaceC1145480fnz) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
