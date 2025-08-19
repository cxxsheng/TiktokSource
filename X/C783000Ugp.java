package X;

import com.bytedance.keva.Keva;
import com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ugp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783000Ugp implements IPigeonKVCacheDepend {
    @Override // com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend
    public final boolean getBoolean(String root, String key, boolean z) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(key, "key");
        return Keva.getRepo(root).getBoolean(key, z);
    }

    @Override // com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend
    public final long getLong(String root, String key, long j) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(key, "key");
        return Keva.getRepo(root).getLong(key, j);
    }

    @Override // com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend
    public final String getString(String root, String key, String str) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(key, "key");
        Keva repo = Keva.getRepo(root);
        if (str == null) {
            str = "";
        }
        String string = repo.getString(key, str);
        Intrinsics.checkNotNullExpressionValue(string, "getRepo(root).getString(key, defaultValue ?: \"\")");
        return string;
    }

    @Override // com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend
    public final void putBoolean(String root, String key, boolean z) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(key, "key");
        Keva.getRepo(root).storeBoolean(key, z);
    }

    @Override // com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend
    public final void putLong(String root, String key, long j) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(key, "key");
        Keva.getRepo(root).storeLong(key, j);
    }

    @Override // com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend
    public final void putString(String root, String key, String str) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(key, "key");
        Keva.getRepo(root).storeString(key, str);
    }
}
