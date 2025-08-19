package com.bytedance.android.livesdk.chatroom.viewmodule.welfare.right;

import X.AbstractC1419370mvk;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.welfare.right.WelfareAudienceWelfareServiceWidget;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_CONFIG;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class WelfareAudienceWelfareServiceWidget extends RoomRecyclableWidget {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(226));
    public final CompositeDisposable b = new CompositeDisposable();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.b.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Observable<Unit> observableRegisterExternalMethodFactory;
        InterfaceC918970Zue interfaceC918970Zue;
        IBrowserService iBrowserService = (IBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBrowserService != null && (observableRegisterExternalMethodFactory = iBrowserService.registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: X.06ge
            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatelessMethod<?, ?>> LJII(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                HashMap map = new HashMap();
                final WelfareAudienceWelfareServiceWidget welfareAudienceWelfareServiceWidget = this.LIZ;
                map.put("donationButtonClick", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.06gd
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final JSONObject invoke(JSONObject params, CallContext context) throws JSONException {
                        Long l;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        DataCenter dataCenter = welfareAudienceWelfareServiceWidget.dataCenter;
                        long jLongValue = 0;
                        if (dataCenter != null && (l = (Long) dataCenter.get("data_live_welfare_donation_click_count", (String) 0L)) != null) {
                            jLongValue = l.longValue();
                        }
                        DataCenter dataCenter2 = welfareAudienceWelfareServiceWidget.dataCenter;
                        if (dataCenter2 != null) {
                            dataCenter2.lambda$put$1("data_live_welfare_donation_click_count", Long.valueOf(jLongValue + 1));
                        }
                        welfareAudienceWelfareServiceWidget.getClass();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", 0);
                        return jSONObject;
                    }
                });
                return map;
            }
        })) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableRegisterExternalMethodFactory.as(autoDispose())) != null) {
            interfaceC918970Zue.LIZIZ();
        }
        LIVE_WELFARE_CONFIG live_welfare_config = LIVE_WELFARE_CONFIG.INSTANCE;
        if (live_welfare_config.getValue().getReportInterval() > 0) {
            ObservableCompat observableCompat = ObservableCompat.LIZ;
            long reportInterval = live_welfare_config.getValue().getReportInterval();
            long reportInterval2 = live_welfare_config.getValue().getReportInterval();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            observableCompat.getClass();
            this.b.add(ObservableCompat.LIZ(reportInterval, reportInterval2, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 653), 435)));
        }
    }
}
