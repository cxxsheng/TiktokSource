package X;

import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1F0X, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F0X {
    public static final AtomicLong LIZ = new AtomicLong();
    public static final AtomicLong LIZIZ = new AtomicLong();
    public static final AtomicLong LIZJ = new AtomicLong();

    public static String LIZIZ() {
        AtomicLong atomicLong = LIZJ;
        long jIncrementAndGet = atomicLong.incrementAndGet();
        if (jIncrementAndGet > 10000) {
            atomicLong.set(0L);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(System.currentTimeMillis());
        sb.append("_");
        sb.append(jIncrementAndGet);
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ() {
        AtomicLong atomicLong = LIZ;
        long jIncrementAndGet = atomicLong.incrementAndGet();
        if (jIncrementAndGet > 10000) {
            atomicLong.set(0L);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(System.currentTimeMillis());
        sb.append(jIncrementAndGet);
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(String str, String str2) {
        long jLongValue;
        List listSplit$default;
        String str3;
        Long longOrNull;
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJI() == 1) {
            if (str2 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"#"}, false, 0, 6, (Object) null)) != null && (str3 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1)) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("#");
            sb.append(jLongValue + 1);
            return StringBuilderCache.release(sb);
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        return string;
    }
}
