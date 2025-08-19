package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.bdp.serviceapi.defaults.storage.BdpKVStorageService;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.11G2, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11G2 implements BdpKVStorageService {
    @Override // com.bytedance.bdp.serviceapi.defaults.storage.BdpKVStorageService
    public final SharedPreferences getKVStorage(Context context, String str) {
        return KevaSpAopHook.getSharedPreferences(context, str, 4);
    }
}
