package X;

import com.bytedance.android.livesdk.config.ai.LiveAiAsrConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C918550Zty {
    public static C918630Zu6 LIZ(long j, long j2) {
        try {
            if (j <= j2) {
                return new C918630Zu6(j, j2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start must be less than end, start= ");
            sb.append(j);
            sb.append(", end= ");
            sb.append(j2);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.asr.aud83.ts.tim34", "obtsli2int6", "java/lang/Exception", ProfileManager.VERSION);
            String msg = e.getMessage();
            Intrinsics.checkNotNullParameter(msg, "msg");
            return null;
        }
    }

    public final C918820ZuP LIZIZ(C918600Zu3 c918600Zu3, C918780ZuL c918780ZuL) {
        if (c918780ZuL != null && c918600Zu3 != null && c918600Zu3.LIZIZ() != null) {
            long jLIZIZ = c918600Zu3.LIZIZ().LIZIZ();
            long jLIZ = c918600Zu3.LIZIZ().LIZ();
            C918630Zu6 c918630Zu6LIZ = LIZ(jLIZIZ, jLIZ);
            if (c918630Zu6LIZ == null) {
                throw new NullPointerException("end");
            }
            long jLIZIZ2 = c918780ZuL.LIZIZ();
            long jLIZ2 = c918780ZuL.LIZ();
            C918630Zu6 c918630Zu6LIZ2 = LIZ(jLIZ2, jLIZIZ2);
            if (c918630Zu6LIZ2 != null && c918630Zu6LIZ2.LIZIZ - c918630Zu6LIZ2.LIZ > 0) {
                double dLIZ = C918640Zu7.LIZ(c918630Zu6LIZ2, c918630Zu6LIZ);
                LiveAiAsrConfig value = C917970Zt2.LJIIIZ.getValue();
                C918630Zu6 c918630Zu6LIZ3 = LIZ(jLIZIZ - value.LJ(), jLIZ - value.LJ());
                if (c918630Zu6LIZ3 != null && c918630Zu6LIZ3.LIZIZ - c918630Zu6LIZ3.LIZ > 0) {
                    double dLIZ2 = C918640Zu7.LIZ(c918630Zu6LIZ2, c918630Zu6LIZ3);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("id= ");
                    sb.append(c918600Zu3.LIZ());
                    sb.append(", cloud= ");
                    sb.append(c918630Zu6LIZ2);
                    sb.append(" , client= ");
                    sb.append(c918630Zu6LIZ);
                    sb.append(" , client last= ");
                    sb.append(c918630Zu6LIZ3);
                    sb.append(", overlap current= ");
                    sb.append(dLIZ);
                    sb.append(", overlap last= ");
                    sb.append(dLIZ2);
                    C918790ZuM.LIZ("ASR-TimestampValidator", StringBuilderCache.release(sb));
                    float fLJIIZILJ = value.LJIIZILJ();
                    C918820ZuP c918820ZuP = new C918820ZuP(false, c918600Zu3.LIZ(), 0L);
                    HashMap map = new HashMap();
                    map.put("cloud_slice_start_ts", String.valueOf(jLIZ2));
                    map.put("cloud_slice_end_ts", String.valueOf(jLIZIZ2));
                    map.put("client_slice_start_ts", String.valueOf(c918630Zu6LIZ.LIZ));
                    map.put("client_slice_end_ts", String.valueOf(c918630Zu6LIZ.LIZIZ));
                    map.put("alignment_type", String.valueOf(value.getTimeAlignmentType()));
                    if (value.getTimeAlignmentType() == 0) {
                        if (dLIZ > fLJIIZILJ) {
                            long j = c918630Zu6LIZ2.LIZ - c918630Zu6LIZ.LIZ;
                            LIZJ(j, c918600Zu3.LIZ(), "cloud match current client slice");
                            map.put("match", "0");
                            map.put("offset", String.valueOf(j));
                            if (j >= value.getTimeAlignmentOffsetThreshold()) {
                                c918820ZuP = new C918820ZuP(true, c918600Zu3.LIZ(), j);
                            }
                        } else {
                            map.put("match", GeckoXAdapter.INVALID_BUCKET_ID);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("id= ");
                            sb2.append(c918600Zu3.LIZ());
                            sb2.append(", match failed!!!!");
                            String msg = StringBuilderCache.release(sb2);
                            Intrinsics.checkNotNullParameter(msg, "msg");
                        }
                    }
                    if (value.getTimeAlignmentType() == 1) {
                        if (dLIZ > dLIZ2 && dLIZ > fLJIIZILJ) {
                            long j2 = c918630Zu6LIZ2.LIZ - c918630Zu6LIZ.LIZ;
                            LIZJ(j2, c918600Zu3.LIZ(), "cloud match current client slice");
                            map.put("match", "0");
                            map.put("offset", String.valueOf(j2));
                            if (j2 >= value.getTimeAlignmentOffsetThreshold()) {
                                c918820ZuP = new C918820ZuP(true, c918600Zu3.LIZ(), j2);
                            }
                        } else if (dLIZ2 > fLJIIZILJ) {
                            long jLJ = (jLIZ2 + value.LJ()) - c918630Zu6LIZ.LIZ;
                            LIZJ(jLJ, c918600Zu3.LIZ(), "cloud match last slice");
                            c918820ZuP = new C918820ZuP(true, c918600Zu3.LIZ(), jLJ);
                            map.put("match", ProfileManager.VERSION);
                            map.put("offset", String.valueOf(jLJ));
                        } else {
                            map.put("match", GeckoXAdapter.INVALID_BUCKET_ID);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("id= ");
                            sb3.append(c918600Zu3.LIZ());
                            sb3.append(", match failed!!!!");
                            String msg2 = StringBuilderCache.release(sb3);
                            Intrinsics.checkNotNullParameter(msg2, "msg");
                        }
                    }
                    C2359291HGy.LIZLLL().sendLog("livesdk_asr_time_alignment", map, new Object[0]);
                    return c918820ZuP;
                }
                return null;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("invalid cloud slice, ");
            sb4.append(c918630Zu6LIZ2);
            C918790ZuM.LIZIZ("ASR-TimestampValidator", StringBuilderCache.release(sb4));
            return null;
        }
        return null;
    }

    public static void LIZJ(long j, long j2, String str) {
        if (j > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("id= ");
            sb.append(j2);
            sb.append(", ");
            sb.append(str);
            sb.append(", cloud slice endtime > client slice endtime, increase client endtime, offset= ");
            sb.append(j);
            C918790ZuM.LIZ("ASR-TimestampValidator", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("id= ");
        sb2.append(j2);
        sb2.append(", ");
        sb2.append(str);
        sb2.append(", cloud slice endtime < client slice endtime, decrease client endtime, offset = ");
        sb2.append(j);
        C918790ZuM.LIZ("ASR-TimestampValidator", StringBuilderCache.release(sb2));
    }
}
