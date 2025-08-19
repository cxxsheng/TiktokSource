package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.storage.BdpKVStorageService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0wRs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1785250wRs implements BdpAppKVService {
    public static final Map<String, SharedPreferencesC1785230wRq> a = new ConcurrentHashMap();

    @Override // com.bytedance.bdp.appbase.base.utils.BdpAppKVService
    public final SharedPreferences getSharedPreferences(Context context, String str) {
        BdpKVStorageService bdpKVStorageService = (BdpKVStorageService) BdpManager.getInst().getService(BdpKVStorageService.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("com.tt.miniapp.shared_prefs_prefix_");
        sb.append(str);
        return bdpKVStorageService.getKVStorage(context, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.bdp.appbase.base.utils.BdpAppKVService
    public final SharedPreferences getProcessSafeSp(Context context, String str) {
        SharedPreferences sharedPreferences;
        Map<String, SharedPreferencesC1785230wRq> map = a;
        SharedPreferences sharedPreferences2 = (SharedPreferences) ((ConcurrentHashMap) map).get(str);
        if (sharedPreferences2 == null) {
            synchronized (this) {
                sharedPreferences = (SharedPreferences) ((ConcurrentHashMap) map).get(str);
                if (sharedPreferences == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("com.tt.miniapp.shared_prefs_prefix_");
                    sb.append(str);
                    ((ConcurrentHashMap) map).put(str, new SharedPreferencesC1785230wRq(context, StringBuilderCache.release(sb)));
                    sharedPreferences = (SharedPreferences) ((ConcurrentHashMap) map).get(str);
                }
            }
            return sharedPreferences;
        }
        return sharedPreferences2;
    }
}
