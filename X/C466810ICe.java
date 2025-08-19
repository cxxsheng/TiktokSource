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

/* renamed from: X.0ICe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466810ICe extends C0ICW<C0IDM> {
    public final C0IDL LIZJ;
    public final C0IDK LIZLLL;

    @Override // X.C0IDQ
    public final String getName() {
        return "HONOR";
    }

    @Override // X.C0ICW
    public final InterfaceC466880ICl<C0IDM, String> LIZLLL() {
        return new C466840ICh(this);
    }

    public C466810ICe() {
        super("com.hihonor.id");
        this.LIZJ = new C0IDL();
        this.LIZLLL = new C0IDK();
    }

    @Override // X.C0ICW
    public final Intent LIZJ(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.hihonor.id.HnOaIdService");
        intent.setPackage("com.hihonor.id");
        return intent;
    }

    @Override // X.C0ICW, X.C0IDQ
    public final C467070IDe LIZ(Context context) {
        Object[] objArr = {context};
        if (!(HeliosOptimize.shouldSkip(9000002, this, objArr) | HeliosOptimize.shouldSkip(9000002, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Context;)Lcom/bytedance/bdinstall/oaid/OaidApi$Result;");
            extraInfo.setHashTokenValue(66382390);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(9000002, "com/bytedance/bdinstall/oaid/HonorOaidImpl", "getOaid", this, objArr, "com.bytedance.bdinstall.oaid.OaidApi$Result", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                return (C467070IDe) resultPreInvoke.getReturnValue();
            }
        }
        C467070IDe c467070IDe = new C467070IDe();
        try {
            new C466830ICg(context, LIZJ(context), new C466840ICh(this)).LIZ();
            c467070IDe.LIZ = this.LIZJ.a;
            c467070IDe.LIZIZ = this.LIZLLL.a;
            C0I9Q.LIZ(O.C("honor# getOaid ", c467070IDe.LIZ));
            return c467070IDe;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.oaid.HonorOaidImpl", "goa", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return c467070IDe;
        }
    }
}
