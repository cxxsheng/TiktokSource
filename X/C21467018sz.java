package X;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.provider.Settings;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.model.SdkAbTestParams;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* renamed from: X.18sz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21467018sz {
    public static final JSONObject LIZ;

    public static Context LIZIZ() {
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null);
        if (iAppContextDepend == null) {
            return null;
        }
        return iAppContextDepend.getApplicationContext();
    }

    static {
        int i;
        Integer numValueOf;
        Integer numValueOf2;
        Context applicationContext;
        ActivityManager activityManager;
        BufferedReader bufferedReader;
        int i2;
        JSONObject jSONObject = new JSONObject();
        String[] strArr = {"/system/bin/su", "/system/xbin/su", "/system/sbin/su", "/sbin/su", "/vendor/bin/su"};
        char c = 0;
        int i3 = 0;
        while (true) {
            if (i3 < 5) {
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.RewardedAdDeviceUtils", "isRoot", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (!new File(strArr[i3]).exists()) {
                    i3++;
                } else {
                    i = 1;
                    break;
                }
            } else {
                i = 0;
                break;
            }
        }
        jSONObject.put("rooted", i);
        jSONObject.put("rom_version", C442330HGa.LIZJ());
        jSONObject.put("screen_height", UIUtils.getScreenHeight(LIZIZ()));
        jSONObject.put("screen_width", UIUtils.getScreenWidth(LIZIZ()));
        Object objValueOf = null;
        if (BDAServiceManager.getService(AbstractC21454518qy.class, null) != null) {
            numValueOf = Integer.valueOf(C444440HOd.LIZIZ());
        } else {
            numValueOf = null;
        }
        jSONObject.put("cpu_core_num", numValueOf);
        if (BDAServiceManager.getService(AbstractC21454518qy.class, null) != null) {
            int iCoerceAtLeast = C444440HOd.LIZIZ;
            if (iCoerceAtLeast <= 0) {
                int iLIZIZ = C444440HOd.LIZIZ();
                int i4 = 0;
                iCoerceAtLeast = -1;
                while (i4 < iLIZIZ) {
                    Object[] objArr = new Object[1];
                    objArr[c] = Integer.valueOf(i4);
                    String str = String.format("/sys/devices/system/cpu/cpu%d/cpufreq/cpuinfo_max_freq", Arrays.copyOf(objArr, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(str)));
                        try {
                            String line = bufferedReader.readLine();
                            Intrinsics.checkNotNullExpressionValue(line, "bufferedReader.readLine()");
                            i2 = Integer.parseInt(line);
                        } catch (Throwable th) {
                            try {
                                CatcherTrace.reportThrowable(th, "c.s.a.exc.ut.RewardedAdCpuUtils", "gcpmaxfre1khz", "java/lang/Throwable", ProfileManager.VERSION);
                                i2 = -1;
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    CatcherTrace.reportThrowable(th, "c.s.a.exc.ut.RewardedAdCpuUtils", "gcpmaxfre1khz", "java/lang/Throwable", ProfileManager.VERSION);
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    i4++;
                                    c = 0;
                                } catch (Throwable th3) {
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                            throw th3;
                                        } catch (Throwable th4) {
                                            CatcherTrace.reportThrowable(th4, "c.s.a.exc.ut.RewardedAdCpuUtils", "gcpmaxfre1khz", "java/lang/Throwable", ProfileManager.VERSION);
                                            throw th3;
                                        }
                                    }
                                    throw th3;
                                }
                            }
                        }
                        iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast, i2);
                    } catch (Throwable th5) {
                        th = th5;
                        bufferedReader = null;
                    }
                    try {
                        bufferedReader.close();
                    } catch (Throwable th6) {
                        CatcherTrace.reportThrowable(th6, "c.s.a.exc.ut.RewardedAdCpuUtils", "gcpmaxfre1khz", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    i4++;
                    c = 0;
                }
                C444440HOd.LIZIZ = iCoerceAtLeast;
            }
            numValueOf2 = Integer.valueOf(iCoerceAtLeast);
        } else {
            numValueOf2 = null;
        }
        jSONObject.put("cpu_max_freq_khz", numValueOf2);
        if (BDAServiceManager.getService(AbstractC21454518qy.class, null) != null) {
            int i5 = C444440HOd.LIZ;
            IAppContextDepend iAppContextDepend = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null);
            if (iAppContextDepend != null) {
                applicationContext = iAppContextDepend.getApplicationContext();
            } else {
                applicationContext = null;
            }
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (applicationContext != null) {
                objValueOf = applicationContext.getSystemService("activity");
            }
            if ((objValueOf instanceof ActivityManager) && (activityManager = (ActivityManager) objValueOf) != null) {
                activityManager.getMemoryInfo(memoryInfo);
            }
            objValueOf = Long.valueOf(memoryInfo.totalMem);
        }
        jSONObject.put("total_mem", objValueOf);
        LIZ = jSONObject;
    }

    public static void LIZ(VideoAd videoAd, String label, JSONObject jSONObject) {
        SdkAbTestParams sdkAbTestParams;
        SdkAbTestParams sdkAbTestParams2;
        List<String> listLIZLLL;
        ContentResolver contentResolver;
        int i;
        int integer;
        JSONObject downloadInfo;
        C13E7 c13e7LJI;
        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(label, "label");
        if (videoAd != null && (sdkAbTestParams = videoAd.getSdkAbTestParams()) != null && sdkAbTestParams.LIZJ() && (sdkAbTestParams2 = videoAd.getSdkAbTestParams()) != null && (listLIZLLL = sdkAbTestParams2.LIZLLL()) != null && listLIZLLL.contains(label) && jSONObject != null) {
            JSONObject jSONObject2 = new JSONObject();
            ExtensionsKt.putAll(jSONObject2, LIZ);
            Context contextLIZIZ = LIZIZ();
            if (contextLIZIZ == null) {
                contentResolver = null;
            } else {
                try {
                    contentResolver = contextLIZIZ.getContentResolver();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.RewardedAdDeviceUtils", "gscrbri", "java/lang/Exception", ProfileManager.VERSION);
                    i = -1;
                }
            }
            i = Settings.System.getInt(contentResolver, "screen_brightness");
            float f = i;
            try {
                resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.exc.ut.RewardedAdDeviceUtils", "getScreenBrightnessMax", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem != null && (numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "config_screenBrightnessSettingMaximum", "integer", "android"))) != null && numValueOf.intValue() != 0) {
                integer = resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getInteger(numValueOf.intValue());
            } else {
                integer = 255;
            }
            jSONObject2.put("screen_bright_pct", Float.valueOf(f / integer));
            InterfaceC21454918r2 interfaceC21454918r2 = (InterfaceC21454918r2) BDAServiceManager.getService(InterfaceC21454918r2.class, null);
            if (interfaceC21454918r2 != null) {
                downloadInfo = interfaceC21454918r2.getDownloadInfo();
            } else {
                downloadInfo = null;
            }
            jSONObject2.put("space_info", downloadInfo);
            C1220500hkz.LIZ(LIZIZ());
            jSONObject2.put("is_charging", C1220500hkz.LIZIZ ? 1 : 0);
            C1220500hkz.LIZ(LIZIZ());
            jSONObject2.put("battery_remaining_pct", C1220500hkz.LIZJ);
            if (BDAServiceManager.getService(AbstractC21454518qy.class, null) != null && (c13e7LJI = AbstractC21454518qy.LJI()) != null) {
                jSONObject2.put("ssid", c13e7LJI.LIZIZ());
                jSONObject2.put("wifi_mac", c13e7LJI.LIZ());
            }
            jSONObject.put("device_info", jSONObject2);
        }
    }
}
