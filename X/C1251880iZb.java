package X;

import Y.AConsumerS114S0100000_27;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.core.ExecuteController;
import io.reactivex.internal.schedulers.SingleScheduler;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@ABKey("thread_concurrency_exp")
/* renamed from: X.0iZb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251880iZb {
    public static int LIZ;

    public static void LIZ() {
        final long j = (r2 % 1000) * 1000;
        int i = (LIZ % 1000000) / 1000;
        final int i2 = i / 100;
        final int i3 = i % 100;
        if (i2 > 0) {
            SuperThreadPool.INSTANCE.setEnableDelayedWorkQueueProxy(true);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ExecuteController.INSTANCE.setScatterInterval(i3, j);
            }
        } else {
            AppMonitor.INSTANCE.getAppEnterBackgroundOb().observeOn(new SingleScheduler()).subscribe(new AConsumerS114S0100000_27((Function1) new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.experiment.ThreadConcurrencyExp$startScatter$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    if (bool.booleanValue() && AppMonitor.INSTANCE.isAppBackground()) {
                        ExecuteController.INSTANCE.setScatterInterval(i3, j);
                    } else {
                        ExecuteController.INSTANCE.setScatterInterval(0L, 0L);
                    }
                    return Unit.INSTANCE;
                }
            }, 40));
        }
        int i4 = (LIZ / 1000000) % 1000;
        final int i5 = i4 / 100;
        final int i6 = (i4 % 100) - 20;
        if (i5 != 1) {
            if (i5 == 2) {
                ExecuteController.INSTANCE.setDefaultPriority(i6, 0L);
                return;
            }
            return;
        }
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().observeOn(new SingleScheduler()).subscribe(new AConsumerS114S0100000_27((Function1) new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.experiment.ThreadConcurrencyExp$setDefaultPriority$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                if (bool.booleanValue() && AppMonitor.INSTANCE.isAppBackground()) {
                    ExecuteController.INSTANCE.setDefaultPriority(i6, 0L);
                } else {
                    ExecuteController.INSTANCE.setDefaultPriority(UserPublishActiveness.INVALID_VALUE, 0L);
                }
                return Unit.INSTANCE;
            }
        }, 40));
    }
}
