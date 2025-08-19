package X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ICX, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0ICX<SERVICE> implements InterfaceC467160IDn {
    public final String LIZ;
    public final C0ICY LIZIZ = new AbstractC442360HGd<Boolean>() { // from class: X.0ICY
        @Override // X.AbstractC442360HGd
        public final Boolean LIZ(Object[] objArr) {
            boolean z = false;
            Context context = (Context) objArr[0];
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), this.LIZJ.LIZ, 128) != null) {
                    z = true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dev4.ba.OaidWrapper", "isPackageExisted", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(z);
        }
    };

    public abstract Intent LIZJ(Context context);

    public abstract InterfaceC466890ICm<SERVICE, String> LIZLLL();

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ICY] */
    public C0ICX(String str) {
        this.LIZ = str;
    }

    @Override // X.InterfaceC467160IDn
    public final boolean LIZIZ(Context context) {
        if (context == null) {
            return false;
        }
        return LIZIZ(context).booleanValue();
    }

    @Override // X.InterfaceC467160IDn
    public C0IDP LIZ(Context context) {
        Object[] objArr = {context};
        if (!(HeliosOptimize.shouldSkip(9000001, this, objArr) | HeliosOptimize.shouldSkip(9000001, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Context;)Lcom/ss/android/deviceregister/base/OaidApi$Result;");
            extraInfo.setHashTokenValue(-1616831887);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(9000001, "com/ss/android/deviceregister/base/BaseOaidImpl", "getOaid", this, objArr, "com.ss.android.deviceregister.base.OaidApi$Result", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                return (C0IDP) resultPreInvoke.getReturnValue();
            }
        }
        String str = (String) new C466820ICf(context, LIZJ(context), LIZLLL()).LIZ();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C0IDP c0idp = new C0IDP();
        c0idp.LIZ = str;
        return c0idp;
    }
}
