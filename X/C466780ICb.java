package X;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.provider.Settings;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ICb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466780ICb extends C0ICW<InterfaceC467100IDh> {
    public final Context LIZJ;

    public static String LJ(ContentResolver contentResolver) {
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class)) {
            return Settings.Global.getString(contentResolver, "coolos.oaid");
        }
        Object[] objArr = {contentResolver, "coolos.oaid"};
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class, objArr)) {
            return Settings.Global.getString(contentResolver, "coolos.oaid");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(1214495990);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String string = Settings.Global.getString(contentResolver, "coolos.oaid");
        heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, string, extraInfo, true);
        return string;
    }

    @Override // X.C0IDQ
    public final String getName() {
        return "coolpad";
    }

    @Override // X.C0ICW
    public final InterfaceC466880ICl<InterfaceC467100IDh, String> LIZLLL() {
        return new InterfaceC466880ICl<InterfaceC467100IDh, String>() { // from class: X.0ICn
            /* JADX WARN: Type inference failed for: r1v0, types: [X.0IDh, android.os.IInterface] */
            @Override // X.InterfaceC466880ICl
            public final InterfaceC467100IDh LIZ(IBinder iBinder) {
                if (iBinder == null) {
                    return null;
                }
                ?? QueryLocalInterface = iBinder.queryLocalInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                if (QueryLocalInterface != 0 && (QueryLocalInterface instanceof InterfaceC467100IDh)) {
                    return QueryLocalInterface;
                }
                return new C466920ICp(iBinder);
            }

            @Override // X.InterfaceC466880ICl
            public final String LIZIZ(InterfaceC467100IDh interfaceC467100IDh) {
                InterfaceC467100IDh interfaceC467100IDh2 = interfaceC467100IDh;
                if (interfaceC467100IDh2 == null) {
                    return null;
                }
                return interfaceC467100IDh2.LLIIII(this.LIZ.LIZJ.getPackageName());
            }
        };
    }

    public C466780ICb(Context context) {
        super("com.coolpad.deviceidsupport");
        this.LIZJ = context;
    }

    @Override // X.C0ICW
    public final Intent LIZJ(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
        return intent;
    }

    @Override // X.C0ICW, X.C0IDQ
    public final C467070IDe LIZ(Context context) {
        Object[] objArr = {context};
        if (!(HeliosOptimize.shouldSkip(9000002, this, objArr) | HeliosOptimize.shouldSkip(9000002, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Context;)Lcom/bytedance/bdinstall/oaid/OaidApi$Result;");
            extraInfo.setHashTokenValue(1214495990);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(9000002, "com/bytedance/bdinstall/oaid/CoolpadOaidImpl", "getOaid", this, objArr, "com.bytedance.bdinstall.oaid.OaidApi$Result", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                return (C467070IDe) resultPreInvoke.getReturnValue();
            }
        }
        try {
            String strLJ = LJ(context.getContentResolver());
            if (!TextUtils.isEmpty(strLJ)) {
                C467070IDe c467070IDe = new C467070IDe();
                c467070IDe.LIZ = strLJ;
                return c467070IDe;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdinstall.oaid.CoolpadOaidImpl", "goa", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return super.LIZ(context);
    }
}
