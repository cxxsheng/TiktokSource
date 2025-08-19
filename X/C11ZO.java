package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.gamecp.download.addownload.model.OpenAppResult;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11ZO, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11ZO {
    public static final String LIZ = C11ZO.class.getSimpleName();

    public static boolean LIZJ(Context context, C11XA c11xa) {
        String str;
        C11UK c11uk = c11xa.LIZ.LJII;
        if (c11uk == null) {
            str = null;
        } else {
            str = c11uk.LIZJ;
        }
        JSONObject jSONObject = new JSONObject();
        C11ZM c11zm = new C11ZM();
        C11ZM.LIZIZ(c11xa, "click_by_sdk", jSONObject);
        if (!TextUtils.isEmpty(str)) {
            return LIZIZ(c11zm, c11xa, str, jSONObject, context, 1);
        }
        return LIZ(c11zm, c11xa, c11xa.LIZ.LJFF, jSONObject, context, 1);
    }

    public static boolean LIZLLL(C11XA c11xa, int i, String str, Context context) {
        String str2;
        String str3;
        C11UK c11uk = c11xa.LIZ.LJII;
        String str4 = null;
        if (c11uk != null) {
            str2 = c11uk.LIZJ;
        } else {
            str2 = null;
        }
        JSONObject jSONObject = new JSONObject();
        C11ZM c11zm = new C11ZM();
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            C1303280juV.LIZ.getClass();
                            C19555011Vx.LJ(false, true, "tryAppLink:appLinkScene的值不符合预期,不执行调起操作");
                            return false;
                        }
                        str3 = "ad_out_web_click";
                    } else {
                        str3 = "ad_compliance_click";
                    }
                } else {
                    str3 = "auto_click";
                }
            } else {
                str3 = "dialog_click_by_sdk";
            }
        } else {
            int i2 = c11xa.LIZJ.LIZ;
            if (i2 != 2 && i2 != 1) {
                if (C11YS.LIZIZ.isEmpty()) {
                    String strOptString = C11X4.LJIILIIL(c11xa).optString("app_link_white_list");
                    if (!TextUtils.isEmpty(strOptString)) {
                        for (String str5 : strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                            ArrayList<String> arrayList = C11YS.LIZIZ;
                            if (!arrayList.contains(str5)) {
                                arrayList.add(str5);
                            }
                        }
                    }
                }
                ArrayList<String> arrayList2 = C11YS.LIZIZ;
                if (!arrayList2.isEmpty() && arrayList2.contains(c11xa.LIZ.LJFF)) {
                }
                C11W1.LJ(LIZ, "tryAppLink", "不符合策略生效的前置条件,不执行自动调起");
                return false;
            }
            C11UK c11uk2 = c11xa.LIZ.LJII;
            if (c11uk2 != null) {
                str4 = c11uk2.LIZJ;
            }
            if (!TextUtils.isEmpty(str4) || !TextUtils.isEmpty(str)) {
                str3 = "notify_click_by_sdk";
            }
            C11W1.LJ(LIZ, "tryAppLink", "不符合策略生效的前置条件,不执行自动调起");
            return false;
        }
        C11ZM.LIZIZ(c11xa, str3, jSONObject);
        if (!TextUtils.isEmpty(str2)) {
            return LIZIZ(c11zm, c11xa, str2, jSONObject, context, i);
        }
        return LIZ(c11zm, c11xa, str, jSONObject, context, i);
    }

    public static boolean LIZ(C11ZM c11zm, C11XA c11xa, String str, JSONObject jSONObject, Context context, int i) throws JSONException {
        String str2;
        OpenAppResult openAppResultLJFF;
        C11SB c11sb = C11XO.LJIJI;
        if (TextUtils.isEmpty(str)) {
            openAppResultLJFF = new OpenAppResult(4, 0);
        } else {
            if (context == null) {
                context = C11XO.LIZ();
            }
            Intent intentLIZLLL = C11ZM.LIZLLL(context, c11xa, c11xa.LIZ.LJFF, 1, null);
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            C1303280juV.LIZ.getClass();
                            C19555011Vx.LJ(false, true, "generatePackageNameAppLinkSource: 传递了无效的appLinkScene");
                            str2 = "";
                        } else {
                            str2 = "auto_by_package";
                        }
                    } else {
                        str2 = "dialog_by_package";
                    }
                } else {
                    str2 = "notify_by_package";
                }
            } else {
                str2 = "by_package";
            }
            C11ZL.LJJIIJ(jSONObject, "applink_source", str2);
            if (c11sb != null) {
                c11sb.LIZ(new C968600bCh(1, null, str));
            }
            String str3 = C11ZM.LIZ;
            if (intentLIZLLL != null) {
                C11W1.LJ(str3, "tryOpenByPackage", "命中跳转中转Activity传递clickId的逻辑");
                if (C11X4.LJI(c11xa, str) && C11X4.LJFF(c11xa)) {
                    JSONObject jSONObject2 = new JSONObject();
                    C11ZL.LJJIIJ(jSONObject2, "taobao_applink_opt_scene", 5);
                    C11W1.LJ(C11YS.LIZ, "upgradeIntentForTaoBao", "进入淘宝调起特殊能力适配逻辑");
                    intentLIZLLL.setFlags(805339136);
                    C19531211Mt.LIZ.getClass();
                    AdEventHandler.LJIILLIIL(c11xa, "bdal_taobao_applink_opt_sign", jSONObject2);
                }
                if (C11ZM.LJ(context, jSONObject, c11xa, intentLIZLLL)) {
                    C11ZL.LJJIIJ(jSONObject, "bridge_activity_applink_opt_scene", 2);
                    C11W1.LJ(str3, "tryOpenByPackage", "成功跳转到中转Acticity,包名调起成功");
                    C11ZM.LJII(true, c11xa, null);
                    openAppResultLJFF = new OpenAppResult(3, 0);
                } else {
                    C11ZM.LJII(false, c11xa, null);
                    C11W1.LJ(str3, "tryOpenByPackage", "跳转中转Activity失败,广告主未接入转化SDK,回退正常调起逻辑");
                    openAppResultLJFF = C11ZM.LJFF(context, c11xa, str, jSONObject);
                }
            } else {
                C11W1.LJ(str3, "tryOpenByPackage", "未命中跳转中转Activity传递clickId的逻辑,直接执行普通的包名调起逻辑");
                openAppResultLJFF = C11ZM.LJFF(context, c11xa, str, jSONObject);
            }
        }
        String str4 = LIZ;
        C11W1.LJ(str4, "handleAppLinkByPackage", "尝试在包名调起场景中发送click埋点");
        boolean zLIZJ = C11ZM.LIZJ(c11xa, i);
        int i2 = openAppResultLJFF.LIZ;
        if (i2 != 3) {
            if (i2 != 4) {
                C1303280juV.LIZ.getClass();
                C19555011Vx.LJ(false, true, "handleAppLinkByPackage:返回的调起结果值存在异常,不拦截点击操作");
            } else {
                C11W1.LJ(str4, "handleAppLinkByPackage", "最终调起的结果是失败了,不对点击进行拦截");
            }
            return false;
        }
        C11W1.LJ(str4, "handleAppLinkByPackage", "确实执行了包名调起操作且成功,需要拦截原有的点击行为");
        if (zLIZJ) {
            return true;
        }
        C11ZM.LIZ(c11xa);
        return true;
    }

    public static boolean LIZIZ(C11ZM c11zm, C11XA c11xa, String str, JSONObject jSONObject, Context context, int i) throws JSONException {
        String str2;
        OpenAppResult openAppResultLJI;
        C11SB c11sb = C11XO.LJIJI;
        if (TextUtils.isEmpty(str)) {
            openAppResultLJI = new OpenAppResult(2, 0);
        } else {
            if (context == null) {
                context = C11XO.LIZ();
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            C1303280juV.LIZ.getClass();
                            C19555011Vx.LJ(false, true, "generateUrlAppLinkSource: 传递了无效的appLinkScene");
                            str2 = "";
                        } else {
                            str2 = "auto_by_url";
                        }
                    } else {
                        str2 = "dialog_by_url";
                    }
                } else {
                    str2 = "notify_by_url";
                }
            } else {
                str2 = "by_url";
            }
            C11ZL.LJJIIJ(jSONObject, "applink_source", str2);
            Intent intentLIZLLL = C11ZM.LIZLLL(context, c11xa, c11xa.LIZ.LJFF, 2, str);
            if (c11sb != null) {
                c11sb.LIZ(new C968600bCh(2, str, c11xa.LIZ.LJFF));
            }
            String str3 = C11ZM.LIZ;
            if (intentLIZLLL != null) {
                C11W1.LJ(str3, "tryOpenByUrl", "命中跳转中转Activity传递clickId的逻辑");
                if (C11X4.LJ(c11xa, Uri.parse(str).getScheme()) && C11X4.LJFF(c11xa)) {
                    JSONObject jSONObject2 = new JSONObject();
                    C11ZL.LJJIIJ(jSONObject2, "taobao_applink_opt_scene", 6);
                    C11W1.LJ(C11YS.LIZ, "upgradeIntentForTaoBao", "进入淘宝调起特殊能力适配逻辑");
                    intentLIZLLL.setFlags(805339136);
                    C19531211Mt.LIZ.getClass();
                    AdEventHandler.LJIILLIIL(c11xa, "bdal_taobao_applink_opt_sign", jSONObject2);
                }
                if (C11ZM.LJ(context, jSONObject, c11xa, intentLIZLLL)) {
                    C11ZL.LJJIIJ(jSONObject, "bridge_activity_applink_opt_scene", 2);
                    C11W1.LJ(str3, "tryOpenByUrl", "成功跳转到中转Acticity,url调起成功");
                    C11ZM.LJII(true, c11xa, str);
                    openAppResultLJI = new OpenAppResult(1, 0);
                } else {
                    C11ZM.LJII(false, c11xa, str);
                    C11W1.LJ(str3, "tryOpenByUrl", "跳转中转Activity失败,广告主未接入转化SDK,回退正常调起逻辑");
                    openAppResultLJI = C11ZM.LJI(context, c11xa, str, jSONObject);
                }
            } else {
                C11W1.LJ(str3, "tryOpenByUrl", "未命中跳转中转Activity传递clickId的逻辑,直接执行普通的url调起逻辑");
                openAppResultLJI = C11ZM.LJI(context, c11xa, str, jSONObject);
            }
        }
        String str4 = LIZ;
        C11W1.LJ(str4, "handleAppLinkByUrl", "尝试在url调起场景中发送click埋点");
        boolean zLIZJ = C11ZM.LIZJ(c11xa, i);
        int i2 = openAppResultLJI.LIZ;
        if (i2 != 1) {
            if (i2 != 2 && i2 != 4) {
                C1303280juV.LIZ.getClass();
                C19555011Vx.LJ(false, true, "handleAppLinkByUrl:返回的调起结果值存在异常,不拦截点击操作");
            } else {
                C11W1.LJ(str4, "handleAppLinkByUrl", "最终调起的结果是失败了,不对点击进行拦截");
            }
            return false;
        }
        C11W1.LJ(str4, "handleAppLinkByUrl", "确实执行了url调起操作且成功,需要拦截原有的点击行为");
        if (zLIZJ) {
            return true;
        }
        C11ZM.LIZ(c11xa);
        return true;
    }
}
