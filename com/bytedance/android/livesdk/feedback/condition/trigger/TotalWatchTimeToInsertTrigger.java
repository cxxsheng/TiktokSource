package com.bytedance.android.livesdk.feedback.condition.trigger;

import X.C0ZS3;
import X.C1556005wJ;
import X.C1666506Xs;
import X.C903980ZRp;
import Y.AActionS412S0200000_22;
import Y.AConsumerS109S0100000_22;
import Y.AObjectS78S0200000_22;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.feedback.condition.trigger.base.TriggerId;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposables;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS13S0100200_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class TotalWatchTimeToInsertTrigger extends C0ZS3<C903980ZRp> {
    public final long c;
    public final boolean d;
    public final Long e;
    public final Long f;
    public long h;
    public final CompositeDisposable k;
    public final TriggerId g = TriggerId.TOTAL_WATCH_TIME_SECTION;
    public final AtomicBoolean i = new AtomicBoolean(false);
    public final AtomicBoolean j = new AtomicBoolean(false);

    @Override // X.C0ZS4
    public final TriggerId getId() {
        return this.g;
    }

    @Override // X.C0ZS3, X.C0ZS4
    public final void reset() {
        super.reset();
        this.k.clear();
    }

    @Override // X.C0ZS3, X.C0ZS4
    public final void startObserve() {
        long jLongValue;
        IRoomEventHub eventHub;
        Long l;
        super.startObserve();
        Long l2 = this.e;
        MutableLiveData<Boolean> firstFrame = null;
        if (l2 == null) {
            Long l3 = this.f;
            if (l3 != null) {
                l3.longValue();
                l2 = 0L;
                if (l2 == null) {
                    return;
                }
            } else {
                return;
            }
        }
        long jLongValue2 = l2.longValue();
        Long l4 = this.f;
        if (l4 != null && l4.longValue() > 0 && (l = this.f) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = Long.MAX_VALUE;
        }
        if (jLongValue2 < jLongValue && jLongValue2 >= 0) {
            if (jLongValue <= this.h) {
                LJI(false);
                return;
            }
            LIZJ("TotalWatchTimeToInsertTrigger：start task.", TuplesKt.to("insert time", Long.valueOf(jLongValue2)), TuplesKt.to("remove time", Long.valueOf(jLongValue)), TuplesKt.to("curWatchTime", Long.valueOf(this.h)));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TotalWatchTimeToInsertTrigger：start task.insert time:");
            sb.append(jLongValue2);
            sb.append(",remove time:");
            sb.append(jLongValue);
            sb.append(",cur room watch time:");
            sb.append(this.h);
            ALogger.d("BaseFeedbackTrigger", StringBuilderCache.release(sb));
            boolean z = this.d;
            ALambdaS13S0100200_22 aLambdaS13S0100200_22 = new ALambdaS13S0100200_22(this, jLongValue2, jLongValue, 0);
            ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
            if ((currentClient == null || (eventHub = currentClient.getEventHub()) == null || (firstFrame = eventHub.getFirstFrame()) == null || !Intrinsics.areEqual(firstFrame.getValue(), Boolean.TRUE)) && !z) {
                LIZJ("首帧未播放，监听首帧", new Pair[0]);
                AObjectS78S0200000_22 aObjectS78S0200000_22 = new AObjectS78S0200000_22(this, aLambdaS13S0100200_22, 12);
                if (firstFrame != null) {
                    firstFrame.observeForever(aObjectS78S0200000_22);
                }
                this.a.add(Disposables.LIZ(new AActionS412S0200000_22(firstFrame, aObjectS78S0200000_22, 6)));
                return;
            }
            LIZJ("首帧已播放，开始计时", new Pair[0]);
            aLambdaS13S0100200_22.invoke();
        }
    }

    public final void LJI(boolean z) {
        if (z) {
            if (!this.i.getAndSet(true)) {
                LIZJ("on action：看播时长条件达成，插入问卷", new Pair[0]);
                LJ(new C903980ZRp(1));
                ALogger.d("BaseFeedbackTrigger", "TotalWatchTimeToInsertTrigger：insert");
                return;
            }
            return;
        }
        if (this.j.getAndSet(true)) {
            return;
        }
        LIZJ("on action：看播时长条件达成，移除问卷", new Pair[0]);
        LJ(new C903980ZRp(2));
        ALogger.d("BaseFeedbackTrigger", "TotalWatchTimeToInsertTrigger：remove");
    }

    public TotalWatchTimeToInsertTrigger(long j, boolean z, Long l, Long l2) {
        this.c = j;
        this.d = z;
        this.e = l;
        this.f = l2;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.k = compositeDisposable;
        C1666506Xs.i.getClass();
        C1666506Xs c1666506XsLIZ = C1556005wJ.LIZ();
        if (c1666506XsLIZ != null) {
            compositeDisposable.add(c1666506XsLIZ.h.onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 203), 87), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 204), 87)));
            compositeDisposable.add(c1666506XsLIZ.f.onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 205), 87), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 206), 87)));
        }
    }
}
