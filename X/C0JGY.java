package X;

import android.util.Pair;
import android.view.Choreographer;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

@Deprecated(message = "目前小玩法暂时不关注 mp_fps_monitor")
/* renamed from: X.0JGY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JGY extends C0JGM implements Choreographer.FrameCallback {
    public final Choreographer d;
    public long e;
    public int f;
    public final LinkedList<Pair<Boolean, Float>> g;

    @Override // X.C0JGM
    public final void LIZIZ() {
        this.d.postFrameCallback(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        if (this.e == -1) {
            this.e = j;
            this.f = 0;
        }
        long j2 = j - this.e;
        if (j2 > TimeUnit.MILLISECONDS.toNanos(200L)) {
            this.g.offer(new Pair<>(Boolean.valueOf(((ForeBackgroundService) this.a.getService(ForeBackgroundService.class)).isBackground()), Float.valueOf(((this.f * 1.0f) * TimeUnit.SECONDS.toNanos(1L)) / j2)));
            if (this.g.size() > 30) {
                this.g.pollFirst();
            }
            this.e = -1L;
            return;
        }
        this.f++;
        this.d.postFrameCallback(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0JGY(BdpAppContext appContext, Choreographer mChoreographer) {
        this(appContext, mChoreographer, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(mChoreographer, "mChoreographer");
    }

    @Override // X.C0JGM
    public synchronized void LIZJ(C0JGK foreground, C0JGK background) {
        Intrinsics.checkNotNullParameter(foreground, "foreground");
        Intrinsics.checkNotNullParameter(background, "background");
        LIZLLL(foreground, false);
        LIZLLL(background, true);
        this.g.clear();
    }

    public final void LIZLLL(C0JGK c0jgk, boolean z) {
        int size = this.g.size();
        if (size > 0) {
            int i = 0;
            float fCoerceAtLeast = Float.MIN_VALUE;
            float fCoerceAtMost = Float.MAX_VALUE;
            int i2 = 0;
            do {
                Pair<Boolean, Float> pair = this.g.get(i);
                Intrinsics.checkNotNullExpressionValue(pair, "mFpsList[i]");
                Pair<Boolean, Float> pair2 = pair;
                if (Intrinsics.areEqual(pair2.first, Boolean.valueOf(z))) {
                    Float fps = (Float) pair2.second;
                    Intrinsics.checkNotNullExpressionValue(fps, "fps");
                    fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(fCoerceAtMost, fps.floatValue());
                    fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(fCoerceAtLeast, fps.floatValue());
                    fps.floatValue();
                    i2++;
                }
                i++;
            } while (i < size);
            if (i2 > 0) {
                c0jgk.getClass();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0JGY(BdpAppContext appContext, Choreographer mChoreographer, long j) {
        super(appContext, j);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(mChoreographer, "mChoreographer");
        this.d = mChoreographer;
        this.e = -1L;
        this.g = new LinkedList<>();
    }
}
