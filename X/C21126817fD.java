package X;

import com.bytedance.android.livesdk.gift.platform.core.keva_store.AssetKevaKey;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17fD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21126817fD {
    public static final InterfaceC21097617aV LIZ = C21099017aj.LIZ(0, "live_asset_download_repo");

    public static String LIZ(AssetKevaKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZ.LJI(key.getKey(), "");
    }

    public static long LIZJ(String md5) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_use_time_");
        sb.append(md5);
        return LIZ.LJIIIIZZ(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(AssetKevaKey key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ.LJ(key.getKey(), value);
    }
}
