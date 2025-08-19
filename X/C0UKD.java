package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.SimpleCacheKey;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.SimpleCacheType;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UKD, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UKD {
    public static final /* synthetic */ int LIZ = 0;

    static {
        SimpleCacheType type = SimpleCacheType.KEVA;
        final SimpleCacheKey cacheKey = SimpleCacheKey.ULIKE_PRE_USER_SELECT_SYNC_STATE;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        int i = C0UJL.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                new AbstractC777500UVd<Boolean>(cacheKey) { // from class: X.0UKE
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        new AbstractC777520UVf<T>(cacheKey) { // from class: X.0UVd
                            static {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("publish_page_keva_simple_cache", 1);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(cacheKey);
                                Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
                            }
                        };
                        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
                    }
                };
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        new AbstractC777520UVf<T>(cacheKey) { // from class: X.0UVe
            static {
                new ConcurrentHashMap();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cacheKey);
                Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
            }
        };
    }
}
