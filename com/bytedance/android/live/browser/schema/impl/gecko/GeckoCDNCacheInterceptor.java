package com.bytedance.android.live.browser.schema.impl.gecko;

import X.C1919380zwD;
import X.C1C0P;
import X.C1C0R;
import X.C1F53;
import X.C1F58;
import X.C1F5A;
import X.C1F5J;
import X.C1F5K;
import X.C2305161F4t;
import X.C2305221F4z;
import X.C659730PnU;
import X.C937270aOA;
import Y.AConsumerS137S0100000_50;
import Y.AOSubscribeS775S0100000_30;
import com.bytedance.android.live.browser.schema.core.RedirectRuleCreator;
import com.bytedance.android.live.browser.schema.core.RedirectRuleSettingsHandler;
import com.bytedance.android.live.browser.webview.config.LiveHybridSettingKeys;
import com.bytedance.android.live.schema.api.WebcastRedirectReportInfo;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class GeckoCDNCacheInterceptor implements C1F58, C1F5K {
    public final C659730PnU LIZ;
    public final C2305161F4t LIZIZ;
    public final C1F5A LIZJ;
    public volatile C2305221F4z LIZLLL;
    public final Object LJ;
    public final Lazy LJFF;

    @Override // X.C1F5K
    public final void LIZJ() {
        LJ();
    }

    @Override // X.C1F5K
    public final boolean LIZ() {
        Boolean value = LiveHybridSettingKeys.LIVE_ROMA_SDK_POLL_CONFIG.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // X.C1F5K
    public final long LIZLLL() {
        Long value = LiveHybridSettingKeys.LIVE_ROMA_SDK_POLL_INTERNAL_CONFIG.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.longValue();
    }

    public final void LJ() {
        C937270aOA.LIZ("GeckoCDNCacheInterceptor", "refresh cache");
        C659730PnU c659730PnU = this.LIZ;
        c659730PnU.getClass();
        Observable observableCreate = Observable.create(new AOSubscribeS775S0100000_30(c659730PnU, 4));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        observableCreate.subscribeOn(Schedulers.io()).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this, 41), 2), new AConsumerS137S0100000_50((Function1) AFLambdaS403S0000000_44.get$arr$(3), 2));
    }

    public GeckoCDNCacheInterceptor(C659730PnU geckoDataSource, C2305161F4t strategyRegister, C1C0P diskStorage) {
        Intrinsics.checkNotNullParameter(geckoDataSource, "geckoDataSource");
        Intrinsics.checkNotNullParameter(strategyRegister, "strategyRegister");
        Intrinsics.checkNotNullParameter(diskStorage, "diskStorage");
        this.LIZ = geckoDataSource;
        this.LIZIZ = strategyRegister;
        this.LIZJ = diskStorage;
        this.LJ = new Object();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(229));
        this.LJFF = lazy;
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((Observable) value).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this, 40), 2), new AConsumerS137S0100000_50((Function1) AFLambdaS383S0000000_25.get$arr$(76), 2));
    }

    @Override // X.C1F58
    public final void LIZIZ(WebcastRedirectReportInfo reportInfo, C1F5J info, Function3 fail, Function1 success) {
        C2305221F4z c2305221F4z;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(reportInfo, "reportInfo");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(fail, "fail");
        reportInfo.LIZ("schema_source", "api");
        synchronized (this.LJ) {
            c2305221F4z = this.LIZLLL;
            C2305221F4z c2305221F4z2 = null;
            if (c2305221F4z != null) {
                if (c2305221F4z.LIZIZ.LIZ()) {
                    LJ();
                }
                reportInfo.LIZ("get_type", "memory");
            } else {
                C1C0R c1c0rRestore = this.LIZJ.restore();
                if (c1c0rRestore != null) {
                    C2305161F4t strategyRegister = this.LIZIZ;
                    Intrinsics.checkNotNullParameter(strategyRegister, "strategyRegister");
                    c2305221F4z2 = new C2305221F4z(c1c0rRestore, C1F53.LIZIZ, new RedirectRuleCreator(c1c0rRestore, strategyRegister));
                }
                this.LIZLLL = c2305221F4z2;
                if (c2305221F4z2 != null) {
                    reportInfo.LIZ("get_type", "disk");
                }
                c2305221F4z = c2305221F4z2;
            }
        }
        if (c2305221F4z != null) {
            String str = c2305221F4z.LIZ.LIZIZ;
            if (str == null) {
                str = "";
            }
            reportInfo.LIZ("version", str);
            C1919380zwD c1919380zwDLIZ = new RedirectRuleSettingsHandler(c2305221F4z, reportInfo).LIZ(info.LIZIZ);
            if (c1919380zwDLIZ != null) {
                success.invoke(c1919380zwDLIZ);
                return;
            } else {
                fail.invoke(1001, "cache exists", Boolean.FALSE);
                return;
            }
        }
        reportInfo.LIZ("rule_type", GeckoXAdapter.INVALID_BUCKET_ID);
        fail.invoke(1001, "cache not exists", Boolean.FALSE);
    }
}
