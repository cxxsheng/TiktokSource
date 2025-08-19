package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0YrS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891510YrS {
    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open async create ");
        sb.append(C882040YcB.LIZ.getEnableAsyncCreate());
        C1181120gjT.LIZLLL("SearchAsyncRender", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final IAsyncPrefetchStrategy LIZ() {
        final C891480YrP doubleColumnConfig = C882040YcB.LIZ.getDoubleColumnConfig();
        if (doubleColumnConfig.LJI() == 1) {
            return new C894700Ywb() { // from class: X.0YrR
                @Override // X.C894700Ywb, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
                public final long LIZJ() {
                    return doubleColumnConfig.LJFF();
                }

                @Override // X.C894700Ywb
                public final int LJII() {
                    return doubleColumnConfig.LJ();
                }

                @Override // X.C894700Ywb, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
                public final long timeout() {
                    return doubleColumnConfig.LJII();
                }
            };
        }
        if (doubleColumnConfig.LJI() == 2) {
            return new C891530YrU() { // from class: X.0YrT
                @Override // X.C894700Ywb, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
                public final long LIZJ() {
                    return doubleColumnConfig.LJFF();
                }

                @Override // X.C894700Ywb
                public final int LJII() {
                    return doubleColumnConfig.LJ();
                }

                @Override // X.C894700Ywb, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
                public final long timeout() {
                    return doubleColumnConfig.LJII();
                }
            };
        }
        if (doubleColumnConfig.LJI() == 3) {
            return new C891550YrW() { // from class: X.0YrV
                @Override // X.C894700Ywb, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
                public final long LIZJ() {
                    return doubleColumnConfig.LJFF();
                }

                @Override // X.C894700Ywb
                public final int LJII() {
                    return doubleColumnConfig.LJ();
                }

                @Override // X.C894700Ywb, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
                public final long timeout() {
                    return doubleColumnConfig.LJII();
                }
            };
        }
        if (doubleColumnConfig.LJI() == 4) {
            return new C891580YrZ() { // from class: X.0YrX
                @Override // X.C894700Ywb, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
                public final long LIZJ() {
                    return doubleColumnConfig.LJFF();
                }

                @Override // X.C894700Ywb
                public final int LJII() {
                    return doubleColumnConfig.LJ();
                }

                @Override // X.C894700Ywb, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
                public final long timeout() {
                    return doubleColumnConfig.LJII();
                }
            };
        }
        if (doubleColumnConfig.LJI() == 5) {
            return new C894690Ywa() { // from class: X.0YrY
                @Override // X.C894700Ywb, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
                public final long LIZJ() {
                    return doubleColumnConfig.LJFF();
                }

                @Override // X.C894700Ywb
                public final int LJII() {
                    return doubleColumnConfig.LJ();
                }

                @Override // X.C894700Ywb, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
                public final long timeout() {
                    return doubleColumnConfig.LJII();
                }
            };
        }
        return new C894710Ywc() { // from class: X.0YrQ
            @Override // X.C894710Ywc, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
            public final long LIZJ() {
                return doubleColumnConfig.LJFF();
            }

            @Override // X.C894710Ywc
            public final int LJII() {
                return doubleColumnConfig.LJ();
            }

            @Override // X.C894710Ywc, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
            public final long timeout() {
                return doubleColumnConfig.LJII();
            }
        };
    }
}
