package com.bytedance.android.live.core.utils.rxutils.autodispose;

import X.C1630230sPq;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class AutoSubscriptionHelper implements Subscription {
    public static final /* synthetic */ AutoSubscriptionHelper[] $VALUES;
    public static final AutoSubscriptionHelper CANCELLED;

    @Override // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j) {
    }

    static {
        AutoSubscriptionHelper autoSubscriptionHelper = new AutoSubscriptionHelper();
        CANCELLED = autoSubscriptionHelper;
        $VALUES = new AutoSubscriptionHelper[]{autoSubscriptionHelper};
    }

    public static void reportSubscriptionSet() {
        RxJavaPlugins.LIZJ(new IllegalStateException("Subscription already set!"));
    }

    public static AutoSubscriptionHelper[] values() {
        return (AutoSubscriptionHelper[]) $VALUES.clone();
    }

    public static AutoSubscriptionHelper valueOf(String str) {
        return (AutoSubscriptionHelper) Enum.valueOf(AutoSubscriptionHelper.class, str);
    }

    public static boolean cancel(AtomicReference<Subscription> atomicReference) {
        Subscription andSet;
        Subscription subscription = atomicReference.get();
        AutoSubscriptionHelper autoSubscriptionHelper = CANCELLED;
        if (subscription != autoSubscriptionHelper && (andSet = atomicReference.getAndSet(autoSubscriptionHelper)) != autoSubscriptionHelper) {
            if (andSet != null) {
                andSet.cancel();
                return true;
            }
            return true;
        }
        return false;
    }

    public static boolean validate(long j) {
        if (j <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("n > 0 required but it was ");
            sb.append(j);
            RxJavaPlugins.LIZJ(new IllegalArgumentException(StringBuilderCache.release(sb)));
            return false;
        }
        return true;
    }

    public static boolean setOnce(AtomicReference<Subscription> atomicReference, Subscription subscription) {
        C1630230sPq.LIZ(subscription, "s is null");
        while (!atomicReference.compareAndSet(null, subscription)) {
            if (atomicReference.get() != null) {
                subscription.cancel();
                if (atomicReference.get() != CANCELLED) {
                    reportSubscriptionSet();
                }
                return false;
            }
        }
        return true;
    }

    public static boolean deferredSetOnce(AtomicReference<Subscription> atomicReference, AtomicLong atomicLong, Subscription subscription) {
        if (setOnce(atomicReference, subscription)) {
            long andSet = atomicLong.getAndSet(0L);
            if (andSet != 0) {
                subscription.request(andSet);
                return true;
            }
            return true;
        }
        return false;
    }

    public static void deferredRequest(AtomicReference<Subscription> atomicReference, AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        Subscription subscription = atomicReference.get();
        if (subscription != null) {
            subscription.request(j);
            return;
        }
        if (!validate(j)) {
            return;
        }
        do {
            j2 = atomicLong.get();
            j3 = Long.MAX_VALUE;
            if (j2 == Long.MAX_VALUE) {
                break;
            }
            long j4 = j2 + j;
            if (j4 >= 0) {
                j3 = j4;
            }
        } while (!atomicLong.compareAndSet(j2, j3));
        Subscription subscription2 = atomicReference.get();
        if (subscription2 == null) {
            return;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return;
        }
        subscription2.request(andSet);
    }
}
