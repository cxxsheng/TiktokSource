package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C585910Mri implements ICrashCallback {
    public static final C585910Mri a = new C585910Mri();

    @Override // com.bytedance.crash.ICrashCallback
    public final void onCrash(CrashType crashType, String str, Thread thread) {
        InterfaceC589760Mxv iHybridHostAppInfo;
        Context applicationContext;
        Intrinsics.checkNotNullParameter(crashType, "<unused var>");
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostAppInfo = iHybridHostServiceObtainECHostService.getIHybridHostAppInfo()) != null && (applicationContext = iHybridHostAppInfo.getApplicationContext()) != null) {
            SharedPreferences sharedPreferencesLIZLLL = C583750MoE.LIZLLL(applicationContext, "mall_stability_sp");
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Set<String> stringSet = sharedPreferencesLIZLLL.getStringSet("mall_crash_time", null);
            if (stringSet != null && stringSet.size() < 100) {
                linkedHashSet.addAll(stringSet);
            }
            linkedHashSet.add(String.valueOf(System.currentTimeMillis()));
            sharedPreferencesLIZLLL.edit().putStringSet("mall_crash_time", linkedHashSet).commit();
        }
    }
}
