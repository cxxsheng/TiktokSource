package com.aweme.account.weiboauth;

import X.C0IGY;
import X.C0IGZ;
import X.C0VA4;
import X.C0VXD;
import X.C467930IGm;
import X.C467970IGq;
import android.app.Activity;
import android.content.Intent;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.aweme.account.weiboauth.abmocks.WeiboAuthRedirectUrlSettings;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.ies.abmock.ABManager;
import com.sina.weibo.sdk.WbSdk;
import com.sina.weibo.sdk.auth.AuthInfo;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.sina.weibo.sdk.auth.WbAuthListener;
import com.sina.weibo.sdk.auth.sso.SsoHandler;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes3.dex */
public final class WeiboAuth implements C0VA4, WbAuthListener {
    public static final /* synthetic */ KProperty<Object>[] LJ;
    public C0IGY LIZ;
    public String LIZIZ = "sina_weibo";
    public final C467930IGm LIZJ = new C467930IGm(new ALambdaS841S0100000_10(this, 2));
    public SsoHandler LIZLLL;

    @Override // X.C0VA4
    public final String LIZ() {
        return "weibo";
    }

    @Override // X.C0VA4
    public final String LIZJ() {
        return "微博";
    }

    @Override // X.C0VA4
    public final void onDestroy() {
        this.LIZ = null;
    }

    @Override // X.C0VA4
    public final void onResume() {
    }

    @Override // X.C0VA4
    public final String LJ() {
        return this.LIZIZ;
    }

    @Override // X.C0VA4
    public final String getPlatform() {
        return this.LIZIZ;
    }

    @Override // com.sina.weibo.sdk.auth.WbAuthListener
    public final void cancel() {
        C0IGY c0igy = this.LIZ;
        if (c0igy != null) {
            c0igy.onCancel();
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(WeiboAuth.class, "wbAuthListener", "getWbAuthListener()Lcom/aweme/account/weiboauth/WeiboAuth;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LJ = new KProperty[]{mutablePropertyReference1Impl};
    }

    @Override // X.C0VA4
    public final String LJFF() {
        C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
        return "93";
    }

    @Override // X.C0VA4
    public final void auth() {
        if (ABManager.getInstance().getBooleanValue(true, "use_web_to_authorize_weibo", 31744, false)) {
            C0IGY c0igy = this.LIZ;
            if (c0igy != null) {
                c0igy.onError(-100000, "not install weibo client");
                return;
            }
            return;
        }
        AppJumpEntry.checkStartActivityAuth(TokenCert.Companion.with("bpea-account_login_weibo_authorize"), null, new ALambdaS894S0100000_10(this, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022 A[PHI: r5
      0x0022: PHI (r5v5 int) = (r5v0 int), (r5v2 int) binds: [B:3:0x0003, B:10:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.sina.weibo.sdk.auth.WbAuthListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFailure(com.sina.weibo.sdk.auth.WbConnectErrorMessage r7) throws java.lang.NumberFormatException {
        /*
            r6 = this;
            r5 = -100000(0xfffffffffffe7960, float:NaN)
            if (r7 == 0) goto L22
            java.lang.String r0 = r7.getErrorCode()     // Catch: java.lang.NumberFormatException -> L10
            if (r0 == 0) goto L1c
            int r5 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L10
            goto L1c
        L10:
            r4 = move-exception
            java.lang.String r3 = "java/lang/NumberFormatException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.aw.ac.wei1.wei2"
            java.lang.String r0 = "ofai1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L1c:
            java.lang.String r1 = r7.getErrorMessage()
            if (r1 != 0) goto L25
        L22:
            java.lang.String r1 = "weibo failure but error message is null"
        L25:
            X.0IGY r0 = r6.LIZ
            if (r0 == 0) goto L2c
            r0.onError(r5, r1)
        L2c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aweme.account.weiboauth.WeiboAuth.onFailure(com.sina.weibo.sdk.auth.WbConnectErrorMessage):void");
    }

    @Override // com.sina.weibo.sdk.auth.WbAuthListener
    public final void onSuccess(Oauth2AccessToken oauth2AccessToken) {
        C467970IGq c467970IGq = new C467970IGq();
        if (oauth2AccessToken != null) {
            String token = oauth2AccessToken.getToken();
            if (token != null) {
                c467970IGq.LIZ = token;
            }
            c467970IGq.LIZIZ = oauth2AccessToken.getExpiresTime() / 1000;
            String uid = oauth2AccessToken.getUid();
            if (uid != null) {
                c467970IGq.LIZJ = uid;
            }
        }
        c467970IGq.LJFF = "sina_weibo";
        c467970IGq.LJI = LJFF();
        ThirdPartyAuthInfo thirdPartyAuthInfoLIZ = c467970IGq.LIZ();
        Intrinsics.checkNotNullExpressionValue(thirdPartyAuthInfoLIZ, "build(...)");
        C0IGY c0igy = this.LIZ;
        if (c0igy != null) {
            c0igy.QB(thirdPartyAuthInfoLIZ);
        }
    }

    @Override // X.C0VA4
    public final void LIZLLL(Activity activity, C0IGY result, String platform) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.LIZ = result;
        this.LIZIZ = platform;
        C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
        WbSdk.install(activity, new AuthInfo(activity, "1462309810", (String) WeiboAuthRedirectUrlSettings.LIZ.getValue(), "email,direct_messages_read,direct_messages_write,friendships_groups_read,friendships_groups_write,statuses_to_me_read,follow_app_official_microblog,invitation_write"));
        this.LIZLLL = new SsoHandler(activity);
    }

    @Override // X.C0VA4
    public final void onActivityResult(int i, int i2, Intent intent) {
        C0IGY c0igy;
        if (i == 32973) {
            if (this.LIZLLL == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSsoHandler");
            }
            SsoHandler ssoHandler = this.LIZLLL;
            if (ssoHandler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSsoHandler");
                ssoHandler = null;
            }
            ssoHandler.authorizeCallBack(i, i2, intent);
        }
        if (C0IGZ.LIZ(i) && i2 == 0 && (c0igy = this.LIZ) != null) {
            c0igy.onCancel();
        }
    }
}
