package X;

import Y.AConsumerS137S0100000_50;
import Y.AOSubscribeS380S0200000_50;
import com.bytedance.android.live.schema.api.WebcastRedirectReportInfo;
import com.bytedance.android.livesdk.config.SSettingKey;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS124S0400000_50;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F5L, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F5L implements C1F58 {
    public final C2305161F4t LIZ;
    public volatile C2305221F4z LIZIZ;
    public final Object LIZJ;

    public C1F5L(C2305161F4t strategyRegister) {
        Intrinsics.checkNotNullParameter(strategyRegister, "strategyRegister");
        this.LIZ = strategyRegister;
        this.LIZJ = new Object();
    }

    @Override // X.C1F58
    public final void LIZIZ(WebcastRedirectReportInfo reportInfo, C1F5J info, Function3 fail, Function1 success) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(reportInfo, "reportInfo");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(fail, "fail");
        if (new SSettingKey<Boolean>() { // from class: X.0OkQ
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && Intrinsics.areEqual(info, C1483450ob6.LIZ)) {
            fail.invoke(1001, "UG Settings skip", Boolean.FALSE);
            C937270aOA.LIZ("UGSettingsInterceptor", "UG Settings skip");
            return;
        }
        reportInfo.LIZ("schema_source", "ugsettings");
        C937270aOA.LIZ("UGSettingsInterceptor", "request ugsettings, key data.common_info.extra.sjb_schema");
        Observable observableCreate = Observable.create(new AOSubscribeS380S0200000_50(this, reportInfo, 2));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable observableCreate2 = Observable.create(new AOSubscribeS380S0200000_50(this, reportInfo, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
        Observable observableCreate3 = Observable.create(new AOSubscribeS380S0200000_50(this, reportInfo, 0));
        Intrinsics.checkNotNullExpressionValue(observableCreate3, "create(...)");
        Single singleTimeout = Observable.concat(CollectionsKt__CollectionsKt.listOf((Object[]) new Observable[]{observableCreate, observableCreate2, observableCreate3})).firstOrError().timeout(10L, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(singleTimeout, "timeout(...)");
        Intrinsics.checkNotNullExpressionValue(singleTimeout.doOnSuccess(new AConsumerS137S0100000_50((Function1) new ALambdaS124S0400000_50(reportInfo, (WebcastRedirectReportInfo) info, (C1F5J) fail, (Function3<? super Integer, ? super String, ? super Boolean, Unit>) success, (Function1<? super C1919380zwD, Unit>) 1), 4)).doOnError(new AConsumerS137S0100000_50((Function1) new ALambdaS893S0100000_9(reportInfo, 11), 4)).subscribe(new AConsumerS137S0100000_50((Function1) AFLambdaS410S0000000_50.get$arr$(14), 4), new AConsumerS137S0100000_50((Function1) new ALambdaS906S0100000_22(fail, (Function3<? super Integer, ? super String, ? super Boolean, Unit>) 80), 4)), "subscribe(...)");
    }
}
