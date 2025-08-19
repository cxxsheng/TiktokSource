package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.FeedCacheRequestInterval;
import com.ss.android.ugc.aweme.feed.cache.evaluator.CacheEvaluator;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheRequestTimeStage;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheUpdateBaselineConfig;
import com.ss.android.ugc.aweme.feed.cache.experiment.LowScoreUpdateThreshold;
import com.ss.android.ugc.aweme.feed.cache.experiment.TimeStage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.0iG9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1239820iG9 {
    public static final InterfaceC1239860iGD LIZ(int i, final TimeStage timeStage) {
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 8) {
                        if (i != 16) {
                            if (i != 32) {
                                return null;
                            }
                            return new InterfaceC1239860iGD() { // from class: X.0iGQ
                                public final String toString() {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("score[");
                                    sb.append(((Number) LowScoreUpdateThreshold.LIZ.getValue()).intValue());
                                    sb.append(']');
                                    return StringBuilderCache.release(sb);
                                }

                                @Override // X.InterfaceC1239860iGD
                                public final boolean LIZ(C1239980iGP instrumentation) {
                                    Intrinsics.checkNotNullParameter(instrumentation, "instrumentation");
                                    if (((Number) LowScoreUpdateThreshold.LIZ.getValue()).intValue() < 0) {
                                        return false;
                                    }
                                    List<String> listLIZIZ = instrumentation.LIZIZ();
                                    if (((ArrayList) listLIZIZ).isEmpty()) {
                                        return true;
                                    }
                                    Iterator<String> it = listLIZIZ.iterator();
                                    if (it.hasNext()) {
                                        int iLIZIZ = CacheEvaluator.LIZ.LIZIZ(it.next(), "local");
                                        while (it.hasNext()) {
                                            int iLIZIZ2 = CacheEvaluator.LIZ.LIZIZ(it.next(), "local");
                                            if (iLIZIZ < iLIZIZ2) {
                                                iLIZIZ = iLIZIZ2;
                                            }
                                        }
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("maxScore: ");
                                        sb.append(iLIZIZ);
                                        StringBuilderCache.release(sb);
                                        if (iLIZIZ <= 0 || iLIZIZ >= ((Number) LowScoreUpdateThreshold.LIZ.getValue()).intValue()) {
                                            return false;
                                        }
                                        return true;
                                    }
                                    throw new NoSuchElementException();
                                }
                            };
                        }
                        if (timeStage != null) {
                            return new InterfaceC1239860iGD(timeStage) { // from class: X.0iG6
                                public final TimeStage LIZ;

                                public final String toString() {
                                    return "scatter";
                                }

                                {
                                    Intrinsics.checkNotNullParameter(timeStage, "timeStage");
                                    this.LIZ = timeStage;
                                }

                                @Override // X.InterfaceC1239860iGD
                                public final boolean LIZ(C1239980iGP instrumentation) throws NumberFormatException {
                                    Intrinsics.checkNotNullParameter(instrumentation, "instrumentation");
                                    if (Random.Default.nextFloat() <= this.LIZ.getFlowRatio()) {
                                        return true;
                                    }
                                    List<Long> list = C1239770iG4.LIZ;
                                    long jNextStageTime = this.LIZ.nextStageTime();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("requestUpdate start: ");
                                    sb.append(jNextStageTime);
                                    sb.append("  ");
                                    List<Long> list2 = C1239770iG4.LIZ;
                                    sb.append(((ArrayList) list2).size());
                                    StringBuilderCache.release(sb);
                                    long jUptimeMillis = SystemClock.uptimeMillis() + jNextStageTime + 60000;
                                    synchronized (list2) {
                                        Iterator it = ((ArrayList) list2).iterator();
                                        while (it.hasNext()) {
                                            if (Math.abs(((Number) it.next()).longValue() - jUptimeMillis) < 600000) {
                                                return false;
                                            }
                                        }
                                        ((ArrayList) C1239770iG4.LIZ).add(Long.valueOf(jUptimeMillis));
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("requestUpdate: ");
                                        sb2.append((jNextStageTime + 60000) / 1000);
                                        StringBuilderCache.release(sb2);
                                        C1239770iG4.LIZJ.sendEmptyMessageAtTime(100, jUptimeMillis);
                                        return false;
                                    }
                                }
                            };
                        }
                        "FlowScatterStrategy need timeStage".toString();
                        throw new IllegalArgumentException("FlowScatterStrategy need timeStage");
                    }
                    Lazy lazy = FeedCacheUpdateBaselineConfig.LIZ;
                    final int iIntValue = ((Number) FeedCacheUpdateBaselineConfig.LIZ.getValue()).intValue();
                    return new InterfaceC1239860iGD(iIntValue) { // from class: X.0iG7
                        public final int LIZ;

                        public final String toString() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("baseline[");
                            sb.append(this.LIZ);
                            sb.append(']');
                            return StringBuilderCache.release(sb);
                        }

                        {
                            this.LIZ = iIntValue;
                        }

                        @Override // X.InterfaceC1239860iGD
                        public final boolean LIZ(C1239980iGP instrumentation) {
                            Intrinsics.checkNotNullParameter(instrumentation, "instrumentation");
                            if (instrumentation.LIZ() < this.LIZ) {
                                return true;
                            }
                            return false;
                        }
                    };
                }
                return new InterfaceC1239860iGD() { // from class: X.0iGA
                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("interval[");
                        sb.append(((Number) FeedCacheRequestInterval.LIZ.getValue()).longValue());
                        sb.append(']');
                        return StringBuilderCache.release(sb);
                    }

                    @Override // X.InterfaceC1239860iGD
                    public final boolean LIZ(C1239980iGP instrumentation) {
                        Intrinsics.checkNotNullParameter(instrumentation, "instrumentation");
                        Lazy lazy2 = FeedCacheRequestInterval.LIZ;
                        if (((Number) lazy2.getValue()).longValue() <= -1) {
                            return false;
                        }
                        long jLIZLLL = instrumentation.LIZLLL();
                        if (jLIZLLL <= 0 || System.currentTimeMillis() - jLIZLLL >= ((Number) lazy2.getValue()).longValue()) {
                            return true;
                        }
                        return false;
                    }
                };
            }
            return new InterfaceC1239860iGD() { // from class: X.0iGC
                public static long LIZ = -1;

                public final String toString() {
                    return "consumed";
                }

                @Override // X.InterfaceC1239860iGD
                public final boolean LIZ(C1239980iGP instrumentation) {
                    Intrinsics.checkNotNullParameter(instrumentation, "instrumentation");
                    long jLIZJ = instrumentation.LIZJ();
                    boolean z = true;
                    if (FeedCacheRequestTimeStage.LIZ()) {
                        if (jLIZJ > 0 && C1239770iG4.LIZIZ <= 0) {
                            return true;
                        }
                        return false;
                    }
                    if (jLIZJ > LIZ) {
                        LIZ = jLIZJ;
                    } else {
                        z = false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ConsumeUpdateStrategy ");
                    sb.append(z);
                    sb.append(' ');
                    sb.append(jLIZJ);
                    sb.append(' ');
                    sb.append(LIZ);
                    StringBuilderCache.release(sb);
                    return z;
                }
            };
        }
        return new InterfaceC1239860iGD() { // from class: X.0iG8
            public final String toString() {
                return "empty";
            }

            @Override // X.InterfaceC1239860iGD
            public final boolean LIZ(C1239980iGP instrumentation) {
                Intrinsics.checkNotNullParameter(instrumentation, "instrumentation");
                if (instrumentation.LIZ() <= 0) {
                    return true;
                }
                return false;
            }
        };
    }
}
