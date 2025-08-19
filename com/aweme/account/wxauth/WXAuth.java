package com.aweme.account.wxauth;

import X.C0IGY;
import X.C0IGZ;
import X.C0VA4;
import X.C0VXD;
import X.C467930IGm;
import X.C467970IGq;
import X.C810950Vko;
import X.InterfaceC811130Vl6;
import android.app.Activity;
import android.content.Intent;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.wxapi.WXEntryActivity;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes13.dex */
public final class WXAuth implements C0VA4, InterfaceC811130Vl6 {
    public static final C810950Vko LJFF;
    public static final /* synthetic */ KProperty<Object>[] LJI;
    public static final String LJII;
    public static final Lazy<IWXAPI> LJIIIIZZ;
    public Activity LIZ;
    public C0IGY LIZIZ;
    public String LIZJ = "weixin";
    public final C467930IGm LIZLLL = new C467930IGm(new ALambdaS850S0100000_19(this, 1));
    public boolean LJ;

    @Override // X.C0VA4
    public final String LIZ() {
        return "weixin";
    }

    @Override // X.C0VA4
    public final String LIZJ() {
        return "微信";
    }

    @Override // X.C0VA4
    public final String LJ() {
        return this.LIZJ;
    }

    @Override // X.C0VA4
    public final String getPlatform() {
        return this.LIZJ;
    }

    @Override // X.C0VA4
    public final void onDestroy() {
        this.LIZ = null;
        this.LIZIZ = null;
        WXEntryActivity.a = null;
    }

    @Override // X.InterfaceC811130Vl6
    public final void onCancel() {
        this.LJ = true;
        C0IGY c0igy = this.LIZIZ;
        if (c0igy != null) {
            c0igy.onCancel();
        }
    }

    @Override // X.C0VA4
    public final void onResume() {
        Activity activity;
        if (this.LJ && (activity = this.LIZ) != null) {
            activity.onBackPressed();
        }
        this.LJ = false;
    }

    @Override // X.C0VA4
    public final String LJFF() {
        C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
        return "95";
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Vko] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(WXAuth.class, "callBack", "getCallBack()Lcom/ss/android/ugc/aweme/wxapi/WXEntryActivity$OnWXLoginCallBack;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LJI = new KProperty[]{mutablePropertyReference1Impl};
        LJFF = new Object() { // from class: X.0Vko
        };
        C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
        LJII = "wx76fdd06dde311af3";
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS317S0000000_19.get$arr$(5));
    }

    @Override // X.C0VA4
    public final void auth() {
        LJFF.getClass();
        IWXAPI value = LJIIIIZZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!value.isWXAppInstalled()) {
            DmtToast.makeNegativeToast(this.LIZ, "您还未安装微信客户端").show();
            C0IGY c0igy = this.LIZIZ;
            if (c0igy != null) {
                c0igy.onCancel();
            }
        }
        SendAuth.Req req = new SendAuth.Req();
        req.scope = "snsapi_userinfo";
        req.state = "diandi_wx_login";
        AppJumpEntry.checkStartActivityAuth(TokenCert.Companion.with("bpea-account_login_wechat_authorize"), null, new ALambdaS903S0100000_19(req, 0));
    }

    @Override // X.InterfaceC811130Vl6
    public final void onSuccess(String str) {
        C467970IGq c467970IGq = new C467970IGq();
        c467970IGq.LIZLLL = str;
        c467970IGq.LJFF = this.LIZJ;
        LJFF();
        c467970IGq.LJI = "95";
        ThirdPartyAuthInfo thirdPartyAuthInfoLIZ = c467970IGq.LIZ();
        C0IGY c0igy = this.LIZIZ;
        if (c0igy != null) {
            Intrinsics.checkNotNull(thirdPartyAuthInfoLIZ);
            c0igy.QB(thirdPartyAuthInfoLIZ);
        }
    }

    @Override // X.InterfaceC811130Vl6
    public final void onError(int i, String str) {
        C0IGY c0igy = this.LIZIZ;
        if (c0igy != null) {
            c0igy.onError(i, str);
        }
    }

    @Override // X.C0VA4
    public final void onActivityResult(int i, int i2, Intent intent) {
        C0IGY c0igy;
        if (i2 == 0 && C0IGZ.LIZ(i) && (c0igy = this.LIZIZ) != null) {
            c0igy.onCancel();
        }
    }

    @Override // X.C0VA4
    public final void LIZLLL(Activity activity, C0IGY result, String platform) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.LIZ = activity;
        this.LIZIZ = result;
        this.LIZJ = platform;
        C467930IGm c467930IGm = this.LIZLLL;
        KProperty<Object> property = LJI[0];
        c467930IGm.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        WXEntryActivity.a = (InterfaceC811130Vl6) c467930IGm.LIZ.get();
        this.LJ = false;
    }
}
