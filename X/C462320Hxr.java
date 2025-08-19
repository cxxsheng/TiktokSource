package X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogClipboardConfig;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hxr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462320Hxr {
    public static void LIZ(int i, String str, String str2, String str3, String str4, String str5) {
        int i2;
        if (Intrinsics.areEqual(str, "installed")) {
            SharePrefHelper sharePrefHelper = C462330Hxs.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("点击去打开, aid:");
            sb.append(str2);
            LuckyDogLogger.i("AppActivateHelper", StringBuilderCache.release(sb));
            LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
            String strValueOf = String.valueOf(luckyDogApiConfigManager.getAppId());
            Context appContext = luckyDogApiConfigManager.getAppContext();
            if (appContext != null) {
                ConcurrentHashMap<String, ServiceConnection> concurrentHashMap = C462330Hxs.LJIIIZ;
                if (concurrentHashMap.keySet().contains(str2)) {
                    ServiceConnection serviceConnection = concurrentHashMap.get(str2);
                    if (serviceConnection != null) {
                        appContext.unbindService(serviceConnection);
                    }
                    concurrentHashMap.remove(str2);
                }
                ConcurrentHashMap<String, String> concurrentHashMap2 = C462330Hxs.LJIIIIZZ;
                if (concurrentHashMap2.keySet().contains(str2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("remove map, key: [");
                    sb2.append(str2);
                    sb2.append(']');
                    LuckyDogLogger.i("AppActivateHelper", StringBuilderCache.release(sb2));
                    concurrentHashMap2.remove(str2);
                }
                Intent intent = new Intent();
                intent.setAction("com.bytedance.luckydog.crossover.clear");
                intent.putExtra("exporter_aid", strValueOf);
                intent.putExtra("importer_aid", str2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append('[');
                sb3.append(strValueOf);
                sb3.append("] send CLEAR broadcast");
                LuckyDogLogger.i("AppActivateHelper", StringBuilderCache.release(sb3));
                appContext.sendBroadcast(intent);
            }
            if (i == 3) {
                Context appContext2 = luckyDogApiConfigManager.getAppContext();
                ILuckyDogClipboardConfig iLuckyDogClipboardConfig = LuckyDogApiConfigManager.LJII;
                if (iLuckyDogClipboardConfig != null) {
                    iLuckyDogClipboardConfig.LIZJ(appContext2);
                    return;
                }
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(str3)) {
            SharePrefHelper sharePrefHelper2 = C462330Hxs.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("点击去下载, aid: ");
            sb4.append(str2);
            LuckyDogLogger.i("AppActivateHelper", StringBuilderCache.release(sb4));
            LuckyDogApiConfigManager luckyDogApiConfigManager2 = LuckyDogApiConfigManager.INSTANCE;
            Context appContext3 = luckyDogApiConfigManager2.getAppContext();
            if (appContext3 != null) {
                String strValueOf2 = String.valueOf(luckyDogApiConfigManager2.getAppId());
                if (!Intrinsics.areEqual(str2, strValueOf2)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("save map: [");
                    sb5.append(str2);
                    sb5.append("] --> [");
                    sb5.append(str3);
                    sb5.append(']');
                    LuckyDogLogger.i("AppActivateHelper", StringBuilderCache.release(sb5));
                    C462330Hxs.LJIIIIZZ.put(str2, str3);
                }
                AtomicBoolean atomicBoolean = C462330Hxs.LJIIJ;
                if (!atomicBoolean.get()) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("com.bytedance.luckydog.crossover.launch");
                    if (Build.VERSION.SDK_INT >= 34) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(appContext3, C462330Hxs.LJIILLIIL, intentFilter, 2);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(appContext3, C462330Hxs.LJIILLIIL, intentFilter);
                    }
                    atomicBoolean.set(true);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append('[');
                    sb6.append(strValueOf2);
                    sb6.append("] register LAUNCH receiver complete");
                    LuckyDogLogger.i("AppActivateHelper", StringBuilderCache.release(sb6));
                }
                AtomicBoolean atomicBoolean2 = C462330Hxs.LJIIJJI;
                if (!atomicBoolean2.get()) {
                    IntentFilter intentFilter2 = new IntentFilter();
                    intentFilter2.addAction("com.bytedance.luckydog.crossover.clear");
                    if (Build.VERSION.SDK_INT >= 34) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(appContext3, C462330Hxs.LJIIZILJ, intentFilter2, 2);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(appContext3, C462330Hxs.LJIIZILJ, intentFilter2);
                    }
                    atomicBoolean2.set(true);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append('[');
                    sb7.append(strValueOf2);
                    sb7.append("] register CLEAR receiver complete");
                    LuckyDogLogger.i("AppActivateHelper", StringBuilderCache.release(sb7));
                }
                Intent intent2 = new Intent();
                intent2.setAction("com.bytedance.luckydog.crossover.clear");
                intent2.putExtra("exporter_aid", strValueOf2);
                intent2.putExtra("importer_aid", str2);
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("exporter: [");
                sb8.append(strValueOf2);
                sb8.append("] send CLEAR broadcast, importer aid: [");
                sb8.append(str2);
                sb8.append(']');
                LuckyDogLogger.i("AppActivateHelper", StringBuilderCache.release(sb8));
                appContext3.sendBroadcast(intent2);
            }
            i2 = 3;
        } else {
            i2 = 3;
        }
        if (i != i2 || TextUtils.isEmpty(str4)) {
            return;
        }
        LuckyDogApiConfigManager luckyDogApiConfigManager3 = LuckyDogApiConfigManager.INSTANCE;
        luckyDogApiConfigManager3.getClass();
        ILuckyDogClipboardConfig iLuckyDogClipboardConfig2 = LuckyDogApiConfigManager.LJII;
        if (iLuckyDogClipboardConfig2 == null || !iLuckyDogClipboardConfig2.LIZIZ("", str4, false, true) || TextUtils.isEmpty(str5)) {
            return;
        }
        ToastUtil.showToast(luckyDogApiConfigManager3.getAppContext(), str5);
    }
}
