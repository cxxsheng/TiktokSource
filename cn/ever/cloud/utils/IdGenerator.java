package cn.ever.cloud.utils;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.random.Random;

/* loaded from: classes6.dex */
public final class IdGenerator {
    public static final IdGenerator INSTANCE = new IdGenerator();
    public static final AtomicLong idCounter = new AtomicLong(0);

    private final long genInc() {
        return idCounter.getAndAdd(1L);
    }

    private final long genRandom() {
        return Random.Default.nextLong(4611686018427387904L, Long.MAX_VALUE);
    }

    public final long gen(int i) {
        if (i != 0) {
            if (i == 1) {
                return genInc();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unsupported mode:");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        return genRandom();
    }
}
