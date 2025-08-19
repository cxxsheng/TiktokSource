package X;

import O.O;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.hihonor.cloudservice.oaid.IOAIDService;

/* renamed from: X.0ICd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466800ICd extends C0ICX<IOAIDService> {
    public final C0IDJ LIZJ;
    public final C0IDI LIZLLL;

    @Override // X.C0ICX
    public final InterfaceC466890ICm<IOAIDService, String> LIZLLL() {
        return new C466850ICi(this);
    }

    public C466800ICd() {
        super("com.hihonor.id");
        this.LIZJ = new C0IDJ();
        this.LIZLLL = new C0IDI();
    }

    @Override // X.C0ICX
    public final Intent LIZJ(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.hihonor.id.HnOaIdService");
        intent.setPackage("com.hihonor.id");
        return intent;
    }

    @Override // X.C0ICX, X.InterfaceC467160IDn
    public final C0IDP LIZ(Context context) {
        Object[] objArr = {context};
        if (!(HeliosOptimize.shouldSkip(9000001, this, objArr) | HeliosOptimize.shouldSkip(9000001, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Context;)Lcom/ss/android/deviceregister/base/OaidApi$Result;");
            extraInfo.setHashTokenValue(2122650712);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(9000001, "com/ss/android/deviceregister/base/HonorOaidImpl", "getOaid", this, objArr, "com.ss.android.deviceregister.base.OaidApi$Result", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                return (C0IDP) resultPreInvoke.getReturnValue();
            }
        }
        C0IDP c0idp = new C0IDP();
        try {
            new C466820ICf(context, LIZJ(context), new C466850ICi(this)).LIZ();
            c0idp.LIZ = this.LIZJ.a;
            c0idp.LIZIZ = this.LIZLLL.a;
            C21655719iK.LIZ(O.C("honor# getOaid ", c0idp.LIZ));
            return c0idp;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.ba.HonorOaidImpl", "goa", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return c0idp;
        }
    }
}
