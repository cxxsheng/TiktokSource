package X;

import X.C1919380zwD;
import X.C1C0R;
import X.C1F53;
import X.C2305161F4t;
import X.C2305221F4z;
import Y.AConsumerS137S0100000_50;
import Y.AOSubscribeS775S0100000_30;
import com.bytedance.android.live.browser.schema.core.RedirectRuleCreator;
import com.bytedance.android.live.browser.schema.core.RedirectRuleSettingsHandler;
import com.bytedance.android.live.schema.api.WebcastRedirectReportInfo;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F59, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F59 implements C1F58 {
    public final C659730PnU LIZ;
    public final C2305161F4t LIZIZ;
    public final AbstractC1633080sUR<C1C0R> LIZJ;

    public C1F59(C659730PnU dataSource, C2305161F4t strategyRegister, AbstractC1633080sUR<C1C0R> publisher) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(strategyRegister, "strategyRegister");
        Intrinsics.checkNotNullParameter(publisher, "publisher");
        this.LIZ = dataSource;
        this.LIZIZ = strategyRegister;
        this.LIZJ = publisher;
    }

    @Override // X.C1F58
    public final void LIZIZ(final WebcastRedirectReportInfo reportInfo, final C1F5J info, final Function3 fail, final Function1 success) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(reportInfo, "reportInfo");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(fail, "fail");
        reportInfo.LIZ("schema_source", "api");
        C659730PnU c659730PnU = this.LIZ;
        c659730PnU.getClass();
        Observable observableCreate = Observable.create(new AOSubscribeS775S0100000_30(c659730PnU, 4));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        observableCreate.subscribeOn(Schedulers.io()).subscribe(new AConsumerS137S0100000_50((Function1) new Function1<C1C0R, Unit>() { // from class: com.bytedance.android.live.browser.schema.impl.gecko.GeckoCDNInterceptor$intercept$dispose$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1C0R c1c0r) {
                C1C0R c1c0r2 = c1c0r;
                this.this$0.LIZJ.onNext(c1c0r2);
                WebcastRedirectReportInfo webcastRedirectReportInfo = reportInfo;
                String str = c1c0r2.LIZIZ;
                if (str == null) {
                    str = "";
                }
                webcastRedirectReportInfo.LIZ("version", str);
                Intrinsics.checkNotNull(c1c0r2);
                C2305161F4t strategyRegister = this.this$0.LIZIZ;
                Intrinsics.checkNotNullParameter(strategyRegister, "strategyRegister");
                C1919380zwD c1919380zwDLIZ = new RedirectRuleSettingsHandler(new C2305221F4z(c1c0r2, C1F53.LIZIZ, new RedirectRuleCreator(c1c0r2, strategyRegister)), reportInfo).LIZ(info.LIZIZ);
                if (c1919380zwDLIZ != null) {
                    WebcastRedirectReportInfo webcastRedirectReportInfo2 = reportInfo;
                    Function1<C1919380zwD, Unit> function1 = success;
                    webcastRedirectReportInfo2.LIZ("get_type", "remote");
                    function1.invoke(c1919380zwDLIZ);
                } else {
                    Function3<Integer, String, Boolean, Unit> function3 = fail;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Gecko CDN version ");
                    sb.append(c1c0r2.LIZIZ);
                    function3.invoke(1001, StringBuilderCache.release(sb), Boolean.FALSE);
                }
                return Unit.INSTANCE;
            }
        }, 3), new AConsumerS137S0100000_50((Function1) new ALambdaS482S0200000_9(reportInfo, (WebcastRedirectReportInfo) fail, (Function3<? super Integer, ? super String, ? super Boolean, Unit>) 0), 3));
    }
}
