package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ServiceManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0HVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446230HVa {
    public static Object LIZIZ() {
        IBinder iBinder;
        C0HTH.LIZ("ActivityUtils", "[getActivityTaskProxy]");
        IBinder service = ServiceManager.getService("activity_task");
        if (service != null) {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
            try {
                iBinder = (IBinder) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(IBinder.class, "getExtension", new Class[0]), service, new Object[0]);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.ut.ActivityUtils", "gext5", "java/lang/Throwable", ProfileManager.VERSION);
                C0HTH.LIZIZ("ActivityUtils", "[getExtension]exception:" + th.getLocalizedMessage());
                iBinder = null;
            }
            if (iBinder != null) {
                try {
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    iBinder.transact(1598968902, parcelObtain, parcelObtain2, 0);
                    String string = parcelObtain2.readString();
                    if (!TextUtils.isEmpty(string)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(string);
                        sb.append("$Stub");
                        objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb)), "asInterface", IBinder.class), null, new Object[]{iBinder});
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.all.ut.ActivityUtils", "asInterface", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[asInterface]exception:");
                    sb2.append(th2.getLocalizedMessage());
                    C0HTH.LIZIZ("ActivityUtils", StringBuilderCache.release(sb2));
                }
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                    return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                }
                C0HTH.LIZ("ActivityUtils", "[getActivityTaskProxy]throw exception because proxy is null");
                throw new RuntimeException("proxy is null");
            }
            C0HTH.LIZ("ActivityUtils", "[getActivityTaskProxy]throw exception because extension is null");
            throw new RuntimeException("extension is null");
        }
        C0HTH.LIZ("ActivityUtils", "[getActivityTaskProxy]throw exception because activityTask is null");
        throw new RuntimeException("activityTask is null");
    }

    public static String LIZ(Bundle bundle) {
        Set<String> setKeySet;
        if (bundle == null || (setKeySet = bundle.keySet()) == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str : setKeySet) {
            Object obj = bundle.get(str);
            if (obj instanceof Intent) {
                sb.append(String.format("%s--%s\n", str, LIZ(((Intent) obj).getExtras())));
            } else {
                sb.append(String.format("%s--%s\n", str, obj));
            }
        }
        return sb.toString();
    }

    public static String LIZJ(Context context, String str) {
        boolean z;
        Map<String, String> map;
        C0HTH.LIZ("ActivityUtils", "[getTopApp]");
        C446240HVb c446240HVbLJFF = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZLLL(context).LJFF();
        if (c446240HVbLJFF != null) {
            List<String> list = c446240HVbLJFF.LIZ;
            if (list != null && !list.isEmpty() && (map = c446240HVbLJFF.LIZIZ) != null && !map.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    Object objLIZIZ = LIZIZ();
                    Method methodLJ = C02ZK.LJ(objLIZIZ.getClass(), "getActivityConfigs", IBinder.class, String.class);
                    List<String> list2 = c446240HVbLJFF.LIZ;
                    if (!TextUtils.isEmpty(str)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[getTopApp]add ");
                        sb.append(str);
                        sb.append(" to curTopAppDetectList");
                        C0HTH.LIZ("ActivityUtils", StringBuilderCache.release(sb));
                        list2.add(str);
                    }
                    for (String str2 : list2) {
                        Bundle bundle = (Bundle) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLJ, objLIZIZ, new Object[]{null, str2});
                        if (bundle == null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[getTopApp]");
                            sb2.append(str2);
                            sb2.append(" is not top app because activityConfigs is null");
                            C0HTH.LIZ("ActivityUtils", StringBuilderCache.release(sb2));
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[getTopApp]");
                            sb3.append(str2);
                            sb3.append("'s activityConfigs:\n");
                            sb3.append(LIZ(bundle));
                            C0HTH.LIZ("ActivityUtils", StringBuilderCache.release(sb3));
                            for (String str3 : bundle.keySet()) {
                                if (c446240HVbLJFF.LIZIZ.containsKey(str3)) {
                                    String str4 = c446240HVbLJFF.LIZIZ.get(str3);
                                    if (!TextUtils.equals(str4, "any")) {
                                        if (TextUtils.equals(str4, String.valueOf(bundle.get(str3)))) {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("[getTopApp]return top app ");
                                            sb4.append(str2);
                                            sb4.append(" because ");
                                            sb4.append(str3);
                                            C0HTH.LIZ("ActivityUtils", StringBuilderCache.release(sb4));
                                            return str2;
                                        }
                                    } else {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("[getTopApp]return top app ");
                                        sb5.append(str2);
                                        sb5.append(" because activityConfigs contains ");
                                        sb5.append(str3);
                                        C0HTH.LIZ("ActivityUtils", StringBuilderCache.release(sb5));
                                        return str2;
                                    }
                                }
                            }
                        }
                    }
                    C0HTH.LIZ("ActivityUtils", "[getTopApp]return unknown");
                    return "unknown";
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.all.ut.ActivityUtils", "getTopApp", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("[getTopApp]exception:");
                    sb6.append(th.getLocalizedMessage());
                    C0HTH.LIZIZ("ActivityUtils", StringBuilderCache.release(sb6));
                    C0HTH.LJ("ActivityUtils", "[getTopApp]return failed");
                    return "failed";
                }
            }
        }
        C0HTH.LIZ("ActivityUtils", "[getTopApp]return null because topActivityDetectModel is invalid");
        return "default";
    }
}
