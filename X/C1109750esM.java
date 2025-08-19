package X;

import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import com.bytedance.android.ug.expore.BackTaskServiceImpl;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.agilelogger.ALog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster.taskpage.backincentive.IncentiveBackApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0esM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109750esM implements InterfaceC1121660fBZ {
    @Override // X.InterfaceC1121660fBZ
    public final String getKey() {
        return "IncentiveBackTask";
    }

    @Override // X.InterfaceC1121660fBZ
    public final int getPriority() {
        return 0;
    }

    @Override // X.InterfaceC1121660fBZ
    public final boolean shouldShow() {
        return BackTaskServiceImpl.LIZJ().LIZIZ("IncentiveBackTask");
    }

    public final void LIZIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "lowmau_incentive_back");
        eventMapBuilderNewBuilder.appendParam("target", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("snack_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskpage.backincentive.IncentiveBackTask", "com.ss.android.ugc.aweme.goldbooster.taskpage.backincentive.IncentiveBackTask", "mobClick", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC1121660fBZ
    public final void LIZ(Activity context, C1121670fBa c1121670fBa) {
        Intrinsics.checkNotNullParameter(context, "context");
        ALog.i("IncentiveBackTask", "try show snack bar");
        IncentiveBackApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(IncentiveBackApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Intrinsics.checkNotNullExpressionValue(((IncentiveBackApi) objCreate).getIncentiveBackContent().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS475S0200000_2(this, c1121670fBa, 27), 74), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(c1121670fBa, 117), 74)), "subscribe(...)");
    }
}
