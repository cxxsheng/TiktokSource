package cn.ever.cloud.utils;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IdGeneratorKt {
    public static final void main(String[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        int i = 0;
        do {
            long jGen = IdGenerator.INSTANCE.gen(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("random: ");
            sb.append(jGen);
            System.out.println((Object) StringBuilderCache.release(sb));
            i++;
        } while (i < 100);
    }
}
