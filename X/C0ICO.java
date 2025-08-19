package X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.IBinder;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.hms.api.HuaweiApiAvailability;

/* renamed from: X.0ICO, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0ICO implements C0IDQ {
    public static final C0ICT LIZ = new AbstractC442510HGs<Boolean>() { // from class: X.0ICT
        @Override // X.AbstractC442510HGs
        public final Boolean LIZ(Object[] objArr) {
            boolean z = false;
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(((Context) objArr[0]).getPackageManager(), HuaweiApiAvailability.SERVICES_PACKAGE, 128) != null) {
                    z = true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdinstall.oaid.Oaid", "isPackageExisted", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(z);
        }
    };

    public static String LIZJ(ContentResolver contentResolver, String str) {
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class)) {
            return Settings.Global.getString(contentResolver, str);
        }
        Object[] objArr = {contentResolver, str};
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class, objArr)) {
            return Settings.Global.getString(contentResolver, str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1093507711);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String string = Settings.Global.getString(contentResolver, str);
        heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, string, extraInfo, true);
        return string;
    }

    @Override // X.C0IDQ
    public final String getName() {
        return "Huawei";
    }

    @Override // X.C0IDQ
    public final boolean LIZIZ(Context context) {
        if (context == null) {
            return false;
        }
        return LIZ.LIZIZ(context).booleanValue();
    }

    @Override // X.C0IDQ
    public final C467070IDe LIZ(Context context) {
        int i = 0;
        Object[] objArr = {context};
        if (!(HeliosOptimize.shouldSkip(9000002, this, objArr) | HeliosOptimize.shouldSkip(9000002, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Context;)Lcom/bytedance/bdinstall/oaid/HWOaidImpl$HWOaid;");
            extraInfo.setHashTokenValue(-1093507711);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(9000002, "com/bytedance/bdinstall/oaid/HWOaidImpl", "getOaid", this, objArr, "com.bytedance.bdinstall.oaid.HWOaidImpl$HWOaid", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                return (C467070IDe) resultPreInvoke.getReturnValue();
            }
        }
        C0IDO c0ido = new C0IDO();
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                String strLIZJ = LIZJ(context.getContentResolver(), "pps_oaid");
                String strLIZJ2 = LIZJ(context.getContentResolver(), "pps_track_limit");
                if (!TextUtils.isEmpty(strLIZJ)) {
                    c0ido.LIZ = strLIZJ;
                    c0ido.LIZIZ = Boolean.parseBoolean(strLIZJ2);
                    c0ido.LIZJ = 202003021704L;
                    return c0ido;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdinstall.oaid.HWOaidImpl", "goa", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        Pair pair = (Pair) new C466830ICg(context, new Intent("com.uodis.opendevice.OPENIDS_SERVICE").setPackage(HuaweiApiAvailability.SERVICES_PACKAGE), new InterfaceC466880ICl<C0IDR, Pair<String, Boolean>>() { // from class: X.0IDC
            /* JADX WARN: Type inference failed for: r1v0, types: [X.0IDR, android.os.IInterface] */
            @Override // X.InterfaceC466880ICl
            public final C0IDR LIZ(IBinder iBinder) {
                if (iBinder == null) {
                    return null;
                }
                ?? QueryLocalInterface = iBinder.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                if (QueryLocalInterface != 0 && (QueryLocalInterface instanceof C0IDR)) {
                    return QueryLocalInterface;
                }
                return new C0IDE(iBinder);
            }

            @Override // X.InterfaceC466880ICl
            public final Pair<String, Boolean> LIZIZ(C0IDR c0idr) {
                C0IDR c0idr2 = c0idr;
                if (c0idr2 == null) {
                    return null;
                }
                return new Pair<>(c0idr2.LLFZ(), Boolean.valueOf(c0idr2.LLJIJIL()));
            }
        }).LIZ();
        if (pair == null) {
            return c0ido;
        }
        c0ido.LIZ = (String) pair.first;
        c0ido.LIZIZ = ((Boolean) pair.second).booleanValue();
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), HuaweiApiAvailability.SERVICES_PACKAGE, 0);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                i = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.oaid.HWOaidImpl", "getHwIdVersionCode", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        c0ido.LIZJ = i;
        return c0ido;
    }
}
