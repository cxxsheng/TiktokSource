package com.aweme.account.toutiaoauth;

import X.C0HN0;
import X.C0IGY;
import X.C0IGZ;
import X.C0VA4;
import X.C0VKN;
import X.C0VXD;
import X.C467930IGm;
import X.C467970IGq;
import X.C697802hB;
import X.C697902hC;
import X.C810910Vkk;
import X.C811000Vkt;
import X.InterfaceC810960Vkp;
import Y.AObjectS191S0200000_19;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.aweme.account.toutiaoauth.BaseTouTiaoAuth;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.SoftReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes13.dex */
public class BaseTouTiaoAuth implements C0VA4, InterfaceC810960Vkp {
    public static final /* synthetic */ KProperty<Object>[] LJII;
    public C811000Vkt LIZ;
    public boolean LIZLLL;
    public Activity LJFF;
    public C0IGY LJI;
    public final C467930IGm LIZIZ = new C467930IGm(new ALambdaS850S0100000_19(this, 0));
    public final String LIZJ = "toutiao_v2";
    public boolean LJ = true;

    @Override // X.C0VA4
    public final String LIZ() {
        return "toutiao";
    }

    @Override // X.C0VA4
    public final String LIZJ() {
        return "今日头条";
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
        this.LJFF = null;
        this.LJI = null;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(BaseTouTiaoAuth.class, "listener", "getListener()Lcom/ss/android/ugc/aweme/ttopenapi/TouTiao$ITTAuthorizeResultListener;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LJII = new KProperty[]{mutablePropertyReference1Impl};
    }

    @Override // X.C0VA4
    public final String LJFF() {
        C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
        return "414";
    }

    @Override // X.C0VA4
    public final void onResume() {
        boolean z = this.LJ;
        if (z) {
            this.LJ = false;
        } else {
            if (!z) {
                Worker.postMain(new Runnable() { // from class: X.0Vkj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0IGY c0igy;
                        BaseTouTiaoAuth baseTouTiaoAuth = this.a;
                        if (baseTouTiaoAuth.LIZLLL && (c0igy = baseTouTiaoAuth.LJI) != null) {
                            c0igy.onCancel();
                        }
                    }
                }, 1000);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // X.C0VA4
    public final void auth() {
        Activity activity = this.LJFF;
        if (activity != null) {
            C811000Vkt c811000Vkt = this.LIZ;
            if (c811000Vkt == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mOpenApi");
                c811000Vkt = null;
            }
            C467930IGm c467930IGm = this.LIZIZ;
            KProperty<Object> property = LJII[0];
            c467930IGm.getClass();
            Intrinsics.checkNotNullParameter(property, "property");
            Object obj = c467930IGm.LIZ.get();
            try {
                if (obj == null) {
                    C810910Vkk.LIZ = null;
                } else {
                    C810910Vkk.LIZ = new SoftReference<>(obj);
                }
                C0VKN c0vkn = new C0VKN();
                c0vkn.LJIIIZ = "user_info";
                c0vkn.LJ = "";
                c0vkn.LIZLLL = "com.ss.android.ugc.aweme.ttopenapi.TtEntryActivity";
                if (C0HN0.LIZ(activity)) {
                    AppJumpEntry.checkStartActivityAuth(TokenCert.with("bpea-account_login_toutiao_authorize"), null, new AObjectS191S0200000_19(c0vkn, c811000Vkt, 10));
                } else {
                    C810910Vkk.LIZJ(activity, c0vkn);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tto.tou2", "aut5", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            }
            this.LIZLLL = true;
            return;
        }
        C0IGY c0igy = this.LJI;
        if (c0igy != null) {
            c0igy.onError(-100000, "activity is null!");
        }
    }

    @Override // X.C0VA4
    public final void onActivityResult(int i, int i2, Intent intent) {
        C0IGY c0igy;
        if (i2 == 0 && C0IGZ.LIZ(i) && (c0igy = this.LJI) != null) {
            c0igy.onCancel();
        }
    }

    @Override // X.C0VA4
    public final void LIZLLL(Activity activity, C0IGY result, String platform) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.LJFF = activity;
        this.LJI = result;
        C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
        C697902hC c697902hC = new C697902hC("fc169c8d3a2eec4a");
        if (!TextUtils.isEmpty("fc169c8d3a2eec4a")) {
            C697802hB.LIZ = c697902hC;
            C697802hB.LIZIZ.set(true);
        }
        C811000Vkt c811000VktLIZ = C697802hB.LIZ(activity.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(c811000VktLIZ, "create(...)");
        this.LIZ = c811000VktLIZ;
        this.LIZLLL = false;
        this.LJ = true;
    }

    @Override // X.InterfaceC810960Vkp
    public void LIZIZ(int i, String str, String str2, boolean z) {
        if (z) {
            this.LIZLLL = false;
            C0IGY c0igy = this.LJI;
            if (c0igy != null) {
                C467970IGq c467970IGq = new C467970IGq();
                c467970IGq.LIZLLL = str;
                c467970IGq.LJFF = "toutiao_v2";
                LJFF();
                c467970IGq.LJI = "414";
                ThirdPartyAuthInfo thirdPartyAuthInfoLIZ = c467970IGq.LIZ();
                Intrinsics.checkNotNullExpressionValue(thirdPartyAuthInfoLIZ, "build(...)");
                c0igy.QB(thirdPartyAuthInfoLIZ);
                return;
            }
            return;
        }
        if (!z) {
            if (i == -2) {
                return;
            }
            this.LIZLLL = false;
            C0IGY c0igy2 = this.LJI;
            if (c0igy2 == null) {
                return;
            }
            c0igy2.onError(i, str2);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }
}
