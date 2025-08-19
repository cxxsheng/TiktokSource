package X;

import android.content.SharedPreferences;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.kvstore.CJKVStoreService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11GQ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11GQ implements CJKVStoreService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.kvstore.CJKVStoreService
    public final SharedPreferences getSharedPreference(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(((CJHostService) CJServiceManager.INSTANCE.getServiceNonNull(CJHostService.class)).getHostApplication(), name, i);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }
}
