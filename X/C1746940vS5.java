package X;

import com.bytedance.common.wschannel.utils.TimeCompactUtil;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.arrive.DurationIllegalException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vS5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746940vS5 {
    public static final int LIZ = -2147483647;
    public static final int LIZIZ = -2147483646;
    public static final long LIZJ = TimeCompactUtil.getTimeStampNanos();
    public static final long LIZLLL = System.currentTimeMillis() * 1000000;

    public static Long LIZ(Long l, AbstractC1746960vS7 abstractC1746960vS7) {
        long jLongValue;
        if (l == null) {
            return null;
        }
        if (abstractC1746960vS7 instanceof C1746990vSA) {
            return Long.valueOf(l.longValue() * 1000);
        }
        if (abstractC1746960vS7 instanceof C1746980vS9) {
            long jLongValue2 = (l.longValue() - LIZJ) + LIZLLL;
            C1730050v0q.LIZ().getClass();
            C1747000vSB.b.getClass();
            Long l2 = C1747000vSB.f;
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 0;
            }
            return Long.valueOf(jLongValue2 + (jLongValue * 1000000));
        }
        if (abstractC1746960vS7 instanceof C1746970vS8) {
            return l;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static void LIZIZ(C1746950vS6 relationship, TraceStruct traceStruct, JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(relationship, "relationship");
        Intrinsics.checkNotNullParameter(traceStruct, "traceStruct");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        AbstractC1746960vS7 abstractC1746960vS7 = relationship.LIZIZ;
        Long lLIZ = LIZ(traceStruct.innerStorage.get(Integer.valueOf(abstractC1746960vS7.LIZ)), abstractC1746960vS7);
        if (lLIZ != null) {
            long jLongValue = lLIZ.longValue();
            AbstractC1746960vS7 abstractC1746960vS72 = relationship.LIZJ;
            Long lLIZ2 = LIZ(traceStruct.innerStorage.get(Integer.valueOf(abstractC1746960vS72.LIZ)), abstractC1746960vS72);
            if (lLIZ2 != null) {
                long jLongValue2 = lLIZ2.longValue();
                long j = jLongValue2 - jLongValue;
                if (j < 0) {
                    if (Math.abs(j) <= 1000000000) {
                        j = 0;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("duration cannot lower than 0,start is:");
                        sb.append(abstractC1746960vS7.LIZ);
                        sb.append(",end is :");
                        sb.append(abstractC1746960vS72.LIZ);
                        sb.append(".startNs:");
                        sb.append(jLongValue);
                        sb.append(",endNs:");
                        sb.append(jLongValue2);
                        throw new DurationIllegalException(StringBuilderCache.release(sb));
                    }
                }
                jsonObject.put(relationship.LIZ, j / 1000000);
            }
        }
    }
}
