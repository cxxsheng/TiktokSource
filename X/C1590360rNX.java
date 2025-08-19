package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.interactivity.ChatAlignStreamConfig;
import com.bytedance.android.livesdk.interactivity.utils.PublicScreenMessageMonitor;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0rNX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590360rNX {
    public final ChatAlignStreamConfig LIZ;
    public long LIZIZ;
    public final C1590370rNY LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public final long LJFF;

    public C1590360rNX(ChatAlignStreamConfig delayConfig) {
        Intrinsics.checkNotNullParameter(delayConfig, "delayConfig");
        this.LIZ = delayConfig;
        this.LIZJ = new C1590370rNY(this);
        this.LJ = true;
        this.LJFF = delayConfig.anchorChatDelay;
    }

    public final AbstractC1587520rIx<?> LIZ(Queue<AbstractC1587520rIx<?>> queue) {
        Iterator<AbstractC1587520rIx<?>> it = queue.iterator();
        if (!it.hasNext()) {
            return null;
        }
        AbstractC1587520rIx<?> next = it.next();
        if (!(next instanceof C1587410rIm)) {
            it.remove();
            return next;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLJIIZILJ = next.LJIIZILJ();
        Intrinsics.checkNotNullExpressionValue(lLJIIZILJ, "getMessageReceiveTime(...)");
        long jLongValue = jCurrentTimeMillis - lLJIIZILJ.longValue();
        long j = (this.LIZIZ + this.LJFF) - jLongValue;
        ChatAlignStreamConfig chatAlignStreamConfig = this.LIZ;
        if (j > chatAlignStreamConfig.chatMaxDelay) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("chat message delay ");
            sb.append(j);
            sb.append(" too big. stream delay: ");
            sb.append(this.LIZIZ);
            sb.append(", client delay: ");
            sb.append(jLongValue);
            ALogger.e("ChatAlignDelay", StringBuilderCache.release(sb));
            it.remove();
            return next;
        }
        if (j < this.LIZLLL * chatAlignStreamConfig.thresholdCoefficient) {
            it.remove();
            if (next.LJIJ > 0) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - next.LJIJ;
                PublicScreenMessageMonitor publicScreenMessageMonitor = PublicScreenMessageMonitor.LIZ;
                C1590380rNZ c1590380rNZ = (C1590380rNZ) PublicScreenMessageMonitor.LJIJJLI.getValue();
                Iterator<T> it2 = queue.iterator();
                int i = 0;
                while (it2.hasNext()) {
                    if (it2.next() instanceof C1587410rIm) {
                        i++;
                    }
                }
                long j2 = i;
                c1590380rNZ.LJIILLIIL += jCurrentTimeMillis2 * j2;
                c1590380rNZ.LJIIZILJ += j2;
            }
            return next;
        }
        if (next.LJIJ == 0) {
            next.LJIJ = System.currentTimeMillis();
        }
        while (it.hasNext()) {
            AbstractC1587520rIx<?> next2 = it.next();
            if (!(next2 instanceof C1587410rIm)) {
                it.remove();
                return next2;
            }
        }
        return null;
    }

    public final void LIZIZ(C04W4 timePair) {
        Intrinsics.checkNotNullParameter(timePair, "timePair");
        long jCurrentTimeMillis = LiveNtpUtil.currentTimeMillis() - timePair.LIZ;
        ChatAlignStreamConfig chatAlignStreamConfig = this.LIZ;
        if (jCurrentTimeMillis >= chatAlignStreamConfig.streamDelayMinValue && jCurrentTimeMillis <= chatAlignStreamConfig.streamDelayMaxValue) {
            C1590370rNY c1590370rNY = this.LIZJ;
            ((ArrayDeque) c1590370rNY.LIZIZ).offer(Long.valueOf(jCurrentTimeMillis));
            while (((ArrayDeque) c1590370rNY.LIZIZ).size() > c1590370rNY.LIZ) {
                ((ArrayDeque) c1590370rNY.LIZIZ).poll();
            }
            boolean z = true;
            if (!c1590370rNY.LJ.LJ) {
                c1590370rNY.LIZJ = CollectionsKt___CollectionsKt.sumOfLong(c1590370rNY.LIZIZ) / RangesKt___RangesKt.coerceAtLeast(((ArrayDeque) c1590370rNY.LIZIZ).size(), 1);
                Iterator it = ((ArrayDeque) c1590370rNY.LIZIZ).iterator();
                long j = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue() - c1590370rNY.LIZJ;
                    j += jLongValue * jLongValue;
                }
                c1590370rNY.LIZLLL = (long) Math.sqrt((j * 1.0d) / RangesKt___RangesKt.coerceAtLeast(((ArrayDeque) c1590370rNY.LIZIZ).size(), 1));
            }
            if (!this.LJ) {
                C1590370rNY c1590370rNY2 = this.LIZJ;
                long j2 = c1590370rNY2.LIZLLL * 3;
                long j3 = c1590370rNY2.LIZJ;
                LongRange longRange = new LongRange(j3 - j2, j3 + j2);
                long first = longRange.getFirst();
                if (jCurrentTimeMillis <= longRange.getLast() && first <= jCurrentTimeMillis) {
                    this.LIZIZ = jCurrentTimeMillis;
                    return;
                }
                return;
            }
            if (((ArrayDeque) this.LIZJ.LIZIZ).size() >= this.LIZ.startDelaySEICount) {
                z = false;
            }
            this.LJ = z;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stream delay: ");
        sb.append(jCurrentTimeMillis);
        sb.append(" out of normal range");
        ALogger.e("StreamAlignDelay", StringBuilderCache.release(sb));
    }
}
