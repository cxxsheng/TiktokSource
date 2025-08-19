package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.11L3, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11L3 {
    public static ConcurrentHashMap LIZ() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Map<String, ?> all = KevaSpAopHook.getSharedPreferences(C11XO.LIZ(), "sp_game_promote_download_event", 0).getAll();
        if (all == null) {
            return concurrentHashMap;
        }
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getValue() != null) {
                try {
                    long jLongValue = Long.valueOf(entry.getKey()).longValue();
                    C11XA c11xaLIZ = C11XA.LIZ(new JSONObject(String.valueOf(entry.getValue())));
                    if (jLongValue > 0) {
                        concurrentHashMap.put(Long.valueOf(jLongValue), c11xaLIZ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.mo.SharedPrefsManager", "getAllNativeDownloadModels", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return concurrentHashMap;
    }

    public final void LIZJ(C11XA c11xa) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c11xa);
        LIZLLL(arrayList);
    }

    public final synchronized void LIZLLL(final Collection<C11XA> collection) {
        if (collection != null) {
            if (!collection.isEmpty()) {
                C11L7.LIZ.LIZJ(new Runnable() { // from class: X.11L5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.getClass();
                        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C11XO.LIZ(), "sp_game_promote_download_event", 0).edit();
                        for (C11XA c11xa : collection) {
                            if (c11xa != null) {
                                long j = c11xa.LIZ.LIZ;
                                if (j != 0) {
                                    editorEdit.putString(String.valueOf(j), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c11xa.LJI()));
                                }
                            }
                        }
                        editorEdit.apply();
                    }
                }, true);
            }
        }
    }

    public static SharedPreferences LIZIZ(String str) {
        Context contextLIZ = C11XO.LIZ();
        if (Build.VERSION.SDK_INT > 24 && contextLIZ.isDeviceProtectedStorage()) {
            Context contextCreateDeviceProtectedStorageContext = contextLIZ.createDeviceProtectedStorageContext();
            if (!contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(contextLIZ, str)) {
                Logger.w("SharedPrefsManager", "Failed to migrate shared preferences.");
            }
            contextLIZ = contextCreateDeviceProtectedStorageContext;
        }
        return KevaSpAopHook.getSharedPreferences(contextLIZ, str, 0);
    }
}
