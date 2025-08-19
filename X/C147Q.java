package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.147Q, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C147Q {
    public static String LIZ;
    public static boolean LIZIZ;
    public static Msg LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;

    public static long LIZIZ() {
        Long lValueOf;
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null && (lValueOf = Long.valueOf(anonymousClass1478.LJJIII())) != null) {
            lValueOf.longValue();
            return lValueOf.longValue();
        }
        return -1L;
    }

    public static void LIZLLL(long j) {
        LIZLLL = j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update -- FeedUpdateTs = ");
        sb.append(j);
        C147P.LIZLLL(StringBuilderCache.release(sb));
        LJ(j);
    }

    public static void LJ(long j) {
        LJ = j;
        LJFF(j);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update -- FeedVideoItemTs = ");
        sb.append(j);
        C147P.LIZLLL(StringBuilderCache.release(sb));
    }

    public static void LJFF(long j) {
        LJFF = j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update -- FeedOperateTs = ");
        sb.append(j);
        C147P.LIZLLL(StringBuilderCache.release(sb));
    }

    public static boolean LJI(Msg otherMsg) {
        Long videoUpdateTs;
        Long operateTs;
        Intrinsics.checkNotNullParameter(otherMsg, "otherMsg");
        Long feedUpdateTs = otherMsg.getFeedUpdateTs();
        if (feedUpdateTs != null) {
            long jLongValue = feedUpdateTs.longValue();
            long j = LIZLLL;
            if (jLongValue > j) {
                LIZLLL(jLongValue);
                return true;
            }
            if (jLongValue == j && (videoUpdateTs = otherMsg.getVideoUpdateTs()) != null) {
                long jLongValue2 = videoUpdateTs.longValue();
                long j2 = LJ;
                if (jLongValue2 > j2) {
                    LJ(jLongValue2);
                    return true;
                }
                if (jLongValue2 == j2 && (operateTs = otherMsg.getOperateTs()) != null) {
                    long jLongValue3 = operateTs.longValue();
                    if (jLongValue3 > LJFF) {
                        LJFF(jLongValue3);
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZ(Boolean bool) {
        Msg msg = LIZJ;
        if (msg != null) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                Long videoUpdateTs = msg.getVideoUpdateTs();
                if (videoUpdateTs == null) {
                    return true;
                }
                long jLongValue = videoUpdateTs.longValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scroll operateTime = ");
                sb.append(LIZIZ());
                sb.append("  stash msg time = ");
                sb.append(jLongValue);
                C147P.LIZLLL(StringBuilderCache.release(sb));
                if (LIZIZ() <= jLongValue) {
                    return false;
                }
                return true;
            }
            Long videoUpdateTs2 = msg.getVideoUpdateTs();
            if (videoUpdateTs2 == null) {
                return true;
            }
            long jLongValue2 = videoUpdateTs2.longValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pause play seek operateTime = ");
            sb2.append(LIZIZ());
            sb2.append("  stash msg time = ");
            sb2.append(jLongValue2);
            C147P.LIZLLL(StringBuilderCache.release(sb2));
            if (LIZIZ() <= jLongValue2) {
                return false;
            }
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("operateTime = ");
        sb3.append(LIZIZ());
        sb3.append("， stashed videoUpdateTs = ");
        sb3.append(LJ);
        sb3.append(" stashed operateTsTs = ");
        sb3.append(LJFF);
        C147P.LIZLLL(StringBuilderCache.release(sb3));
        boolean zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
        long jLIZIZ = LIZIZ();
        if (zAreEqual) {
            if (jLIZIZ <= LJ) {
                return false;
            }
        } else if (jLIZIZ <= LJFF) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Msg msg, Boolean bool) {
        Long videoUpdateTs;
        Long operateTs;
        Long videoUpdateTs2;
        Long operateTs2;
        Long videoUpdateTs3;
        Long operateTs3;
        if (msg != null) {
            Long feedUpdateTs = msg.getFeedUpdateTs();
            if (feedUpdateTs != null && feedUpdateTs.longValue() == -1 && (videoUpdateTs3 = msg.getVideoUpdateTs()) != null && videoUpdateTs3.longValue() == -1 && (operateTs3 = msg.getOperateTs()) != null && operateTs3.longValue() == -1) {
                return true;
            }
            Long feedUpdateTs2 = msg.getFeedUpdateTs();
            if (feedUpdateTs2 != null && feedUpdateTs2.longValue() == 0 && (videoUpdateTs2 = msg.getVideoUpdateTs()) != null && videoUpdateTs2.longValue() == 0 && (operateTs2 = msg.getOperateTs()) != null && operateTs2.longValue() == 0) {
                return true;
            }
            Long feedUpdateTs3 = msg.getFeedUpdateTs();
            if (feedUpdateTs3 != null) {
                if (feedUpdateTs3.longValue() > LIZLLL) {
                    return true;
                }
                Long feedUpdateTs4 = msg.getFeedUpdateTs();
                long j = LIZLLL;
                if (feedUpdateTs4 != null && feedUpdateTs4.longValue() == j && (videoUpdateTs = msg.getVideoUpdateTs()) != null) {
                    long jLongValue = videoUpdateTs.longValue();
                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        return true;
                    }
                    long j2 = LJ;
                    if (jLongValue > j2) {
                        return true;
                    }
                    if (jLongValue != j2 || (operateTs = msg.getOperateTs()) == null || operateTs.longValue() < LJFF) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
