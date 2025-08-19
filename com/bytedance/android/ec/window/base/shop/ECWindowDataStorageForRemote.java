package com.bytedance.android.ec.window.base.shop;

import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes53.dex */
public final class ECWindowDataStorageForRemote {
    public static final ECWindowDataStorageForRemote LIZ = new ECWindowDataStorageForRemote();

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ec_shop_storage_for_remote_");
        sb.append(GeckoXAdapter.INVALID_BUCKET_ID);
        sb.append('_');
        sb.append(GeckoXAdapter.INVALID_BUCKET_ID);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized com.bytedance.android.ec.window.base.repository.vo.WindowRemoteStruct LIZ(int r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "secShopId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = "userId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)     // Catch: java.lang.Throwable -> L57
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = "ec_shop_storage_for_remote_"
            r1.append(r0)     // Catch: java.lang.Throwable -> L57
            r1.append(r6)     // Catch: java.lang.Throwable -> L57
            r0 = 95
            r1.append(r0)     // Catch: java.lang.Throwable -> L57
            r1.append(r5)     // Catch: java.lang.Throwable -> L57
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L57
            r0 = 1
            com.bytedance.keva.Keva r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(r1, r0)     // Catch: java.lang.Throwable -> L57
            r2 = 0
            if (r4 == 0) goto L4a
            if (r4 == r0) goto L41
            r0 = 2
            if (r4 == r0) goto L39
            r0 = 3
            if (r4 == r0) goto L41
            java.lang.String r0 = "ECShopDataStorageForRemote_error_action_type"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)     // Catch: java.lang.Throwable -> L57
            goto L48
        L39:
            if (r7 != 0) goto L3d
            monitor-exit(r3)
            return r2
        L3d:
            r1.storeString(r7, r2)     // Catch: java.lang.Throwable -> L57
            goto L48
        L41:
            if (r7 != 0) goto L45
            monitor-exit(r3)
            return r2
        L45:
            r1.storeString(r7, r8)     // Catch: java.lang.Throwable -> L57
        L48:
            monitor-exit(r3)
            return r2
        L4a:
            java.lang.String r1 = r1.getString(r7, r2)     // Catch: java.lang.Throwable -> L57
            boolean r0 = r1 instanceof com.bytedance.android.ec.window.base.repository.vo.WindowRemoteStruct     // Catch: java.lang.Throwable -> L57
            if (r0 == 0) goto L55
            r2 = r1
            com.bytedance.android.ec.window.base.repository.vo.WindowRemoteStruct r2 = (com.bytedance.android.ec.window.base.repository.vo.WindowRemoteStruct) r2     // Catch: java.lang.Throwable -> L57
        L55:
            monitor-exit(r3)
            return r2
        L57:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.window.base.shop.ECWindowDataStorageForRemote.LIZ(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String):com.bytedance.android.ec.window.base.repository.vo.WindowRemoteStruct");
    }
}
