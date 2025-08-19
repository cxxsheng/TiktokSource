package com.aweme.account.qqauth;

import X.AbstractC467790IFy;
import X.C0IFT;
import X.C0IG4;
import X.C0IG7;
import X.C0IG8;
import X.C0IGY;
import X.C0IGZ;
import X.C0VA4;
import X.C0VXD;
import X.C467600IFf;
import X.C467720IFr;
import X.C467730IFs;
import X.C467840IGd;
import X.C467880IGh;
import X.C467890IGi;
import X.C467930IGm;
import X.C467970IGq;
import X.InterfaceC467770IFw;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.io.RandomAccessFile;
import java.security.NoSuchAlgorithmException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class QQAuth implements C0VA4, InterfaceC467770IFw {
    public static final /* synthetic */ KProperty<Object>[] LJI;
    public Activity LIZIZ;
    public C0IGY LIZJ;
    public final String LIZ = "get_simple_userinfo,add_topic";
    public String LIZLLL = "qzone_sns";
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 1));
    public final C467930IGm LJFF = new C467930IGm(new ALambdaS841S0100000_10(this, 0));

    @Override // X.C0VA4
    public final String LIZ() {
        return "qq";
    }

    @Override // X.C0VA4
    public final String LIZJ() {
        return "QQ";
    }

    @Override // X.C0VA4
    public final void onResume() {
    }

    @Override // X.C0VA4
    public final String LJ() {
        return this.LIZLLL;
    }

    @Override // X.C0VA4
    public final String getPlatform() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC467770IFw
    public final void onCancel() {
        C0IGY c0igy = this.LIZJ;
        if (c0igy != null) {
            c0igy.onCancel();
        }
    }

    @Override // X.C0VA4
    public final void onDestroy() {
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(QQAuth.class, "listener", "getListener()Lcom/tencent/tauth/IUiListener;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LJI = new KProperty[]{mutablePropertyReference1Impl};
    }

    @Override // X.C0VA4
    public final String LJFF() {
        C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
        return "92";
    }

    @Override // X.C0VA4
    public final void auth() throws NoSuchAlgorithmException {
        String str;
        String str2;
        boolean z = true;
        if (this.LIZIZ != null) {
            Intrinsics.checkNotNullExpressionValue(this.LJ.getValue(), "getValue(...)");
            Object value = this.LJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            C0IG4 c0ig4 = ((C0IG7) value).LIZ;
            c0ig4.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isSessionValid(), result = ");
            if (c0ig4.LIZIZ.LJII()) {
                str = "true";
            } else {
                str = "false";
            }
            sb.append(str);
            C0IFT.LJFF("openSDK_LOG.QQAuth", StringBuilderCache.release(sb));
            boolean zLJII = c0ig4.LIZIZ.LJII();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isSessionValid() isvalid =");
            sb2.append(zLJII);
            C0IFT.LJFF("openSDK_LOG.Tencent", StringBuilderCache.release(sb2));
            C0IG8.LIZ().LIZIZ("isSessionValid", "", Boolean.valueOf(zLJII));
            if (!zLJII) {
                Object value2 = this.LJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                C0IG7 c0ig7 = (C0IG7) value2;
                Activity activity = this.LIZIZ;
                String str3 = this.LIZ;
                C467930IGm c467930IGm = this.LJFF;
                KProperty<Object> property = LJI[0];
                c467930IGm.getClass();
                Intrinsics.checkNotNullParameter(property, "property");
                InterfaceC467770IFw interfaceC467770IFw = (InterfaceC467770IFw) c467930IGm.LIZ.get();
                c0ig7.getClass();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("login() with activity, scope is ");
                sb3.append(str3);
                C0IFT.LJFF("openSDK_LOG.Tencent", StringBuilderCache.release(sb3));
                C0IG7.LIZ("login_scope", "scope", str3);
                C0IG4 c0ig42 = c0ig7.LIZ;
                c0ig42.getClass();
                C0IFT.LJFF("openSDK_LOG.QQAuth", "login()");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("-->login activity: ");
                sb4.append(activity);
                C0IFT.LJFF("openSDK_LOG.QQAuth", StringBuilderCache.release(sb4));
                try {
                    String strLIZJ = C467730IFs.LIZJ(activity);
                    if (strLIZJ != null) {
                        String property2 = null;
                        try {
                            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(strLIZJ), "r");
                            try {
                                byte[] bArrLIZ = C467880IGh.LIZ(randomAccessFile);
                                if (bArrLIZ != null) {
                                    C467890IGi c467890IGi = new C467890IGi();
                                    c467890IGi.LIZ(bArrLIZ);
                                    property2 = c467890IGi.LIZ.getProperty("channelNo");
                                }
                                randomAccessFile.close();
                                if (!TextUtils.isEmpty(property2)) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("-->login channelId: ");
                                    sb5.append(property2);
                                    C0IFT.LJII("openSDK_LOG.QQAuth", StringBuilderCache.release(sb5));
                                    C0IFT.LJFF("openSDK_LOG.QQAuth", "loginWithOEM");
                                    AbstractC467790IFy.LJ = true;
                                    if (property2.equals("")) {
                                        str2 = "null";
                                    } else {
                                        str2 = property2;
                                    }
                                    if (property2.equals("")) {
                                        property2 = "null";
                                    }
                                    AbstractC467790IFy.LIZJ = property2;
                                    AbstractC467790IFy.LIZIZ = str2;
                                    AbstractC467790IFy.LIZLLL = "null";
                                    c0ig42.LIZ.LJI(activity, str3, interfaceC467770IFw);
                                    return;
                                }
                            } catch (Throwable th) {
                                randomAccessFile.close();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    C0IFT.LIZLLL("openSDK_LOG.QQAuth", "-->login get channel id exception.", th3);
                }
                C0IFT.LIZIZ("openSDK_LOG.QQAuth", "-->login channelId is null ");
                AbstractC467790IFy.LJ = false;
                c0ig42.LIZ.LJI(activity, str3, interfaceC467770IFw);
                return;
            }
        }
        C0IGY c0igy = this.LIZJ;
        if (c0igy != null) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("mTencent is null or mTencent is SessionValid!activity == null is ");
            if (this.LIZIZ != null) {
                z = false;
            }
            sb6.append(z);
            c0igy.onError(-100000, StringBuilderCache.release(sb6));
        }
    }

    @Override // X.InterfaceC467770IFw
    public final void LIZIZ(C467840IGd c467840IGd) {
        C0IGY c0igy = this.LIZJ;
        if (c0igy != null) {
            int i = c467840IGd.LIZ;
            String str = c467840IGd.LIZIZ;
            if (str == null) {
                str = "empty error message";
            }
            c0igy.onError(i, str);
        }
    }

    @Override // X.InterfaceC467770IFw
    public final void onComplete(Object obj) {
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            if (!TextUtils.isEmpty(jSONObject.optString("access_token"))) {
                String strOptString = jSONObject.optString("openid");
                String strOptString2 = jSONObject.optString("access_token");
                String strOptString3 = jSONObject.optString("expires_in");
                C0IGY c0igy = this.LIZJ;
                if (c0igy != null) {
                    C467970IGq c467970IGq = new C467970IGq();
                    c467970IGq.LJFF = "qzone_sns";
                    c467970IGq.LJI = LJFF();
                    c467970IGq.LIZ = strOptString2;
                    Intrinsics.checkNotNull(strOptString3);
                    c467970IGq.LIZIZ = Long.parseLong(strOptString3);
                    c467970IGq.LIZJ = strOptString;
                    ThirdPartyAuthInfo thirdPartyAuthInfoLIZ = c467970IGq.LIZ();
                    Intrinsics.checkNotNullExpressionValue(thirdPartyAuthInfoLIZ, "build(...)");
                    c0igy.QB(thirdPartyAuthInfoLIZ);
                    return;
                }
                return;
            }
        }
        C0IGY c0igy2 = this.LIZJ;
        if (c0igy2 != null) {
            c0igy2.onError(-100000, "Object is null or Object is not a JSONObject");
        }
    }

    @Override // X.C0VA4
    public final void LIZLLL(Activity activity, C0IGY result, String platform) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.LIZIZ = activity;
        this.LIZJ = result;
        this.LIZLLL = platform;
    }

    @Override // X.C0VA4
    public final void onActivityResult(int i, int i2, Intent intent) throws JSONException {
        boolean z;
        boolean z2;
        String str;
        if (C0IGZ.LIZ(i) && i2 == -1) {
            return;
        }
        C467930IGm c467930IGm = this.LJFF;
        KProperty<Object> property = LJI[0];
        c467930IGm.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        InterfaceC467770IFw interfaceC467770IFw = (InterfaceC467770IFw) c467930IGm.LIZ.get();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResultData() reqcode = ");
        sb.append(i);
        sb.append(", resultcode = ");
        sb.append(i2);
        sb.append(", data = null ? ");
        if (intent == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", listener = null ? ");
        if (interfaceC467770IFw == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        C0IFT.LJFF("openSDK_LOG.Tencent", StringBuilderCache.release(sb));
        C0IG7.LIZ("onActivityResultData", "requestCode", Integer.valueOf(i), MiPushCommandMessage.KEY_RESULT_CODE, Integer.valueOf(i2));
        C467720IFr c467720IFrLIZ = C467720IFr.LIZ();
        c467720IFrLIZ.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onActivityResult req=");
        sb2.append(i);
        sb2.append(" res=");
        sb2.append(i2);
        C0IFT.LJFF("openSDK_LOG.UIListenerManager", StringBuilderCache.release(sb2));
        InterfaceC467770IFw interfaceC467770IFwLIZJ = c467720IFrLIZ.LIZJ(i);
        if (interfaceC467770IFwLIZJ == null) {
            if (interfaceC467770IFw != null) {
                if (i == 11101) {
                    C0IFT.LIZJ("openSDK_LOG.UIListenerManager", "登录的接口回调不能重新构建，暂时无法提供，先记录下来这种情况是否存在");
                } else if (i == 11105) {
                    C0IFT.LIZJ("openSDK_LOG.UIListenerManager", "Social Api 的接口回调需要使用param来重新构建，暂时无法提供，先记录下来这种情况是否存在");
                } else if (i == 11106) {
                    C0IFT.LIZJ("openSDK_LOG.UIListenerManager", "Social Api 的H5接口回调需要使用param来重新构建，暂时无法提供，先记录下来这种情况是否存在");
                }
            } else {
                C0IFT.LIZJ("openSDK_LOG.UIListenerManager", "onActivityResult can't find the listener");
                return;
            }
        } else {
            interfaceC467770IFw = interfaceC467770IFwLIZJ;
        }
        if (i2 == -1) {
            if (intent == null) {
                interfaceC467770IFw.LIZIZ(new C467840IGd(-6, "onActivityResult intent data is null.", "onActivityResult intent data is null."));
                return;
            }
            String stringExtra = intent.getStringExtra("key_action");
            if ("action_login".equals(stringExtra)) {
                int intExtra = intent.getIntExtra("key_error_code", 0);
                if (intExtra == 0) {
                    String stringExtra2 = intent.getStringExtra("key_response");
                    if (stringExtra2 != null) {
                        try {
                            interfaceC467770IFw.onComplete(C467600IFf.LJIJI(stringExtra2));
                            return;
                        } catch (JSONException e) {
                            interfaceC467770IFw.LIZIZ(new C467840IGd(-4, "服务器返回数据格式有误!", stringExtra2));
                            C0IFT.LIZLLL("openSDK_LOG.UIListenerManager", "OpenUi, onActivityResult, json error", e);
                            return;
                        }
                    }
                    C0IFT.LIZIZ("openSDK_LOG.UIListenerManager", "OpenUi, onActivityResult, onComplete");
                    interfaceC467770IFw.onComplete(new JSONObject());
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("OpenUi, onActivityResult, onError = ");
                sb3.append(intExtra);
                sb3.append("");
                C0IFT.LIZJ("openSDK_LOG.UIListenerManager", StringBuilderCache.release(sb3));
                interfaceC467770IFw.LIZIZ(new C467840IGd(intExtra, intent.getStringExtra("key_error_msg"), intent.getStringExtra("key_error_detail")));
                return;
            }
            if (!"action_share".equals(stringExtra) && !"action_request_avatar".equals(stringExtra) && !"action_request_dynamic_avatar".equals(stringExtra) && !"action_request_set_emotion".equals(stringExtra) && !"guildOpen".equals(stringExtra)) {
                if ("action_common_channel".equals(stringExtra)) {
                    int intExtra2 = intent.getIntExtra("key_error_code", 0);
                    if (intExtra2 == 0) {
                        String stringExtra3 = intent.getStringExtra("response");
                        if (stringExtra3 != null) {
                            try {
                                String stringExtra4 = intent.getStringExtra("message");
                                JSONObject jSONObjectLJIJI = C467600IFf.LJIJI(stringExtra3);
                                jSONObjectLJIJI.put("message", stringExtra4);
                                interfaceC467770IFw.onComplete(jSONObjectLJIJI);
                                return;
                            } catch (JSONException unused) {
                                interfaceC467770IFw.LIZIZ(new C467840IGd(-4, "服务器返回数据格式有误!", stringExtra3));
                                return;
                            }
                        }
                        interfaceC467770IFw.onComplete(new JSONObject());
                        return;
                    }
                    interfaceC467770IFw.LIZIZ(new C467840IGd(intExtra2, intent.getStringExtra("key_error_msg"), intent.getStringExtra("key_error_detail")));
                    return;
                }
                int intExtra3 = intent.getIntExtra("key_error_code", 0);
                if (intExtra3 == 0) {
                    String stringExtra5 = intent.getStringExtra("key_response");
                    if (stringExtra5 != null) {
                        try {
                            interfaceC467770IFw.onComplete(C467600IFf.LJIJI(stringExtra5));
                            return;
                        } catch (JSONException unused2) {
                            interfaceC467770IFw.LIZIZ(new C467840IGd(-4, "服务器返回数据格式有误!", stringExtra5));
                            return;
                        }
                    }
                    interfaceC467770IFw.onComplete(new JSONObject());
                    return;
                }
                interfaceC467770IFw.LIZIZ(new C467840IGd(intExtra3, intent.getStringExtra("key_error_msg"), intent.getStringExtra("key_error_detail")));
                return;
            }
            String stringExtra6 = intent.getStringExtra("result");
            String stringExtra7 = intent.getStringExtra("response");
            if ("cancel".equals(stringExtra6)) {
                interfaceC467770IFw.onCancel();
                return;
            }
            if ("error".equals(stringExtra6)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(stringExtra7);
                sb4.append("");
                interfaceC467770IFw.LIZIZ(new C467840IGd(-6, "unknown error", StringBuilderCache.release(sb4)));
                return;
            }
            if (!"complete".equals(stringExtra6)) {
                return;
            }
            try {
                if (stringExtra7 == null) {
                    str = "{\"ret\": 0}";
                } else {
                    str = stringExtra7;
                }
                interfaceC467770IFw.onComplete(new JSONObject(str));
                return;
            } catch (JSONException e2) {
                C0IFT.LIZLLL("openSDK_LOG.UIListenerManager", "JSONException", e2);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(stringExtra7);
                sb5.append("");
                interfaceC467770IFw.LIZIZ(new C467840IGd(-4, "json error", StringBuilderCache.release(sb5)));
                return;
            }
        }
        interfaceC467770IFw.onCancel();
    }
}
