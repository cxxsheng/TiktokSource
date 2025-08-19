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

/* renamed from: X.0ICW, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0ICW<SERVICE> implements C0IDQ {
    public final String LIZ;
    public final C0ICV LIZIZ = new AbstractC442510HGs<Boolean>() { // from class: X.0ICV
        @Override // X.AbstractC442510HGs
        public final Boolean LIZ(Object[] objArr) {
            boolean z = false;
            Context context = (Context) objArr[0];
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), this.LIZJ.LIZ, 128) != null) {
                    z = true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdinstall.oaid.Oaid", "isPackageExisted", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(z);
        }
    };

    public abstract Intent LIZJ(Context context);

    public abstract InterfaceC466880ICl<SERVICE, String> LIZLLL();

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ICV] */
    public C0ICW(String str) {
        this.LIZ = str;
    }

    @Override // X.C0IDQ
    public final boolean LIZIZ(Context context) {
        if (context == null) {
            return false;
        }
        return LIZIZ(context).booleanValue();
    }

    @Override // X.C0IDQ
    public C467070IDe LIZ(Context context) {
        Object[] objArr = {context};
        if (!(HeliosOptimize.shouldSkip(9000002, this, objArr) | HeliosOptimize.shouldSkip(9000002, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Context;)Lcom/bytedance/bdinstall/oaid/OaidApi$Result;");
            extraInfo.setHashTokenValue(2091238289);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(9000002, "com/bytedance/bdinstall/oaid/BaseOaidImpl", "getOaid", this, objArr, "com.bytedance.bdinstall.oaid.OaidApi$Result", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                return (C467070IDe) resultPreInvoke.getReturnValue();
            }
        }
        String str = (String) new C466830ICg(context, LIZJ(context), LIZLLL()).LIZ();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C467070IDe c467070IDe = new C467070IDe();
        c467070IDe.LIZ = str;
        return c467070IDe;
    }
}
