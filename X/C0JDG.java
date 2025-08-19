package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.permission.PermissionSettingActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.view.AppbrandSwitch;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0JDG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JDG implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0JDX a;
    public final /* synthetic */ PermissionSettingActivity b;

    @Override // java.lang.Runnable
    public final void run() {
        JSONArray jSONArrayOptJSONArray;
        StringBuilder sb = StringBuilderCache.get();
        C483410Iqm.LIZ().getClass();
        sb.append("https://security.snssdk.com/safe_info/user/get/authorization/");
        sb.append("?client_key=");
        sb.append(this.b.f.getAppInfo().getAppId());
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(this.b.f, StringBuilderCache.release(sb), BdpFromSource.merge);
        builder.addHostCommonParams(true);
        builder.get();
        String strStringBody = BdpNetworkManager.with(this.b.getApplicationContext()).newCall(builder.build()).execute().stringBody();
        if (TextUtils.isEmpty(strStringBody)) {
            BdpLogger.e("PermissionSettingActivity", "response is null");
            C0JDV c0jdv = (C0JDV) this.a;
            c0jdv.getClass();
            BdpThreadUtil.runOnUIThread(new C0JDI(c0jdv));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strStringBody);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            int iOptInt = jSONObject.optInt("error_code", 0);
            if (jSONObjectOptJSONObject != null && iOptInt == 0) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("authorize");
                final ArrayList arrayList = new ArrayList();
                if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("scopes")) != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject3 != null) {
                            arrayList.add(new C0JDO(jSONObjectOptJSONObject3.optBoolean("is_authorized", true), jSONObjectOptJSONObject3.optString("name", ""), jSONObjectOptJSONObject3.optString(MiPushMessage.KEY_DESC, "")));
                        }
                    }
                    final C0JDV c0jdv2 = (C0JDV) this.a;
                    c0jdv2.getClass();
                    BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JDF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            c0jdv2.LIZ.l.setTitleBarLoading(false);
                            if (arrayList.size() > 0) {
                                C0JDU c0jdu = new C0JDU(arrayList);
                                ViewGroup viewGroup = (ViewGroup) c0jdv2.LIZ.findViewById(R.id.nmt);
                                LayoutInflater layoutInflaterFrom = LayoutInflater.from(c0jdv2.LIZ);
                                PermissionSettingActivity permissionSettingActivity = c0jdv2.LIZ;
                                permissionSettingActivity.getClass();
                                LinearLayout linearLayoutY3 = PermissionSettingActivity.Y3(permissionSettingActivity, viewGroup);
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    if (i2 != 0 || !c0jdv2.LIZ.k) {
                                        linearLayoutY3.addView(c0jdv2.LIZ.X3());
                                    }
                                    PermissionSettingActivity permissionSettingActivity2 = c0jdv2.LIZ;
                                    C0JDO c0jdo = (C0JDO) arrayList.get(i2);
                                    permissionSettingActivity2.getClass();
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2590, linearLayoutY3, false);
                                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qxa)).setText(c0jdo.LIZJ.LIZ);
                                    AppbrandSwitch appbrandSwitch = (AppbrandSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qw__res_0x7f0a7000);
                                    appbrandSwitch.setTag(c0jdo);
                                    appbrandSwitch.setChecked(c0jdo.LIZ);
                                    appbrandSwitch.setClickable(true);
                                    appbrandSwitch.disableCustomizeTouchEvent();
                                    appbrandSwitch.setToggleInterceptor(new C0JDH(permissionSettingActivity2, c0jdo, c0jdu, appbrandSwitch));
                                    linearLayoutY3.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                }
                                PermissionSettingActivity permissionSettingActivity3 = c0jdv2.LIZ;
                                if (permissionSettingActivity3.k) {
                                    C496360JRv.LJIJJ(permissionSettingActivity3.i, 8);
                                    C496360JRv.LJIJJ(c0jdv2.LIZ.j, 0);
                                }
                            }
                        }
                    });
                    return;
                }
                BdpLogger.i("PermissionSettingActivity", "request authorize scopes is null response:", strStringBody);
                final C0JDV c0jdv3 = (C0JDV) this.a;
                c0jdv3.getClass();
                BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JDF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        c0jdv3.LIZ.l.setTitleBarLoading(false);
                        if (arrayList.size() > 0) {
                            C0JDU c0jdu = new C0JDU(arrayList);
                            ViewGroup viewGroup = (ViewGroup) c0jdv3.LIZ.findViewById(R.id.nmt);
                            LayoutInflater layoutInflaterFrom = LayoutInflater.from(c0jdv3.LIZ);
                            PermissionSettingActivity permissionSettingActivity = c0jdv3.LIZ;
                            permissionSettingActivity.getClass();
                            LinearLayout linearLayoutY3 = PermissionSettingActivity.Y3(permissionSettingActivity, viewGroup);
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                if (i2 != 0 || !c0jdv3.LIZ.k) {
                                    linearLayoutY3.addView(c0jdv3.LIZ.X3());
                                }
                                PermissionSettingActivity permissionSettingActivity2 = c0jdv3.LIZ;
                                C0JDO c0jdo = (C0JDO) arrayList.get(i2);
                                permissionSettingActivity2.getClass();
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d2590, linearLayoutY3, false);
                                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qxa)).setText(c0jdo.LIZJ.LIZ);
                                AppbrandSwitch appbrandSwitch = (AppbrandSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qw__res_0x7f0a7000);
                                appbrandSwitch.setTag(c0jdo);
                                appbrandSwitch.setChecked(c0jdo.LIZ);
                                appbrandSwitch.setClickable(true);
                                appbrandSwitch.disableCustomizeTouchEvent();
                                appbrandSwitch.setToggleInterceptor(new C0JDH(permissionSettingActivity2, c0jdo, c0jdu, appbrandSwitch));
                                linearLayoutY3.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            }
                            PermissionSettingActivity permissionSettingActivity3 = c0jdv3.LIZ;
                            if (permissionSettingActivity3.k) {
                                C496360JRv.LJIJJ(permissionSettingActivity3.i, 8);
                                C496360JRv.LJIJJ(c0jdv3.LIZ.j, 0);
                            }
                        }
                    }
                });
                return;
            }
            BdpLogger.e("PermissionSettingActivity", "request user authorization data fail response:", strStringBody);
            C0JDV c0jdv4 = (C0JDV) this.a;
            c0jdv4.getClass();
            BdpThreadUtil.runOnUIThread(new C0JDI(c0jdv4));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.per.PermissionSettingActivity$6", "ru", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("PermissionSettingActivity", "parse request data fail e:", e);
            C0JDV c0jdv5 = (C0JDV) this.a;
            c0jdv5.getClass();
            BdpThreadUtil.runOnUIThread(new C0JDI(c0jdv5));
        }
    }

    public C0JDG(PermissionSettingActivity permissionSettingActivity, C0JDV c0jdv) {
        this.b = permissionSettingActivity;
        this.a = c0jdv;
    }
}
