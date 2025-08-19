package com.bytedance.android.live.impl.logInterceptor;

import X.AbstractC918200ZtP;
import X.C1631590sS2;
import X.RunnableC918400Ztj;
import X.RunnableC918450Zto;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.live.commonui.LIVE_FEATURE_CONFIG;
import com.bytedance.android.live.core.utils.IKevaOrSpHelper;
import com.bytedance.android.live.feature.config.LiveFeatureConfig;
import com.bytedance.common.utility.concurrent.TTExecutors;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewFeedFeatureInterceptor extends AbstractC918200ZtP {
    public static long e;
    public static boolean g;
    public static Disposable i;
    public static final PreviewFeedFeatureInterceptor b = new PreviewFeedFeatureInterceptor();
    public static volatile long c = System.currentTimeMillis();
    public static final LiveFeatureConfig d = LIVE_FEATURE_CONFIG.INSTANCE.getValue();
    public static boolean f = true;
    public static final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(329));

    @Override // X.AbstractC918200ZtP
    public final void LIZLLL(String event, String name) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public final IKevaOrSpHelper LJI() {
        return (IKevaOrSpHelper) h.getValue();
    }

    static {
        TTExecutors.getNormalExecutor().submit(new RunnableC918400Ztj(true));
        TTExecutors.getNormalExecutor().submit(new RunnableC918450Zto(true));
    }

    @Override // X.InterfaceC912620ZkP
    public final <T> T getFeature(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual(name, "preview_stay_duration")) {
            if (e != 0) {
                return (T) Long.valueOf((System.currentTimeMillis() - e) * 1000);
            }
            return (T) (-1L);
        }
        return null;
    }

    public static void LJII(boolean z) {
        Disposable disposable;
        LiveFeatureConfig liveFeatureConfig = d;
        if (liveFeatureConfig.getPreviewStayDurationUpdatePeriod() <= 0) {
            return;
        }
        Disposable disposable2 = i;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = i) != null) {
            disposable.dispose();
        }
        i = null;
        if (z) {
            i = C1631590sS2.LIZLLL(liveFeatureConfig.getPreviewStayDurationUpdatePeriod(), TimeUnit.MILLISECONDS).observeOn(Schedulers.computation()).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(37), 13));
        }
    }
}
