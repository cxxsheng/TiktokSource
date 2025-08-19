package X;

import Y.AObjectS161S0100000_23;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ug.Log;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.strategy.NearbyPinComponentStrategyViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.topguide.TopGuideTriggerType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0bY5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981860bY5 implements InterfaceC981920bYB {
    public final NearbyPageType a;
    public final LifecycleOwner b;
    public final C981880bY7 c;
    public final NearbyContainerViewModel d;
    public final InterfaceC981800bXz e;
    public final NearbyPinComponentStrategyViewModel f;
    public boolean g;
    public final AObjectS161S0100000_23 h;
    public int i;
    public String j;

    @Override // X.InterfaceC981920bYB
    public final String getName() {
        return "fullPageClick";
    }

    @Override // X.InterfaceC981920bYB
    public final void reset() {
        this.i = 0;
    }

    @Override // X.InterfaceC981920bYB
    public final int getPriority() {
        return TopGuideTriggerType.Click.getValue();
    }

    @Override // X.InterfaceC981920bYB
    public final void stop() {
        C1002590c5W.LIZ(this.a).unregister(this);
        this.c.a.removeObserver(this.h);
        Log.d("FullPageClickTabPinTop", "stop");
    }

    @Override // X.InterfaceC981920bYB
    public final void start() {
        C1002590c5W.LIZ(this.a).register(this);
        this.c.a.observeForever(this.h);
        Log.d("FullPageClickTabPinTop", "start");
        Log.d("Craig", "NearbyPinComponentFullPageClickStrategy start");
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC981920bYB
    public final void LJJIJ() {
        String str;
        if (this.g) {
            CrashlyticsWrapper.log("FullPageClickTabPinTop", "trigger");
            InterfaceC983030bZy guideConfig = this.d.getGuideConfig();
            if (guideConfig != null) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                CallResult callResult = callScope.getCallResult();
                if (Intrinsics.areEqual(this.j, "search")) {
                    str = "homepage_life_search";
                } else {
                    str = "homepage_life_click_other";
                }
                this.e.LIZIZ(guideConfig, str, null);
                ?? r2 = Unit.INSTANCE;
                callResult.value = r2;
                callScope.setHasMatched(true);
                if (!callScope.getHasMatched()) {
                    CallResult callResult2 = callScope.getCallResult();
                    this.e.LIZ(guideConfig);
                    callResult2.value = r2;
                }
                callScope.getCallResult();
                this.g = false;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, kotlin.Unit] */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onC2FullPageClick(C0UPN event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onC2FullPageClick:");
        sb.append(event.LIZ);
        CrashlyticsWrapper.log("FullPageClickTabPinTop", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(event.LIZ, "city_change")) {
            return;
        }
        this.i++;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        Integer value = this.d.getClickTime().getValue();
        if (value != null) {
            int iIntValue = value.intValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("thresold count: ");
            sb2.append(iIntValue);
            Log.d("Craig", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("count: ");
            sb3.append(this.i);
            Log.d("Craig", StringBuilderCache.release(sb3));
            if (this.i >= iIntValue) {
                z = true;
            } else {
                z = false;
            }
            this.g = z;
            if (z) {
                this.j = event.LIZ;
            }
        }
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            CallResult callResult2 = callScope.getCallResult();
            this.g = true;
            callResult2.value = r1;
        }
        callScope.getCallResult();
    }

    public C981860bY5(NearbyPageType pageType, LifecycleOwner lifecycleOwner, C981880bY7 delegateLifeCycleVM, NearbyContainerViewModel containerVM, InterfaceC981800bXz trigger, NearbyPinComponentStrategyViewModel strategyVm) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(delegateLifeCycleVM, "delegateLifeCycleVM");
        Intrinsics.checkNotNullParameter(containerVM, "containerVM");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(strategyVm, "strategyVm");
        this.a = pageType;
        this.b = lifecycleOwner;
        this.c = delegateLifeCycleVM;
        this.d = containerVM;
        this.e = trigger;
        this.f = strategyVm;
        QmiHandler.setName2(new HandlerC276380Ald(lifecycleOwner), "NearbyPinComponentFullPageClickStrategy_<init>_handler");
        this.h = new AObjectS161S0100000_23(this, 93);
    }
}
