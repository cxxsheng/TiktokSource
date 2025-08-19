package X;

import android.content.SharedPreferences;
import com.bytedance.ies.tools.prefetch.ILocalStorage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Collection;
import java.util.Set;

/* renamed from: X.0g8w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158470g8w implements ILocalStorage {
    public final SharedPreferences LIZ = KevaSpAopHook.getSharedPreferences(LuckyCatConfigManager.getInstance().getApplication(), "web_x_prefetch_config", 0);

    @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
    public final void removeAll() {
        this.LIZ.edit().clear().apply();
    }

    @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
    public final String getString(String str) {
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService != null) {
            iLuckyDogService.LJJJJL("web_x_prefetch_config", str);
        }
        return this.LIZ.getString(str, null);
    }

    @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
    public final Collection<String> getStringSet(String str) {
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService != null) {
            iLuckyDogService.LJJJJL("web_x_prefetch_config", str);
        }
        return this.LIZ.getStringSet(str, null);
    }

    @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
    public final void remove(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrefetchLocalStorage#数据过期，remove, key= ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.LIZ.edit().remove(str).apply();
    }

    @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
    public final void putString(String str, String str2) {
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService != null) {
            iLuckyDogService.LJJJJL("web_x_prefetch_config", str);
        }
        this.LIZ.edit().putString(str, str2).apply();
    }

    @Override // com.bytedance.ies.tools.prefetch.ILocalStorage
    public final void putStringSet(String str, Collection<String> collection) {
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService != null) {
            iLuckyDogService.LJJJJL("web_x_prefetch_config", str);
        }
        if (collection instanceof Set) {
            this.LIZ.edit().putStringSet(str, (Set) collection).apply();
        }
    }
}
