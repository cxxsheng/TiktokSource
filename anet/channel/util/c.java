package anet.channel.util;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class c {
    public static final AtomicInteger a = new AtomicInteger();

    public static String a(String str) {
        AtomicInteger atomicInteger = a;
        if (atomicInteger.get() == Integer.MAX_VALUE) {
            atomicInteger.set(0);
        }
        if (!TextUtils.isEmpty(str)) {
            return StringUtils.concatString(str, ".AWCN", String.valueOf(atomicInteger.incrementAndGet()));
        }
        return StringUtils.concatString("AWCN", String.valueOf(atomicInteger.incrementAndGet()));
    }
}
