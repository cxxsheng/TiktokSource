package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.payment.model.CheckResult;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentChargePermissionResponse;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentMusicCheckResponse;
import com.ss.android.ugc.aweme.shortvideo.payment.util.PaymentEntranceShowUtils;
import com.ss.android.ugc.aweme.shortvideo.payment.util.PaymentMusicCheckUtils;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.utils.CreativePaymentEntranceShowUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.ChargeContentModel;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0THA, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0THA extends LogicComponent<C0TI6> implements C0TI6, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final String c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    public final PublishPageParams s0() {
        return (PublishPageParams) this.b.getValue(this, d[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0THA.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        PaymentEntranceShowUtils.LIZIZ(new InterfaceC2318208vx() { // from class: X.0THU
            @Override // X.InterfaceC2318208vx
            public final void onFailure() {
            }

            @Override // X.InterfaceC2318208vx
            public final void LIZ(PaymentChargePermissionResponse result) {
                Intrinsics.checkNotNullParameter(result, "result");
                Boolean entrance = result.getEntrance();
                if (entrance != null) {
                    CreativePaymentEntranceShowUtils.setEntrance(entrance.booleanValue());
                }
            }
        });
        PaymentEntranceShowUtils.LIZ();
        String strLJIIL = C0TEN.LJIIL(s0().a);
        ChargeContentModel chargeInfo = s0().a.getPublishModel().getChargeInfo();
        if (chargeInfo != null && ChargeContentModelExtKt.isPaidToWatchEnabled(chargeInfo)) {
            if (StringExtKt.isNotNullOrEmpty(strLJIIL)) {
                PaymentMusicCheckUtils.LIZ(strLJIIL, new InterfaceC2318008vv() { // from class: X.0THH
                    @Override // X.InterfaceC2318008vv
                    public final void onFailure() {
                        ChargeContentModel chargeInfo2 = this.LIZ.s0().a.getPublishModel().getChargeInfo();
                        if (chargeInfo2 != null) {
                            chargeInfo2.setMusicCheckResult(CheckResult.NO_PASS.getValue());
                        }
                    }

                    @Override // X.InterfaceC2318008vv
                    public final void LIZ(PaymentMusicCheckResponse result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        ChargeContentModel chargeInfo2 = this.LIZ.s0().a.getPublishModel().getChargeInfo();
                        if (chargeInfo2 != null) {
                            String checkResult = result.getCheckResult();
                            if (checkResult == null) {
                                checkResult = CheckResult.NO_PASS.getValue();
                            }
                            chargeInfo2.setMusicCheckResult(checkResult);
                        }
                    }
                });
                return;
            }
            ChargeContentModel chargeInfo2 = s0().a.getPublishModel().getChargeInfo();
            if (chargeInfo2 == null) {
                return;
            }
            chargeInfo2.setMusicCheckResult("");
        }
    }

    public C0THA(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = "PaymentSettingsEntranceComponent";
    }
}
