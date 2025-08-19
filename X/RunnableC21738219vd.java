package X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.RemoteException;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.google.ar.core.ArCoreApk;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19vd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class RunnableC21738219vd implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;
    public final /* synthetic */ InterfaceC21738419vf b;
    public final /* synthetic */ C21738919vk c;

    public RunnableC21738219vd(C21738919vk c21738919vk, Context context, InterfaceC21738419vf interfaceC21738419vf) {
        this.c = c21738919vk;
        this.a = context;
        this.b = interfaceC21738419vf;
    }

    public static String LIZ(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1948430817);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = applicationInfo.packageName;
        heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, str, extraInfo, true);
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.19ve] */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            InterfaceC21737819vZ interfaceC21737819vZ = this.c.LIZJ;
            String strLIZ = LIZ(this.a.getApplicationInfo());
            Bundle bundle = new Bundle();
            bundle.putCharSequence("package.name", "com.google.ar.core");
            interfaceC21737819vZ.LJJLI(strLIZ, bundle, new AbstractBinderC21738619vh() { // from class: X.19ve
                @Override // X.InterfaceC21738719vi
                public final void LJIIIZ(Bundle bundle2) {
                }

                @Override // X.InterfaceC21738719vi
                public final void LJIIIIZZ(Bundle bundle2) {
                    int i = bundle2.getInt("error.code", -100);
                    if (i != -5) {
                        if (i != -3) {
                            if (i != 0) {
                                this.a.b.LIZ(ArCoreApk.Availability.UNKNOWN_ERROR);
                                return;
                            } else {
                                this.a.b.LIZ(ArCoreApk.Availability.SUPPORTED_NOT_INSTALLED);
                                return;
                            }
                        }
                        this.a.b.LIZ(ArCoreApk.Availability.UNKNOWN_ERROR);
                        return;
                    }
                    this.a.b.LIZ(ArCoreApk.Availability.UNSUPPORTED_DEVICE_NOT_CAPABLE);
                }
            });
        } catch (RemoteException unused) {
            this.b.LIZ(ArCoreApk.Availability.UNKNOWN_ERROR);
        }
    }
}
