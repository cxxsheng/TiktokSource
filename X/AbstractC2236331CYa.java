package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.diafrequency.DialogFrequencySaveKeva;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.example.ug.explore.api.DialogKey;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CYa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2236331CYa {
    public final JsonObject LIZ;
    public final String LIZIZ;
    public final Map<String, ? extends C405710Fok> LIZJ;

    public AbstractC2236331CYa(JsonObject jsonObject, String TAG) {
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        this.LIZ = jsonObject;
        this.LIZIZ = TAG;
        this.LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to("alert_show_frequency", new C405710Fok() { // from class: X.0Ftn
            @Override // X.C405710Fok
            public final boolean LIZ(String info, C405700Foj c405700Foj) {
                int i;
                HashSet<Long> hashSetLIZ;
                Intrinsics.checkNotNullParameter(info, "info");
                for (C408850Fto infoModel : (List) GsonProtectorUtils.fromJson(new Gson(), info, new TypeToken<List<? extends C408850Fto>>() { // from class: X.089Y
                }.getType())) {
                    Intrinsics.checkNotNullParameter(infoModel, "infoModel");
                    if (c405700Foj != null && (hashSetLIZ = c405700Foj.LIZ()) != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - (infoModel.LIZJ() * 86400000);
                        Iterator<Long> it = hashSetLIZ.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        i = 0;
                        while (it.hasNext()) {
                            Long next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            long jLongValue = next.longValue();
                            if (jCurrentTimeMillis2 <= jLongValue && jLongValue <= jCurrentTimeMillis) {
                                i++;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    if (i >= infoModel.LIZIZ()) {
                        return false;
                    }
                }
                return true;
            }
        }), TuplesKt.to("alert_hide", new C405710Fok() { // from class: X.0HT1
            @Override // X.C405710Fok
            public final boolean LIZ(String info, C405700Foj c405700Foj) {
                long jLongValue;
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
                Intrinsics.checkNotNullParameter(info, "info");
                for (C2046207tB infoModel : (List) GsonProtectorUtils.fromJson(new Gson(), info, new TypeToken<List<? extends C2046207tB>>() { // from class: X.089X
                }.getType())) {
                    Intrinsics.checkNotNullParameter(infoModel, "infoModel");
                    int iLIZJ = infoModel.LIZJ();
                    if (iLIZJ != 1) {
                        if (iLIZJ == 2 && c405700Foj != null) {
                            if ((System.currentTimeMillis() - c405700Foj.LIZIZ()) / 86400000 < infoModel.LIZ()) {
                                return false;
                            }
                        }
                    } else {
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        PackageManager packageManager = applicationContext.getPackageManager();
                        if (packageManager != null && (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, applicationContext.getPackageName(), 0)) != null) {
                            if (!HeliosOptimize.shouldSkip(101325, packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo)) {
                                Object[] objArr = new Object[0];
                                if (!HeliosOptimize.shouldSkip(101325, packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo, objArr)) {
                                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                                    ExtraInfo extraInfo = new ExtraInfo(false, "J");
                                    extraInfo.setHashTokenValue(-1848417467);
                                    extraInfo.psm = 1;
                                    Result resultPreInvoke = heliosApiHook.preInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo, objArr, "long", extraInfo);
                                    if (resultPreInvoke.isIntercept()) {
                                        heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                                        jLongValue = ((Long) resultPreInvoke.getReturnValue()).longValue();
                                    } else {
                                        jLongValue = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.firstInstallTime;
                                        heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo, objArr, Long.valueOf(jLongValue), extraInfo, true);
                                    }
                                }
                            }
                            jLongValue = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.firstInstallTime;
                        } else {
                            jLongValue = 0;
                        }
                        if ((System.currentTimeMillis() - jLongValue) / 86400000 < infoModel.LIZ()) {
                            return false;
                        }
                    }
                }
                return true;
            }
        }), TuplesKt.to("times_not_agree", new C405710Fok() { // from class: X.0Foh
            @Override // X.C405710Fok
            public final boolean LIZ(String info, C405700Foj c405700Foj) {
                Intrinsics.checkNotNullParameter(info, "info");
                C405660Fof c405660Fof = (C405660Fof) GsonProtectorUtils.fromJson(new Gson(), info, new TypeToken<C405660Fof>() { // from class: X.0Foi
                }.getType());
                if (c405700Foj != null && c405700Foj.LIZJ() >= c405660Fof.LIZIZ()) {
                    return false;
                }
                return true;
            }
        }));
    }

    public boolean LIZ(DialogKey dialogKey, boolean z) {
        JsonObject asJsonObject;
        JsonElement jsonElement;
        HashMap map;
        Intrinsics.checkNotNullParameter(dialogKey, "dialogKey");
        C2236351CYc.LIZ(dialogKey);
        JsonObject jsonObject = this.LIZ;
        if (jsonObject != null && (asJsonObject = jsonObject.getAsJsonObject(dialogKey.getValue())) != null && (jsonElement = asJsonObject.get("default")) != null && (map = (HashMap) AnonymousClass0202.LIZ(new HashMap().getClass(), jsonElement)) != null) {
            C405700Foj c405700Foj = (C405700Foj) AnonymousClass0202.LIZ(C405700Foj.class, DialogFrequencySaveKeva.LIZ(dialogKey));
            for (String str : map.keySet()) {
                C405710Fok c405710Fok = this.LIZJ.get(str);
                if (c405710Fok != null && !c405710Fok.LIZ(String.valueOf(map.get(str)), c405700Foj)) {
                    String str2 = this.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dialog checkout failed, the dialog is ");
                    sb.append(dialogKey);
                    sb.append(", failed for strategy ");
                    sb.append(str);
                    CrashlyticsWrapper.log(4, str2, StringBuilderCache.release(sb));
                    return false;
                }
            }
            return true;
        }
        return z;
    }
}
